package com.fasterxml.jackson.core.internal.shaded.fdp.v2_20_1;

/* JADX INFO: loaded from: classes.dex */
public final class JavaFloatParser {
    private static final JavaFloatBitsFromByteArray BYTE_ARRAY_PARSER = new JavaFloatBitsFromByteArray();
    private static final JavaFloatBitsFromCharArray CHAR_ARRAY_PARSER = new JavaFloatBitsFromCharArray();
    private static final JavaFloatBitsFromCharSequence CHAR_SEQUENCE_PARSER = new JavaFloatBitsFromCharSequence();

    private JavaFloatParser() {
    }

    public static float parseFloat(CharSequence charSequence) throws NumberFormatException {
        return parseFloat(charSequence, 0, charSequence.length());
    }

    public static float parseFloat(CharSequence charSequence, int i, int i2) throws NumberFormatException {
        long floatingPointLiteral = CHAR_SEQUENCE_PARSER.parseFloatingPointLiteral(charSequence, i, i2);
        if (floatingPointLiteral == AbstractNumberParser.SYNTAX_ERROR_BITS) {
            throw new NumberFormatException(AbstractNumberParser.SYNTAX_ERROR);
        }
        return Float.intBitsToFloat((int) floatingPointLiteral);
    }

    public static float parseFloat(byte[] bArr) throws NumberFormatException {
        return parseFloat(bArr, 0, bArr.length);
    }

    public static float parseFloat(byte[] bArr, int i, int i2) throws NumberFormatException {
        long floatingPointLiteral = BYTE_ARRAY_PARSER.parseFloatingPointLiteral(bArr, i, i2);
        if (floatingPointLiteral == AbstractNumberParser.SYNTAX_ERROR_BITS) {
            throw new NumberFormatException(AbstractNumberParser.SYNTAX_ERROR);
        }
        return Float.intBitsToFloat((int) floatingPointLiteral);
    }

    public static float parseFloat(char[] cArr) throws NumberFormatException {
        return parseFloat(cArr, 0, cArr.length);
    }

    public static float parseFloat(char[] cArr, int i, int i2) throws NumberFormatException {
        long floatingPointLiteral = CHAR_ARRAY_PARSER.parseFloatingPointLiteral(cArr, i, i2);
        if (floatingPointLiteral == AbstractNumberParser.SYNTAX_ERROR_BITS) {
            throw new NumberFormatException(AbstractNumberParser.SYNTAX_ERROR);
        }
        return Float.intBitsToFloat((int) floatingPointLiteral);
    }
}
