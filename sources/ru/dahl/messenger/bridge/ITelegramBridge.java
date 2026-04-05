package ru.dahl.messenger.bridge;

import android.content.Context;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import ru.dahl.messenger.data.entity.AuthUser;
import ru.dahl.messenger.data.entity.MessageId;
import ru.dahl.messenger.data.entity.Position;
import ru.dahl.messenger.data.entity.PromoData;
import ru.dahl.messenger.remoteconfig.FeatureManager;

/* JADX INFO: compiled from: ITelegramBridge.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ITelegramBridge {
    void applySettingsChange(String str, Object obj, boolean z);

    void clearDismissedPromos();

    void clearLogInTokens();

    void clearPromo(String str, Position.Type type);

    Context getApplicationContext();

    AuthUser getAuthUser(long j);

    List<IDahlDialog> getChannels();

    int getCurrentAccount();

    long getCurrentUserId();

    int getDevicePerformanceClass();

    FeatureManager getFeatureManager();

    int getLastPromoPriority(Position.Type type);

    int getMaxAccountCount();

    Object getMessages(List<MessageId> list, Continuation<? super List<? extends IDahlMessage>> continuation);

    Map<String, PromoData> getPromo(Position.Type type);

    String getPushToken();

    String getPushType();

    <T> T getSetting(String str, T t);

    boolean isAppVisible();

    boolean isBot(long j);

    boolean isChannel(long j);

    boolean isChatDialog(long j);

    boolean isClientActivated(int i);

    boolean isGroup(long j);

    boolean isSupportUser(long j);

    boolean isTelegaMode(int i);

    boolean isTelegaMode(long j);

    boolean isUserDialog(long j);

    boolean isVpnEnabled();

    void joinToChannel(String str, Function1 function1);

    void leaveChat(long j);

    void loadBlockedPeers(long j, int i, int i2, Function1 function1, Function0 function0);

    void loadMessages(long j, int i, int i2, boolean z, int i3, int i4, int i5, int i6);

    void logDebug(String str);

    void logError(String str, Throwable th);

    void logWarn(String str);

    void logout(int i);

    void markDialogAsRead(long j, int i, int i2, int i3);

    void savePromo(Map<String, PromoData> map, Position.Type type);

    void setLastPromoPriority(Position.Type type, int i);

    void startBot(String str, String str2, Function1 function1);

    /* JADX INFO: compiled from: ITelegramBridge.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ void applySettingsChange$default(ITelegramBridge iTelegramBridge, String str, Object obj, boolean z, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: applySettingsChange");
            }
            if ((i & 4) != 0) {
                z = true;
            }
            iTelegramBridge.applySettingsChange(str, obj, z);
        }
    }
}
