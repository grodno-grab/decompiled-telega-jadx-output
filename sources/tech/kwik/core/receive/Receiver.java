package tech.kwik.core.receive;

import j$.time.Instant;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Predicate;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class Receiver {
    private final Consumer abortCallback;
    private final Logger log;
    private final Predicate packetFilter;
    private final BlockingQueue receivedPacketsQueue;
    private final Thread receiverThread;
    private volatile DatagramSocket socket;
    private volatile boolean isClosing = false;
    private volatile boolean changing = false;

    public Receiver(DatagramSocket datagramSocket, Logger logger, Consumer consumer, Predicate predicate) {
        Objects.requireNonNull(datagramSocket);
        this.socket = datagramSocket;
        Objects.requireNonNull(logger);
        this.log = logger;
        Objects.requireNonNull(consumer);
        this.abortCallback = consumer;
        Objects.requireNonNull(predicate);
        this.packetFilter = predicate;
        Thread thread = new Thread(new Runnable() { // from class: tech.kwik.core.receive.Receiver$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$1();
            }
        }, "receiver");
        this.receiverThread = thread;
        thread.setDaemon(true);
        this.receivedPacketsQueue = new LinkedBlockingQueue();
        try {
            logger.debug("Socket receive buffer size: " + datagramSocket.getReceiveBufferSize());
        } catch (SocketException unused) {
        }
    }

    public void start() {
        this.receiverThread.start();
    }

    public void shutdown() {
        this.isClosing = true;
        this.receiverThread.interrupt();
    }

    public boolean hasMore() {
        return !this.receivedPacketsQueue.isEmpty();
    }

    public RawPacket get(int i) {
        return (RawPacket) this.receivedPacketsQueue.poll(i, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: run, reason: merged with bridge method [inline-methods] */
    public void lambda$new$1() {
        int i;
        SocketException e;
        int i2 = 0;
        while (!this.isClosing) {
            try {
                DatagramPacket datagramPacket = new DatagramPacket(new byte[1500], 1500);
                try {
                    this.socket.receive(datagramPacket);
                } catch (SocketException e2) {
                    i = i2;
                    e = e2;
                } catch (SocketTimeoutException unused) {
                }
                if (this.packetFilter.test(datagramPacket)) {
                    i = i2 + 1;
                    try {
                        this.receivedPacketsQueue.add(new RawPacket(datagramPacket, Instant.now(), i2));
                    } catch (SocketException e3) {
                        e = e3;
                        if (this.changing) {
                            this.log.debug("Ignoring socket closed exception, because changing socket", e);
                            this.changing = false;
                        } else {
                            throw e;
                        }
                    } catch (SocketTimeoutException unused2) {
                    }
                    i2 = i;
                }
            } catch (IOException e4) {
                if (!this.isClosing) {
                    this.log.error("IOException while receiving datagrams", e4);
                    this.abortCallback.accept(e4);
                    return;
                } else {
                    this.log.debug("closing receiver");
                    return;
                }
            } catch (Throwable th) {
                this.log.error("IOException while receiving datagrams", th);
                this.abortCallback.accept(th);
                return;
            }
        }
        this.log.debug("Terminating receive loop");
    }
}
