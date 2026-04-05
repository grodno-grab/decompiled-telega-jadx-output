package ru.dahl.messenger.ui.waitlist;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.LaunchActivity;
import ru.dahl.messenger.utils.Tracker;
import ru.dahl.messenger.waitlist.WaitlistRepository;

/* JADX INFO: compiled from: WaitlistPushHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WaitlistPushHandler {
    public static final WaitlistPushHandler INSTANCE = new WaitlistPushHandler();
    private static final String KEY_NOTIFICATION_BODY = "body";
    private static final String KEY_NOTIFICATION_TITLE = "title";
    private static final int NOTIFICATION_ID = 6846295;

    private WaitlistPushHandler() {
    }

    public final void handlePush(Map<String, String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        boolean z = UserConfig.getActivatedAccountsCount() == 0 && !WaitlistRepository.isWasEverAuthorized();
        WaitlistRepository.setWaitlistPassed(true);
        if (z) {
            showNotification(data);
        }
        Tracker.trackEvent(Tracker.WaitlistConstants.EVENT_WAITLIST_INVITE_RECEIVED);
    }

    private final void showNotification(final Map<String, String> map) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.ui.waitlist.WaitlistPushHandler$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WaitlistPushHandler.showNotification$lambda$1(map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNotification$lambda$1(Map map) {
        Context context = ApplicationLoader.applicationContext;
        if (Build.VERSION.SDK_INT < 33 || context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(context);
            Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
            if (notificationManagerCompatFrom.areNotificationsEnabled()) {
                NotificationsController.checkOtherNotificationsChannel();
                Intent intent = new Intent(context, (Class<?>) LaunchActivity.class);
                intent.setFlags(268468224);
                PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 201326592);
                String string = (String) map.get(KEY_NOTIFICATION_TITLE);
                if (string == null) {
                    string = LocaleController.getString(R.string.TelegaWelcome);
                }
                String string2 = (String) map.get(KEY_NOTIFICATION_BODY);
                if (string2 == null) {
                    string2 = LocaleController.getString(R.string.TelegaWelcomeInfo);
                }
                Notification notificationBuild = new NotificationCompat.Builder(context, NotificationsController.OTHER_NOTIFICATIONS_CHANNEL).setSmallIcon(R.drawable.settings_telega).setContentTitle(string).setContentText(string2).setStyle(new NotificationCompat.BigTextStyle().bigText(string2).setBigContentTitle(string)).setAutoCancel(true).setContentIntent(activity).build();
                Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                notificationManagerCompatFrom.notify(NOTIFICATION_ID, notificationBuild);
            }
        }
    }
}
