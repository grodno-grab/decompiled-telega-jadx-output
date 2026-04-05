package tech.kwik.flupke.impl;

import androidx.core.graphics.TypefaceCompat$$ExternalSyntheticBackport2;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import tech.kwik.core.QuicConnection;
import tech.kwik.core.QuicStream;
import tech.kwik.core.generic.VariableLengthInteger;
import tech.kwik.flupke.core.Http3Connection;
import tech.kwik.flupke.core.HttpError;
import tech.kwik.flupke.core.HttpStream;
import tech.kwik.flupke.core.StreamUtil;
import tech.kwik.qpack.Decoder;
import tech.kwik.qpack.Encoder;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Http3ConnectionImpl implements Http3Connection {
    protected InputStream peerEncoderStream;
    protected int peerQpackBlockedStreams;
    protected int peerQpackMaxTableCapacity;
    protected final Map peerSettingsParameters;
    protected Encoder qpackEncoder;
    protected final QuicConnection quicConnection;
    protected final CountDownLatch settingsFrameReceived;
    protected final Map settingsParameters;
    protected Map unidirectionalStreamHandler = new HashMap();
    private final List internalSettingsParameterIds = TypefaceCompat$$ExternalSyntheticBackport2.m(new Object[]{1L, 7L, 8L});
    protected final Decoder qpackDecoder = Decoder.newBuilder().build();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$registerStandardStreamHandlers$2(HttpStream httpStream) {
    }

    protected abstract void handleBidirectionalStream(QuicStream quicStream);

    public Http3ConnectionImpl(QuicConnection quicConnection) {
        this.quicConnection = quicConnection;
        HashMap map = new HashMap();
        this.settingsParameters = map;
        map.put(1L, 0L);
        map.put(7L, 0L);
        this.peerSettingsParameters = new HashMap();
        this.settingsFrameReceived = new CountDownLatch(1);
        registerStandardStreamHandlers();
        this.qpackEncoder = Encoder.newBuilder().build();
    }

    @Override // tech.kwik.flupke.core.Http3Connection
    public void registerUnidirectionalStreamType(long j, Consumer consumer) {
        if (j >= 0 && j <= 3) {
            throw new IllegalArgumentException("Cannot register standard stream type");
        }
        if (isReservedStreamType(j)) {
            throw new IllegalArgumentException("Cannot register reserved stream type");
        }
        this.unidirectionalStreamHandler.put(Long.valueOf(j), consumer);
    }

    @Override // tech.kwik.flupke.core.Http3Connection
    public HttpStream createBidirectionalStream() {
        return wrap(this.quicConnection.createStream(true));
    }

    @Override // tech.kwik.flupke.core.Http3Connection
    public void addSettingsParameter(long j, long j2) {
        if (j < 0) {
            throw new IllegalArgumentException("Identifier must be a positive integer");
        }
        if (this.internalSettingsParameterIds.contains(Long.valueOf(j))) {
            throw new IllegalArgumentException("Cannot overwrite internal settings parameter");
        }
        this.settingsParameters.put(Long.valueOf(j), Long.valueOf(j2));
    }

    @Override // tech.kwik.flupke.core.Http3Connection
    public Optional getPeerSettingsParameter(long j) {
        try {
            this.settingsFrameReceived.await(10L, TimeUnit.SECONDS);
            return Optional.ofNullable((Long) this.peerSettingsParameters.get(Long.valueOf(j)));
        } catch (InterruptedException unused) {
            return Optional.empty();
        }
    }

    private boolean isReservedStreamType(long j) {
        return (j - 33) % 31 == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerStandardStreamHandlers$0(HttpStream httpStream) {
        processControlStream(httpStream.getInputStream());
    }

    protected void registerStandardStreamHandlers() {
        this.unidirectionalStreamHandler.put(0L, new Consumer() { // from class: tech.kwik.flupke.impl.Http3ConnectionImpl$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$registerStandardStreamHandlers$0((HttpStream) obj);
            }
        });
        this.unidirectionalStreamHandler.put(2L, new Consumer() { // from class: tech.kwik.flupke.impl.Http3ConnectionImpl$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$registerStandardStreamHandlers$1((HttpStream) obj);
            }
        });
        this.unidirectionalStreamHandler.put(3L, new Consumer() { // from class: tech.kwik.flupke.impl.Http3ConnectionImpl$$ExternalSyntheticLambda3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Http3ConnectionImpl.lambda$registerStandardStreamHandlers$2((HttpStream) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerStandardStreamHandlers$1(HttpStream httpStream) {
        setPeerEncoderStream(httpStream.getInputStream());
    }

    protected void handleUnidirectionalStream(QuicStream quicStream) {
        try {
            Consumer consumer = (Consumer) this.unidirectionalStreamHandler.get(Long.valueOf(VariableLengthInteger.parseLong(quicStream.getInputStream())));
            if (consumer != null) {
                consumer.accept(wrap(quicStream));
            } else {
                quicStream.abortReading(259L);
            }
        } catch (IOException unused) {
        }
    }

    protected HttpStream wrap(QuicStream quicStream) {
        return wrapWith(quicStream, quicStream.getInputStream());
    }

    protected HttpStream wrapWith(final QuicStream quicStream, final InputStream inputStream) {
        return new HttpStream() { // from class: tech.kwik.flupke.impl.Http3ConnectionImpl.2
            @Override // tech.kwik.flupke.core.HttpStream
            public OutputStream getOutputStream() {
                return quicStream.getOutputStream();
            }

            @Override // tech.kwik.flupke.core.HttpStream
            public InputStream getInputStream() {
                return inputStream;
            }

            @Override // tech.kwik.flupke.core.HttpStream
            public long getStreamId() {
                return quicStream.getStreamId();
            }

            @Override // tech.kwik.flupke.core.HttpStream
            public boolean isBidirectional() {
                return quicStream.isBidirectional();
            }

            @Override // tech.kwik.flupke.core.HttpStream
            public void abortReading(long j) {
                quicStream.abortReading(j);
            }

            @Override // tech.kwik.flupke.core.HttpStream
            public void resetStream(long j) {
                quicStream.resetStream(j);
            }
        };
    }

    protected void startControlStream() {
        try {
            QuicStream quicStreamCreateStream = this.quicConnection.createStream(false);
            quicStreamCreateStream.getOutputStream().write(0);
            SettingsFrame settingsFrame = new SettingsFrame();
            settingsFrame.addParameters(this.settingsParameters);
            ByteBuffer bytes = settingsFrame.getBytes();
            quicStreamCreateStream.getOutputStream().write(bytes.array(), 0, bytes.limit());
        } catch (IOException unused) {
            connectionError(260L);
        }
    }

    protected void processControlStream(InputStream inputStream) {
        try {
            if (VariableLengthInteger.parseLong(inputStream) != 4) {
                connectionError(266L);
            }
            SettingsFrame payload = new SettingsFrame().parsePayload(ByteBuffer.wrap(readExact(inputStream, VariableLengthInteger.parse(inputStream))));
            this.peerQpackMaxTableCapacity = payload.getQpackMaxTableCapacity();
            this.peerQpackBlockedStreams = payload.getQpackBlockedStreams();
            this.peerSettingsParameters.putAll(payload.getAllParameters());
            this.settingsFrameReceived.countDown();
        } catch (IOException unused) {
            connectionError(260L);
        }
    }

    void setPeerEncoderStream(InputStream inputStream) {
        this.peerEncoderStream = inputStream;
    }

    protected Http3Frame readFrame(InputStream inputStream) {
        return readFrame(inputStream, Long.MAX_VALUE, Long.MAX_VALUE);
    }

    protected Http3Frame readFrame(InputStream inputStream, long j, long j2) throws IOException, HttpError {
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, 1);
        int i = pushbackInputStream.read();
        if (i == -1) {
            return null;
        }
        pushbackInputStream.unread(i);
        long j3 = VariableLengthInteger.parseLong(pushbackInputStream);
        int i2 = VariableLengthInteger.parse(pushbackInputStream);
        int i3 = (int) j3;
        if (i3 == 0) {
            if (i2 > j2) {
                throw new HttpError("max data size exceeded", 400);
            }
            return new DataFrame().parsePayload(readExact(pushbackInputStream, i2));
        }
        if (i3 == 1) {
            if (i2 > j) {
                throw new HttpError("max header size exceeded", 414);
            }
            return new HeadersFrame().parsePayload(readExact(pushbackInputStream, i2), this.qpackDecoder);
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return new SettingsFrame().parsePayload(ByteBuffer.wrap(readExact(pushbackInputStream, i2)));
            }
            if (i3 != 5 && i3 != 7 && i3 != 13) {
                pushbackInputStream.skip(i2);
                return new UnknownFrame();
            }
        }
        throw new NotYetImplementedException("Frame type " + j3 + " not yet implemented");
    }

    protected void connectionError(long j) {
        this.quicConnection.close(j, null);
    }

    protected byte[] readExact(InputStream inputStream, int i) throws IOException {
        byte[] nBytes = StreamUtil.readNBytes(inputStream, i);
        if (nBytes.length == i) {
            return nBytes;
        }
        throw new EOFException("Stream closed by peer");
    }

    protected void handleIncomingStream(QuicStream quicStream) {
        if (quicStream.isUnidirectional()) {
            handleUnidirectionalStream(quicStream);
        } else {
            handleBidirectionalStream(quicStream);
        }
    }

    public class HttpStreamImpl implements HttpStream {
        private final InputStream inputStream;
        private final OutputStream outputStream;
        private final QuicStream quicStream;

        public HttpStreamImpl(final QuicStream quicStream) {
            this.quicStream = quicStream;
            this.outputStream = new OutputStream() { // from class: tech.kwik.flupke.impl.Http3ConnectionImpl.HttpStreamImpl.1
                @Override // java.io.OutputStream
                public void write(int i) throws IOException {
                    quicStream.getOutputStream().write(new DataFrame(new byte[]{(byte) i}).toBytes());
                }

                @Override // java.io.OutputStream
                public void write(byte[] bArr) throws IOException {
                    quicStream.getOutputStream().write(new DataFrame(bArr).toBytes());
                }

                @Override // java.io.OutputStream
                public void write(byte[] bArr, int i, int i2) throws IOException {
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    quicStream.getOutputStream().write(new DataFrame(byteBufferWrap).toBytes());
                }

                @Override // java.io.OutputStream, java.io.Flushable
                public void flush() throws IOException {
                    quicStream.getOutputStream().flush();
                }

                @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    quicStream.getOutputStream().close();
                }
            };
            this.inputStream = new InputStream() { // from class: tech.kwik.flupke.impl.Http3ConnectionImpl.HttpStreamImpl.2
                private ByteBuffer dataBuffer;

                @Override // java.io.InputStream
                public int available() {
                    if (checkData()) {
                        return this.dataBuffer.remaining();
                    }
                    return 0;
                }

                @Override // java.io.InputStream
                public int read() {
                    if (checkData()) {
                        return this.dataBuffer.get();
                    }
                    return -1;
                }

                @Override // java.io.InputStream
                public int read(byte[] bArr) {
                    if (!checkData()) {
                        return -1;
                    }
                    int iMin = Integer.min(this.dataBuffer.remaining(), bArr.length);
                    this.dataBuffer.get(bArr, 0, iMin);
                    return iMin;
                }

                @Override // java.io.InputStream
                public int read(byte[] bArr, int i, int i2) {
                    if (!checkData()) {
                        return -1;
                    }
                    int iMin = Integer.min(this.dataBuffer.remaining(), i2);
                    this.dataBuffer.get(bArr, i, iMin);
                    return iMin;
                }

                private boolean checkData() {
                    ByteBuffer byteBuffer = this.dataBuffer;
                    if (byteBuffer == null || byteBuffer.position() == this.dataBuffer.limit()) {
                        return readData();
                    }
                    return this.dataBuffer.position() < this.dataBuffer.limit();
                }

                private boolean readData() throws IOException {
                    try {
                        Http3Frame frame = Http3ConnectionImpl.this.readFrame(quicStream.getInputStream());
                        if (!(frame instanceof DataFrame)) {
                            return false;
                        }
                        this.dataBuffer = ByteBuffer.wrap(((DataFrame) frame).getPayload());
                        return true;
                    } catch (HttpError e) {
                        throw new IOException(e);
                    }
                }
            };
        }

        @Override // tech.kwik.flupke.core.HttpStream
        public OutputStream getOutputStream() {
            return this.outputStream;
        }

        @Override // tech.kwik.flupke.core.HttpStream
        public InputStream getInputStream() {
            return this.inputStream;
        }

        @Override // tech.kwik.flupke.core.HttpStream
        public long getStreamId() {
            return this.quicStream.getStreamId();
        }

        @Override // tech.kwik.flupke.core.HttpStream
        public boolean isBidirectional() {
            return this.quicStream.isBidirectional();
        }

        @Override // tech.kwik.flupke.core.HttpStream
        public void abortReading(long j) {
            this.quicStream.abortReading(j);
        }

        @Override // tech.kwik.flupke.core.HttpStream
        public void resetStream(long j) {
            this.quicStream.resetStream(j);
        }
    }
}
