package ru.dahl.messenger.dc;

import io.github.aakira.napier.Napier;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.bridge.ITelegramBridge;
import ru.dahl.messenger.dc.DcEvent;

/* JADX INFO: compiled from: DCEventHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DcEventHandler {
    public static final DcEventHandler INSTANCE = new DcEventHandler();
    private static final CoroutineScope scope = CoroutineScopeKt.MainScope();

    private DcEventHandler() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ITelegramBridge getBridge() {
        return DahlInitializer.INSTANCE.getBridge();
    }

    public final void handleEvent(DcEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof DcEvent.UpdateVersion) {
            handleDcUpdateVersion((DcEvent.UpdateVersion) event);
        } else {
            if (!(event instanceof DcEvent.ForceSwitch)) {
                throw new NoWhenBranchMatchedException();
            }
            handleDcForceSwitch((DcEvent.ForceSwitch) event);
        }
    }

    private final void handleDcUpdateVersion(DcEvent.UpdateVersion updateVersion) {
        Napier.d$default(Napier.INSTANCE, "DC Event: dc_update_version - version=" + updateVersion.getDcVersion() + ", forceRelogin=" + updateVersion.getForceRelogin(), null, null, 6, null);
        int i = 1;
        try {
            if (getBridge().isTelegaMode(getBridge().getCurrentAccount())) {
                i = 2;
            }
        } catch (Exception e) {
            Napier.w$default(Napier.INSTANCE, "Failed to get current mode, assuming TELEGRAM", e, null, 4, null);
        }
        if (i == updateVersion.getDcVersion()) {
            Napier.d$default(Napier.INSTANCE, "DC Event: version already  " + updateVersion.getDcVersion() + ", ignoring", null, null, 6, null);
            return;
        }
        getBridge().clearLogInTokens();
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C08231(updateVersion, null), 3, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DcEventHandler$handleDcUpdateVersion$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DCEventHandler.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DcEventHandler$handleDcUpdateVersion$1", f = "DCEventHandler.kt", l = {50}, m = "invokeSuspend")
    static final class C08231 extends SuspendLambda implements Function2 {
        final /* synthetic */ DcEvent.UpdateVersion $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08231(DcEvent.UpdateVersion updateVersion, Continuation<? super C08231> continuation) {
            super(2, continuation);
            this.$event = updateVersion;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08231(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DCRepository dCRepository = DCRepository.INSTANCE;
                int dcVersion = this.$event.getDcVersion();
                this.label = 1;
                if (dCRepository.setDCVersion(dcVersion, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Napier napier = Napier.INSTANCE;
            Napier.d$default(napier, "DC Event: updated dc_version to " + this.$event.getDcVersion(), null, null, 6, null);
            if (this.$event.getForceRelogin()) {
                Napier.d$default(napier, "DC Event: force_relogin=true, performing soft logout for all accounts", null, null, 6, null);
                DcEventHandler.INSTANCE.performSoftLogoutForAllAccounts();
            }
            return Unit.INSTANCE;
        }
    }

    private final void handleDcForceSwitch(DcEvent.ForceSwitch forceSwitch) {
        Napier.d$default(Napier.INSTANCE, "DC Event: force switch", null, null, 6, null);
        getBridge().clearLogInTokens();
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(forceSwitch, null), 3, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DcEventHandler$handleDcForceSwitch$1, reason: invalid class name */
    /* JADX INFO: compiled from: DCEventHandler.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DcEventHandler$handleDcForceSwitch$1", f = "DCEventHandler.kt", l = {72}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ DcEvent.ForceSwitch $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DcEvent.ForceSwitch forceSwitch, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$event = forceSwitch;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DCRepository dCRepository = DCRepository.INSTANCE;
                this.label = 1;
                if (dCRepository.clearAll(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.$event.getForceReconnect()) {
                Napier.d$default(Napier.INSTANCE, "DC Event: force_reconnect=true, closing connections for all accounts", null, null, 6, null);
                DcEventHandler.INSTANCE.performSoftLogoutForAllAccounts();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performSoftLogoutForAllAccounts() {
        try {
            int maxAccountCount = getBridge().getMaxAccountCount();
            for (int i = 0; i < maxAccountCount; i++) {
                if (getBridge().isClientActivated(i)) {
                    getBridge().logout(i);
                }
            }
            Napier.d$default(Napier.INSTANCE, "DC Event: soft logout completed for all accounts", null, null, 6, null);
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "DC Event: error during soft logout", e, null, 4, null);
        }
    }
}
