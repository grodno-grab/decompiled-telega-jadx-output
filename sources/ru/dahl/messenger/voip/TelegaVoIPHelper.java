package ru.dahl.messenger.voip;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.Settings;
import android.text.Html;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import io.github.aakira.napier.Napier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.voip.VoIPHelper;
import org.telegram.ui.GroupCallActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.VoIPFragment;
import ru.dahl.messenger.Extra;
import ru.dahl.messenger.TelegaException;
import ru.dahl.messenger.calls.DahlCallManager;
import ru.dahl.messenger.calls.DahlCallRepository;
import ru.dahl.messenger.calls.DahlCallRepositoryKt;
import ru.dahl.messenger.calls.entity.CallData;
import ru.dahl.messenger.calls.entity.JoinLink;
import ru.dahl.messenger.data.repository.ParentControlRepository;
import ru.dahl.messenger.data.rest.ApiError;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.DahlChatsSettings;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.settings.SettingsRepository;
import ru.dahl.messenger.ui.components.SimpleBottomSheet;
import ru.dahl.messenger.utils.DahlUtils;
import ru.dahl.messenger.utils.ResultCompat;
import ru.dahl.messenger.utils.Tracker;
import ru.dahl.messenger.utils.Utils;
import ru.dahl.messenger.voip.GroupCallEntryPoint;

/* JADX INFO: compiled from: TelegaVoIPHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TelegaVoIPHelper {
    public static final String ERROR_CONVERSATION_ID = "ru.dahl.messenger.voip.TelegaVoIPHelper.ERROR_CONVERSATION_ID";
    public static final TelegaVoIPHelper INSTANCE = new TelegaVoIPHelper();
    private static int checkingMessageId;

    public static final void createCallLink(long j, Activity activity, AccountInstance accountInstance, GroupCallEntryPoint entryPoint) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(accountInstance, "accountInstance");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        createCallLink$default(j, activity, accountInstance, entryPoint, null, 16, null);
    }

    public static /* synthetic */ void getCheckingMessageId$annotations() {
    }

    private TelegaVoIPHelper() {
    }

    public static final int getCheckingMessageId() {
        return checkingMessageId;
    }

    public static final void setCheckingMessageId(int i) {
        checkingMessageId = i;
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.voip.TelegaVoIPHelper$showIncomingCall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TelegaVoIPHelper.kt */
    @DebugMetadata(c = "ru.dahl.messenger.voip.TelegaVoIPHelper$showIncomingCall$1", f = "TelegaVoIPHelper.kt", l = {128}, m = "invokeSuspend")
    static final class C08351 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $callId;
        final /* synthetic */ String $conversationId;
        final /* synthetic */ int $currentAccount;
        final /* synthetic */ boolean $isVideo;
        final /* synthetic */ long $opponentId;
        final /* synthetic */ long $time;
        int I$0;
        long J$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08351(int i, long j, String str, String str2, boolean z, long j2, Continuation<? super C08351> continuation) {
            super(2, continuation);
            this.$currentAccount = i;
            this.$time = j;
            this.$callId = str;
            this.$conversationId = str2;
            this.$isVideo = z;
            this.$opponentId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08351(this.$currentAccount, this.$time, this.$callId, this.$conversationId, this.$isVideo, this.$opponentId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x00f2  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 418
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.voip.TelegaVoIPHelper.C08351.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final void showIncomingCall(int i, String callId, String conversationId, long j, boolean z, long j2) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new C08351(i, j2, callId, conversationId, z, j, null), 3, null);
    }

    public static final void stopRinging(String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                TelegaVoIPHelper.stopRinging$lambda$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopRinging$lambda$1() {
        VoIPPreNotificationService.dismiss(ApplicationLoader.applicationContext, false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.isTelegaCall() && sharedInstance.getCallState() == 15) {
            sharedInstance.stopForeground(1);
            sharedInstance.stopSelf();
            VoIPFragment voIPFragment = VoIPFragment.getInstance();
            if (voIPFragment != null) {
                voIPFragment.onStateChanged(11);
            }
        }
    }

    public static final void startTelegaP2PCall(final Activity activity, final boolean z, final TLRPC.User user) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(user, "user");
        if (!ParentControlRepository.Companion.currentInstance().isUserApproved(user.id)) {
            checkingMessageId = 0;
            return;
        }
        FeatureManager featureManagerCurrentInstance = FeatureManager.Companion.currentInstance();
        if (z && !featureManagerCurrentInstance.isP2PCallsVideoEnabled()) {
            showVideoCallsUnavailable(activity, user);
            return;
        }
        if (!featureManagerCurrentInstance.isTelegaP2PCallsEnabled()) {
            checkingMessageId = 0;
            startTelegramCall(activity, z, user);
            return;
        }
        if (!DahlChatsSettings.isConfirmCall()) {
            long j = user.id;
            AccountInstance accountInstance = AccountInstance.getInstance(UserConfig.selectedAccount);
            Intrinsics.checkNotNullExpressionValue(accountInstance, "getInstance(...)");
            createP2pCall(j, activity, accountInstance, z);
            return;
        }
        TLRPC.UserFull userFull = MessagesController.getInstance(UserConfig.selectedAccount).getUserFull(user.id);
        if (userFull != null && userFull.phone_calls_private) {
            INSTANCE.showCallsForbidden(activity, UserConfig.selectedAccount, user.id);
            return;
        }
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(activity).setTitle(LocaleController.getString(z ? R.string.TelegaVideoCallAlert : R.string.TelegaCallAlert)).setPositiveButton(LocaleController.getString(R.string.Call), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda10
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i) {
                TelegaVoIPHelper.startTelegaP2PCall$lambda$2(user, activity, z, alertDialog, i);
            }
        }).setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
        if (safeLastFragment != null) {
            safeLastFragment.showDialog(negativeButton.create());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTelegaP2PCall$lambda$2(TLRPC.User user, Activity activity, boolean z, AlertDialog alertDialog, int i) {
        long j = user.id;
        AccountInstance accountInstance = AccountInstance.getInstance(UserConfig.selectedAccount);
        Intrinsics.checkNotNullExpressionValue(accountInstance, "getInstance(...)");
        createP2pCall(j, activity, accountInstance, z);
    }

    public static final void startTelegramCall(final Activity activity, final boolean z, final TLRPC.User user) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(user, "user");
        if (ParentControlRepository.Companion.currentInstance().isUserApproved(user.id)) {
            FeatureManager featureManagerCurrentInstance = FeatureManager.Companion.currentInstance();
            if (z && !featureManagerCurrentInstance.isP2PCallsVideoEnabled()) {
                showVideoCallsUnavailable(activity, user);
                return;
            }
            if (!featureManagerCurrentInstance.isTelegramCallFallbackEnabled()) {
                startTelegaP2PCall(activity, z, user);
                return;
            }
            final TLRPC.UserFull userFull = MessagesController.getInstance(UserConfig.selectedAccount).getUserFull(user.id);
            if (!DahlChatsSettings.isConfirmCall()) {
                VoIPHelper.startCall(user, z, userFull != null && userFull.video_calls_available, activity, userFull, AccountInstance.getInstance(UserConfig.selectedAccount));
                return;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(Theme.getColor(Theme.key_dialogTextBlack) & 16777215)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String name = ContactsController.formatName(user.first_name, user.last_name);
            Intrinsics.checkNotNullExpressionValue(name, "formatName(...)");
            AlertDialog.Builder negativeButton = new AlertDialog.Builder(activity).setTitle(LocaleController.getString(z ? R.string.VideoCall : R.string.Call)).setMessage(Html.fromHtml(LocaleController.formatString(R.string.CallConfirmationAlert, str, AndroidUtilities.escape(StringsKt.replace$default(name, "\n", "", false, 4, (Object) null))))).setPositiveButton(LocaleController.getString(R.string.Call), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda14
                @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                public final void onClick(AlertDialog alertDialog, int i) {
                    TelegaVoIPHelper.startTelegramCall$lambda$3(user, z, userFull, activity, alertDialog, i);
                }
            }).setNegativeButton(LocaleController.getString(R.string.Cancel), null);
            BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
            if (safeLastFragment != null) {
                safeLastFragment.showDialog(negativeButton.create());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTelegramCall$lambda$3(TLRPC.User user, boolean z, TLRPC.UserFull userFull, Activity activity, AlertDialog alertDialog, int i) {
        VoIPHelper.startCall(user, z, userFull != null && userFull.video_calls_available, activity, userFull, AccountInstance.getInstance(UserConfig.selectedAccount));
    }

    private final void startTelegramCall(long j, int i, boolean z) {
        LaunchActivity launchActivity;
        TLRPC.User user = MessagesController.getInstance(i).getUser(Long.valueOf(j));
        if (user == null || (launchActivity = LaunchActivity.instance) == null) {
            return;
        }
        TLRPC.UserFull userFull = MessagesController.getInstance(i).getUserFull(j);
        VoIPHelper.startCall(user, z, userFull != null && true == userFull.video_calls_available, launchActivity, userFull, AccountInstance.getInstance(UserConfig.selectedAccount));
    }

    public static final void createP2pCall(final long j, final Activity activity, final AccountInstance accountInstance, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(accountInstance, "accountInstance");
        if (!ParentControlRepository.Companion.getInstance(UserConfig.getInstance(accountInstance.getCurrentAccount()).clientUserId).isApproved(j)) {
            checkingMessageId = 0;
            return;
        }
        TelegaVoIPHelper telegaVoIPHelper = INSTANCE;
        if (!telegaVoIPHelper.isConnected(activity)) {
            checkingMessageId = 0;
            return;
        }
        TLRPC.UserFull userFull = accountInstance.getMessagesController().getUserFull(j);
        if (userFull != null && userFull.phone_calls_private) {
            telegaVoIPHelper.showCallsForbidden(activity, accountInstance.getCurrentAccount(), j);
        } else {
            final Function0 function0 = new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TelegaVoIPHelper.createP2pCall$lambda$8(activity, accountInstance, j, z);
                }
            };
            checkActiveCall(j, activity, accountInstance, new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TelegaVoIPHelper.createP2pCall$lambda$9(function0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createP2pCall$lambda$8(final Activity activity, final AccountInstance accountInstance, final long j, final boolean z) {
        final AlertDialog alertDialog = new AlertDialog(activity, 3);
        final long j2 = UserConfig.getInstance(accountInstance.getCurrentAccount()).clientUserId;
        final String strStartP2PCall = getCallManager().startP2PCall(j2, j, z, new Function1() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TelegaVoIPHelper.createP2pCall$lambda$8$lambda$5(alertDialog, z, activity, j, accountInstance, (String) obj);
            }
        }, new Function1() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TelegaVoIPHelper.createP2pCall$lambda$8$lambda$6(alertDialog, accountInstance, j, z, (Throwable) obj);
            }
        });
        alertDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                TelegaVoIPHelper.createP2pCall$lambda$8$lambda$7(j2, strStartP2PCall, dialogInterface);
            }
        });
        alertDialog.showDelayed(500L);
        return Unit.INSTANCE;
    }

    private static final void createP2pCall$lambda$8$startCall(AlertDialog alertDialog, boolean z, Activity activity, long j, AccountInstance accountInstance, String str) {
        checkingMessageId = 0;
        alertDialog.dismiss();
        String strBuildUrl$default = Utils.buildUrl$default(DahlCallRepositoryKt.TELEGA_CALL_LINK_PREFIX, null, MapsKt.mapOf(TuplesKt.to(DahlCallRepositoryKt.QUERY_CONVERSATION_ID, str), TuplesKt.to("video", Boolean.valueOf(z))), 2, null);
        startVoIPService$default(INSTANCE, activity, strBuildUrl$default, j, z, true, null, 32, null);
        SendMessagesHelper.getInstance(accountInstance.getCurrentAccount()).sendMessage(SendMessagesHelper.SendMessageParams.of(strBuildUrl$default, j));
    }

    private static final void createP2pCall$lambda$8$onError(AlertDialog alertDialog, AccountInstance accountInstance, long j, boolean z, Throwable th) {
        FileLog.e("Create p2p error", th);
        checkingMessageId = 0;
        alertDialog.dismiss();
        handleCallError(th, accountInstance.getCurrentAccount(), j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createP2pCall$lambda$8$lambda$5(AlertDialog alertDialog, boolean z, Activity activity, long j, AccountInstance accountInstance, String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        HashMap map = new HashMap();
        map.put(Tracker.CallsAnalyticsConstants.PARAM_CALL_STATUS, Tracker.CallsAnalyticsConstants.STATUS_COMPATIBLE);
        Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_CALL_FLOW_INITIATED, map);
        createP2pCall$lambda$8$startCall(alertDialog, z, activity, j, accountInstance, cid);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createP2pCall$lambda$8$lambda$6(AlertDialog alertDialog, AccountInstance accountInstance, long j, boolean z, Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        createP2pCall$lambda$8$onError(alertDialog, accountInstance, j, z, error);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createP2pCall$lambda$8$lambda$7(long j, String str, DialogInterface dialogInterface) {
        getCallManager().cancelCallRequest(j, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createP2pCall$lambda$9(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void createCallLink(long j, final Activity activity, AccountInstance accountInstance, GroupCallEntryPoint entryPoint, final Function1 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(accountInstance, "accountInstance");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!checkGroupCallsEnabled(activity, accountInstance.getCurrentAccount(), entryPoint)) {
            checkingMessageId = 0;
            callback.invoke(null);
            return;
        }
        final AlertDialog alertDialog = new AlertDialog(activity, 3);
        final long j2 = UserConfig.getInstance(accountInstance.getCurrentAccount()).clientUserId;
        final String strCreateLink = DahlCallRepository.Companion.getInstance(j2).createLink(j, j2, false, (entryPoint instanceof GroupCallEntryPoint.Attach) || (entryPoint instanceof GroupCallEntryPoint.CallLog), (16 & 16) != 0 ? false : false, new Function1() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TelegaVoIPHelper.createCallLink$lambda$10(alertDialog, activity, callback, (ResultCompat) obj);
            }
        });
        alertDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda28
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                TelegaVoIPHelper.createCallLink$lambda$11(j2, strCreateLink, dialogInterface);
            }
        });
        alertDialog.showDelayed(500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createCallLink$lambda$10(AlertDialog alertDialog, Activity activity, Function1 function1, ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        alertDialog.dismiss();
        JoinLink joinLink = (JoinLink) result.getOrNull();
        String link = joinLink != null ? joinLink.getLink() : null;
        if (link == null || StringsKt.isBlank(link)) {
            FileLog.e("Create call link error", result.exceptionOrNull());
            INSTANCE.showErrorBulletin(activity);
        }
        function1.invoke(link);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createCallLink$lambda$11(long j, String str, DialogInterface dialogInterface) {
        DahlCallRepository.Companion.getInstance(j).cancelRequest(str);
    }

    public static /* synthetic */ void createCallLink$default(long j, Activity activity, AccountInstance accountInstance, GroupCallEntryPoint groupCallEntryPoint, Set set, int i, Object obj) {
        if ((i & 16) != 0) {
            set = SetsKt.emptySet();
        }
        createCallLink(j, activity, accountInstance, groupCallEntryPoint, (Set<Long>) set);
    }

    public static final void createCallLink(final long j, final Activity activity, final AccountInstance accountInstance, final GroupCallEntryPoint entryPoint, final Set<Long> inviteUsers) {
        TLRPC.Chat chat;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(accountInstance, "accountInstance");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        Intrinsics.checkNotNullParameter(inviteUsers, "inviteUsers");
        if (!checkGroupCallsEnabled(activity, accountInstance.getCurrentAccount(), entryPoint)) {
            checkingMessageId = 0;
            return;
        }
        if (!INSTANCE.isConnected(activity)) {
            checkingMessageId = 0;
            return;
        }
        if (DialogObject.isChatDialog(j) && (chat = accountInstance.getMessagesController().getChat(Long.valueOf(-j))) != null && !ChatObject.canManageCalls(chat)) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).setTitle(LocaleController.getString(R.string.TelegaGroupCallsRestricted)).setPositiveButton(LocaleController.getString(R.string.IUnderstand), null).create();
            BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
            if (safeLastFragment != null) {
                safeLastFragment.showDialog(alertDialogCreate);
                return;
            }
            return;
        }
        final Function0 function0 = new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TelegaVoIPHelper.createCallLink$lambda$16(activity, accountInstance, entryPoint, j, inviteUsers);
            }
        };
        checkActiveCall(j, activity, accountInstance, new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TelegaVoIPHelper.createCallLink$lambda$17(function0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createCallLink$lambda$16(final Activity activity, final AccountInstance accountInstance, final GroupCallEntryPoint groupCallEntryPoint, final long j, final Set set) {
        boolean createNewCall;
        final AlertDialog alertDialog = new AlertDialog(activity, 3);
        final long j2 = UserConfig.getInstance(accountInstance.getCurrentAccount()).clientUserId;
        if (groupCallEntryPoint instanceof GroupCallEntryPoint.Attach) {
            createNewCall = true;
        } else {
            createNewCall = groupCallEntryPoint instanceof GroupCallEntryPoint.Link ? ((GroupCallEntryPoint.Link) groupCallEntryPoint).getCreateNewCall() : false;
        }
        final String strCreateLink = DahlCallRepository.Companion.getInstance(j2).createLink(j, j2, false, createNewCall, (16 & 16) != 0 ? false : false, new Function1() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TelegaVoIPHelper.createCallLink$lambda$16$lambda$14(alertDialog, activity, j, set, j2, accountInstance, groupCallEntryPoint, (ResultCompat) obj);
            }
        });
        alertDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda12
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                TelegaVoIPHelper.createCallLink$lambda$16$lambda$15(j2, strCreateLink, dialogInterface);
            }
        });
        alertDialog.showDelayed(500L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createCallLink$lambda$16$lambda$14(AlertDialog alertDialog, Activity activity, long j, Set set, long j2, AccountInstance accountInstance, GroupCallEntryPoint groupCallEntryPoint, ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        alertDialog.dismiss();
        HashMap map = new HashMap();
        map.put("source", groupCallEntryPoint.getTrackerSource());
        if (result.isSuccess()) {
            JoinLink joinLink = (JoinLink) result.getOrNull();
            String link = joinLink != null ? joinLink.getLink() : null;
            if (link == null || StringsKt.isBlank(link)) {
                INSTANCE.showErrorBulletin(activity);
            } else {
                String link2 = joinLink.getLink();
                INSTANCE.startVoIPService(activity, link2, j, false, !joinLink.isExisting(), set);
                getCallManager().joinLink(j2, link2, null, !joinLink.isExisting());
                if (!joinLink.isExisting()) {
                    SendMessagesHelper.getInstance(accountInstance.getCurrentAccount()).sendMessage(SendMessagesHelper.SendMessageParams.of(link2, j));
                }
            }
        } else {
            FileLog.e("Create call link error", result.exceptionOrNull());
            INSTANCE.showErrorBulletin(activity);
        }
        Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_GROUP_CALL_FLOW_INITIATED, map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createCallLink$lambda$16$lambda$15(long j, String str, DialogInterface dialogInterface) {
        DahlCallRepository.Companion.getInstance(j).cancelRequest(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createCallLink$lambda$17(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void declineCall(long j, String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        getCallManager().declineCall(j, link);
    }

    public static final void joinLink(final long j, final LaunchActivity activity, final AccountInstance accountInstance, String link, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(accountInstance, "accountInstance");
        Intrinsics.checkNotNullParameter(link, "link");
        if (!INSTANCE.isConnected(activity)) {
            checkingMessageId = 0;
            return;
        }
        final Uri uri = Uri.parse(link);
        String queryParameter = uri.getQueryParameter(DahlCallRepositoryKt.QUERY_CONVERSATION_ID);
        if (queryParameter != null && !StringsKt.isBlank(queryParameter)) {
            TLRPC.User user = accountInstance.getMessagesController().getUser(Long.valueOf(j));
            if (user == null) {
                checkingMessageId = 0;
                return;
            } else {
                startTelegaP2PCall(activity, Intrinsics.areEqual(uri.getQueryParameter("video"), "true"), user);
                return;
            }
        }
        if (!checkGroupCallsEnabled(activity, accountInstance.getCurrentAccount(), new GroupCallEntryPoint.Link(false, 1, null))) {
            checkingMessageId = 0;
            return;
        }
        Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_GROUP_CALL_JOIN_TAPPED);
        final Function0 function0 = new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TelegaVoIPHelper.joinLink$lambda$22(accountInstance, uri, z, activity, j);
            }
        };
        checkActiveCall(j, activity, accountInstance, new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TelegaVoIPHelper.joinLink$lambda$23(function0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit joinLink$lambda$22(final AccountInstance accountInstance, Uri uri, boolean z, final LaunchActivity launchActivity, final long j) {
        String str;
        List listSplit$default;
        final long j2 = UserConfig.getInstance(accountInstance.getCurrentAccount()).clientUserId;
        String path = uri.getPath();
        if (path == null || (listSplit$default = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.lastOrNull(listSplit$default)) == null) {
            str = "";
        }
        String queryParameter = uri.getQueryParameter("video");
        final boolean z2 = queryParameter != null ? Boolean.parseBoolean(queryParameter) : false;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (z) {
            ref$ObjectRef.element = new AlertDialog(launchActivity, 3);
        }
        final String strJoinCall = DahlCallRepository.Companion.getInstance(j2).joinCall(str, new Function2() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TelegaVoIPHelper.joinLink$lambda$22$lambda$19(ref$ObjectRef, launchActivity, j, z2, j2, (String) obj, (CallData) obj2);
            }
        }, new Function1() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TelegaVoIPHelper.joinLink$lambda$22$lambda$20(ref$ObjectRef, j, accountInstance, launchActivity, (ApiError) obj);
            }
        });
        AlertDialog alertDialog = (AlertDialog) ref$ObjectRef.element;
        if (alertDialog != null) {
            alertDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda24
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    TelegaVoIPHelper.joinLink$lambda$22$lambda$21(j2, strJoinCall, dialogInterface);
                }
            });
        }
        AlertDialog alertDialog2 = (AlertDialog) ref$ObjectRef.element;
        if (alertDialog2 == null) {
            return null;
        }
        alertDialog2.showDelayed(500L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit joinLink$lambda$22$lambda$19(Ref$ObjectRef ref$ObjectRef, LaunchActivity launchActivity, long j, boolean z, long j2, String url, CallData callData) {
        Intrinsics.checkNotNullParameter(url, "url");
        AlertDialog alertDialog = (AlertDialog) ref$ObjectRef.element;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        startVoIPService$default(INSTANCE, launchActivity, url, j, z, false, null, 32, null);
        getCallManager().joinLink(j2, url, callData, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit joinLink$lambda$22$lambda$20(Ref$ObjectRef ref$ObjectRef, long j, AccountInstance accountInstance, LaunchActivity launchActivity, ApiError apiError) {
        Intrinsics.checkNotNullParameter(apiError, "apiError");
        AlertDialog alertDialog = (AlertDialog) ref$ObjectRef.element;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        checkingMessageId = 0;
        if (apiError.getStatusCode() == 404) {
            showGroupCallEnded(j, accountInstance);
        } else {
            FileLog.e("Join call link error. " + apiError.getDisplayMessage());
            INSTANCE.showErrorBulletin(launchActivity);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void joinLink$lambda$22$lambda$21(long j, String str, DialogInterface dialogInterface) {
        DahlCallRepository.Companion.getInstance(j).cancelRequest(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit joinLink$lambda$23(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void joinCall(MessageObject message, long j, LaunchActivity activity, AccountInstance accountInstance) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(accountInstance, "accountInstance");
        if (!message.isTelegaCall() || LaunchActivity.instance == null) {
            checkingMessageId = 0;
            return;
        }
        if (!INSTANCE.isConnected(activity)) {
            checkingMessageId = 0;
            return;
        }
        TLRPC.Message message2 = message.messageOwner;
        checkingMessageId = message2.id;
        String message3 = message2.message;
        Intrinsics.checkNotNullExpressionValue(message3, "message");
        joinLink(j, activity, accountInstance, message3, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void startVoIPService$default(TelegaVoIPHelper telegaVoIPHelper, Context context, String str, long j, boolean z, boolean z2, Set set, int i, Object obj) {
        telegaVoIPHelper.startVoIPService(context, str, j, z, z2, (i & 32) != 0 ? SetsKt.emptySet() : set);
    }

    private final void startVoIPService(Context context, String str, long j, boolean z, boolean z2, Set<Long> set) {
        Intent intent = new Intent(context, (Class<?>) VoIPService.class);
        intent.putExtra("account", UserConfig.selectedAccount);
        intent.putExtra("video_call", z);
        intent.putExtra(VoIPService.ARG_TELEGA_LINK, str);
        if (j == 0 || DialogObject.isChatDialog(j)) {
            intent.putExtra("chat_id", -j);
        } else {
            intent.putExtra("user_id", j);
        }
        intent.putExtra(VoIPService.ARG_TELEGA_CALL_CREATOR, z2);
        if (!set.isEmpty()) {
            intent.putExtra("inviteUsers", CollectionsKt.toLongArray(set));
        }
        context.startService(intent);
    }

    public static final void showGroupCallEnded(final long j, final AccountInstance accountInstance) {
        Intrinsics.checkNotNullParameter(accountInstance, "accountInstance");
        checkingMessageId = 0;
        if (LaunchActivity.instance == null || !LaunchActivity.isActive) {
            return;
        }
        if (!DialogObject.isChatDialog(j)) {
            BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
            if (safeLastFragment != null) {
                BulletinFactory.of(safeLastFragment).createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.LinkIsNoActive)).show();
                return;
            }
            return;
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(LaunchActivity.instance).setTitle(LocaleController.getString(R.string.TelegaGroupCallEnded)).setPositiveButton(LocaleController.getString(R.string.Start), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda0
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i) {
                TelegaVoIPHelper.showGroupCallEnded$lambda$25(j, accountInstance, alertDialog, i);
            }
        }).setNegativeButton(LocaleController.getString(R.string.Cancel), null).create();
        BaseFragment lastFragment = LaunchActivity.getLastFragment();
        if (lastFragment != null) {
            lastFragment.showDialog(alertDialogCreate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showGroupCallEnded$lambda$25(long j, AccountInstance accountInstance, AlertDialog alertDialog, int i) {
        LaunchActivity instance = LaunchActivity.instance;
        Intrinsics.checkNotNullExpressionValue(instance, "instance");
        createCallLink$default(j, instance, accountInstance, new GroupCallEntryPoint.Link(true), null, 16, null);
    }

    private final void showErrorBulletin(Activity activity) {
        Drawable drawable = ResourcesCompat.getDrawable(activity.getResources(), R.drawable.close_fill_24, null);
        if (drawable != null) {
            drawable.setTint(Color.parseColor("#F66F6B"));
        }
        BulletinFactory.of(LaunchActivity.getLastFragment()).createSimpleBulletin(drawable, LocaleController.getString(R.string.ErrorOccurred)).show();
    }

    private final boolean isConnected(final Activity activity) {
        int i;
        int i2;
        if (ConnectionsManager.getInstance(UserConfig.selectedAccount).getConnectionState() == 3) {
            return true;
        }
        boolean z = Settings.System.getInt(activity.getContentResolver(), "airplane_mode_on", 0) != 0;
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        if (z) {
            i = R.string.VoipOfflineAirplaneTitle;
        } else {
            i = R.string.VoipOfflineTitle;
        }
        AlertDialog.Builder title = builder.setTitle(LocaleController.getString(i));
        if (z) {
            i2 = R.string.VoipGroupOfflineAirplane;
        } else {
            i2 = R.string.VoipGroupOffline;
        }
        AlertDialog.Builder positiveButton = title.setMessage(LocaleController.getString(i2)).setPositiveButton(LocaleController.getString(R.string.OK), null);
        if (z) {
            final Intent intent = new Intent("android.settings.AIRPLANE_MODE_SETTINGS");
            if (intent.resolveActivity(activity.getPackageManager()) != null) {
                positiveButton.setNeutralButton(LocaleController.getString(R.string.VoipOfflineOpenSettings), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda18
                    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                    public final void onClick(AlertDialog alertDialog, int i3) {
                        activity.startActivity(intent);
                    }
                });
            }
        }
        try {
            positiveButton.show();
        } catch (Exception e) {
            FileLog.e(e);
        }
        return false;
    }

    public static final void checkActiveCall(long j, Activity activity, AccountInstance accountInstance, final Function0 onComplete) {
        Intrinsics.checkNotNullParameter(accountInstance, "accountInstance");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (activity == null) {
            return;
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if ((DialogObject.isUserDialog(sharedInstance.getCallerId()) ? sharedInstance.getCallerId() : 0L) != (DialogObject.isUserDialog(j) ? j : 0L) || sharedInstance.getAccount() != accountInstance.getCurrentAccount()) {
                new AlertDialog.Builder(activity).setTitle(LocaleController.getString(sharedInstance.isTelegaCall() ? R.string.TelegaOngoingCall : R.string.TelegaOngoingCallTg)).setMessage(LocaleController.getString(R.string.TelegaOngoingCallAlert)).setPositiveButton(LocaleController.getString(R.string.TelegaCancelCall), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda15
                    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                    public final void onClick(AlertDialog alertDialog, int i) {
                        TelegaVoIPHelper.checkActiveCall$lambda$29(onComplete, alertDialog, i);
                    }
                }).setNegativeButton(LocaleController.getString(R.string.Cancel), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda16
                    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                    public final void onClick(AlertDialog alertDialog, int i) {
                        TelegaVoIPHelper.checkingMessageId = 0;
                    }
                }).show();
                return;
            }
            checkingMessageId = 0;
            if (DialogObject.isUserDialog(j) || !(activity instanceof LaunchActivity)) {
                activity.startActivity(new Intent(activity, (Class<?>) LaunchActivity.class).setAction(sharedInstance.privateCall != null ? "voip" : "voip_chat"));
                return;
            } else {
                GroupCallActivity.create((LaunchActivity) activity, AccountInstance.getInstance(UserConfig.selectedAccount), null, null, false, null);
                return;
            }
        }
        if (VoIPService.callIShouldHavePutIntoIntent == null) {
            onComplete.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkActiveCall$lambda$29(final Function0 function0, AlertDialog alertDialog, int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.hangUp(new Runnable() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda20
                @Override // java.lang.Runnable
                public final void run() {
                    TelegaVoIPHelper.checkActiveCall$lambda$29$lambda$27(function0);
                }
            });
        } else {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkActiveCall$lambda$29$lambda$27(Function0 function0) {
        VoIPHelper.lastCallTime = 0L;
        function0.invoke();
    }

    public static final boolean handleCallIntent(Intent intent, final LaunchActivity activity, final int i) {
        final Uri data;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!UserConfig.getInstance(i).isClientActivated() || (data = intent.getData()) == null) {
            return false;
        }
        String string = data.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!DahlCallRepositoryKt.getTelegaCallLinkRegex().matches(string)) {
            return false;
        }
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                TelegaVoIPHelper.handleCallIntent$lambda$31(activity, i, data);
            }
        }, 1000L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCallIntent$lambda$31(LaunchActivity launchActivity, int i, Uri uri) {
        AccountInstance accountInstance = AccountInstance.getInstance(i);
        Intrinsics.checkNotNullExpressionValue(accountInstance, "getInstance(...)");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        joinLink(0L, launchActivity, accountInstance, string, true);
    }

    public static final void handleCallError(final Throwable th, final int i, final long j, final boolean z) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                TelegaVoIPHelper.handleCallError$lambda$54(i, th, j, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCallError$lambda$54(final int i, Throwable th, final long j, final boolean z) {
        boolean zIsTelegramCallFallbackEnabled = FeatureManager.Companion.getInstance(UserConfig.getInstance(i).clientUserId).isTelegramCallFallbackEnabled();
        if (th instanceof TelegaException.UserNotFound) {
            final BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
            if (safeLastFragment != null) {
                HashMap map = new HashMap();
                map.put(Tracker.CallsAnalyticsConstants.PARAM_CALL_STATUS, Tracker.CallsAnalyticsConstants.STATUS_TELEGRAM_ONLY);
                Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_CALL_FLOW_INITIATED, map);
                HashMap map2 = new HashMap();
                map2.put(Tracker.CallsAnalyticsConstants.PARAM_DIALOG_TYPE, "invite");
                Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_CALL_DIALOG_SHOWN, map2);
                Context context = safeLastFragment.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                SimpleBottomSheet.show(context, safeLastFragment.getResourceProvider(), Integer.valueOf(R.drawable.logo_round), 80.0f, true, LocaleController.getString(R.string.TelegaInviteFriendForCalls), LocaleController.getString(R.string.TelegaInviteFriendForCallsInfo), LocaleController.getString(R.string.InviteToTelega), new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TelegaVoIPHelper.handleCallError$lambda$54$lambda$41$lambda$36(j, i, safeLastFragment);
                    }
                }, zIsTelegramCallFallbackEnabled ? LocaleController.getString(R.string.TelegaCallViaTelegram) : null, new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TelegaVoIPHelper.handleCallError$lambda$54$lambda$41$lambda$38(j, i, z);
                    }
                }, new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TelegaVoIPHelper.handleCallError$lambda$54$lambda$41$lambda$40();
                    }
                }).show();
                return;
            }
            return;
        }
        if ((th instanceof TelegaException.OldAppVersion) || (th instanceof TelegaException.CalleeUnreachable)) {
            final BaseFragment safeLastFragment2 = LaunchActivity.getSafeLastFragment();
            if (safeLastFragment2 != null) {
                HashMap map3 = new HashMap();
                map3.put(Tracker.CallsAnalyticsConstants.PARAM_CALL_STATUS, Tracker.CallsAnalyticsConstants.STATUS_NEEDS_UPDATE);
                Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_CALL_FLOW_INITIATED, map3);
                HashMap map4 = new HashMap();
                map4.put(Tracker.CallsAnalyticsConstants.PARAM_DIALOG_TYPE, Tracker.CallsAnalyticsConstants.DIALOG_TYPE_UPDATE);
                Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_CALL_DIALOG_SHOWN, map4);
                Context context2 = safeLastFragment2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                SimpleBottomSheet.show(context2, safeLastFragment2.getResourceProvider(), Integer.valueOf(R.drawable.download_outline_28), 52.0f, true, LocaleController.getString(R.string.TelegaAskToUpdateApp), LocaleController.getString(R.string.TelegaFailedToStartCallOldApp), LocaleController.getString(R.string.TelegaAskToUpdate), new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TelegaVoIPHelper.handleCallError$lambda$54$lambda$51$lambda$46(z, j, i, safeLastFragment2);
                    }
                }, zIsTelegramCallFallbackEnabled ? LocaleController.getString(R.string.TelegaCallViaTelegram) : null, new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TelegaVoIPHelper.handleCallError$lambda$54$lambda$51$lambda$48(j, i, z);
                    }
                }, new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TelegaVoIPHelper.handleCallError$lambda$54$lambda$51$lambda$50();
                    }
                });
                return;
            }
            return;
        }
        if (th instanceof TelegaException.RequestCanceled) {
            Napier.d$default(Napier.INSTANCE, "TelegaVoipHelper, request canceled.", null, null, 6, null);
            return;
        }
        if (zIsTelegramCallFallbackEnabled) {
            HashMap map5 = new HashMap();
            map5.put(Tracker.CallsAnalyticsConstants.PARAM_CALL_STATUS, Tracker.CallsAnalyticsConstants.STATUS_ERROR_FALLBACK);
            Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_CALL_FLOW_INITIATED, map5);
            INSTANCE.startTelegramCall(j, i, z);
            return;
        }
        BaseFragment safeLastFragment3 = LaunchActivity.getSafeLastFragment();
        if (safeLastFragment3 != null) {
            String strBuildUrl$default = Utils.buildUrl$default(DahlCallRepositoryKt.TELEGA_CALL_LINK_PREFIX, null, MapsKt.mapOf(TuplesKt.to(DahlCallRepositoryKt.QUERY_CONVERSATION_ID, ERROR_CONVERSATION_ID), TuplesKt.to("video", Boolean.valueOf(z))), 2, null);
            TelegaVoIPHelper telegaVoIPHelper = INSTANCE;
            Context context3 = safeLastFragment3.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            startVoIPService$default(telegaVoIPHelper, context3, strBuildUrl$default, j, z, true, null, 32, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleCallError$lambda$54$lambda$41$lambda$36(long j, int i, BaseFragment baseFragment) {
        SendMessagesHelper.getInstance(i).sendMessage(SendMessagesHelper.SendMessageParams.of(LocaleController.getString(R.string.TelegaCallAttemptMessage), j));
        HashMap map = new HashMap();
        map.put(Tracker.CallsAnalyticsConstants.PARAM_DIALOG_TYPE, "invite");
        map.put("action_type", Tracker.CallsAnalyticsConstants.ACTION_TYPE_INVITE_TELEGA);
        Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_DIALOG_ACTION_TAPPED, map);
        TLRPC.User user = MessagesController.getInstance(i).getUser(Long.valueOf(j));
        if (user != null) {
            String name = ContactsController.formatName(user.first_name, user.last_name);
            Intrinsics.checkNotNullExpressionValue(name, "formatName(...)");
            BulletinFactory.of(baseFragment).createSimpleBulletin(R.raw.forward, AndroidUtilities.replaceTags(LocaleController.formatString(R.string.TelegaInviteSent, AndroidUtilities.escape(StringsKt.replace$default(name, "\n", "", false, 4, (Object) null))))).hideAfterBottomSheet(false).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleCallError$lambda$54$lambda$41$lambda$38(long j, int i, boolean z) {
        HashMap map = new HashMap();
        map.put(Tracker.CallsAnalyticsConstants.PARAM_DIALOG_TYPE, "invite");
        map.put("action_type", Tracker.CallsAnalyticsConstants.ACTION_TYPE_CALL_TELEGRAM);
        Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_DIALOG_ACTION_TAPPED, map);
        INSTANCE.startTelegramCall(j, i, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleCallError$lambda$54$lambda$41$lambda$40() {
        HashMap map = new HashMap();
        map.put(Tracker.CallsAnalyticsConstants.PARAM_DIALOG_TYPE, "invite");
        Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_DIALOG_CLOSED, map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleCallError$lambda$54$lambda$51$lambda$46(boolean z, long j, int i, BaseFragment baseFragment) {
        SendMessagesHelper.getInstance(i).sendMessage(SendMessagesHelper.SendMessageParams.of(Utils.buildUrl$default(DahlCallRepositoryKt.TELEGA_CALL_LINK_PREFIX, null, MapsKt.mapOf(TuplesKt.to("video", Boolean.valueOf(z)), TuplesKt.to(DahlCallRepositoryKt.QUERY_CONVERSATION_ID, UUID.randomUUID().toString())), 2, null), j));
        HashMap map = new HashMap();
        map.put(Tracker.CallsAnalyticsConstants.PARAM_DIALOG_TYPE, Tracker.CallsAnalyticsConstants.DIALOG_TYPE_UPDATE);
        map.put("action_type", Tracker.CallsAnalyticsConstants.ACTION_TYPE_ASK_UPDATE);
        Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_DIALOG_ACTION_TAPPED, map);
        TLRPC.User user = MessagesController.getInstance(i).getUser(Long.valueOf(j));
        if (user != null) {
            String name = ContactsController.formatName(user.first_name, user.last_name);
            Intrinsics.checkNotNullExpressionValue(name, "formatName(...)");
            BulletinFactory.of(baseFragment).createSimpleBulletin(R.raw.forward, AndroidUtilities.replaceTags(LocaleController.formatString(R.string.TelegaCallsInviteInfo, AndroidUtilities.escape(StringsKt.replace$default(name, "\n", "", false, 4, (Object) null))))).hideAfterBottomSheet(false).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleCallError$lambda$54$lambda$51$lambda$48(long j, int i, boolean z) {
        HashMap map = new HashMap();
        map.put(Tracker.CallsAnalyticsConstants.PARAM_DIALOG_TYPE, Tracker.CallsAnalyticsConstants.DIALOG_TYPE_UPDATE);
        map.put("action_type", Tracker.CallsAnalyticsConstants.ACTION_TYPE_CALL_TELEGRAM);
        Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_DIALOG_ACTION_TAPPED, map);
        INSTANCE.startTelegramCall(j, i, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleCallError$lambda$54$lambda$51$lambda$50() {
        HashMap map = new HashMap();
        map.put(Tracker.CallsAnalyticsConstants.PARAM_DIALOG_TYPE, Tracker.CallsAnalyticsConstants.DIALOG_TYPE_UPDATE);
        Tracker.trackEvent(Tracker.CallsAnalyticsConstants.EVENT_DIALOG_CLOSED, map);
        return Unit.INSTANCE;
    }

    private final void showCallsForbidden(Context context, final int i, final long j) {
        checkingMessageId = 0;
        String name = DialogObject.getName(i, j);
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (FeatureManager.Companion.getInstance(UserConfig.getInstance(i).clientUserId).isTelegaGroupCallsEnabled()) {
            SimpleBottomSheet.show(context, null, (3608 & 4) != 0 ? null : Integer.valueOf(R.drawable.chain_outline_28), (3608 & 8) != 0 ? 40.0f : 0.0f, (3608 & 16) != 0 ? false : false, (3608 & 32) != 0 ? null : LocaleController.getString(R.string.CallForbiddenInviteLinkTitle), (3608 & 64) != 0 ? null : AndroidUtilities.replaceTags(LocaleController.formatString(R.string.CallForbiddenInviteLinkText, name)), (3608 & 128) != 0 ? null : LocaleController.getString(R.string.CallForbiddenInviteLinkButton), (3608 & 256) != 0 ? null : new Function0() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TelegaVoIPHelper.showCallsForbidden$lambda$57(i, j);
                }
            }, (3608 & 512) != 0 ? null : null, (3608 & 1024) != 0 ? null : null, (3608 & 2048) == 0 ? null : null);
            return;
        }
        AlertDialog.Builder positiveButton = new AlertDialog.Builder(context).setTitle(LocaleController.getString(R.string.TelegaNotConnected)).setMessage(AndroidUtilities.replaceTags(LocaleController.formatString(R.string.TelegaNotReceiveCalls, name))).setPositiveButton(LocaleController.getString(R.string.IUnderstand), null);
        BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
        if (safeLastFragment != null) {
            safeLastFragment.showDialog(positiveButton.create());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCallsForbidden$lambda$57(final int i, final long j) {
        DahlCallRepository.Companion.getInstance(UserConfig.getInstance(i).clientUserId).createLink(j, j, false, true, (16 & 16) != 0 ? false : false, new Function1() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TelegaVoIPHelper.showCallsForbidden$lambda$57$lambda$56(i, j, (ResultCompat) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCallsForbidden$lambda$57$lambda$56(int i, long j, ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        JoinLink joinLink = (JoinLink) result.getOrNull();
        String link = joinLink != null ? joinLink.getLink() : null;
        if (!TextUtils.isEmpty(link)) {
            SendMessagesHelper.getInstance(i).sendMessage(SendMessagesHelper.SendMessageParams.of(link, j));
        } else {
            BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
            if (safeLastFragment != null) {
                BulletinFactory.of(safeLastFragment).createErrorBulletin(LocaleController.getString(R.string.ErrorOccurred)).hideAfterBottomSheet(false).show();
            }
        }
        return Unit.INSTANCE;
    }

    public static final DahlCallManager getCallManager() {
        DahlCallManager.Companion companion = DahlCallManager.Companion;
        Context applicationContext = ApplicationLoader.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return companion.getInstance(applicationContext, Extra.CALLS_API_KEY, DahlSettings.INSTANCE.isTestBaseUrl() ? Extra.CALLS_TEST_BASE_URL : Extra.CALLS_BASE_URL, SharedConfig.getDevicePerformanceClass(), new AnonymousClass1(INSTANCE));
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.voip.TelegaVoIPHelper$getCallManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: TelegaVoIPHelper.kt */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        AnonymousClass1(Object obj) {
            super(1, obj, TelegaVoIPHelper.class, "sendCallLog", "sendCallLog(Lru/dahl/messenger/calls/DahlCallManager$LogEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((DahlCallManager.LogEvent) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(DahlCallManager.LogEvent p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((TelegaVoIPHelper) this.receiver).sendCallLog(p0);
        }
    }

    public static final void showVideoCallsUnavailable(final Activity activity, final TLRPC.User user) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(user, "user");
        checkingMessageId = 0;
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(activity).setTitle(LocaleController.getString(R.string.TelegaVideoCallsUnavailable)).setPositiveButton(LocaleController.getString(R.string.TelegaStartAudioCall), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda21
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i) {
                TelegaVoIPHelper.startTelegaP2PCall(activity, false, user);
            }
        }).setNegativeButton(LocaleController.getString(R.string.Close), null);
        BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
        if (safeLastFragment != null) {
            safeLastFragment.showDialog(negativeButton.create());
        }
    }

    public static final void showVideoCallUnavailableBulletin(boolean z, int i, FrameLayout container, boolean z2) {
        Intrinsics.checkNotNullParameter(container, "container");
        Napier.d$default(Napier.INSTANCE, "TelegaVoIPHelper, showVideoCallUnavailableBulletin", null, null, 6, null);
        SettingsRepository companion = SettingsRepository.Companion.getInstance(UserConfig.getInstance(i).clientUserId);
        if (!z) {
            if (companion.getBoolean("video_call_unavailable_shown_" + (z2 ? 1 : 0), false)) {
                return;
            }
        }
        companion.putBoolean("video_call_unavailable_shown_" + (z2 ? 1 : 0), true);
        BulletinFactory.of(container, null).createSimpleBulletin(ContextCompat.getDrawable(container.getContext(), R.drawable.warning_sign), LocaleController.getString(R.string.TelegaCallsVideoFeatureUnavailable)).show();
    }

    public static final boolean checkGroupCallsEnabled(Activity activity, int i, GroupCallEntryPoint entryPoint) {
        boolean zIsTelegaGroupCallChatEnabled;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        FeatureManager companion = FeatureManager.Companion.getInstance(UserConfig.getInstance(i).clientUserId);
        if (Intrinsics.areEqual(entryPoint, GroupCallEntryPoint.Attach.INSTANCE)) {
            zIsTelegaGroupCallChatEnabled = companion.isTelegaGroupCallAttachEnabled();
        } else {
            zIsTelegaGroupCallChatEnabled = Intrinsics.areEqual(entryPoint, GroupCallEntryPoint.Profile.INSTANCE) ? companion.isTelegaGroupCallChatEnabled() : companion.isTelegaGroupCallsEnabled();
        }
        if (!zIsTelegaGroupCallChatEnabled) {
            AlertDialog.Builder positiveButton = new AlertDialog.Builder(activity).setTitle(LocaleController.getString(R.string.TelegaGroupCallsUnavailable)).setMessage(LocaleController.getString(R.string.TelegaFeatureDisabled)).setPositiveButton(LocaleController.getString(R.string.IUnderstand), null);
            BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
            if (safeLastFragment != null) {
                safeLastFragment.showDialog(positiveButton.create());
            }
        }
        return zIsTelegaGroupCallChatEnabled;
    }

    public static /* synthetic */ void showTelegramVideoChatUnavailable$default(TLRPC.ChatFull chatFull, int i, Object obj) {
        if ((i & 1) != 0) {
            chatFull = null;
        }
        showTelegramVideoChatUnavailable(chatFull);
    }

    public static final void showTelegramVideoChatUnavailable(final TLRPC.ChatFull chatFull) {
        final BaseFragment safeLastFragment;
        final Context context;
        LaunchActivity launchActivity = LaunchActivity.instance;
        if (launchActivity == null || (safeLastFragment = LaunchActivity.getSafeLastFragment()) == null || !checkGroupCallsEnabled(launchActivity, safeLastFragment.getCurrentAccount(), GroupCallEntryPoint.CallLog.INSTANCE) || (context = safeLastFragment.getContext()) == null) {
            return;
        }
        AlertDialog.Builder title = new AlertDialog.Builder(context).setTitle(LocaleController.getString(R.string.VideoChatTelegramUnavailable));
        if (chatFull != null) {
            title.setMessage(LocaleController.getString(R.string.VideoChatTelegramUnavailableInfo)).setPositiveButton(LocaleController.getString(R.string.InviteToTelega), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.voip.TelegaVoIPHelper$$ExternalSyntheticLambda19
                @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                public final void onClick(AlertDialog alertDialog, int i) {
                    DahlUtils.showInviteToTelegaShareAlert$default(context, safeLastFragment, Tracker.InviteAnalyticsConstants.SOURCE_GROUP_CALL_UNAVAILABLE_MODAL, true, chatFull, null, 32, null);
                }
            }).setNegativeButton(LocaleController.getString(R.string.Close), null);
        } else {
            title.setPositiveButton(LocaleController.getString(R.string.IUnderstand), null);
        }
        safeLastFragment.showDialog(title.create());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        r0 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendCallLog(ru.dahl.messenger.calls.DahlCallManager.LogEvent r9) {
        /*
            r8 = this;
            r0 = 0
        L1:
            r1 = 4
            if (r0 >= r1) goto L1c
            org.telegram.messenger.UserConfig r1 = org.telegram.messenger.UserConfig.getInstance(r0)
            long r2 = r9.getSelfId()
            long r4 = r1.clientUserId
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L19
            boolean r1 = r1.isClientActivated()
            if (r1 == 0) goto L1c
            goto L1d
        L19:
            int r0 = r0 + 1
            goto L1
        L1c:
            r0 = -1
        L1d:
            if (r0 >= 0) goto L20
            return
        L20:
            org.telegram.tgnet.TLRPC$TL_help_saveAppLog r1 = new org.telegram.tgnet.TLRPC$TL_help_saveAppLog
            r1.<init>()
            org.telegram.tgnet.TLRPC$TL_inputAppEvent r2 = new org.telegram.tgnet.TLRPC$TL_inputAppEvent
            r2.<init>()
            org.telegram.tgnet.ConnectionsManager r3 = org.telegram.tgnet.ConnectionsManager.getInstance(r0)
            int r3 = r3.getCurrentTime()
            double r3 = (double) r3
            r2.time = r3
            java.lang.String r3 = r9.getType()
            r2.type = r3
            long r3 = r9.getSelfId()
            r2.peer = r3
            org.telegram.tgnet.TLRPC$TL_jsonObject r3 = new org.telegram.tgnet.TLRPC$TL_jsonObject
            r3.<init>()
            org.telegram.tgnet.TLRPC$TL_jsonObjectValue r4 = new org.telegram.tgnet.TLRPC$TL_jsonObjectValue
            r4.<init>()
            java.lang.String r5 = "call_id"
            r4.key = r5
            org.telegram.tgnet.TLRPC$TL_jsonString r5 = new org.telegram.tgnet.TLRPC$TL_jsonString
            r5.<init>()
            java.lang.String r6 = r9.getCallId()
            r5.value = r6
            r4.value = r5
            java.util.ArrayList r5 = r3.value
            r5.add(r4)
            org.telegram.tgnet.TLRPC$TL_jsonObjectValue r4 = new org.telegram.tgnet.TLRPC$TL_jsonObjectValue
            r4.<init>()
            java.lang.String r5 = "user_id"
            r4.key = r5
            org.telegram.tgnet.TLRPC$TL_jsonString r5 = new org.telegram.tgnet.TLRPC$TL_jsonString
            r5.<init>()
            long r6 = r9.getUserId()
            java.lang.String r9 = java.lang.String.valueOf(r6)
            r5.value = r9
            r4.value = r5
            java.util.ArrayList r9 = r3.value
            r9.add(r4)
            r2.data = r3
            java.util.ArrayList r9 = r1.events
            r9.add(r2)
            org.telegram.tgnet.ConnectionsManager r9 = org.telegram.tgnet.ConnectionsManager.getInstance(r0)
            ru.dahl.messenger.voip.TelegaVoIPHelper$sendCallLog$1 r0 = new ru.dahl.messenger.voip.TelegaVoIPHelper$sendCallLog$1
            r0.<init>()
            r9.sendRequest(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.voip.TelegaVoIPHelper.sendCallLog(ru.dahl.messenger.calls.DahlCallManager$LogEvent):void");
    }
}
