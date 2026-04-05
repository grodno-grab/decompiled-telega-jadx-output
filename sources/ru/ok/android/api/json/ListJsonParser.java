package ru.ok.android.api.json;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ListJsonParser extends ArrayJsonParser {
    protected void checkResult(ArrayList arrayList) {
    }

    protected abstract Object parseValue(int i, JsonReader jsonReader);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.api.json.ArrayJsonParser
    public final ArrayList createAccumulator() {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.api.json.ArrayJsonParser
    public final void accumulateValue(ArrayList arrayList, int i, JsonReader jsonReader) {
        arrayList.add(parseValue(i, jsonReader));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.api.json.ArrayJsonParser
    public final ArrayList convertResult(ArrayList arrayList) {
        checkResult(arrayList);
        return arrayList;
    }
}
