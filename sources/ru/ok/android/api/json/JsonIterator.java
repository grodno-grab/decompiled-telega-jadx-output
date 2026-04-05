package ru.ok.android.api.json;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes5.dex */
final class JsonIterator implements Closeable {
    private final Reader in;
    private int pos;
    private int tip = Integer.MIN_VALUE;
    private final char[] snippet = new char[32];

    public JsonIterator(Reader reader) {
        this.in = reader;
    }

    public int whatsNext() throws IOException {
        int iTip = tip();
        if (iTip == -1) {
            return 0;
        }
        int i = 34;
        if (iTip != 34) {
            i = 91;
            if (iTip != 91) {
                i = 93;
                if (iTip != 93) {
                    if (iTip == 102) {
                        return 98;
                    }
                    int i2 = 110;
                    if (iTip != 110) {
                        if (iTip == 116) {
                            return 98;
                        }
                        i2 = 123;
                        if (iTip != 123) {
                            i2 = 125;
                            if (iTip != 125) {
                                i2 = 44;
                                if (iTip != 44) {
                                    if (iTip == 45) {
                                        return 49;
                                    }
                                    switch (iTip) {
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                            return 49;
                                        case 58:
                                            return 58;
                                        default:
                                            throw JsonSyntaxException.unexpectedChar(this.tip, getPosition(), getSnippet());
                                    }
                                }
                            }
                        }
                    }
                    return i2;
                }
            }
        }
        return i;
    }

    public int expectNext(int i) throws IOException {
        int iWhatsNext = whatsNext();
        if (iWhatsNext == i) {
            return iWhatsNext;
        }
        throw JsonSyntaxException.unexpectedToken(iWhatsNext, getPosition(), getSnippet());
    }

    private String nextAsIs() throws IOException {
        String str;
        int i = this.tip;
        if (i == 44) {
            str = StringUtils.COMMA;
        } else if (i == 58) {
            str = StringUtils.PROCESS_POSTFIX_DELIMITER;
        } else if (i == 91) {
            str = "[";
        } else if (i == 93) {
            str = "]";
        } else if (i == 102) {
            expectRead(97);
            expectRead(108);
            expectRead(115);
            expectRead(101);
            str = "false";
        } else if (i == 110) {
            expectRead(117);
            expectRead(108);
            expectRead(108);
            str = "null";
        } else if (i == 116) {
            expectRead(114);
            expectRead(117);
            expectRead(101);
            str = "true";
        } else if (i == 123) {
            str = "{";
        } else if (i == 125) {
            str = "}";
        } else {
            throw new AssertionError();
        }
        this.tip = Integer.MIN_VALUE;
        return str;
    }

    public void appendNextTo(Appendable appendable) throws IOException {
        int iTip = tip();
        if (iTip == -1) {
            throw new IllegalStateException("EOF");
        }
        if (iTip != 34) {
            if (iTip != 91 && iTip != 93 && iTip != 102 && iTip != 110 && iTip != 116 && iTip != 123 && iTip != 125 && iTip != 44) {
                if (iTip != 45) {
                    switch (iTip) {
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                            break;
                        case 58:
                            break;
                        default:
                            throw JsonSyntaxException.unexpectedChar(this.tip, getPosition(), getSnippet());
                    }
                }
                appendNextNumberTo(appendable);
                return;
            }
            appendable.append(nextAsIs());
            return;
        }
        appendNextStringTo(appendable);
    }

    private void appendNextStringTo(Appendable appendable) throws IOException {
        int i;
        appendable.append((char) this.tip);
        loop0: while (true) {
            int i2 = read();
            if (i2 <= 31) {
                throw JsonSyntaxException.unexpectedChar(i2, getPosition(), getSnippet());
            }
            appendable.append((char) i2);
            if (i2 == 34) {
                this.tip = Integer.MIN_VALUE;
                return;
            }
            if (i2 == 92) {
                int i3 = read();
                if (i3 == 34 || i3 == 47 || i3 == 92 || i3 == 98 || i3 == 102 || i3 == 110 || i3 == 114 || i3 == 116) {
                    appendable.append((char) i3);
                } else if (i3 == 117) {
                    appendable.append((char) i3);
                    for (int i4 = 0; i4 < 4; i4++) {
                        i = read();
                        if ((i < 48 || i > 57) && ((i < 97 || i > 102) && (i < 65 || i > 70))) {
                            break loop0;
                        }
                        appendable.append((char) i);
                    }
                } else {
                    throw JsonSyntaxException.unexpectedChar(i3, getPosition(), getSnippet());
                }
            }
        }
        throw JsonSyntaxException.unexpectedChar(i, getPosition(), getSnippet());
    }

    private void appendNextNumberTo(Appendable appendable) throws IOException {
        int i;
        int i2 = this.tip;
        if (i2 == 45) {
            appendable.append((char) i2);
            i2 = read();
        }
        if (i2 == 48) {
            appendable.append((char) i2);
            i = read();
        } else if (i2 >= 49 && i2 <= 57) {
            appendable.append((char) i2);
            i = read();
            while (i >= 48 && i <= 57) {
                appendable.append((char) i);
                i = read();
            }
        } else {
            throw JsonSyntaxException.unexpectedChar(i2, getPosition(), getSnippet());
        }
        if (i == 46) {
            appendable.append((char) i);
            int i3 = read();
            if (i3 >= 48 && i3 <= 57) {
                appendable.append((char) i3);
                i = read();
                while (i >= 48 && i <= 57) {
                    appendable.append((char) i);
                    i = read();
                }
            } else {
                throw JsonSyntaxException.unexpectedChar(i3, getPosition(), getSnippet());
            }
        }
        if (i == 101 || i == 69) {
            appendable.append((char) i);
            int i4 = read();
            if (i4 == 43 || i4 == 45) {
                appendable.append((char) i4);
                i4 = read();
            }
            if (i4 >= 48 && i4 <= 57) {
                appendable.append((char) i4);
                i = read();
                while (i >= 48 && i <= 57) {
                    appendable.append((char) i);
                    i = read();
                }
            } else {
                throw JsonSyntaxException.unexpectedChar(i4, getPosition(), getSnippet());
            }
        }
        if (i == 9 || i == 10 || i == 13 || i == 32) {
            this.tip = Integer.MIN_VALUE;
        } else {
            this.tip = i;
        }
    }

    private int tip() throws IOException {
        int i;
        int i2 = this.tip;
        if (i2 >= -1) {
            return i2;
        }
        while (true) {
            i = read();
            if (i != 9 && i != 10 && i != 13 && i != 32 && (i != 65279 || this.pos != 1)) {
                break;
            }
        }
        this.tip = i;
        return i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.tip = Integer.MIN_VALUE;
        this.in.close();
    }

    private int expectRead(int i) throws IOException {
        int i2 = read();
        if (i2 == i) {
            return i2;
        }
        throw JsonSyntaxException.unexpectedChar(i2, getPosition(), getSnippet());
    }

    private int read() throws IOException {
        try {
            int i = this.in.read();
            if (i != -1) {
                char[] cArr = this.snippet;
                int i2 = this.pos;
                cArr[i2 % 32] = (char) i;
                this.pos = i2 + 1;
            }
            return i;
        } catch (IOException e) {
            this.tip = Integer.MIN_VALUE;
            throw e;
        }
    }

    public long getPosition() {
        return this.pos;
    }

    public String getSnippet() {
        StringBuilder sb = new StringBuilder(32);
        int i = this.pos;
        char[] cArr = this.snippet;
        if (i < 32) {
            sb.append(cArr, 0, i);
        } else {
            int i2 = i % 32;
            sb.append(cArr, i2, 32 - i2);
            sb.append(cArr, 0, i2);
        }
        return sb.toString();
    }
}
