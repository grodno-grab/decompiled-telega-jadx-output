package com.google.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LazyField extends LazyFieldLite {

    static class LazyEntry implements Map.Entry {
        public abstract LazyField getField();
    }
}
