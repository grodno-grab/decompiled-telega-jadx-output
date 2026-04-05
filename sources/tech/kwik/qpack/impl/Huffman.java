package tech.kwik.qpack.impl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntUnaryOperator;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes5.dex */
public class Huffman {
    public static final int TABLE_SIZE = (int) Math.pow(2.0d, 8.0d);
    private static TableEntry[] lookupTable;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$generateCodeKeys$2(int i, int i2) {
        return i | i2;
    }

    public Huffman() {
        if (lookupTable == null) {
            lookupTable = new TableEntry[TABLE_SIZE];
            HashMap map = new HashMap();
            try {
                BufferedReader bufferedReader = new BufferedReader(new StringReader("|11111111|11000                             1ff8  [13]\n|11111111|11111111|1011000                7fffd8  [23]\n|11111111|11111111|11111110|0010         fffffe2  [28]\n|11111111|11111111|11111110|0011         fffffe3  [28]\n|11111111|11111111|11111110|0100         fffffe4  [28]\n|11111111|11111111|11111110|0101         fffffe5  [28]\n|11111111|11111111|11111110|0110         fffffe6  [28]\n|11111111|11111111|11111110|0111         fffffe7  [28]\n|11111111|11111111|11111110|1000         fffffe8  [28]\n|11111111|11111111|11101010               ffffea  [24]\n|11111111|11111111|11111111|111100      3ffffffc  [30]\n|11111111|11111111|11111110|1001         fffffe9  [28]\n|11111111|11111111|11111110|1010         fffffea  [28]\n|11111111|11111111|11111111|111101      3ffffffd  [30]\n|11111111|11111111|11111110|1011         fffffeb  [28]\n|11111111|11111111|11111110|1100         fffffec  [28]\n|11111111|11111111|11111110|1101         fffffed  [28]\n|11111111|11111111|11111110|1110         fffffee  [28]\n|11111111|11111111|11111110|1111         fffffef  [28]\n|11111111|11111111|11111111|0000         ffffff0  [28]\n|11111111|11111111|11111111|0001         ffffff1  [28]\n|11111111|11111111|11111111|0010         ffffff2  [28]\n|11111111|11111111|11111111|111110      3ffffffe  [30]\n|11111111|11111111|11111111|0011         ffffff3  [28]\n|11111111|11111111|11111111|0100         ffffff4  [28]\n|11111111|11111111|11111111|0101         ffffff5  [28]\n|11111111|11111111|11111111|0110         ffffff6  [28]\n|11111111|11111111|11111111|0111         ffffff7  [28]\n|11111111|11111111|11111111|1000         ffffff8  [28]\n|11111111|11111111|11111111|1001         ffffff9  [28]\n|11111111|11111111|11111111|1010         ffffffa  [28]\n|11111111|11111111|11111111|1011         ffffffb  [28]\n|010100                                       14  [ 6]\n|11111110|00                                 3f8  [10]\n|11111110|01                                 3f9  [10]\n|11111111|1010                               ffa  [12]\n|11111111|11001                             1ff9  [13]\n|010101                                       15  [ 6]\n|11111000                                     f8  [ 8]\n|11111111|010                                7fa  [11]\n|11111110|10                                 3fa  [10]\n|11111110|11                                 3fb  [10]\n|11111001                                     f9  [ 8]\n|11111111|011                                7fb  [11]\n|11111010                                     fa  [ 8]\n|010110                                       16  [ 6]\n|010111                                       17  [ 6]\n|011000                                       18  [ 6]\n|00000                                         0  [ 5]\n|00001                                         1  [ 5]\n|00010                                         2  [ 5]\n|011001                                       19  [ 6]\n|011010                                       1a  [ 6]\n|011011                                       1b  [ 6]\n|011100                                       1c  [ 6]\n|011101                                       1d  [ 6]\n|011110                                       1e  [ 6]\n|011111                                       1f  [ 6]\n|1011100                                      5c  [ 7]\n|11111011                                     fb  [ 8]\n|11111111|1111100                           7ffc  [15]\n|100000                                       20  [ 6]\n|11111111|1011                               ffb  [12]\n|11111111|00                                 3fc  [10]\n|11111111|11010                             1ffa  [13]\n|100001                                       21  [ 6]\n|1011101                                      5d  [ 7]\n|1011110                                      5e  [ 7]\n|1011111                                      5f  [ 7]\n|1100000                                      60  [ 7]\n|1100001                                      61  [ 7]\n|1100010                                      62  [ 7]\n|1100011                                      63  [ 7]\n|1100100                                      64  [ 7]\n|1100101                                      65  [ 7]\n|1100110                                      66  [ 7]\n|1100111                                      67  [ 7]\n|1101000                                      68  [ 7]\n|1101001                                      69  [ 7]\n|1101010                                      6a  [ 7]\n|1101011                                      6b  [ 7]\n|1101100                                      6c  [ 7]\n|1101101                                      6d  [ 7]\n|1101110                                      6e  [ 7]\n|1101111                                      6f  [ 7]\n|1110000                                      70  [ 7]\n|1110001                                      71  [ 7]\n|1110010                                      72  [ 7]\n|11111100                                     fc  [ 8]\n|1110011                                      73  [ 7]\n|11111101                                     fd  [ 8]\n|11111111|11011                             1ffb  [13]\n|11111111|11111110|000                     7fff0  [19]\n|11111111|11100                             1ffc  [13]\n|11111111|111100                            3ffc  [14]\n|100010                                       22  [ 6]\n|11111111|1111101                           7ffd  [15]\n|00011                                         3  [ 5]\n|100011                                       23  [ 6]\n|00100                                         4  [ 5]\n|100100                                       24  [ 6]\n|00101                                         5  [ 5]\n|100101                                       25  [ 6]\n|100110                                       26  [ 6]\n|100111                                       27  [ 6]\n|00110                                         6  [ 5]\n|1110100                                      74  [ 7]\n|1110101                                      75  [ 7]\n|101000                                       28  [ 6]\n|101001                                       29  [ 6]\n|101010                                       2a  [ 6]\n|00111                                         7  [ 5]\n|101011                                       2b  [ 6]\n|1110110                                      76  [ 7]\n|101100                                       2c  [ 6]\n|01000                                         8  [ 5]\n|01001                                         9  [ 5]\n|101101                                       2d  [ 6]\n|1110111                                      77  [ 7]\n|1111000                                      78  [ 7]\n|1111001                                      79  [ 7]\n|1111010                                      7a  [ 7]\n|1111011                                      7b  [ 7]\n|11111111|1111110                           7ffe  [15]\n|11111111|100                                7fc  [11]\n|11111111|111101                            3ffd  [14]\n|11111111|11101                             1ffd  [13]\n|11111111|11111111|11111111|1100         ffffffc  [28]\n|11111111|11111110|0110                    fffe6  [20]\n|11111111|11111111|010010                 3fffd2  [22]\n|11111111|11111110|0111                    fffe7  [20]\n|11111111|11111110|1000                    fffe8  [20]\n|11111111|11111111|010011                 3fffd3  [22]\n|11111111|11111111|010100                 3fffd4  [22]\n|11111111|11111111|010101                 3fffd5  [22]\n|11111111|11111111|1011001                7fffd9  [23]\n|11111111|11111111|010110                 3fffd6  [22]\n|11111111|11111111|1011010                7fffda  [23]\n|11111111|11111111|1011011                7fffdb  [23]\n|11111111|11111111|1011100                7fffdc  [23]\n|11111111|11111111|1011101                7fffdd  [23]\n|11111111|11111111|1011110                7fffde  [23]\n|11111111|11111111|11101011               ffffeb  [24]\n|11111111|11111111|1011111                7fffdf  [23]\n|11111111|11111111|11101100               ffffec  [24]\n|11111111|11111111|11101101               ffffed  [24]\n|11111111|11111111|010111                 3fffd7  [22]\n|11111111|11111111|1100000                7fffe0  [23]\n|11111111|11111111|11101110               ffffee  [24]\n|11111111|11111111|1100001                7fffe1  [23]\n|11111111|11111111|1100010                7fffe2  [23]\n|11111111|11111111|1100011                7fffe3  [23]\n|11111111|11111111|1100100                7fffe4  [23]\n|11111111|11111110|11100                  1fffdc  [21]\n|11111111|11111111|011000                 3fffd8  [22]\n|11111111|11111111|1100101                7fffe5  [23]\n|11111111|11111111|011001                 3fffd9  [22]\n|11111111|11111111|1100110                7fffe6  [23]\n|11111111|11111111|1100111                7fffe7  [23]\n|11111111|11111111|11101111               ffffef  [24]\n|11111111|11111111|011010                 3fffda  [22]\n|11111111|11111110|11101                  1fffdd  [21]\n|11111111|11111110|1001                    fffe9  [20]\n|11111111|11111111|011011                 3fffdb  [22]\n|11111111|11111111|011100                 3fffdc  [22]\n|11111111|11111111|1101000                7fffe8  [23]\n|11111111|11111111|1101001                7fffe9  [23]\n|11111111|11111110|11110                  1fffde  [21]\n|11111111|11111111|1101010                7fffea  [23]\n|11111111|11111111|011101                 3fffdd  [22]\n|11111111|11111111|011110                 3fffde  [22]\n|11111111|11111111|11110000               fffff0  [24]\n|11111111|11111110|11111                  1fffdf  [21]\n|11111111|11111111|011111                 3fffdf  [22]\n|11111111|11111111|1101011                7fffeb  [23]\n|11111111|11111111|1101100                7fffec  [23]\n|11111111|11111111|00000                  1fffe0  [21]\n|11111111|11111111|00001                  1fffe1  [21]\n|11111111|11111111|100000                 3fffe0  [22]\n|11111111|11111111|00010                  1fffe2  [21]\n|11111111|11111111|1101101                7fffed  [23]\n|11111111|11111111|100001                 3fffe1  [22]\n|11111111|11111111|1101110                7fffee  [23]\n|11111111|11111111|1101111                7fffef  [23]\n|11111111|11111110|1010                    fffea  [20]\n|11111111|11111111|100010                 3fffe2  [22]\n|11111111|11111111|100011                 3fffe3  [22]\n|11111111|11111111|100100                 3fffe4  [22]\n|11111111|11111111|1110000                7ffff0  [23]\n|11111111|11111111|100101                 3fffe5  [22]\n|11111111|11111111|100110                 3fffe6  [22]\n|11111111|11111111|1110001                7ffff1  [23]\n|11111111|11111111|11111000|00           3ffffe0  [26]\n|11111111|11111111|11111000|01           3ffffe1  [26]\n|11111111|11111110|1011                    fffeb  [20]\n|11111111|11111110|001                     7fff1  [19]\n|11111111|11111111|100111                 3fffe7  [22]\n|11111111|11111111|1110010                7ffff2  [23]\n|11111111|11111111|101000                 3fffe8  [22]\n|11111111|11111111|11110110|0            1ffffec  [25]\n|11111111|11111111|11111000|10           3ffffe2  [26]\n|11111111|11111111|11111000|11           3ffffe3  [26]\n|11111111|11111111|11111001|00           3ffffe4  [26]\n|11111111|11111111|11111011|110          7ffffde  [27]\n|11111111|11111111|11111011|111          7ffffdf  [27]\n|11111111|11111111|11111001|01           3ffffe5  [26]\n|11111111|11111111|11110001               fffff1  [24]\n|11111111|11111111|11110110|1            1ffffed  [25]\n|11111111|11111110|010                     7fff2  [19]\n|11111111|11111111|00011                  1fffe3  [21]\n|11111111|11111111|11111001|10           3ffffe6  [26]\n|11111111|11111111|11111100|000          7ffffe0  [27]\n|11111111|11111111|11111100|001          7ffffe1  [27]\n|11111111|11111111|11111001|11           3ffffe7  [26]\n|11111111|11111111|11111100|010          7ffffe2  [27]\n|11111111|11111111|11110010               fffff2  [24]\n|11111111|11111111|00100                  1fffe4  [21]\n|11111111|11111111|00101                  1fffe5  [21]\n|11111111|11111111|11111010|00           3ffffe8  [26]\n|11111111|11111111|11111010|01           3ffffe9  [26]\n|11111111|11111111|11111111|1101         ffffffd  [28]\n|11111111|11111111|11111100|011          7ffffe3  [27]\n|11111111|11111111|11111100|100          7ffffe4  [27]\n|11111111|11111111|11111100|101          7ffffe5  [27]\n|11111111|11111110|1100                    fffec  [20]\n|11111111|11111111|11110011               fffff3  [24]\n|11111111|11111110|1101                    fffed  [20]\n|11111111|11111111|00110                  1fffe6  [21]\n|11111111|11111111|101001                 3fffe9  [22]\n|11111111|11111111|00111                  1fffe7  [21]\n|11111111|11111111|01000                  1fffe8  [21]\n|11111111|11111111|1110011                7ffff3  [23]\n|11111111|11111111|101010                 3fffea  [22]\n|11111111|11111111|101011                 3fffeb  [22]\n|11111111|11111111|11110111|0            1ffffee  [25]\n|11111111|11111111|11110111|1            1ffffef  [25]\n|11111111|11111111|11110100               fffff4  [24]\n|11111111|11111111|11110101               fffff5  [24]\n|11111111|11111111|11111010|10           3ffffea  [26]\n|11111111|11111111|1110100                7ffff4  [23]\n|11111111|11111111|11111010|11           3ffffeb  [26]\n|11111111|11111111|11111100|110          7ffffe6  [27]\n|11111111|11111111|11111011|00           3ffffec  [26]\n|11111111|11111111|11111011|01           3ffffed  [26]\n|11111111|11111111|11111100|111          7ffffe7  [27]\n|11111111|11111111|11111101|000          7ffffe8  [27]\n|11111111|11111111|11111101|001          7ffffe9  [27]\n|11111111|11111111|11111101|010          7ffffea  [27]\n|11111111|11111111|11111101|011          7ffffeb  [27]\n|11111111|11111111|11111111|1110         ffffffe  [28]\n|11111111|11111111|11111101|100          7ffffec  [27]\n|11111111|11111111|11111101|101          7ffffed  [27]\n|11111111|11111111|11111101|110          7ffffee  [27]\n|11111111|11111111|11111101|111          7ffffef  [27]\n|11111111|11111111|11111110|000          7fffff0  [27]\n|11111111|11111111|11111011|10           3ffffee  [26]\n|11111111|11111111|11111111|111111      3fffffff  [30]"));
                int i = 0;
                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                    map.put(extractBitPattern(line), Integer.valueOf(i));
                    i++;
                }
                map.entrySet().forEach(new Consumer() { // from class: tech.kwik.qpack.impl.Huffman$$ExternalSyntheticLambda0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        this.f$0.lambda$new$0((Map.Entry) obj);
                    }
                });
            } catch (IOException unused) {
                throw new RuntimeException("Corrupt library, missing internal resource.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Map.Entry entry) {
        addToLookupTable(lookupTable, (String) entry.getKey(), ((Integer) entry.getValue()).intValue());
    }

    public String decode(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        BitBuffer bitBuffer = new BitBuffer(bArr);
        while (bitBuffer.hasRemaining()) {
            TableEntry tableEntryLookup = lookup(lookupTable, bitBuffer);
            if (tableEntryLookup != null) {
                stringBuffer.append(tableEntryLookup.character);
            }
        }
        return stringBuffer.toString();
    }

    private TableEntry lookup(TableEntry[] tableEntryArr, BitBuffer bitBuffer) {
        TableEntry tableEntry = tableEntryArr[bitBuffer.peek() & 255];
        if (tableEntry.isSymbol()) {
            bitBuffer.shift(tableEntry.codeLength);
            return tableEntry;
        }
        if (bitBuffer.remaining() >= 8) {
            if (tableEntry.subTable == null) {
                throw new IllegalStateException("Missing subtable!");
            }
            bitBuffer.shift(8);
            return lookup(tableEntry.subTable, bitBuffer);
        }
        bitBuffer.shift(bitBuffer.remaining());
        return null;
    }

    private void addToLookupTable(final TableEntry[] tableEntryArr, String str, int i) {
        if (str.length() <= 8) {
            int bits = parseBits(str, str.length());
            final TableEntry tableEntry = new TableEntry(i, str.length());
            generateCodeKeys(bits, str.length()).forEach(new IntConsumer() { // from class: tech.kwik.qpack.impl.Huffman$$ExternalSyntheticLambda1
                @Override // java.util.function.IntConsumer
                public final void accept(int i2) {
                    Huffman.lambda$addToLookupTable$1(tableEntryArr, tableEntry, i2);
                }
            });
        } else {
            int bits2 = parseBits(str, 8);
            String strSubstring = str.substring(8);
            if (tableEntryArr[bits2] == null) {
                tableEntryArr[bits2] = new TableEntry();
            }
            addToLookupTable(tableEntryArr[bits2].subTable, strSubstring, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addToLookupTable$1(TableEntry[] tableEntryArr, TableEntry tableEntry, int i) {
        tableEntryArr[i] = tableEntry;
    }

    private IntStream generateCodeKeys(int i, int i2) {
        int i3 = 8 - i2;
        final int i4 = i << i3;
        return IntStream.range(0, (int) Math.pow(2.0d, i3)).map(new IntUnaryOperator() { // from class: tech.kwik.qpack.impl.Huffman$$ExternalSyntheticLambda2
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i5) {
                return Huffman.lambda$generateCodeKeys$2(i4, i5);
            }
        });
    }

    private int parseBits(String str, int i) {
        return Integer.parseInt(str.substring(0, i), 2);
    }

    private String extractBitPattern(String str) {
        return str.substring(0, str.indexOf(" ")).replaceAll("\\|", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class TableEntry {
        final char character;
        final int codeLength;
        final TableEntry[] subTable;

        public TableEntry(int i, int i2) {
            this.character = (char) i;
            this.codeLength = i2;
            this.subTable = null;
        }

        public TableEntry() {
            this.character = (char) 0;
            this.codeLength = 0;
            this.subTable = new TableEntry[(int) Math.pow(2.0d, 8.0d)];
        }

        boolean isSymbol() {
            return this.subTable == null;
        }
    }
}
