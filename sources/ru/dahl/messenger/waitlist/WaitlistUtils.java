package ru.dahl.messenger.waitlist;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.KotlinVersion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.telegram.messenger.NotificationCenter;

/* JADX INFO: loaded from: classes5.dex */
public final class WaitlistUtils {
    public static final WaitlistUtils INSTANCE;
    private static final byte[] m1;
    private static final byte[] m2;
    private static final byte[] p1;
    private static final byte[] p2;

    /* JADX INFO: renamed from: ru.dahl.messenger.waitlist.WaitlistUtils$encrypt$1, reason: invalid class name */
    @DebugMetadata(c = "ru.dahl.messenger.waitlist.WaitlistUtils", f = "WaitlistUtils.kt", l = {38}, m = "encrypt")
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WaitlistUtils.this.encrypt(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.waitlist.WaitlistUtils$encrypt$2, reason: invalid class name */
    @DebugMetadata(c = "ru.dahl.messenger.waitlist.WaitlistUtils$encrypt$2", f = "WaitlistUtils.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ byte[] $aad;
        final /* synthetic */ byte[] $nonce;
        final /* synthetic */ byte[] $plaintext;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(byte[] bArr, byte[] bArr2, byte[] bArr3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$nonce = bArr;
            this.$aad = bArr2;
            this.$plaintext = bArr3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$nonce, this.$aad, this.$plaintext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$nonce.length != 12) {
                throw new IllegalArgumentException("Nonce length must be 12 bytes!");
            }
            byte[] bArrPrepare = WaitlistUtils.INSTANCE.prepare();
            try {
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, new SecretKeySpec(bArrPrepare, "AES"), new GCMParameterSpec(128, this.$nonce));
                cipher.updateAAD(this.$aad);
                return cipher.doFinal(this.$plaintext);
            } finally {
                ArraysKt.fill$default(bArrPrepare, (byte) 0, 0, 0, 6, (Object) null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        WaitlistUtils waitlistUtils = new WaitlistUtils();
        INSTANCE = waitlistUtils;
        p1 = new byte[]{waitlistUtils.getB(78), waitlistUtils.getB(151), waitlistUtils.getB(123), waitlistUtils.getB(148), waitlistUtils.getB(244), waitlistUtils.getB(188), waitlistUtils.getB(75), waitlistUtils.getB(94), waitlistUtils.getB(103), waitlistUtils.getB(148), waitlistUtils.getB(219), waitlistUtils.getB(213), waitlistUtils.getB(195), waitlistUtils.getB(119), waitlistUtils.getB(155), waitlistUtils.getB(228)};
        p2 = new byte[]{waitlistUtils.getB(206), waitlistUtils.getB(157), waitlistUtils.getB(KotlinVersion.MAX_COMPONENT_VALUE), waitlistUtils.getB(KotlinVersion.MAX_COMPONENT_VALUE), waitlistUtils.getB(115), waitlistUtils.getB(205), waitlistUtils.getB(183), waitlistUtils.getB(173), waitlistUtils.getB(215), waitlistUtils.getB(197), waitlistUtils.getB(91), waitlistUtils.getB(187), waitlistUtils.getB(94), waitlistUtils.getB(154), waitlistUtils.getB(127), waitlistUtils.getB(239)};
        m1 = new byte[]{waitlistUtils.getB(94), waitlistUtils.getB(63), waitlistUtils.getB(193), waitlistUtils.getB(130), waitlistUtils.getB(77), waitlistUtils.getB(113), waitlistUtils.getB(182), waitlistUtils.getB(42), waitlistUtils.getB(240), waitlistUtils.getB(25), waitlistUtils.getB(108), waitlistUtils.getB(213), waitlistUtils.getB(59), waitlistUtils.getB(NotificationCenter.walletPendingTransactionsChanged), waitlistUtils.getB(231), waitlistUtils.getB(71)};
        m2 = new byte[]{waitlistUtils.getB(41), waitlistUtils.getB(115), waitlistUtils.getB(172), waitlistUtils.getB(24), waitlistUtils.getB(229), waitlistUtils.getB(178), waitlistUtils.getB(247), waitlistUtils.getB(97), waitlistUtils.getB(157), waitlistUtils.getB(64), waitlistUtils.getB(35), waitlistUtils.getB(220), waitlistUtils.getB(138), waitlistUtils.getB(110), waitlistUtils.getB(31), waitlistUtils.getB(184)};
    }

    private WaitlistUtils() {
    }

    private final byte getB(int i) {
        return (byte) i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] prepare() {
        byte[] bArr = new byte[32];
        for (int i = 0; i < 16; i++) {
            bArr[i] = (byte) (p1[i] ^ m1[i]);
        }
        for (int i2 = 0; i2 < 16; i2++) {
            bArr[i2 + 16] = (byte) (p2[i2] ^ m2[i2]);
        }
        return bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object encrypt(byte[] r6, byte[] r7, byte[] r8, kotlin.coroutines.Continuation<? super byte[]> r9) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r9 instanceof ru.dahl.messenger.waitlist.WaitlistUtils.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            ru.dahl.messenger.waitlist.WaitlistUtils$encrypt$1 r0 = (ru.dahl.messenger.waitlist.WaitlistUtils.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.dahl.messenger.waitlist.WaitlistUtils$encrypt$1 r0 = new ru.dahl.messenger.waitlist.WaitlistUtils$encrypt$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r9)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.CoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getDefault()
            ru.dahl.messenger.waitlist.WaitlistUtils$encrypt$2 r2 = new ru.dahl.messenger.waitlist.WaitlistUtils$encrypt$2
            r4 = 0
            r2.<init>(r7, r8, r6, r4)
            r0.label = r3
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0)
            if (r9 != r1) goto L47
            return r1
        L47:
            java.lang.String r6 = "withContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.waitlist.WaitlistUtils.encrypt(byte[], byte[], byte[], kotlin.coroutines.Continuation):java.lang.Object");
    }
}
