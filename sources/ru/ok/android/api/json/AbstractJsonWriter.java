package ru.ok.android.api.json;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractJsonWriter implements JsonWriter {
    protected abstract void jsonValue(String str);

    @Override // ru.ok.android.api.json.JsonWriter
    public void value(boolean z) {
        jsonValue(String.valueOf(z));
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void value(int i) {
        jsonValue(Integer.toString(i));
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void value(long j) {
        jsonValue(Long.toString(j));
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public final void value(double d) {
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw new IllegalArgumentException("Numeric value to be finite but was " + d);
        }
        jsonValue(Double.toString(d));
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void value(Number number) {
        if ((number instanceof Integer) || (number instanceof Long)) {
            jsonValue(number.toString());
            return;
        }
        if ((number instanceof Double) || (number instanceof Float)) {
            value(number.doubleValue());
            return;
        }
        if ((number instanceof Short) || (number instanceof Byte) || (number instanceof BigInteger) || (number instanceof BigDecimal)) {
            jsonValue(number.toString());
            return;
        }
        String string = number.toString();
        if (string.matches("-?(0|[1-9][0-9]*)(\\.[0-9]+)?([eE][-+]?[0-9]+)?")) {
            jsonValue(string);
            return;
        }
        throw new IllegalArgumentException("Numeric value cannot be converted to json " + string);
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public void nullValue() {
        jsonValue("null");
    }

    @Override // ru.ok.android.api.json.JsonWriter
    public final void nullableValue(String str) {
        if (str != null) {
            value(str);
        } else {
            nullValue();
        }
    }
}
