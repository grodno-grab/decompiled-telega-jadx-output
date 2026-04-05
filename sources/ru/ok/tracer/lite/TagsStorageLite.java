package ru.ok.tracer.lite;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TagsStorageLite.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TagsStorageLite {
    public static final Companion Companion = new Companion(null);
    private final int maxKeysCount;
    private final ConcurrentHashMap mutableTags = new ConcurrentHashMap();

    public TagsStorageLite(int i) {
        this.maxKeysCount = i;
    }

    public final List getTags() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        synchronized (this.mutableTags) {
            try {
                for (Map.Entry entry : this.mutableTags.entrySet()) {
                    listCreateListBuilder.add(((String) entry.getKey()) + '=' + ((String) entry.getValue()));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    public final void setKey(String rawKey, String str) {
        Intrinsics.checkNotNullParameter(rawKey, "rawKey");
        String strTake = StringsKt.take(rawKey, 31);
        String strTake2 = str != null ? StringsKt.take(str, 31) : null;
        synchronized (this.mutableTags) {
            try {
                String str2 = (String) this.mutableTags.remove(strTake);
                if (strTake2 != null) {
                    this.mutableTags.put(strTake, strTake2);
                    if (str2 == null && this.mutableTags.size() > this.maxKeysCount) {
                        this.mutableTags.entrySet().iterator().remove();
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: TagsStorageLite.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TagsStorageLite get(TracerLite tracer) {
            Intrinsics.checkNotNullParameter(tracer, "tracer");
            return tracer.getTagsStorage$tracer_lite_commons_release();
        }
    }
}
