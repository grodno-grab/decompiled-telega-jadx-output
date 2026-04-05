package ru.ok.android.commons.io;

import android.text.GetChars;
import java.io.IOException;
import java.io.Writer;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes5.dex */
abstract class BasicWriter extends Writer {
    private static final char[] NULL_CHARS = {'n', 'u', 'l', 'l'};
    private final char[] chars;

    public BasicWriter(int i) {
        this.chars = new char[Math.max(i, 1)];
    }

    @Override // java.io.Writer
    public final void write(int i) throws IOException {
        char[] cArr = this.chars;
        cArr[0] = (char) i;
        write(cArr, 0, 1);
    }

    public final void write(CharSequence charSequence, int i, int i2) throws IOException {
        if (charSequence instanceof String) {
            write((String) charSequence, i, i2);
            return;
        }
        if (charSequence instanceof StringBuilder) {
            write((StringBuilder) charSequence, i, i2);
            return;
        }
        if (charSequence instanceof StringBuffer) {
            write((StringBuffer) charSequence, i, i2);
            return;
        }
        if (charSequence instanceof GetChars) {
            write((GetChars) charSequence, i, i2);
            return;
        }
        if (charSequence instanceof CharBuffer) {
            CharBuffer charBuffer = (CharBuffer) charSequence;
            if (charBuffer.hasArray()) {
                write(charBuffer.array(), i + charBuffer.arrayOffset(), i2);
                return;
            }
        }
        char[] cArr = this.chars;
        int length = cArr.length;
        synchronized (((Writer) this).lock) {
            while (i2 > 0) {
                try {
                    int iMin = Math.min(length, i2);
                    int i3 = i + iMin;
                    int i4 = 0;
                    while (i4 < iMin) {
                        cArr[i4] = charSequence.charAt(i);
                        i4++;
                        i++;
                    }
                    write(cArr, 0, iMin);
                    i2 -= iMin;
                    i = i3;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void write(StringBuilder sb, int i, int i2) {
        char[] cArr = this.chars;
        int length = cArr.length;
        synchronized (((Writer) this).lock) {
            while (i2 > 0) {
                try {
                    int iMin = Math.min(length, i2);
                    int i3 = i + iMin;
                    sb.getChars(i, i3, cArr, 0);
                    write(cArr, 0, iMin);
                    i2 -= iMin;
                    i = i3;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void write(StringBuffer stringBuffer, int i, int i2) {
        char[] cArr = this.chars;
        int length = cArr.length;
        synchronized (((Writer) this).lock) {
            while (i2 > 0) {
                try {
                    int iMin = Math.min(length, i2);
                    int i3 = i + iMin;
                    stringBuffer.getChars(i, i3, cArr, 0);
                    write(cArr, 0, iMin);
                    i2 -= iMin;
                    i = i3;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void write(GetChars getChars, int i, int i2) {
        char[] cArr = this.chars;
        int length = cArr.length;
        synchronized (((Writer) this).lock) {
            while (i2 > 0) {
                try {
                    int iMin = Math.min(length, i2);
                    int i3 = i + iMin;
                    getChars.getChars(i, i3, cArr, 0);
                    write(cArr, 0, iMin);
                    i2 -= iMin;
                    i = i3;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.io.Writer
    public final void write(String str, int i, int i2) {
        char[] cArr = this.chars;
        int length = cArr.length;
        synchronized (((Writer) this).lock) {
            while (i2 > 0) {
                try {
                    int iMin = Math.min(length, i2);
                    int i3 = i + iMin;
                    str.getChars(i, i3, cArr, 0);
                    write(cArr, 0, iMin);
                    i2 -= iMin;
                    i = i3;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer
    public final void write(String str) {
        write(str, 0, str.length());
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(char c) throws IOException {
        write(c);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            write(NULL_CHARS, 0, 4);
        } else {
            write(charSequence, 0, charSequence.length());
        }
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence, int i, int i2) throws IOException {
        if (charSequence == null) {
            write(NULL_CHARS, 0, 4);
        } else {
            write(charSequence, i, i2 - i);
        }
        return this;
    }
}
