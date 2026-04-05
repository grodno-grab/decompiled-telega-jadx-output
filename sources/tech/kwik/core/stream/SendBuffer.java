package tech.kwik.core.stream;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import tech.kwik.core.frame.StreamFrame;
import tech.kwik.core.impl.Version;

/* JADX INFO: loaded from: classes5.dex */
public class SendBuffer {
    private volatile Thread blockingWriterThread;
    private final ReentrantLock bufferLock;
    private final AtomicInteger bufferedBytes;
    private final int maxBufferSize;
    private final Condition notFull;
    private final ByteBuffer END_OF_STREAM_MARKER = ByteBuffer.allocate(0);
    private final Queue sendQueue = new ConcurrentLinkedDeque();

    public SendBuffer(Integer num) {
        if (num != null && num.intValue() > 0) {
            this.maxBufferSize = num.intValue();
        } else {
            this.maxBufferSize = 51200;
        }
        this.bufferedBytes = new AtomicInteger();
        ReentrantLock reentrantLock = new ReentrantLock();
        this.bufferLock = reentrantLock;
        this.notFull = reentrantLock.newCondition();
    }

    public void write(byte[] bArr, int i, int i2) {
        if (i2 > this.maxBufferSize - this.bufferedBytes.get()) {
            this.bufferLock.lock();
            this.blockingWriterThread = Thread.currentThread();
            while (this.maxBufferSize - this.bufferedBytes.get() < i2) {
                try {
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedException();
                    }
                    this.notFull.await();
                } catch (Throwable th) {
                    this.blockingWriterThread = null;
                    this.bufferLock.unlock();
                    throw th;
                }
            }
            this.blockingWriterThread = null;
            this.bufferLock.unlock();
        }
        this.sendQueue.add(ByteBuffer.wrap(Arrays.copyOfRange(bArr, i, i + i2)));
        this.bufferedBytes.getAndAdd(i2);
    }

    public StreamFrame getStreamFrame(Version version, int i, long j, int i2) {
        boolean z;
        byte[] bArrCopyOfRange = new byte[i2];
        int i3 = 0;
        while (i3 < i2 && !this.sendQueue.isEmpty()) {
            ByteBuffer byteBuffer = (ByteBuffer) this.sendQueue.peek();
            int i4 = i2 - i3;
            if (byteBuffer.remaining() <= i4) {
                int iRemaining = byteBuffer.remaining() + i3;
                byteBuffer.get(bArrCopyOfRange, i3, byteBuffer.remaining());
                this.sendQueue.poll();
                i3 = iRemaining;
            } else {
                byteBuffer.get(bArrCopyOfRange, i3, i4);
                i3 = i2;
            }
        }
        if (this.sendQueue.isEmpty() || this.sendQueue.peek() != this.END_OF_STREAM_MARKER) {
            z = false;
        } else {
            this.sendQueue.poll();
            z = true;
        }
        if (i3 == 0 && !z) {
            return null;
        }
        this.bufferedBytes.getAndAdd(i3 * (-1));
        this.bufferLock.lock();
        try {
            this.notFull.signal();
            if (i3 < i2) {
                bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, 0, i3);
            }
            return new StreamFrame(version, i, j, bArrCopyOfRange, z);
        } finally {
            this.bufferLock.unlock();
        }
    }

    public int getAvailableBytes() {
        return this.bufferedBytes.get();
    }

    public void close() {
        this.sendQueue.add(this.END_OF_STREAM_MARKER);
    }

    public void clear() {
        this.sendQueue.clear();
        this.bufferedBytes.set(0);
    }

    public void interruptBlockedWriter() {
        Thread thread = this.blockingWriterThread;
        if (thread != null) {
            thread.interrupt();
        }
    }

    public int getMaxSize() {
        return this.maxBufferSize;
    }

    public boolean hasData() {
        return !this.sendQueue.isEmpty();
    }
}
