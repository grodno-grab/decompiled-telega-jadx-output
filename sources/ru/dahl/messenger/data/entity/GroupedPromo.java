package ru.dahl.messenger.data.entity;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class GroupedPromo {
    private int offset;

    public /* synthetic */ GroupedPromo(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private GroupedPromo() {
    }

    public final int getOffset() {
        return this.offset;
    }

    public final void setOffset(int i) {
        this.offset = i;
    }

    /* JADX INFO: compiled from: BannerModel.kt */
    public static final class Single extends GroupedPromo {
        private final PromoData data;
        private final String id;

        public static /* synthetic */ Single copy$default(Single single, String str, PromoData promoData, int i, Object obj) {
            if ((i & 1) != 0) {
                str = single.id;
            }
            if ((i & 2) != 0) {
                promoData = single.data;
            }
            return single.copy(str, promoData);
        }

        public final String component1() {
            return this.id;
        }

        public final PromoData component2() {
            return this.data;
        }

        public final Single copy(String id, PromoData data) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(data, "data");
            return new Single(id, data);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Single)) {
                return false;
            }
            Single single = (Single) obj;
            return Intrinsics.areEqual(this.id, single.id) && Intrinsics.areEqual(this.data, single.data);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.data.hashCode();
        }

        public String toString() {
            return "Single(id=" + this.id + ", data=" + this.data + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Single(String id, PromoData data) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(data, "data");
            this.id = id;
            this.data = data;
        }

        public final PromoData getData() {
            return this.data;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: BannerModel.kt */
    public static final class Multiple extends GroupedPromo {
        private final List<Pair> items;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Multiple copy$default(Multiple multiple, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = multiple.items;
            }
            return multiple.copy(list);
        }

        public final List<Pair> component1() {
            return this.items;
        }

        public final Multiple copy(List<Pair> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Multiple(items);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Multiple) && Intrinsics.areEqual(this.items, ((Multiple) obj).items);
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        public String toString() {
            return "Multiple(items=" + this.items + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Multiple(List<Pair> items) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
        }

        public final List<Pair> getItems() {
            return this.items;
        }
    }
}
