package tech.kwik.qpack.impl;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;
import org.msgpack.core.MessagePack;
import tech.kwik.qpack.Encoder;

/* JADX INFO: loaded from: classes5.dex */
public class EncoderImpl implements Encoder {
    public static final Charset HTTP_HEADER_CHARSET = Charset.forName("US-ASCII");
    private final StaticTable staticTable = new StaticTable();
    private final Huffman huffman = new Huffman();
    private final List dynamicTable = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$compressHeaders$0(Map.Entry entry) {
        return ((String) entry.getKey()).length() + ((String) entry.getValue()).length();
    }

    @Override // tech.kwik.qpack.Encoder
    public ByteBuffer compressHeaders(List list) {
        final ByteBuffer byteBufferAllocate = ByteBuffer.allocate(list.stream().mapToInt(new ToIntFunction() { // from class: tech.kwik.qpack.impl.EncoderImpl$$ExternalSyntheticLambda0
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return EncoderImpl.lambda$compressHeaders$0((Map.Entry) obj);
            }
        }).sum() + 10);
        insertHeaderBlockPrefix(byteBufferAllocate);
        list.forEach(new Consumer() { // from class: tech.kwik.qpack.impl.EncoderImpl$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$compressHeaders$1(byteBufferAllocate, (Map.Entry) obj);
            }
        });
        return byteBufferAllocate;
    }

    private void insertHeaderBlockPrefix(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: compressEntry, reason: merged with bridge method [inline-methods] */
    public void lambda$compressHeaders$1(Map.Entry entry, ByteBuffer byteBuffer) {
        int iFindByNameAndValue = this.staticTable.findByNameAndValue((String) entry.getKey(), (String) entry.getValue());
        if (iFindByNameAndValue >= 0) {
            if (((String) this.staticTable.lookupNameValue(iFindByNameAndValue).getValue()).equals(entry.getValue())) {
                insertIndexedHeaderField(iFindByNameAndValue, byteBuffer);
                return;
            } else {
                insertLiteralHeaderFieldWithNsmeReference(iFindByNameAndValue, (String) entry.getValue(), byteBuffer);
                return;
            }
        }
        insertLiteralHeaderFieldWithoutNameReference(entry, byteBuffer);
    }

    private void insertIndexedHeaderField(int i, ByteBuffer byteBuffer) {
        insertPrefixedInteger(6, MessagePack.Code.NIL, i, byteBuffer);
    }

    private void insertLiteralHeaderFieldWithNsmeReference(int i, String str, ByteBuffer byteBuffer) {
        insertPrefixedInteger(4, (byte) 80, i, byteBuffer);
        byte[] bytes = str.getBytes(HTTP_HEADER_CHARSET);
        insertPrefixedInteger(7, (byte) 0, bytes.length, byteBuffer);
        byteBuffer.put(bytes);
    }

    private void insertLiteralHeaderFieldWithoutNameReference(Map.Entry entry, ByteBuffer byteBuffer) {
        String str = (String) entry.getKey();
        Charset charset = HTTP_HEADER_CHARSET;
        byte[] bytes = str.getBytes(charset);
        insertPrefixedInteger(3, (byte) 32, bytes.length, byteBuffer);
        byteBuffer.put(bytes);
        byte[] bytes2 = ((String) entry.getValue()).getBytes(charset);
        insertPrefixedInteger(7, (byte) 0, bytes2.length, byteBuffer);
        byteBuffer.put(bytes2);
    }

    void insertPrefixedInteger(int i, byte b, int i2, ByteBuffer byteBuffer) {
        int iPow = (int) (Math.pow(2.0d, i) - 1.0d);
        if (i2 < iPow) {
            byteBuffer.put((byte) (b | i2));
            return;
        }
        byteBuffer.put((byte) (b | iPow));
        int i3 = i2 - iPow;
        while (i3 > 128) {
            byteBuffer.put((byte) (128 | (i3 % 128)));
            i3 /= 128;
        }
        byteBuffer.put((byte) i3);
    }
}
