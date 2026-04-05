package tech.kwik.core.frame;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes5.dex */
public class Range {
    private final long from;
    private final long to;

    public Range(long j, long j2) {
        if (j > j2) {
            throw new IllegalArgumentException();
        }
        this.from = j;
        this.to = j2;
    }

    public Range(long j) {
        this.from = j;
        this.to = j;
    }

    public static boolean validRangeList(List list) {
        Iterator it = list.iterator();
        long j = Long.MAX_VALUE;
        while (it.hasNext()) {
            Range range = (Range) it.next();
            if (range.to >= j - 1) {
                return false;
            }
            j = range.from;
        }
        return true;
    }

    public boolean canBeExtendedWith(long j) {
        return j == this.from - 1 || j == this.to + 1;
    }

    public boolean contains(long j) {
        return j >= this.from && j <= this.to;
    }

    public Range extendWith(long j) {
        long j2 = this.to;
        if (j == j2 + 1) {
            return new Range(this.from, j2 + 1);
        }
        long j3 = this.from;
        if (j == j3 - 1) {
            return new Range(j3 - 1, j2);
        }
        throw new IllegalArgumentException("Range cannot be extended with that number " + j);
    }

    public Range extendWith(long j, Range range) {
        long j2 = range.to;
        if (j == j2 + 1 && this.from - 1 == j) {
            return new Range(range.from, this.to);
        }
        if (this.to + 1 == j && j == range.from - 1) {
            return new Range(this.from, j2);
        }
        throw new IllegalArgumentException();
    }

    public Range subtract(Range range) {
        if (equals(range)) {
            throw new IllegalArgumentException();
        }
        if (properlyContains(range)) {
            throw new IllegalArgumentException();
        }
        if (range.properlyContains(this)) {
            throw new IllegalArgumentException();
        }
        long j = this.from;
        long j2 = range.to;
        if (j <= j2) {
            long j3 = this.to;
            long j4 = range.from;
            if (j3 >= j4) {
                if (j < j4 && j3 == j2) {
                    return new Range(j, j4 - 1);
                }
                if (j > j4 && j3 > j2) {
                    return new Range(j2 + 1, j3);
                }
                if (j == j4 && j3 > j2) {
                    return new Range(j2 + 1, j3);
                }
                if (j < j4 && j3 < j2) {
                    return new Range(j, j4 - 1);
                }
                throw new IllegalStateException();
            }
        }
        return this;
    }

    public static boolean extendRangeList(List list, long j) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            Range range = (Range) it.next();
            if (range.contains(j)) {
                return false;
            }
            if (range.canBeExtendedWith(j)) {
                Range range2 = it.hasNext() ? (Range) it.next() : null;
                if (range2 != null && range2.canBeExtendedWith(j)) {
                    list.set(i, ((Range) list.get(i)).extendWith(j, range2));
                    list.remove(i + 1);
                    return true;
                }
                list.set(i, ((Range) list.get(i)).extendWith(j));
                return true;
            }
            if (range.to < j) {
                list.add(i, new Range(j));
                return true;
            }
            i++;
        }
        list.add(i, new Range(j));
        return true;
    }

    public boolean greaterThan(Range range) {
        return this.from > range.to;
    }

    public boolean lessThan(Range range) {
        return this.to < range.from;
    }

    public boolean contains(Range range) {
        return this.from <= range.from && this.to >= range.to;
    }

    public boolean properlyContains(Range range) {
        return this.from < range.from && this.to > range.to;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Range)) {
            return false;
        }
        Range range = (Range) obj;
        return Long.valueOf(this.from).equals(Long.valueOf(range.from)) && Long.valueOf(this.to).equals(Long.valueOf(range.to));
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.from), Long.valueOf(this.to));
    }

    public String toString() {
        return "[" + this.to + ".." + this.from + "]";
    }

    public int size() {
        return (int) ((this.to - this.from) + 1);
    }

    public long getLargest() {
        return this.to;
    }

    public long getSmallest() {
        return this.from;
    }

    public Stream stream() {
        return Stream.generate(new StreamElementGenerator()).limit(size());
    }

    private class StreamElementGenerator implements Supplier {
        private long next;

        private StreamElementGenerator() {
            this.next = Range.this.to;
        }

        @Override // java.util.function.Supplier
        public Long get() {
            long j = this.next;
            this.next = j - 1;
            return Long.valueOf(j);
        }
    }
}
