package ru.ok.android.externcalls.sdk.log.stat.item;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProductStatItem.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ProductStatItem {
    private final String collector;
    private final int count;
    private final Map custom;
    private final List data;
    private final List groups;
    private final String network;
    private final String operation;
    private final long time;
    private final long timestamp;
    private final int type;
    private final String uid;

    public /* synthetic */ ProductStatItem(String str, int i, String str2, long j, long j2, Map map, int i2, String str3, String str4, List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, j, j2, map, i2, str3, str4, list, list2);
    }

    private ProductStatItem(String str, int i, String str2, long j, long j2, Map map, int i2, String str3, String str4, List list, List list2) {
        this.collector = str;
        this.type = i;
        this.operation = str2;
        this.timestamp = j;
        this.time = j2;
        this.custom = map;
        this.count = i2;
        this.uid = str3;
        this.network = str4;
        this.groups = list;
        this.data = list2;
    }

    public String getCollector() {
        return this.collector;
    }

    public int getType() {
        return this.type;
    }

    public String getOperation() {
        return this.operation;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public long getTime() {
        return this.time;
    }

    public Map getCustom() {
        return this.custom;
    }

    public int getCount() {
        return this.count;
    }

    public String getUid() {
        return this.uid;
    }

    public String getNetwork() {
        return this.network;
    }

    public List getGroups() {
        return this.groups;
    }

    public List getData() {
        return this.data;
    }

    /* JADX INFO: compiled from: ProductStatItem.kt */
    public static final class Builder {
        public static final Companion Companion = new Companion(null);
        private String network;
        private long time;
        private String uid;
        private String collector = "app.vchat.events.product";
        private int type = 1;
        private String operation = "";
        private long timestamp = -1;
        private Map custom = MapsKt.emptyMap();
        private int count = 1;
        private List groups = CollectionsKt.emptyList();
        private List data = CollectionsKt.emptyList();

        public final Builder setCollector(String collector) {
            Intrinsics.checkNotNullParameter(collector, "collector");
            this.collector = collector;
            return this;
        }

        public final Builder setType(int i) {
            this.type = i;
            return this;
        }

        public final Builder setOperation(String operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.operation = operation;
            return this;
        }

        public final Builder setTime(long j) {
            this.time = j;
            return this;
        }

        public final Builder setCustom(Map custom) {
            Intrinsics.checkNotNullParameter(custom, "custom");
            this.custom = custom;
            return this;
        }

        public final Builder setCount(int i) {
            this.count = i;
            return this;
        }

        public final void setUid(String uid) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            this.uid = uid;
        }

        public ProductStatItem build() {
            String str = this.collector;
            int i = this.type;
            String str2 = this.operation;
            long jCurrentTimeMillis = this.timestamp;
            if (jCurrentTimeMillis == -1) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return new ProductStatItem(str, i, str2, jCurrentTimeMillis, this.time, this.custom, this.count, this.uid, this.network, this.groups, this.data, null);
        }

        /* JADX INFO: compiled from: ProductStatItem.kt */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }
}
