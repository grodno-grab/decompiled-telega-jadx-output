package tech.kwik.core.util;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class InetTools {

    public enum IPversionOption {
        UseIPv4,
        UseIPv6,
        PreferIPv4,
        PreferIPv6
    }

    public static InetAddress lookupAddress(final String str, IPversionOption iPversionOption) throws UnknownHostException {
        if (str == null || PeerConnectionClient$$ExternalSyntheticBackport0.m(str)) {
            throw new IllegalArgumentException("hostname must be set");
        }
        if (iPversionOption == null) {
            iPversionOption = IPversionOption.PreferIPv4;
        }
        InetAddress[] allByName = InetAddress.getAllByName(str);
        int i = AnonymousClass1.$SwitchMap$tech$kwik$core$util$InetTools$IPversionOption[iPversionOption.ordinal()];
        if (i == 1) {
            return (InetAddress) Stream.of((Object[]) allByName).filter(new Predicate() { // from class: tech.kwik.core.util.InetTools$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return InetTools.isIPv4((InetAddress) obj);
                }
            }).findFirst().orElseThrow(new Supplier() { // from class: tech.kwik.core.util.InetTools$$ExternalSyntheticLambda1
                @Override // java.util.function.Supplier
                public final Object get() {
                    return InetTools.lambda$lookupAddress$0(str);
                }
            });
        }
        if (i == 2) {
            return (InetAddress) Stream.of((Object[]) allByName).filter(new Predicate() { // from class: tech.kwik.core.util.InetTools$$ExternalSyntheticLambda2
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return InetTools.isIPv6((InetAddress) obj);
                }
            }).findFirst().orElseThrow(new Supplier() { // from class: tech.kwik.core.util.InetTools$$ExternalSyntheticLambda3
                @Override // java.util.function.Supplier
                public final Object get() {
                    return InetTools.lambda$lookupAddress$1(str);
                }
            });
        }
        if (i == 3) {
            return (InetAddress) Stream.of((Object[]) allByName).sorted(new Comparator() { // from class: tech.kwik.core.util.InetTools$$ExternalSyntheticLambda4
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return InetTools.lambda$lookupAddress$2((InetAddress) obj, (InetAddress) obj2);
                }
            }).findFirst().orElseThrow(new Supplier() { // from class: tech.kwik.core.util.InetTools$$ExternalSyntheticLambda5
                @Override // java.util.function.Supplier
                public final Object get() {
                    return InetTools.lambda$lookupAddress$3(str);
                }
            });
        }
        if (i != 4) {
            return null;
        }
        return (InetAddress) Stream.of((Object[]) allByName).sorted(new Comparator() { // from class: tech.kwik.core.util.InetTools$$ExternalSyntheticLambda6
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return InetTools.lambda$lookupAddress$4((InetAddress) obj, (InetAddress) obj2);
            }
        }).findFirst().orElseThrow(new Supplier() { // from class: tech.kwik.core.util.InetTools$$ExternalSyntheticLambda7
            @Override // java.util.function.Supplier
            public final Object get() {
                return InetTools.lambda$lookupAddress$5(str);
            }
        });
    }

    /* JADX INFO: renamed from: tech.kwik.core.util.InetTools$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$tech$kwik$core$util$InetTools$IPversionOption;

        static {
            int[] iArr = new int[IPversionOption.values().length];
            $SwitchMap$tech$kwik$core$util$InetTools$IPversionOption = iArr;
            try {
                iArr[IPversionOption.UseIPv4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$tech$kwik$core$util$InetTools$IPversionOption[IPversionOption.UseIPv6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$tech$kwik$core$util$InetTools$IPversionOption[IPversionOption.PreferIPv4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$tech$kwik$core$util$InetTools$IPversionOption[IPversionOption.PreferIPv6.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ UnknownHostException lambda$lookupAddress$0(String str) {
        return new UnknownHostException("No IPv4 address found for " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ UnknownHostException lambda$lookupAddress$1(String str) {
        return new UnknownHostException("No IPv6 address found for " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$lookupAddress$2(InetAddress inetAddress, InetAddress inetAddress2) {
        if (isIPv4(inetAddress)) {
            return -1;
        }
        return isIPv6(inetAddress) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ UnknownHostException lambda$lookupAddress$3(String str) {
        return new UnknownHostException("No address found for " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$lookupAddress$4(InetAddress inetAddress, InetAddress inetAddress2) {
        if (isIPv6(inetAddress)) {
            return -1;
        }
        return isIPv4(inetAddress) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ UnknownHostException lambda$lookupAddress$5(String str) {
        return new UnknownHostException("No address found for " + str);
    }

    public static boolean isIPv4(InetAddress inetAddress) {
        return inetAddress instanceof Inet4Address;
    }

    public static boolean isIPv6(InetAddress inetAddress) {
        return inetAddress instanceof Inet6Address;
    }
}
