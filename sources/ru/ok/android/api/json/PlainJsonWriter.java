package ru.ok.android.api.json;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import ru.ok.android.api.util.SimpleIntStack;

/* JADX INFO: loaded from: classes5.dex */
public class PlainJsonWriter extends AbstractJsonWriter {
    private final Writer out;
    private final SimpleIntStack stack;

    @Override // ru.ok.android.api.json.JsonWriter
    public void comment(String str) {
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void comment(String str, Object... objArr) {
    }

    public PlainJsonWriter(Writer writer) {
        SimpleIntStack simpleIntStack = new SimpleIntStack();
        this.stack = simpleIntStack;
        this.out = writer;
        simpleIntStack.push(0);
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void beginArray() throws IOException {
        open(2);
        this.out.write(91);
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void endArray() throws IOException {
        close(2, 3);
        this.out.write(93);
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void beginObject() throws IOException {
        open(4);
        this.out.write(123);
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void endObject() throws IOException {
        close(4, 6);
        this.out.write(125);
    }

    private void open(int i) throws IOException {
        beforeValue();
        this.stack.push(i);
    }

    private void close(int i, int i2) {
        int iPeek = this.stack.peek();
        if (iPeek != i2 && iPeek != i) {
            throw JsonStateException.nestingProblem("Nesting problem: " + stackToString(this.stack));
        }
        this.stack.pop();
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public JsonWriter name(String str) throws IOException {
        beforeName();
        JsonQuoter.writeQuoted(this.out, str);
        return this;
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void value(String str) throws IOException {
        beforeValue();
        JsonQuoter.writeQuoted(this.out, str);
    }

    @Override // ru.ok.android.api.json.AbstractJsonWriter
    protected void jsonValue(String str) throws IOException {
        beforeValue();
        this.out.write(str);
    }

    private void beforeName() throws IOException {
        int iPeek = this.stack.peek();
        if (iPeek == 6) {
            this.out.write(44);
        } else if (iPeek != 4) {
            throw JsonStateException.nestingProblem("Nesting problem: " + stackToString(this.stack));
        }
        this.stack.popPush(5);
    }

    private void beforeValue() throws IOException {
        int iPeek = this.stack.peek();
        if (iPeek == 0) {
            this.stack.popPush(1);
            return;
        }
        if (iPeek == 5) {
            this.out.write(StringUtils.PROCESS_POSTFIX_DELIMITER);
            this.stack.popPush(6);
        } else if (iPeek == 2) {
            this.stack.popPush(3);
        } else {
            if (iPeek == 3) {
                this.out.write(44);
                return;
            }
            throw JsonStateException.nestingProblem("Nesting problem: " + stackToString(this.stack));
        }
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void jsonValue(Reader reader) throws IOException {
        beforeValue();
        int iPeek = this.stack.peek();
        if (iPeek == 2 || iPeek == 3) {
            JsonWalker.walkManyValues(reader, this.out);
        } else {
            if (iPeek == 6) {
                JsonWalker.walkValue(reader, this.out);
                return;
            }
            throw JsonStateException.nestingProblem("Nesting problem: " + stackToString(this.stack));
        }
    }

    private static String stackToString(SimpleIntStack simpleIntStack) {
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
        return sb.toString();
    }

    private static String stackToString(int i) {
        switch (i) {
            case 0:
            case 1:
                return "";
            case 2:
            case 3:
                return "[";
            case 4:
            case 6:
                return "{";
            case 5:
                return "{:";
            default:
                throw new IllegalArgumentException("" + i);
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // ru.ok.android.api.json.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
        if (this.stack.peek() != 1) {
            throw JsonStateException.nestingProblem("Unfinished document");
        }
    }
}
