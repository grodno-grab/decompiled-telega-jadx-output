package org.telegram.messenger.voip;

import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Vibrator;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.google.android.gms.cast.framework.media.internal.zzo$$ExternalSyntheticApiModelOutline2;
import com.google.android.search.verification.client.SearchActionVerificationClientService$$ExternalSyntheticApiModelOutline2;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.XiaomiUtilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone$PhoneCall;
import org.telegram.tgnet.tl.TL_phone$TL_phoneCallDiscarded;
import org.telegram.tgnet.tl.TL_phone$discardCall;
import org.telegram.tgnet.tl.TL_phone$receivedCall;
import org.telegram.ui.Components.PermissionRequest;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.VoIPFragment;
import org.telegram.ui.VoIPPermissionActivity;
import ru.dahl.messenger.data.repository.ParentControlRepository;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.utils.TelegaPushHandler;
import ru.dahl.messenger.voip.TelegaVoIPHelper;

/* JADX INFO: loaded from: classes4.dex */
public class VoIPPreNotificationService {
    public static State currentState;
    public static TL_phone$PhoneCall pendingCall;
    public static Intent pendingVoIP;
    private static MediaPlayer ringtonePlayer;
    private static final Object sync = new Object();
    private static Vibrator vibrator;

    public static final class State implements VoIPServiceState {
        private final TL_phone$PhoneCall call;
        private final int currentAccount;
        private boolean destroyed;
        private final boolean telegaCall;
        private final long userId;

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public TLRPC.GroupCall getGroupCall() {
            return null;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public ArrayList<TLRPC.GroupCallParticipant> getGroupParticipants() {
            return null;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public boolean isConference() {
            return false;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public boolean isOutgoing() {
            return false;
        }

        public State(int i, long j, TL_phone$PhoneCall tL_phone$PhoneCall, boolean z) {
            this.currentAccount = i;
            this.userId = j;
            this.call = tL_phone$PhoneCall;
            this.telegaCall = z;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public TLRPC.User getUser() {
            return MessagesController.getInstance(this.currentAccount).getUser(Long.valueOf(this.userId));
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public int getCallState() {
            return this.destroyed ? 11 : 15;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public TL_phone$PhoneCall getPrivateCall() {
            return this.call;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public boolean isCallingVideo() {
            TL_phone$PhoneCall tL_phone$PhoneCall = this.call;
            if (tL_phone$PhoneCall != null) {
                return tL_phone$PhoneCall.video;
            }
            return false;
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public void acceptIncomingCall() {
            VoIPPreNotificationService.answer(ApplicationLoader.applicationContext);
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public void declineIncomingCall() {
            VoIPPreNotificationService.decline(ApplicationLoader.applicationContext, 1);
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public void stopRinging() {
            VoIPPreNotificationService.stopRinging();
        }

        public void destroy() {
            if (this.destroyed) {
                return;
            }
            this.destroyed = true;
            if (VoIPFragment.getInstance() != null) {
                VoIPFragment.getInstance().onStateChanged(getCallState());
            }
        }

        @Override // org.telegram.messenger.voip.VoIPServiceState
        public boolean isTelegaCall() {
            return this.telegaCall;
        }
    }

    public static State getState() {
        return currentState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v8 */
    private static Notification makeNotification(Context context, int i, long j, long j2, boolean z, boolean z2) {
        String string;
        boolean z3;
        int i2;
        int i3;
        if (Build.VERSION.SDK_INT < 33) {
            return null;
        }
        TLRPC.User user = MessagesController.getInstance(i).getUser(Long.valueOf(j));
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (z2) {
            string = LocaleController.getString(z ? R.string.TelegaVideoCall : R.string.TelegaCall);
        } else {
            string = LocaleController.getString(z ? R.string.VoipInVideoCallBranding : R.string.VoipInCallBranding);
        }
        Intent action = new Intent(context, (Class<?>) LaunchActivity.class).setAction("voip");
        Notification.Builder contentIntent = new Notification.Builder(context).setContentTitle(string).setSmallIcon(R.drawable.ic_call).setContentIntent(PendingIntent.getActivity(context, 0, action, 301989888));
        SharedPreferences globalNotificationsSettings = MessagesController.getGlobalNotificationsSettings();
        int i4 = globalNotificationsSettings.getInt("calls_notification_channel", 0);
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("incoming_calls2" + i4);
        if (notificationChannel != null) {
            notificationManager.deleteNotificationChannel(notificationChannel.getId());
        }
        NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel("incoming_calls3" + i4);
        if (notificationChannel2 != null) {
            notificationManager.deleteNotificationChannel(notificationChannel2.getId());
        }
        NotificationChannel notificationChannel3 = notificationManager.getNotificationChannel("incoming_calls4" + i4);
        if (notificationChannel3 == null) {
            z3 = true;
        } else if (notificationChannel3.getImportance() < 4 || notificationChannel3.getSound() != null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("User messed up the notification channel; deleting it and creating a proper one");
            }
            notificationManager.deleteNotificationChannel("incoming_calls4" + i4);
            i4++;
            globalNotificationsSettings.edit().putInt("calls_notification_channel", i4).commit();
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setContentType(4).setLegacyStreamType(2).setUsage(2).build();
            SearchActionVerificationClientService$$ExternalSyntheticApiModelOutline2.m();
            NotificationChannel notificationChannelM = zzo$$ExternalSyntheticApiModelOutline2.m("incoming_calls4" + i4, LocaleController.getString(R.string.IncomingCallsSystemSetting), 4);
            try {
                notificationChannelM.setSound(null, audioAttributesBuild);
            } catch (Exception e) {
                FileLog.e(e);
            }
            notificationChannelM.setDescription(LocaleController.getString(R.string.IncomingCallsSystemSettingDescription));
            notificationChannelM.enableVibration(false);
            notificationChannelM.enableLights(false);
            notificationChannelM.setBypassDnd(true);
            try {
                notificationManager.createNotificationChannel(notificationChannelM);
            } catch (Exception e2) {
                FileLog.e(e2);
                return null;
            }
        }
        contentIntent.setChannelId("incoming_calls4" + i4);
        Intent intent = new Intent(context, (Class<?>) VoIPActionsReceiver.class);
        intent.setAction(context.getPackageName() + ".DECLINE_CALL");
        intent.putExtra(TelegaPushHandler.KEY_CALL_ID, j2);
        String string2 = LocaleController.getString(R.string.VoipDeclineCall);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 31) {
            SpannableString spannableString = new SpannableString(string2);
            i2 = 0;
            spannableString.setSpan(new ForegroundColorSpan(-769226), 0, spannableString.length(), 0);
        } else {
            i2 = 0;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i2, intent, 301989888);
        Intent intent2 = new Intent(context, (Class<?>) VoIPActionsReceiver.class);
        intent2.setAction(context.getPackageName() + ".ANSWER_CALL");
        intent2.putExtra(TelegaPushHandler.KEY_CALL_ID, j2);
        String string3 = LocaleController.getString(R.string.VoipAnswerCall);
        if (i5 < 31) {
            SpannableString spannableString2 = new SpannableString(string3);
            i3 = 0;
            spannableString2.setSpan(new ForegroundColorSpan(-16733696), 0, spannableString2.length(), 0);
        } else {
            i3 = 0;
        }
        PendingIntent activity = PendingIntent.getActivity(context, i3, new Intent(context, (Class<?>) LaunchActivity.class).setAction("voip_answer"), 301989888);
        contentIntent.setPriority(2);
        contentIntent.setShowWhen(i3);
        contentIntent.setColor(-13851168);
        contentIntent.setVibrate(new long[i3]);
        contentIntent.setCategory("call");
        contentIntent.setFullScreenIntent(PendingIntent.getActivity(context, i3, action, 33554432), true);
        if (user != null && !TextUtils.isEmpty(user.phone)) {
            contentIntent.addPerson("tel:" + user.phone);
        }
        Intent intent3 = new Intent(ApplicationLoader.applicationContext, (Class<?>) VoIPActionsReceiver.class);
        intent3.setAction(context.getPackageName() + ".HIDE_CALL");
        contentIntent.setDeleteIntent(PendingIntent.getBroadcast(ApplicationLoader.applicationContext, 0, intent3, 167772160));
        Bitmap roundAvatarBitmap = VoIPService.getRoundAvatarBitmap(context, i, user);
        String name = ContactsController.formatName(user);
        if (TextUtils.isEmpty(name)) {
            name = "___";
        }
        contentIntent.setStyle(Notification.CallStyle.forIncomingCall(VoIPGroupNotification$$ExternalSyntheticApiModelOutline7.m().setName(name).setIcon(Icon.createWithAdaptiveBitmap(roundAvatarBitmap)).build(), broadcast, activity));
        return contentIntent.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f3 A[Catch: all -> 0x002d, TryCatch #1 {all -> 0x002d, Exception -> 0x0080, blocks: (B:13:0x0027, B:15:0x002b, B:19:0x0030, B:21:0x0046, B:24:0x0052, B:26:0x0069, B:31:0x008a, B:39:0x00a8, B:44:0x00dc, B:46:0x00f3, B:51:0x0115, B:53:0x011b, B:58:0x0129, B:64:0x0140, B:65:0x014f, B:56:0x0123, B:47:0x0109, B:32:0x008f, B:34:0x0093, B:36:0x009d, B:38:0x00a3, B:29:0x0082, B:41:0x00d0, B:43:0x00d7, B:22:0x004c), top: B:72:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0109 A[Catch: all -> 0x002d, TryCatch #1 {all -> 0x002d, Exception -> 0x0080, blocks: (B:13:0x0027, B:15:0x002b, B:19:0x0030, B:21:0x0046, B:24:0x0052, B:26:0x0069, B:31:0x008a, B:39:0x00a8, B:44:0x00dc, B:46:0x00f3, B:51:0x0115, B:53:0x011b, B:58:0x0129, B:64:0x0140, B:65:0x014f, B:56:0x0123, B:47:0x0109, B:32:0x008f, B:34:0x0093, B:36:0x009d, B:38:0x00a3, B:29:0x0082, B:41:0x00d0, B:43:0x00d7, B:22:0x004c), top: B:72:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void startRinging(android.content.Context r11, int r12, long r13) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.voip.VoIPPreNotificationService.startRinging(android.content.Context, int, long):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startRinging$0(MediaPlayer mediaPlayer) {
        try {
            ringtonePlayer.start();
        } catch (Throwable th) {
            FileLog.e(th);
        }
    }

    public static void stopRinging() {
        synchronized (sync) {
            try {
                MediaPlayer mediaPlayer = ringtonePlayer;
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                    ringtonePlayer.release();
                    ringtonePlayer = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Vibrator vibrator2 = vibrator;
        if (vibrator2 != null) {
            vibrator2.cancel();
            vibrator = null;
        }
    }

    public static void show(final Context context, final Intent intent, final TL_phone$PhoneCall tL_phone$PhoneCall) {
        FileLog.d("VoIPPreNotification.show()");
        if (!FeatureManager.currentInstance().isTelegramCallFallbackEnabled()) {
            dismiss(context, false);
            FileLog.d("VoIPPreNotification.show(): Telegram calls are unavailable");
        }
        if (tL_phone$PhoneCall == null || intent == null) {
            dismiss(context, false);
            FileLog.d("VoIPPreNotification.show(): call or intent is null");
            return;
        }
        TL_phone$PhoneCall tL_phone$PhoneCall2 = pendingCall;
        if (tL_phone$PhoneCall2 == null || tL_phone$PhoneCall2.id != tL_phone$PhoneCall.id) {
            dismiss(context, false);
            pendingVoIP = intent;
            pendingCall = tL_phone$PhoneCall;
            final int intExtra = intent.getIntExtra("account", UserConfig.selectedAccount);
            final long longExtra = intent.getLongExtra("user_id", 0L);
            final boolean z = tL_phone$PhoneCall.video;
            if (!ParentControlRepository.getInstance(UserConfig.getInstance(intExtra).clientUserId).isApproved(longExtra)) {
                dismiss(context, false);
                FileLog.d("VoIPPreNotification.show(): the user is not in the whitelist");
            } else {
                currentState = new State(intExtra, longExtra, tL_phone$PhoneCall, false);
                acknowledge(context, intExtra, tL_phone$PhoneCall, new Runnable() { // from class: org.telegram.messenger.voip.VoIPPreNotificationService$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        VoIPPreNotificationService.lambda$show$1(intent, tL_phone$PhoneCall, context, intExtra, longExtra, z);
                    }
                }, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$show$1(Intent intent, TL_phone$PhoneCall tL_phone$PhoneCall, Context context, int i, long j, boolean z) {
        pendingVoIP = intent;
        pendingCall = tL_phone$PhoneCall;
        ((NotificationManager) context.getSystemService("notification")).notify(VoIPService.ID_INCOMING_CALL_PRENOTIFICATION, makeNotification(context, i, j, tL_phone$PhoneCall.id, z, false));
        startRinging(context, i, j);
    }

    private static void acknowledge(final Context context, int i, TL_phone$PhoneCall tL_phone$PhoneCall, final Runnable runnable, boolean z) {
        if (tL_phone$PhoneCall instanceof TL_phone$TL_phoneCallDiscarded) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.w("Call " + tL_phone$PhoneCall.id + " was discarded before the voip pre notification started, stopping");
            }
            pendingVoIP = null;
            pendingCall = null;
            State state = currentState;
            if (state != null) {
                state.destroy();
                return;
            }
            return;
        }
        if (XiaomiUtilities.isMIUI() && !XiaomiUtilities.isCustomPermissionGranted(XiaomiUtilities.OP_SHOW_WHEN_LOCKED) && ((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.e("MIUI: no permission to show when locked but the screen is locked. ¯\\_(ツ)_/¯");
            }
            pendingVoIP = null;
            pendingCall = null;
            State state2 = currentState;
            if (state2 != null) {
                state2.destroy();
                return;
            }
            return;
        }
        if (z) {
            if (runnable != null) {
                runnable.run();
            }
        } else {
            TL_phone$receivedCall tL_phone$receivedCall = new TL_phone$receivedCall();
            TLRPC.TL_inputPhoneCall tL_inputPhoneCall = new TLRPC.TL_inputPhoneCall();
            tL_phone$receivedCall.peer = tL_inputPhoneCall;
            tL_inputPhoneCall.id = tL_phone$PhoneCall.id;
            tL_inputPhoneCall.access_hash = tL_phone$PhoneCall.access_hash;
            ConnectionsManager.getInstance(i).sendRequest(tL_phone$receivedCall, new RequestDelegate() { // from class: org.telegram.messenger.voip.VoIPPreNotificationService$$ExternalSyntheticLambda5
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    VoIPPreNotificationService.lambda$acknowledge$3(context, runnable, tLObject, tL_error);
                }
            }, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$acknowledge$3(final Context context, final Runnable runnable, final TLObject tLObject, final TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.voip.VoIPPreNotificationService$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                VoIPPreNotificationService.lambda$acknowledge$2(tLObject, tL_error, context, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$acknowledge$2(TLObject tLObject, TLRPC.TL_error tL_error, Context context, Runnable runnable) {
        if (BuildVars.LOGS_ENABLED) {
            FileLog.w("(VoIPPreNotification) receivedCall response = " + tLObject);
        }
        if (tL_error == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (BuildVars.LOGS_ENABLED) {
            FileLog.e("error on receivedCall: " + tL_error);
        }
        pendingVoIP = null;
        pendingCall = null;
        State state = currentState;
        if (state != null) {
            state.destroy();
        }
        dismiss(context, false);
    }

    public static boolean open(Context context) {
        if (VoIPService.getSharedInstance() != null) {
            return true;
        }
        Intent intent = pendingVoIP;
        if (intent == null || pendingCall == null) {
            return false;
        }
        intent.getIntExtra("account", UserConfig.selectedAccount);
        pendingVoIP.putExtra("openFragment", true);
        pendingVoIP.putExtra("accept", false);
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(pendingVoIP);
        } else {
            context.startService(pendingVoIP);
        }
        pendingVoIP = null;
        dismiss(context, true);
        return true;
    }

    public static boolean isVideo() {
        Intent intent = pendingVoIP;
        return intent != null && intent.getBooleanExtra("video", false);
    }

    public static void answer(Context context) {
        FileLog.d("VoIPPreNotification.answer()");
        Intent intent = pendingVoIP;
        if (intent == null) {
            FileLog.d("VoIPPreNotification.answer(): pending intent is not found");
            return;
        }
        currentState = null;
        intent.getIntExtra("account", UserConfig.selectedAccount);
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().acceptIncomingCall();
        } else {
            pendingVoIP.putExtra("openFragment", true);
            if (!PermissionRequest.hasPermission("android.permission.RECORD_AUDIO") || (isVideo() && !PermissionRequest.hasPermission("android.permission.CAMERA"))) {
                try {
                    PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) VoIPPermissionActivity.class).addFlags(TLObject.FLAG_28), 1107296256).send();
                    return;
                } catch (Exception e) {
                    if (BuildVars.LOGS_ENABLED) {
                        FileLog.e("Error starting permission activity", e);
                        return;
                    }
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(pendingVoIP);
            } else {
                context.startService(pendingVoIP);
            }
            pendingVoIP = null;
        }
        dismiss(context, true);
    }

    public static void decline(Context context, int i) {
        FileLog.d("VoIPPreNotification.decline(" + i + ")");
        Intent intent = pendingVoIP;
        if (intent == null || pendingCall == null) {
            FileLog.d("VoIPPreNotification.decline(" + i + "): pending intent or call is not found");
            return;
        }
        final int intExtra = intent.getIntExtra("account", UserConfig.selectedAccount);
        String stringExtra = pendingVoIP.getStringExtra(VoIPService.ARG_TELEGA_LINK);
        if (!TextUtils.isEmpty(stringExtra)) {
            TelegaVoIPHelper.declineCall(UserConfig.getInstance(intExtra).clientUserId, stringExtra);
            dismiss(context, false);
            return;
        }
        TL_phone$discardCall tL_phone$discardCall = new TL_phone$discardCall();
        TLRPC.TL_inputPhoneCall tL_inputPhoneCall = new TLRPC.TL_inputPhoneCall();
        tL_phone$discardCall.peer = tL_inputPhoneCall;
        TL_phone$PhoneCall tL_phone$PhoneCall = pendingCall;
        tL_inputPhoneCall.access_hash = tL_phone$PhoneCall.access_hash;
        tL_inputPhoneCall.id = tL_phone$PhoneCall.id;
        tL_phone$discardCall.duration = 0;
        tL_phone$discardCall.connection_id = 0L;
        if (i == 2) {
            tL_phone$discardCall.reason = new TLRPC.TL_phoneCallDiscardReasonDisconnect();
        } else if (i == 3) {
            tL_phone$discardCall.reason = new TLRPC.TL_phoneCallDiscardReasonMissed();
        } else if (i == 4) {
            tL_phone$discardCall.reason = new TLRPC.TL_phoneCallDiscardReasonBusy();
        } else {
            tL_phone$discardCall.reason = new TLRPC.TL_phoneCallDiscardReasonHangup();
        }
        FileLog.e("discardCall " + tL_phone$discardCall.reason);
        ConnectionsManager.getInstance(intExtra).sendRequest(tL_phone$discardCall, new RequestDelegate() { // from class: org.telegram.messenger.voip.VoIPPreNotificationService$$ExternalSyntheticLambda4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                VoIPPreNotificationService.lambda$decline$4(intExtra, tLObject, tL_error);
            }
        }, 2);
        dismiss(context, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$decline$4(int i, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.e("(VoIPPreNotification) error on phone.discardCall: " + tL_error);
                return;
            }
            return;
        }
        if (tLObject instanceof TLRPC.TL_updates) {
            MessagesController.getInstance(i).processUpdates((TLRPC.TL_updates) tLObject, false);
        }
        if (BuildVars.LOGS_ENABLED) {
            FileLog.d("(VoIPPreNotification) phone.discardCall " + tLObject);
        }
    }

    public static void dismiss(Context context, boolean z) {
        FileLog.d("VoIPPreNotification.dismiss()");
        pendingVoIP = null;
        pendingCall = null;
        State state = currentState;
        if (state != null) {
            state.destroy();
        }
        ((NotificationManager) context.getSystemService("notification")).cancel(VoIPService.ID_INCOMING_CALL_PRENOTIFICATION);
        stopRinging();
        if (z) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            MessagesController.getInstance(i).ignoreSetOnline = false;
        }
    }

    public static void showForTelegaCall(final Context context, final Intent intent, final TL_phone$PhoneCall tL_phone$PhoneCall) {
        FileLog.d("VoIPPreNotification.showForTelegaCall()");
        boolean z = false;
        if (intent == null) {
            dismiss(context, false);
            FileLog.d("VoIPPreNotification.showForTelegaCall(): intent is null");
            return;
        }
        TL_phone$PhoneCall tL_phone$PhoneCall2 = pendingCall;
        if (tL_phone$PhoneCall2 == null || tL_phone$PhoneCall2.id != tL_phone$PhoneCall.id) {
            dismiss(context, false);
            pendingVoIP = intent;
            pendingCall = tL_phone$PhoneCall;
            final int intExtra = intent.getIntExtra("account", UserConfig.selectedAccount);
            final long longExtra = intent.getLongExtra("user_id", 0L);
            if (tL_phone$PhoneCall != null && tL_phone$PhoneCall.video) {
                z = true;
            }
            if (VoIPService.getSharedInstance() != null && (VoIPService.getSharedInstance().groupCall != null || VoIPService.getSharedInstance().privateCall != null)) {
                decline(context, 4);
                FileLog.d("VoIPPreNotification.showForTelegaCall(): has active call!");
            } else {
                currentState = new State(intExtra, longExtra, tL_phone$PhoneCall, true);
                final boolean z2 = z;
                acknowledge(context, intExtra, tL_phone$PhoneCall, new Runnable() { // from class: org.telegram.messenger.voip.VoIPPreNotificationService$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        VoIPPreNotificationService.lambda$showForTelegaCall$5(intent, tL_phone$PhoneCall, context, intExtra, longExtra, z2);
                    }
                }, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showForTelegaCall$5(Intent intent, TL_phone$PhoneCall tL_phone$PhoneCall, Context context, int i, long j, boolean z) {
        pendingVoIP = intent;
        pendingCall = tL_phone$PhoneCall;
        ((NotificationManager) context.getSystemService("notification")).notify(VoIPService.ID_INCOMING_CALL_PRENOTIFICATION, makeNotification(context, i, j, tL_phone$PhoneCall.id, z, true));
        startRinging(context, i, j);
    }
}
