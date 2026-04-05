package ru.ok.android.externcalls.analytics.events;

import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventItemValue.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface EventItemValue {

    /* JADX INFO: compiled from: EventItemValue.kt */
    public static final class StringValue implements EventItemValue {
        private final String value;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ StringValue m18373boximpl(String str) {
            return new StringValue(str);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static String m18374constructorimpl(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m18375equalsimpl(String str, Object obj) {
            return (obj instanceof StringValue) && Intrinsics.areEqual(str, ((StringValue) obj).m18378unboximpl());
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m18376hashCodeimpl(String str) {
            return str.hashCode();
        }

        public boolean equals(Object obj) {
            return m18375equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m18376hashCodeimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ String m18378unboximpl() {
            return this.value;
        }

        private /* synthetic */ StringValue(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m18377toStringimpl(String str) {
            return str.toString();
        }

        public String toString() {
            return m18377toStringimpl(this.value);
        }
    }

    /* JADX INFO: compiled from: EventItemValue.kt */
    public static final class IntValue implements EventItemValue {
        private final int value;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ IntValue m18355boximpl(int i) {
            return new IntValue(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m18356constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m18357equalsimpl(int i, Object obj) {
            return (obj instanceof IntValue) && i == ((IntValue) obj).m18360unboximpl();
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m18358hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        public boolean equals(Object obj) {
            return m18357equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m18358hashCodeimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m18360unboximpl() {
            return this.value;
        }

        private /* synthetic */ IntValue(int i) {
            this.value = i;
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m18359toStringimpl(int i) {
            return String.valueOf(i);
        }

        public String toString() {
            return m18359toStringimpl(this.value);
        }
    }

    /* JADX INFO: compiled from: EventItemValue.kt */
    public static final class LongValue implements EventItemValue {
        private final long value;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ LongValue m18361boximpl(long j) {
            return new LongValue(j);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static long m18362constructorimpl(long j) {
            return j;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m18363equalsimpl(long j, Object obj) {
            return (obj instanceof LongValue) && j == ((LongValue) obj).m18366unboximpl();
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m18364hashCodeimpl(long j) {
            return Long.hashCode(j);
        }

        public boolean equals(Object obj) {
            return m18363equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m18364hashCodeimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ long m18366unboximpl() {
            return this.value;
        }

        private /* synthetic */ LongValue(long j) {
            this.value = j;
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m18365toStringimpl(long j) {
            return String.valueOf(j);
        }

        public String toString() {
            return m18365toStringimpl(this.value);
        }
    }

    /* JADX INFO: compiled from: EventItemValue.kt */
    public static final class FloatValue implements EventItemValue {
        private final float value;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ FloatValue m18349boximpl(float f) {
            return new FloatValue(f);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static float m18350constructorimpl(float f) {
            return f;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m18351equalsimpl(float f, Object obj) {
            return (obj instanceof FloatValue) && Float.compare(f, ((FloatValue) obj).m18354unboximpl()) == 0;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m18352hashCodeimpl(float f) {
            return Float.hashCode(f);
        }

        public boolean equals(Object obj) {
            return m18351equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m18352hashCodeimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ float m18354unboximpl() {
            return this.value;
        }

        private /* synthetic */ FloatValue(float f) {
            this.value = f;
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m18353toStringimpl(float f) {
            return String.valueOf(f);
        }

        public String toString() {
            return m18353toStringimpl(this.value);
        }
    }

    /* JADX INFO: compiled from: EventItemValue.kt */
    public static final class ArrStringValue implements EventItemValue {
        private final Collection value;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ ArrStringValue m18343boximpl(Collection collection) {
            return new ArrStringValue(collection);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static Collection m18344constructorimpl(Collection value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m18345equalsimpl(Collection collection, Object obj) {
            return (obj instanceof ArrStringValue) && Intrinsics.areEqual(collection, ((ArrStringValue) obj).m18348unboximpl());
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m18346hashCodeimpl(Collection collection) {
            return collection.hashCode();
        }

        public boolean equals(Object obj) {
            return m18345equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m18346hashCodeimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ Collection m18348unboximpl() {
            return this.value;
        }

        private /* synthetic */ ArrStringValue(Collection collection) {
            this.value = collection;
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m18347toStringimpl(Collection collection) {
            return collection.toString();
        }

        public String toString() {
            return m18347toStringimpl(this.value);
        }
    }

    /* JADX INFO: compiled from: EventItemValue.kt */
    public static final class MapStringStringValue implements EventItemValue {
        private final Map value;

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ MapStringStringValue m18367boximpl(Map map) {
            return new MapStringStringValue(map);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static Map m18368constructorimpl(Map value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m18369equalsimpl(Map map, Object obj) {
            return (obj instanceof MapStringStringValue) && Intrinsics.areEqual(map, ((MapStringStringValue) obj).m18372unboximpl());
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m18370hashCodeimpl(Map map) {
            return map.hashCode();
        }

        public boolean equals(Object obj) {
            return m18369equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m18370hashCodeimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ Map m18372unboximpl() {
            return this.value;
        }

        private /* synthetic */ MapStringStringValue(Map map) {
            this.value = map;
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m18371toStringimpl(Map map) {
            return map.toString();
        }

        public String toString() {
            return m18371toStringimpl(this.value);
        }
    }
}
