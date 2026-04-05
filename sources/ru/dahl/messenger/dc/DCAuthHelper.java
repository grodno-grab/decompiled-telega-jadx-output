package ru.dahl.messenger.dc;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Process;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.LaunchActivity;
import ru.dahl.messenger.dc.DCAuthHelper;

/* JADX INFO: compiled from: DCAuthHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DCAuthHelper {
    public static final Companion Companion = new Companion(null);
    private static final long FINAL_DELAY_MS = 500;
    public static final String KEY_RESTART_COUNT = "restart_count";
    public static final int LOAD_AND_APPLY_TIMEOUT_MS = 30000;
    private static final long POLL_INTERVAL_MS = 200;
    public static final String PREFS_NAME = "dc_config_prefs";
    private static final long TIMEOUT_MS = 8000;
    private Job authJob;
    private final int currentAccount;
    private final AtomicBoolean isDestroyed = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCAuthHelper$applyDcVersion$1, reason: invalid class name */
    /* JADX INFO: compiled from: DCAuthHelper.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCAuthHelper", f = "DCAuthHelper.kt", l = {306, 256}, m = "applyDcVersion")
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DCAuthHelper.this.applyDcVersion(0, null, null, false, this);
        }
    }

    public static final void handleDcConfigError(Context context) {
        Companion.handleDcConfigError(context);
    }

    public static final void resetRestartCount() {
        Companion.resetRestartCount();
    }

    public DCAuthHelper(int i) {
        this.currentAccount = i;
    }

    /* JADX INFO: compiled from: DCAuthHelper.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void handleDcConfigError(Context context) {
            if (context == null) {
                return;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(DCAuthHelper.PREFS_NAME, 0);
            if (sharedPreferences.getInt(DCAuthHelper.KEY_RESTART_COUNT, 0) == 0) {
                Intrinsics.checkNotNull(sharedPreferences);
                showRestartAlert(context, sharedPreferences);
            } else {
                showReinstallAlert(context);
            }
        }

        private final void showRestartAlert(final Context context, final SharedPreferences sharedPreferences) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(LocaleController.getString(org.telegram.messenger.R.string.ConnectionError));
            builder.setMessage(LocaleController.getString(org.telegram.messenger.R.string.ConnectionErrorInfo));
            builder.setPositiveButton(LocaleController.getString(org.telegram.messenger.R.string.Restart), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.dc.DCAuthHelper$Companion$$ExternalSyntheticLambda1
                @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                public final void onClick(AlertDialog alertDialog, int i) {
                    DCAuthHelper.Companion.showRestartAlert$lambda$0(sharedPreferences, context, alertDialog, i);
                }
            });
            builder.show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showRestartAlert$lambda$0(SharedPreferences sharedPreferences, Context context, AlertDialog alertDialog, int i) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new DCAuthHelper$Companion$showRestartAlert$1$1(sharedPreferences, context, null), 3, null);
        }

        private final void showReinstallAlert(final Context context) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(LocaleController.getString(org.telegram.messenger.R.string.CriticalConnectionError));
            builder.setPositiveButton(LocaleController.getString(org.telegram.messenger.R.string.Reinstall), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.dc.DCAuthHelper$Companion$$ExternalSyntheticLambda0
                @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                public final void onClick(AlertDialog alertDialog, int i) {
                    DCAuthHelper.Companion.showReinstallAlert$lambda$1(context, alertDialog, i);
                }
            });
            builder.show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void showReinstallAlert$lambda$1(Context context, AlertDialog alertDialog, int i) {
            DCAuthHelper.Companion.openAppInStore(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void restartApp(Context context) {
            FileLog.d("DCAuthHelper: Restarting app");
            Intent intent = new Intent(context, (Class<?>) LaunchActivity.class);
            intent.addFlags(67108864);
            intent.addFlags(TLObject.FLAG_28);
            intent.addFlags(32768);
            context.startActivity(intent);
            Process.killProcess(Process.myPid());
        }

        private final void openAppInStore(Context context) {
            String packageName = context.getPackageName();
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
            } catch (ActivityNotFoundException unused) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
            }
        }

        public final void resetRestartCount() {
            FileLog.d("DCAuthHelper: Restart count reset");
            Context context = ApplicationLoader.applicationContext;
            SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences(DCAuthHelper.PREFS_NAME, 0) : null;
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putInt(DCAuthHelper.KEY_RESTART_COUNT, 0);
                editorEdit.apply();
            }
        }
    }

    public static /* synthetic */ void initialize$default(DCAuthHelper dCAuthHelper, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        dCAuthHelper.initialize(function0);
    }

    public final void initialize(Function0 function0) {
        if (this.isDestroyed.get()) {
            FileLog.w("Auth: Helper already destroyed");
            return;
        }
        Job job = this.authJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.authJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C08151(function0, null), 3, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCAuthHelper$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DCAuthHelper.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCAuthHelper$initialize$1", f = "DCAuthHelper.kt", l = {130, 134, 140, 146, 153}, m = "invokeSuspend")
    static final class C08151 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0 $onComplete;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08151(Function0 function0, Continuation<? super C08151> continuation) {
            super(2, continuation);
            this.$onComplete = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DCAuthHelper.this.new C08151(this.$onComplete, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:84:0x0185 A[PHI: r15
          0x0185: PHI (r15v8 kotlin.jvm.functions.Function0) = (r15v12 kotlin.jvm.functions.Function0), (r15v35 kotlin.jvm.functions.Function0) binds: [B:83:0x0183, B:69:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 416
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.dc.DCAuthHelper.C08151.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void destroy() {
        this.isDestroyed.set(true);
        Job job = this.authJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.authJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|(2:4|(1:6)(1:8))(0)|7|9|(1:(1:(8:13|57|14|(1:48)|49|(3:51|(2:54|52)|61)|55|56)(2:18|19))(1:20))(2:21|(2:23|24)(5:25|(1:30)(1:29)|31|(1:33)|(1:35)(1:36)))|37|59|38|(2:40|(1:42))|45|(0)|49|(0)|55|56) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010f, code lost:
    
        r5 = r4;
        r4 = r3;
        r3 = r13;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object applyDcVersion(final int r17, final java.util.List<ru.dahl.messenger.dc.entity.Datacenter> r18, final ru.dahl.messenger.dc.entity.DcOptions r19, final boolean r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.dc.DCAuthHelper.applyDcVersion(int, java.util.List, ru.dahl.messenger.dc.entity.DcOptions, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object applyDcVersion$default(DCAuthHelper dCAuthHelper, int i, List list, ru.dahl.messenger.dc.entity.DcOptions dcOptions, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        if ((i2 & 4) != 0) {
            dcOptions = null;
        }
        ru.dahl.messenger.dc.entity.DcOptions dcOptions2 = dcOptions;
        if ((i2 & 8) != 0) {
            z = false;
        }
        return dCAuthHelper.applyDcVersion(i, list2, dcOptions2, z, continuation);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCAuthHelper$applyDcVersion$2, reason: invalid class name */
    /* JADX INFO: compiled from: DCAuthHelper.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCAuthHelper$applyDcVersion$2", f = "DCAuthHelper.kt", l = {259, 285}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $dcVersion;
        final /* synthetic */ Set<Integer> $failedAccounts;
        final /* synthetic */ Set<Integer> $updatedAccounts;
        int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Set<Integer> set, Set<Integer> set2, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$updatedAccounts = set;
            this.$failedAccounts = set2;
            this.$dcVersion = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$updatedAccounts, this.$failedAccounts, this.$dcVersion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0032 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00a6  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0030 -> B:14:0x0033). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L22
                if (r1 == r4) goto L1c
                if (r1 != r2) goto L14
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lb6
            L14:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1c:
                int r1 = r10.I$0
                kotlin.ResultKt.throwOnFailure(r11)
                goto L33
            L22:
                kotlin.ResultKt.throwOnFailure(r11)
                r1 = r3
            L26:
                r10.I$0 = r1
                r10.label = r4
                r5 = 200(0xc8, double:9.9E-322)
                java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r5, r10)
                if (r11 != r0) goto L33
                return r0
            L33:
                int r1 = r1 + r4
                java.util.Set<java.lang.Integer> r11 = r10.$updatedAccounts
                java.util.Iterator r11 = r11.iterator()
                r6 = r3
                r5 = r4
            L3c:
                boolean r7 = r11.hasNext()
                if (r7 == 0) goto L6e
                java.lang.Object r7 = r11.next()
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                java.util.Set<java.lang.Integer> r8 = r10.$failedAccounts
                java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
                boolean r8 = r8.contains(r9)
                if (r8 == 0) goto L59
                goto L3c
            L59:
                org.telegram.tgnet.ConnectionsManager r7 = org.telegram.tgnet.ConnectionsManager.getInstance(r7)
                int r7 = r7.getDcVersion()
                int r8 = r10.$dcVersion
                if (r7 != r8) goto L6c
                int r7 = r6 + 1
                kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
                r6 = r7
                goto L3c
            L6c:
                r5 = r3
                goto L3c
            L6e:
                java.util.Set<java.lang.Integer> r11 = r10.$updatedAccounts
                int r11 = r11.size()
                java.util.Set<java.lang.Integer> r7 = r10.$failedAccounts
                int r7 = r7.size()
                int r11 = r11 - r7
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                java.lang.String r8 = "Auth: Polling iteration "
                r7.append(r8)
                r7.append(r1)
                java.lang.String r8 = ": "
                r7.append(r8)
                r7.append(r6)
                java.lang.String r6 = "/"
                r7.append(r6)
                r7.append(r11)
                java.lang.String r11 = " accounts updated"
                r7.append(r11)
                java.lang.String r11 = r7.toString()
                org.telegram.messenger.FileLog.d(r11)
                if (r5 == 0) goto L26
                java.lang.String r11 = "Auth: All accounts updated successfully"
                org.telegram.messenger.FileLog.d(r11)
                r10.label = r2
                r1 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r1, r10)
                if (r11 != r0) goto Lb6
                return r0
            Lb6:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.dc.DCAuthHelper.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
