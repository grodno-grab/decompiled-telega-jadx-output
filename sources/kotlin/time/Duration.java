package kotlin.time;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.telegram.messenger.MediaController;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class Duration implements Comparable {
    private final long rawValue;
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m843constructorimpl(0);
    private static final long INFINITE = DurationKt.durationOfMillis(4611686018427387903L);
    private static final long NEG_INFINITE = DurationKt.durationOfMillis(-4611686018427387903L);

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Duration m841boximpl(long j) {
        return new Duration(j);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m844equalsimpl(long j, Object obj) {
        return (obj instanceof Duration) && j == ((Duration) obj).m867unboximpl();
    }

    /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
    private static final long m855getValueimpl(long j) {
        return j >> 1;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m856hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* JADX INFO: renamed from: isInMillis-impl, reason: not valid java name */
    private static final boolean m858isInMillisimpl(long j) {
        return (((int) j) & 1) == 1;
    }

    /* JADX INFO: renamed from: isInNanos-impl, reason: not valid java name */
    private static final boolean m859isInNanosimpl(long j) {
        return (((int) j) & 1) == 0;
    }

    /* JADX INFO: renamed from: isNegative-impl, reason: not valid java name */
    public static final boolean m861isNegativeimpl(long j) {
        return j < 0;
    }

    /* JADX INFO: renamed from: isPositive-impl, reason: not valid java name */
    public static final boolean m862isPositiveimpl(long j) {
        return j > 0;
    }

    public boolean equals(Object obj) {
        return m844equalsimpl(this.rawValue, obj);
    }

    public int hashCode() {
        return m856hashCodeimpl(this.rawValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m867unboximpl() {
        return this.rawValue;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return m866compareToLRDsOJo(((Duration) obj).m867unboximpl());
    }

    private /* synthetic */ Duration(long j) {
        this.rawValue = j;
    }

    /* JADX INFO: renamed from: getStorageUnit-impl, reason: not valid java name */
    private static final DurationUnit m854getStorageUnitimpl(long j) {
        return m859isInNanosimpl(j) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m843constructorimpl(long j) {
        if (DurationJvmKt.getDurationAssertionsEnabled()) {
            if (m859isInNanosimpl(j)) {
                long jM855getValueimpl = m855getValueimpl(j);
                if (-4611686018426999999L > jM855getValueimpl || jM855getValueimpl >= 4611686018427000000L) {
                    throw new AssertionError(m855getValueimpl(j) + " ns is out of nanoseconds range");
                }
            } else {
                long jM855getValueimpl2 = m855getValueimpl(j);
                if (-4611686018427387903L > jM855getValueimpl2 || jM855getValueimpl2 >= 4611686018427387904L) {
                    throw new AssertionError(m855getValueimpl(j) + " ms is out of milliseconds range");
                }
                long jM855getValueimpl3 = m855getValueimpl(j);
                if (-4611686018426L <= jM855getValueimpl3 && jM855getValueimpl3 < 4611686018427L) {
                    throw new AssertionError(m855getValueimpl(j) + " ms is denormalized");
                }
            }
        }
        return j;
    }

    /* JADX INFO: compiled from: Duration.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: unaryMinus-UwyO8pc, reason: not valid java name */
    public static final long m865unaryMinusUwyO8pc(long j) {
        return DurationKt.durationOf(-m855getValueimpl(j), ((int) j) & 1);
    }

    /* JADX INFO: renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m860isInfiniteimpl(long j) {
        return j == INFINITE || j == NEG_INFINITE;
    }

    /* JADX INFO: renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m857isFiniteimpl(long j) {
        return !m860isInfiniteimpl(j);
    }

    /* JADX INFO: renamed from: getAbsoluteValue-UwyO8pc, reason: not valid java name */
    public static final long m845getAbsoluteValueUwyO8pc(long j) {
        return m861isNegativeimpl(j) ? m865unaryMinusUwyO8pc(j) : j;
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public int m866compareToLRDsOJo(long j) {
        return m842compareToLRDsOJo(this.rawValue, j);
    }

    /* JADX INFO: renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public static int m842compareToLRDsOJo(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return Intrinsics.compare(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return m861isNegativeimpl(j) ? -i : i;
    }

    /* JADX INFO: renamed from: getHoursComponent-impl, reason: not valid java name */
    public static final int m846getHoursComponentimpl(long j) {
        if (m860isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m848getInWholeHoursimpl(j) % ((long) 24));
    }

    /* JADX INFO: renamed from: getMinutesComponent-impl, reason: not valid java name */
    public static final int m851getMinutesComponentimpl(long j) {
        if (m860isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m849getInWholeMinutesimpl(j) % ((long) 60));
    }

    /* JADX INFO: renamed from: getSecondsComponent-impl, reason: not valid java name */
    public static final int m853getSecondsComponentimpl(long j) {
        if (m860isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m850getInWholeSecondsimpl(j) % ((long) 60));
    }

    /* JADX INFO: renamed from: getNanosecondsComponent-impl, reason: not valid java name */
    public static final int m852getNanosecondsComponentimpl(long j) {
        long jM855getValueimpl;
        if (m860isInfiniteimpl(j)) {
            return 0;
        }
        if (m858isInMillisimpl(j)) {
            jM855getValueimpl = DurationKt.millisToNanos(m855getValueimpl(j) % ((long) 1000));
        } else {
            jM855getValueimpl = m855getValueimpl(j) % ((long) 1000000000);
        }
        return (int) jM855getValueimpl;
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m863toLongimpl(long j, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(m855getValueimpl(j), m854getStorageUnitimpl(j), unit);
    }

    /* JADX INFO: renamed from: getInWholeDays-impl, reason: not valid java name */
    public static final long m847getInWholeDaysimpl(long j) {
        return m863toLongimpl(j, DurationUnit.DAYS);
    }

    /* JADX INFO: renamed from: getInWholeHours-impl, reason: not valid java name */
    public static final long m848getInWholeHoursimpl(long j) {
        return m863toLongimpl(j, DurationUnit.HOURS);
    }

    /* JADX INFO: renamed from: getInWholeMinutes-impl, reason: not valid java name */
    public static final long m849getInWholeMinutesimpl(long j) {
        return m863toLongimpl(j, DurationUnit.MINUTES);
    }

    /* JADX INFO: renamed from: getInWholeSeconds-impl, reason: not valid java name */
    public static final long m850getInWholeSecondsimpl(long j) {
        return m863toLongimpl(j, DurationUnit.SECONDS);
    }

    public String toString() {
        return m864toStringimpl(this.rawValue);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m864toStringimpl(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == INFINITE) {
            return "Infinity";
        }
        if (j == NEG_INFINITE) {
            return "-Infinity";
        }
        boolean zM861isNegativeimpl = m861isNegativeimpl(j);
        StringBuilder sb = new StringBuilder();
        if (zM861isNegativeimpl) {
            sb.append('-');
        }
        long jM845getAbsoluteValueUwyO8pc = m845getAbsoluteValueUwyO8pc(j);
        long jM847getInWholeDaysimpl = m847getInWholeDaysimpl(jM845getAbsoluteValueUwyO8pc);
        int iM846getHoursComponentimpl = m846getHoursComponentimpl(jM845getAbsoluteValueUwyO8pc);
        int iM851getMinutesComponentimpl = m851getMinutesComponentimpl(jM845getAbsoluteValueUwyO8pc);
        int iM853getSecondsComponentimpl = m853getSecondsComponentimpl(jM845getAbsoluteValueUwyO8pc);
        int iM852getNanosecondsComponentimpl = m852getNanosecondsComponentimpl(jM845getAbsoluteValueUwyO8pc);
        int i = 0;
        boolean z = jM847getInWholeDaysimpl != 0;
        boolean z2 = iM846getHoursComponentimpl != 0;
        boolean z3 = iM851getMinutesComponentimpl != 0;
        boolean z4 = (iM853getSecondsComponentimpl == 0 && iM852getNanosecondsComponentimpl == 0) ? false : true;
        if (z) {
            sb.append(jM847getInWholeDaysimpl);
            sb.append('d');
            i = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM846getHoursComponentimpl);
            sb.append('h');
            i = i2;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM851getMinutesComponentimpl);
            sb.append('m');
            i = i3;
        }
        if (z4) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iM853getSecondsComponentimpl != 0 || z || z2 || z3) {
                m840appendFractionalimpl(j, sb, iM853getSecondsComponentimpl, iM852getNanosecondsComponentimpl, 9, "s", false);
            } else if (iM852getNanosecondsComponentimpl >= 1000000) {
                m840appendFractionalimpl(j, sb, iM852getNanosecondsComponentimpl / MediaController.VIDEO_BITRATE_480, iM852getNanosecondsComponentimpl % MediaController.VIDEO_BITRATE_480, 6, "ms", false);
            } else if (iM852getNanosecondsComponentimpl >= 1000) {
                m840appendFractionalimpl(j, sb, iM852getNanosecondsComponentimpl / 1000, iM852getNanosecondsComponentimpl % 1000, 3, "us", false);
            } else {
                sb.append(iM852getNanosecondsComponentimpl);
                sb.append("ns");
            }
            i = i4;
        }
        if (zM861isNegativeimpl && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: appendFractional-impl, reason: not valid java name */
    private static final void m840appendFractionalimpl(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strPadStart = StringsKt.padStart(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = strPadStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strPadStart.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (!z && i6 < 3) {
                sb.append((CharSequence) strPadStart, 0, i6);
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            } else {
                sb.append((CharSequence) strPadStart, 0, ((i4 + 3) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            }
        }
        sb.append(str);
    }
}
