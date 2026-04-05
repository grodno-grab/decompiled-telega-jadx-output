package ru.dahl.messenger.utils;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import j$.time.Instant;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.UserObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import ru.dahl.messenger.calls.DahlCallRepository;
import ru.dahl.messenger.dc.DcPushHandler;
import ru.dahl.messenger.events.EventsRepository;
import ru.dahl.messenger.ui.waitlist.WaitlistPushHandler;
import ru.dahl.messenger.utils.Tracker;
import ru.dahl.messenger.voip.TelegaVoIPHelper;

/* JADX INFO: compiled from: TelegaPushHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TelegaPushHandler {
    public static final TelegaPushHandler INSTANCE = new TelegaPushHandler();
    private static final String KEY_CALLEE_TOKEN = "callee_token";
    private static final String KEY_CALLER_ID = "caller_id";
    public static final String KEY_CALL_ID = "call_id";
    private static final String KEY_CHAT_ID = "chat_id";
    private static final String KEY_CONVERSATION_ID = "conversation_id";
    private static final String KEY_DISPLAY_NAME = "referred_user_display_name";
    private static final String KEY_IS_VIDEO = "is_video";
    private static final String KEY_NEED_RESET_CALL_FACTORY = "need_reset";
    private static final String KEY_PUSH_TYPE = "type";
    private static final String KEY_USER_ID = "referred_user_id";
    public static final String TAG = "TelegaPushHandler";
    private static final String TYPE_CALL_CANCELED = "call_canceled";
    private static final String TYPE_CALL_DECLINED = "call_declined";
    private static final String TYPE_CALL_STOP_RINGING = "call_stop_ringing";
    public static final String TYPE_DC_FORCE_SWITCH = "dc_force_switch";
    public static final String TYPE_DC_UPDATE_VERSION = "dc_update_version";
    public static final String TYPE_EVENTS_UPDATE = "event_update";
    private static final String TYPE_INCOMING_CALL = "incoming_call";
    public static final String TYPE_NEW_REF = "new_referral";
    public static final String TYPE_WAITLIST_INVITE = "invite";

    private TelegaPushHandler() {
    }

    public static final void process(final Map<String, String> data, final long j) {
        Intrinsics.checkNotNullParameter(data, "data");
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.utils.TelegaPushHandler$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TelegaPushHandler.process$lambda$1(data, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void process$lambda$1(final Map map, final long j) {
        if (BuildVars.LOGS_ENABLED) {
            FileLog.d("TelegaPushHandler PRE INIT APP");
        }
        ApplicationLoader.postInitApplication();
        if (BuildVars.LOGS_ENABLED) {
            FileLog.d("TelegaPushHandler POST INIT APP");
        }
        Utilities.stageQueue.postRunnable(new Runnable() { // from class: ru.dahl.messenger.utils.TelegaPushHandler$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TelegaPushHandler.process$lambda$1$lambda$0(map, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void process$lambda$1$lambda$0(Map map, long j) {
        if (BuildVars.LOGS_ENABLED) {
            FileLog.d("TelegaPushHandler START PROCESSING");
        }
        String str = (String) map.get("type");
        if (str != null) {
            switch (str.hashCode()) {
                case -1183699191:
                    if (str.equals("invite")) {
                        WaitlistPushHandler.INSTANCE.handlePush(map);
                    }
                    break;
                case -822844713:
                    if (str.equals(TYPE_INCOMING_CALL)) {
                        INSTANCE.processIncomingCallPush(map, j);
                    }
                    break;
                case -407365854:
                    if (str.equals(TYPE_DC_UPDATE_VERSION)) {
                        DcPushHandler.INSTANCE.handleDcUpdateVersion(map);
                    }
                    break;
                case -378567498:
                    if (str.equals(TYPE_CALL_STOP_RINGING)) {
                        INSTANCE.processStopRingingPush(map);
                    }
                    break;
                case 75498842:
                    if (str.equals(TYPE_CALL_CANCELED)) {
                        INSTANCE.processCallCanceled(map);
                    }
                    break;
                case 477691592:
                    if (str.equals(TYPE_DC_FORCE_SWITCH)) {
                        DcPushHandler.INSTANCE.handleDcForceSwitch(map);
                    }
                    break;
                case 766868719:
                    if (str.equals(TYPE_CALL_DECLINED)) {
                        INSTANCE.processCallDeclinedPush(map);
                    }
                    break;
                case 1113227790:
                    if (str.equals(TYPE_EVENTS_UPDATE)) {
                        INSTANCE.updateEvents();
                    }
                    break;
                case 1963382620:
                    if (str.equals(TYPE_NEW_REF)) {
                        INSTANCE.processNewRef(map);
                    }
                    break;
            }
        }
        if (BuildVars.LOGS_ENABLED) {
            FileLog.d("TelegaPushHandler END PROCESSING");
        }
    }

    private final void updateEvents() {
        EventsRepository.Companion.currentInstance().fetchEvents();
    }

    private final void processNewRef(Map<String, String> map) {
        Long longOrNull;
        String phone;
        String str = map.get(KEY_USER_ID);
        if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler referred_user_id is null!");
                return;
            }
            return;
        }
        long jLongValue = longOrNull.longValue();
        String string = map.get(KEY_DISPLAY_NAME);
        TLRPC.User user = AccountInstance.getInstance(UserConfig.selectedAccount).getMessagesController().getUser(longOrNull);
        Intent intent = new Intent(ApplicationLoader.applicationContext, (Class<?>) LaunchActivity.class);
        if (user != null) {
            string = UserObject.getUserName(user);
        } else if (string == null) {
            string = ApplicationLoader.applicationContext.getString(R.string.Contact);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        Intrinsics.checkNotNull(string);
        intent.setAction("com.tmessages.openchat" + Math.random() + "2147483647");
        intent.setFlags(67108864);
        intent.putExtra("userId", jLongValue);
        intent.putExtra("newRef", true);
        PendingIntent activity = PendingIntent.getActivity(ApplicationLoader.applicationContext, 0, intent, 1140850688);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(ApplicationLoader.applicationContext, NotificationsController.OTHER_NOTIFICATIONS_CHANNEL);
        builder.setContentTitle(string).setSmallIcon(R.drawable.settings_telega).setAutoCancel(true).setContentIntent(activity).setContentText(LocaleController.formatString(R.string.ContactJoinedTelega, string)).setShowWhen(false).setColor(-15618822);
        builder.setCategory("msg");
        if (user != null && (phone = user.phone) != null) {
            Intrinsics.checkNotNullExpressionValue(phone, "phone");
            if (phone.length() > 0) {
                builder.addPerson("tel:+" + user.phone);
            }
        }
        Object systemService = ApplicationLoader.applicationContext.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        int i = (int) jLongValue;
        try {
            if (MessagesController.getNotificationsSettings(UserConfig.selectedAccount).getBoolean("EnableContactJoined", false)) {
                notificationManager.notify(i, builder.build());
                HashMap map2 = new HashMap();
                map2.put("type", Tracker.InviteAnalyticsConstants.ACTION_TYPE_REFERRAL_SUCCESS);
                Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_PUSH_RECEIVED, map2);
            }
        } catch (Exception unused) {
        }
    }

    private final void processIncomingCallPush(Map<String, String> map, long j) {
        Long longOrNull;
        Long longOrNull2;
        int i;
        String str = map.get(KEY_CHAT_ID);
        if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler Incoming Call chat_id is null!");
                return;
            }
            return;
        }
        long jLongValue = longOrNull.longValue();
        String str2 = map.get(KEY_CALLER_ID);
        if (str2 == null || (longOrNull2 = StringsKt.toLongOrNull(str2)) == null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler Incoming Call caller_id is null!");
                return;
            }
            return;
        }
        long jLongValue2 = longOrNull2.longValue();
        String str3 = map.get(KEY_CONVERSATION_ID);
        if (str3 == null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler Incoming Call conversation_id is null!");
                return;
            }
            return;
        }
        String str4 = map.get(KEY_CALL_ID);
        if (str4 == null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler Incoming Call call_id is null!");
                return;
            }
            return;
        }
        String str5 = map.get(KEY_CALLEE_TOKEN);
        if (str5 == null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler Incoming Call callee_token is null!");
                return;
            }
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= 4) {
                break;
            }
            if (UserConfig.getInstance(i2).clientUserId != jLongValue) {
                i2++;
            } else if (UserConfig.getInstance(i2).isClientActivated()) {
                i = i2;
            } else if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler Incoming Call Account not activated!");
            }
        }
        i = -1;
        if (i < 0) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler Incoming Call Account not found!");
                return;
            }
            return;
        }
        if (Instant.now().isAfter(Instant.ofEpochMilli(((long) MessagesController.getInstance(i).callReceiveTimeout) + j))) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler Ignoring incoming Telega call because the timeout has been exceeded");
                return;
            }
            return;
        }
        if (BuildVars.LOGS_ENABLED) {
            FileLog.d("TelegaPushHandler Showing incoming call. " + str4);
        }
        long j2 = UserConfig.getInstance(i).clientUserId;
        DahlCallRepository.Companion.getInstance(j2).setToken(str5);
        String str6 = map.get(KEY_NEED_RESET_CALL_FACTORY);
        if (str6 != null && true == Boolean.parseBoolean(str6)) {
            TelegaVoIPHelper.getCallManager().setNeedReset(j2, true);
        }
        String str7 = map.get(KEY_IS_VIDEO);
        TelegaVoIPHelper.showIncomingCall(i, str4, str3, jLongValue2, str7 != null ? Boolean.parseBoolean(str7) : false, j);
    }

    private final void processStopRingingPush(Map<String, String> map) {
        String str = map.get(KEY_CALL_ID);
        if (str == null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler StopRinging call_id is null!");
                return;
            }
            return;
        }
        TelegaVoIPHelper.stopRinging(str);
    }

    private final void processCallDeclinedPush(Map<String, String> map) {
        String str = map.get(KEY_CALL_ID);
        if (str == null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler CallDeclined call_id is null!");
                return;
            }
            return;
        }
        TelegaVoIPHelper.getCallManager().onCallDeclined(str);
    }

    private final void processCallCanceled(Map<String, String> map) {
        String str = map.get(KEY_CALL_ID);
        if (str == null) {
            if (BuildVars.LOGS_ENABLED) {
                FileLog.d("TelegaPushHandler CallCancelled call_id is null!");
                return;
            }
            return;
        }
        TelegaVoIPHelper.stopRinging(str);
    }
}
