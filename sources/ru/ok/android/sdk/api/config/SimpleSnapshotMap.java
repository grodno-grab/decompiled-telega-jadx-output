package ru.ok.android.sdk.api.config;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
class SimpleSnapshotMap {
    private static final SimpleSnapshotMap EMPTY;
    private final Comparable[] keys;
    public final int size;
    private final Object[] values;

    static {
        Comparable[] comparableArr = new Comparable[0];
        EMPTY = new SimpleSnapshotMap(comparableArr, comparableArr);
    }

    private SimpleSnapshotMap(Comparable[] comparableArr, Object[] objArr) {
        if (comparableArr.length != objArr.length) {
            throw new IllegalArgumentException("different array sizes: " + comparableArr.length + " keys and " + objArr.length + " values");
        }
        this.keys = comparableArr;
        this.values = objArr;
        this.size = comparableArr.length;
    }

    public int hashCode() {
        return Arrays.hashCode(this.keys) + (Arrays.hashCode(this.values) * 31);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimpleSnapshotMap)) {
            return false;
        }
        SimpleSnapshotMap simpleSnapshotMap = (SimpleSnapshotMap) obj;
        return simpleSnapshotMap.size == this.size && Arrays.equals(simpleSnapshotMap.keys, this.keys) && Arrays.equals(simpleSnapshotMap.values, this.values);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < this.size; i++) {
            if (i != 0) {
                sb.append(',');
            }
            sb.append("{");
            sb.append(this.keys[i]);
            sb.append(" : ");
            sb.append(this.values[i]);
            sb.append('}');
        }
        sb.append(']');
        return sb.toString();
    }

    public Object get(Comparable comparable) {
        int iBinarySearch = Arrays.binarySearch(this.keys, comparable);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.values[iBinarySearch];
    }

    public SimpleSnapshotMap with(Comparable comparable, Object obj) {
        Comparable[] comparableArr = this.keys;
        Object[] objArr = this.values;
        int iBinarySearch = Arrays.binarySearch(comparableArr, comparable);
        if (iBinarySearch < 0) {
            int i = -iBinarySearch;
            int i2 = i - 1;
            Comparable[] comparableArr2 = (Comparable[]) Array.newInstance(comparableArr.getClass().getComponentType(), this.size + 1);
            Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.size + 1);
            System.arraycopy(comparableArr, 0, comparableArr2, 0, i2);
            comparableArr2[i2] = comparable;
            System.arraycopy(comparableArr, i2, comparableArr2, i, comparableArr.length - i2);
            System.arraycopy(objArr, 0, objArr2, 0, i2);
            objArr2[i2] = obj;
            System.arraycopy(objArr, i2, objArr2, i, objArr.length - i2);
            return new SimpleSnapshotMap(comparableArr2, objArr2);
        }
        if (Objects.equals(objArr[iBinarySearch], obj)) {
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[iBinarySearch] = obj;
        return new SimpleSnapshotMap(comparableArr, objArrCopyOf);
    }

    public static SimpleSnapshotMap empty() {
        return EMPTY;
    }
}
