package ru.ok.android.api.http;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import ru.ok.android.api.core.AutoApiParam;
import ru.ok.android.api.json.AbstractJsonWriter;
import ru.ok.android.api.json.JsonQuoter;
import ru.ok.android.api.json.JsonStateException;
import ru.ok.android.api.json.JsonWalker;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.api.util.SimpleIntStack;
import ru.ok.android.commons.convert.Hex;
import ru.ok.android.commons.io.OutputStreamWriter;

/* JADX INFO: compiled from: HttpParamWriter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpParamWriter extends AbstractJsonWriter {
    public static final Companion Companion = new Companion(null);
    private static final byte[] N_U_L_L = {110, 117, 108, 108};
    private final List autoParams;
    private final Writer charOut;
    private final OutputStream directOut;
    private final MessageDigest md5;
    private int pendingAutoParamIndex;
    private final String secret;
    private boolean signaturePending;
    private final SimpleIntStack stack;

    @Override // ru.ok.android.api.json.JsonWriter
    public void comment(String comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void comment(String format, Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    public HttpParamWriter(OutputStream directOut, List autoParams, String str) {
        Intrinsics.checkNotNullParameter(directOut, "directOut");
        Intrinsics.checkNotNullParameter(autoParams, "autoParams");
        this.directOut = directOut;
        this.autoParams = autoParams;
        this.secret = str;
        this.stack = new SimpleIntStack();
        OutputStream urlEncoderOutputStream = new UrlEncoderOutputStream(directOut);
        if (str == null) {
            this.md5 = NopMessageDigest.INSTANCE;
        } else {
            MessageDigest messageDigestCreateDigest = Companion.createDigest();
            this.md5 = messageDigestCreateDigest;
            urlEncoderOutputStream = new MessageDigestOutputStream(urlEncoderOutputStream, messageDigestCreateDigest);
        }
        this.charOut = new OutputStreamWriter(urlEncoderOutputStream);
    }

    public final void beginParams() {
        if (!this.stack.isEmpty()) {
            JsonStateException jsonStateExceptionNestingProblem = JsonStateException.nestingProblem("Nesting problem: " + Companion.stackToString(this.stack));
            Intrinsics.checkNotNullExpressionValue(jsonStateExceptionNestingProblem, "nestingProblem(\"Nesting …\" + stackToString(stack))");
            throw jsonStateExceptionNestingProblem;
        }
        boolean z = this.secret != null;
        this.signaturePending = z;
        this.pendingAutoParamIndex = z ? 0 : -1;
        this.md5.reset();
        this.stack.push(0);
        if (this.signaturePending) {
            return;
        }
        Iterator it = this.autoParams.iterator();
        while (it.hasNext()) {
            ((AutoApiParam) it.next()).write(this);
        }
    }

    public final void endParams() throws IOException {
        if (this.stack.size() != 1) {
            JsonStateException jsonStateExceptionNestingProblem = JsonStateException.nestingProblem("Nesting problem: " + Companion.stackToString(this.stack));
            Intrinsics.checkNotNullExpressionValue(jsonStateExceptionNestingProblem, "nestingProblem(\"Nesting …\" + stackToString(stack))");
            throw jsonStateExceptionNestingProblem;
        }
        int i = this.pendingAutoParamIndex;
        if (i >= 0) {
            this.pendingAutoParamIndex = -1;
            while (i < this.autoParams.size()) {
                ((AutoApiParam) this.autoParams.get(i)).write(this);
                i++;
            }
        }
        if (this.signaturePending) {
            String str = this.secret;
            MessageDigest messageDigest = this.md5;
            Intrinsics.checkNotNull(str);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes);
            byte[] digest = this.md5.digest();
            internalName("sig");
            Intrinsics.checkNotNullExpressionValue(digest, "digest");
            directHexValue(digest);
            this.signaturePending = false;
        }
        this.stack.pop();
    }

    private final void directHexValue(byte[] bArr) throws IOException {
        beforeValue();
        Hex.writeHex(this.directOut, bArr);
    }

    private final void beforeValue() throws IOException {
        int iPeek = this.stack.peek();
        if (iPeek == 1) {
            this.stack.popPush(2);
            this.directOut.write(61);
            this.md5.update((byte) 61);
            return;
        }
        if (iPeek == 4) {
            this.stack.popPush(5);
            this.charOut.write(58);
            return;
        }
        if (iPeek == 6) {
            this.stack.popPush(7);
            return;
        }
        if (iPeek == 7) {
            this.charOut.write(44);
            return;
        }
        JsonStateException jsonStateExceptionNestingProblem = JsonStateException.nestingProblem("Nesting problem: " + Companion.stackToString(this.stack));
        Intrinsics.checkNotNullExpressionValue(jsonStateExceptionNestingProblem, "nestingProblem(\"Nesting …\" + stackToString(stack))");
        throw jsonStateExceptionNestingProblem;
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void beginObject() throws IOException {
        beforeValue();
        this.stack.push(3);
        this.charOut.write(123);
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void endObject() throws IOException {
        int iPeek = this.stack.peek();
        if (iPeek == 3 || iPeek == 5) {
            this.stack.pop();
            this.charOut.write(125);
            return;
        }
        JsonStateException jsonStateExceptionNestingProblem = JsonStateException.nestingProblem("Nesting problem: " + Companion.stackToString(this.stack));
        Intrinsics.checkNotNullExpressionValue(jsonStateExceptionNestingProblem, "nestingProblem(\"Nesting …\" + stackToString(stack))");
        throw jsonStateExceptionNestingProblem;
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void beginArray() throws IOException {
        beforeValue();
        this.stack.push(6);
        this.charOut.write(91);
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void endArray() throws IOException {
        int iPeek = this.stack.peek();
        if (iPeek == 6 || iPeek == 7) {
            this.stack.pop();
            this.charOut.write(93);
            return;
        }
        JsonStateException jsonStateExceptionNestingProblem = JsonStateException.nestingProblem("Nesting problem: " + Companion.stackToString(this.stack));
        Intrinsics.checkNotNullExpressionValue(jsonStateExceptionNestingProblem, "nestingProblem(\"Nesting …\" + stackToString(stack))");
        throw jsonStateExceptionNestingProblem;
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public JsonWriter name(String name) throws IOException {
        int i;
        Intrinsics.checkNotNullParameter(name, "name");
        int iPeek = this.stack.peek();
        if ((iPeek == 0 || iPeek == 2) && (i = this.pendingAutoParamIndex) >= 0) {
            this.pendingAutoParamIndex = -1;
            while (i < this.autoParams.size()) {
                AutoApiParam autoApiParam = (AutoApiParam) this.autoParams.get(i);
                int iCompareTo = name.compareTo(autoApiParam.getName());
                if (iCompareTo < 0) {
                    break;
                }
                if (iCompareTo > 0) {
                    autoApiParam.write(this);
                }
                i++;
            }
            this.pendingAutoParamIndex = i;
        }
        internalName(name);
        return this;
    }

    private final void internalName(String str) throws IOException {
        int iPeek = this.stack.peek();
        if (iPeek == 0) {
            this.stack.popPush(1);
            this.charOut.write(str);
            return;
        }
        if (iPeek == 5) {
            this.charOut.write(44);
            this.stack.popPush(4);
            JsonQuoter.writeQuoted(this.charOut, str);
        } else if (iPeek == 2) {
            this.directOut.write(38);
            this.stack.popPush(1);
            this.charOut.write(str);
        } else {
            if (iPeek == 3) {
                this.stack.popPush(4);
                JsonQuoter.writeQuoted(this.charOut, str);
                return;
            }
            JsonStateException jsonStateExceptionNestingProblem = JsonStateException.nestingProblem("Nesting problem: " + Companion.stackToString(this.stack));
            Intrinsics.checkNotNullExpressionValue(jsonStateExceptionNestingProblem, "nestingProblem(\"Nesting …\" + stackToString(stack))");
            throw jsonStateExceptionNestingProblem;
        }
    }

    @Override // ru.ok.android.api.json.AbstractJsonWriter, ru.ok.android.api.json.JsonWriter
    public void nullValue() throws IOException {
        beforeValue();
        if (this.stack.peek() == 2) {
            this.md5.update(N_U_L_L);
        } else {
            this.charOut.write("null");
        }
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void value(String value) throws IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        beforeValue();
        if (this.stack.peek() == 2) {
            if (value.length() == 0) {
                this.md5.update(N_U_L_L);
            }
            this.charOut.write(value);
            return;
        }
        JsonQuoter.writeQuoted(this.charOut, value);
    }

    @Override // ru.ok.android.api.json.AbstractJsonWriter
    protected void jsonValue(String value) throws IOException {
        Intrinsics.checkNotNullParameter(value, "value");
        beforeValue();
        this.charOut.write(value);
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void jsonValue(Reader reader) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        beforeValue();
        int iPeek = this.stack.peek();
        if (iPeek == 2 || iPeek == 5) {
            JsonWalker.walkValue(reader, this.charOut);
            return;
        }
        if (iPeek == 6 || iPeek == 7) {
            JsonWalker.walkManyValues(reader, this.charOut);
            return;
        }
        JsonStateException jsonStateExceptionNestingProblem = JsonStateException.nestingProblem("Nesting problem: " + Companion.stackToString(this.stack));
        Intrinsics.checkNotNullExpressionValue(jsonStateExceptionNestingProblem, "nestingProblem(\"Nesting …\" + stackToString(stack))");
        throw jsonStateExceptionNestingProblem;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.charOut.flush();
    }

    @Override // ru.ok.android.api.json.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.charOut.close();
        int iPeek = this.stack.peek();
        if (iPeek == 0 || iPeek == 2) {
            return;
        }
        JsonStateException jsonStateExceptionNestingProblem = JsonStateException.nestingProblem("Unfinished document");
        Intrinsics.checkNotNullExpressionValue(jsonStateExceptionNestingProblem, "nestingProblem(\"Unfinished document\")");
        throw jsonStateExceptionNestingProblem;
    }

    /* JADX INFO: compiled from: HttpParamWriter.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final MessageDigest createDigest() {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                Intrinsics.checkNotNullExpressionValue(messageDigest, "getInstance(\"MD5\")");
                return messageDigest;
            } catch (NoSuchAlgorithmException e) {
                throw new AssertionError(e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String stackToString(SimpleIntStack simpleIntStack) {
            StringBuilder sb = new StringBuilder();
            SimpleIntStack simpleIntStack2 = new SimpleIntStack(simpleIntStack.size());
            while (!simpleIntStack.isEmpty()) {
                simpleIntStack2.push(simpleIntStack.pop());
            }
            while (!simpleIntStack2.isEmpty()) {
                int iPop = simpleIntStack2.pop();
                sb.append(stackToString(iPop));
                simpleIntStack.push(iPop);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
            return string;
        }

        private final String stackToString(int i) {
            switch (i) {
                case 0:
                case 2:
                    return "";
                case 1:
                    return "=";
                case 3:
                case 5:
                    return "{";
                case 4:
                    return "{:";
                case 6:
                case 7:
                    return "[";
                default:
                    throw new IllegalArgumentException("" + i);
            }
        }
    }
}
