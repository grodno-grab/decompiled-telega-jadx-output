package tech.kwik.qpack.impl;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.nio.charset.StandardCharsets;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import tech.kwik.qpack.Decoder;

/* JADX INFO: loaded from: classes5.dex */
public class DecoderImpl implements Decoder {
    private final StaticTable staticTable = new StaticTable();
    private final Huffman huffman = new Huffman();
    private final List dynamicTable = new ArrayList();

    @Override // tech.kwik.qpack.Decoder
    public List decodeStream(InputStream inputStream) throws IOException {
        Map.Entry literalHeaderFieldWithoutNameReference;
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, 16);
        ArrayList arrayList = new ArrayList();
        parsePrefixedInteger(8, pushbackInputStream);
        parsePrefixedInteger(7, pushbackInputStream);
        int i = pushbackInputStream.read();
        pushbackInputStream.unread(i);
        while (i >= 0) {
            if ((i & 128) == 128) {
                literalHeaderFieldWithoutNameReference = parseIndexedHeaderField(pushbackInputStream);
            } else if ((i & 192) == 64) {
                literalHeaderFieldWithoutNameReference = parseLiteralHeaderFieldWithNameReference(pushbackInputStream);
            } else if ((i & 224) == 32) {
                literalHeaderFieldWithoutNameReference = parseLiteralHeaderFieldWithoutNameReference(pushbackInputStream);
            } else {
                throw new NotYetImplementedException("Error: unknown instruction: " + i);
            }
            if (literalHeaderFieldWithoutNameReference != null) {
                arrayList.add(literalHeaderFieldWithoutNameReference);
            }
            i = pushbackInputStream.read();
            pushbackInputStream.unread(i);
        }
        return arrayList;
    }

    long parsePrefixedInteger(int i, InputStream inputStream) throws IOException {
        byte b;
        int iPow = (int) (Math.pow(2.0d, i) - 1.0d);
        int i2 = read(inputStream) & iPow;
        if (i2 < iPow) {
            return i2;
        }
        long j = i2;
        int i3 = 0;
        do {
            b = read(inputStream);
            j += (long) ((b & 127) << i3);
            i3 += 7;
        } while ((b & 128) == 128);
        return j;
    }

    Map.Entry parseIndexedHeaderField(PushbackInputStream pushbackInputStream) throws IOException {
        byte b = read(pushbackInputStream);
        pushbackInputStream.unread(b);
        boolean z = (b & 64) == 64;
        int prefixedInteger = (int) parsePrefixedInteger(6, pushbackInputStream);
        if (z) {
            return this.staticTable.lookupNameValue(prefixedInteger);
        }
        return lookupDynamicTable(prefixedInteger);
    }

    Map.Entry parseLiteralHeaderFieldWithNameReference(PushbackInputStream pushbackInputStream) throws IOException {
        byte b = read(pushbackInputStream);
        pushbackInputStream.unread(b);
        boolean z = (b & 16) == 16;
        int prefixedInteger = (int) parsePrefixedInteger(4, pushbackInputStream);
        if (!z) {
            throw new NotYetImplementedException("non static ref in parseLiteralHeaderFieldWithNameReference");
        }
        return new AbstractMap.SimpleEntry(z ? this.staticTable.lookupName(prefixedInteger) : "<tbd>", parseStringValue(pushbackInputStream));
    }

    Map.Entry parseLiteralHeaderFieldWithoutNameReference(PushbackInputStream pushbackInputStream) {
        return new AbstractMap.SimpleEntry(parseStringValue(3, pushbackInputStream), parseStringValue(pushbackInputStream));
    }

    Map.Entry lookupDynamicTable(int i) {
        if (i < this.dynamicTable.size()) {
            return (Map.Entry) this.dynamicTable.get(i);
        }
        return null;
    }

    private String parseStringValue(PushbackInputStream pushbackInputStream) throws IOException {
        byte b = read(pushbackInputStream);
        pushbackInputStream.unread(b);
        boolean z = (b & 128) == 128;
        byte[] bArr = new byte[(int) parsePrefixedInteger(7, pushbackInputStream)];
        readExact(pushbackInputStream, bArr);
        return z ? this.huffman.decode(bArr) : new String(bArr, StandardCharsets.ISO_8859_1);
    }

    private String parseStringValue(int i, PushbackInputStream pushbackInputStream) throws IOException {
        byte b;
        if (i == 3) {
            b = 8;
        } else {
            if (i != 5) {
                throw new NotYetImplementedException("no huffman flag mask for prefix " + i);
            }
            b = 32;
        }
        byte b2 = read(pushbackInputStream);
        pushbackInputStream.unread(b2);
        boolean z = (b2 & b) == b;
        byte[] bArr = new byte[(int) parsePrefixedInteger(i, pushbackInputStream)];
        readExact(pushbackInputStream, bArr);
        return z ? this.huffman.decode(bArr) : new String(bArr, StandardCharsets.ISO_8859_1);
    }

    private byte read(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return (byte) i;
        }
        throw new EOFException();
    }

    private void readExact(InputStream inputStream, byte[] bArr) throws EOFException {
        if (StreamUtil.readNBytes(inputStream, bArr, 0, bArr.length) != bArr.length) {
            throw new EOFException();
        }
    }
}
