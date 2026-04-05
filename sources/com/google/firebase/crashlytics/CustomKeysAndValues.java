package com.google.firebase.crashlytics;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class CustomKeysAndValues {
    final Map keysAndValues;

    public static class Builder {
        private Map keysAndValues = new HashMap();

        public Builder putString(String str, String str2) {
            this.keysAndValues.put(str, str2);
            return this;
        }

        public CustomKeysAndValues build() {
            return new CustomKeysAndValues(this);
        }
    }

    CustomKeysAndValues(Builder builder) {
        this.keysAndValues = builder.keysAndValues;
    }
}
