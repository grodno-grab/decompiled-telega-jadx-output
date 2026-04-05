package ru.ok.android.externcalls.sdk.log;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.log.stat.item.ProductStatItem;
import ru.ok.android.onelog.OneLogItem;
import ru.ok.android.webrtc.StatKeys;

/* JADX INFO: compiled from: LogItem.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface LogItem {

    /* JADX INFO: compiled from: LogItem.kt */
    public static final class Builder implements LogItem {
        private String collector;
        private Integer count;
        private final Map custom = new LinkedHashMap();
        private String operation;
        private Long time;
        private Integer type;
        private String uid;

        public final LogItem build() {
            return this;
        }

        public final Builder setCustom(String str, String str2) {
            if (str != null && str2 != null) {
                this.custom.put(str, str2);
            }
            return this;
        }

        public final Builder setCollector(String str) {
            this.collector = str;
            return this;
        }

        public final Builder setType(int i) {
            this.type = Integer.valueOf(i);
            return this;
        }

        public final Builder setCount(int i) {
            this.count = Integer.valueOf(i);
            return this;
        }

        public final Builder setTime(long j) {
            this.time = Long.valueOf(j);
            return this;
        }

        public final Builder setUid(String str) {
            this.uid = str;
            return this;
        }

        public final Builder setOperation(StatKeys statKeys) {
            this.operation = statKeys != null ? statKeys.value : null;
            return this;
        }

        public final Builder setOperation(String str) {
            this.operation = str;
            return this;
        }

        public final OneLogItem toOneLogItem$calls_sdk_release() {
            OneLogItem.Builder builder = OneLogItem.builder();
            Intrinsics.checkNotNullExpressionValue(builder, "builder(...)");
            String str = this.collector;
            if (str != null) {
                builder.setCollector(str);
            }
            String str2 = this.operation;
            if (str2 != null) {
                builder.setOperation(str2);
            }
            String str3 = this.uid;
            if (str3 != null) {
                builder.setUid(str3);
            }
            Integer num = this.count;
            if (num != null) {
                Intrinsics.checkNotNull(num);
                builder.setCount(num.intValue());
            }
            Integer num2 = this.type;
            if (num2 != null) {
                Intrinsics.checkNotNull(num2);
                builder.setType(num2.intValue());
            }
            Long l = this.time;
            if (l != null) {
                Intrinsics.checkNotNull(l);
                builder.setTime(l.longValue());
            }
            for (Map.Entry entry : this.custom.entrySet()) {
                Object key = entry.getKey();
                Intrinsics.checkNotNull(key);
                builder.setCustom((String) key, (String) entry.getValue());
            }
            OneLogItem oneLogItemBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(oneLogItemBuild, "build(...)");
            return oneLogItemBuild;
        }

        public final ProductStatItem toProductStatItem$calls_sdk_release() {
            ProductStatItem.Builder builder = new ProductStatItem.Builder();
            String str = this.collector;
            if (str != null) {
                Intrinsics.checkNotNull(str);
                builder.setCollector(str);
            }
            String str2 = this.operation;
            if (str2 != null) {
                Intrinsics.checkNotNull(str2);
                builder.setOperation(str2);
            }
            String str3 = this.uid;
            if (str3 != null) {
                Intrinsics.checkNotNull(str3);
                builder.setUid(str3);
            }
            Integer num = this.count;
            if (num != null) {
                Intrinsics.checkNotNull(num);
                builder.setCount(num.intValue());
            }
            Integer num2 = this.type;
            if (num2 != null) {
                Intrinsics.checkNotNull(num2);
                builder.setType(num2.intValue());
            }
            Long l = this.time;
            if (l != null) {
                Intrinsics.checkNotNull(l);
                builder.setTime(l.longValue());
            }
            builder.setCustom(this.custom);
            return builder.build();
        }
    }
}
