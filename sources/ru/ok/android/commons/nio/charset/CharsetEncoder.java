package ru.ok.android.commons.nio.charset;

import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CharsetEncoder {
    private final CodingErrorAction errorAction;
    private final byte errorReplacement;

    public abstract long encode(char[] cArr, int i, int i2, byte[] bArr, int i3, int i4);

    public abstract int encodeEnd(byte[] bArr, int i, int i2);

    public abstract int maxBytesPerChar();

    public CharsetEncoder() {
        this(CodingErrorAction.REPLACE, (byte) 63);
    }

    public CharsetEncoder(CodingErrorAction codingErrorAction, byte b) {
        this.errorAction = codingErrorAction;
        this.errorReplacement = b;
    }

    protected final int encodeError(byte[] bArr, int i) throws CharacterCodingException {
        CodingErrorAction codingErrorAction = this.errorAction;
        if (codingErrorAction == CodingErrorAction.REPLACE) {
            int i2 = i + 1;
            bArr[i] = this.errorReplacement;
            return i2;
        }
        if (codingErrorAction != CodingErrorAction.REPORT) {
            return i;
        }
        throw new CharacterCodingException();
    }
}
