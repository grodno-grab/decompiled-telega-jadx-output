package ru.dahl.messenger.bridge;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.AuthTokensHelper;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.UserObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import ru.dahl.messenger.data.entity.AuthUser;
import ru.dahl.messenger.data.entity.MessageId;
import ru.dahl.messenger.data.entity.Position;
import ru.dahl.messenger.data.entity.PromoData;
import ru.dahl.messenger.data.repository.UserRepository;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.SettingsRepository;
import ru.dahl.messenger.utils.Json;
import ru.dahl.messenger.utils.ResultCompat;

/* JADX INFO: compiled from: TelegramBridge.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TelegramBridge implements ITelegramBridge {
    public static final TelegramBridge INSTANCE = new TelegramBridge();

    /* JADX INFO: renamed from: ru.dahl.messenger.bridge.TelegramBridge$getMessages$1, reason: invalid class name */
    /* JADX INFO: compiled from: TelegramBridge.kt */
    @DebugMetadata(c = "ru.dahl.messenger.bridge.TelegramBridge", f = "TelegramBridge.kt", l = {NotificationCenter.smsJobStatusUpdate}, m = "getMessages")
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TelegramBridge.this.getMessages(null, this);
        }
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public int getMaxAccountCount() {
        return 4;
    }

    private TelegramBridge() {
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public Context getApplicationContext() {
        Context applicationContext = ApplicationLoader.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return applicationContext;
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public long getCurrentUserId() {
        return UserConfig.getInstance(UserConfig.selectedAccount).clientUserId;
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public FeatureManager getFeatureManager() {
        return FeatureManager.Companion.currentInstance();
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void startBot(final String botUsername, final String startParam, final Function1 callback) {
        Intrinsics.checkNotNullParameter(botUsername, "botUsername");
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            final ConnectionsManager connectionsManager = ConnectionsManager.getInstance(UserConfig.selectedAccount);
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = botUsername;
            connectionsManager.sendRequest(tL_contacts_resolveUsername, new RequestDelegate() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda3
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    TelegramBridge.startBot$lambda$7(botUsername, connectionsManager, callback, startParam, tLObject, tL_error);
                }
            });
        } catch (Throwable th) {
            FileLog.e("Start bot " + botUsername + " error", th);
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    TelegramBridge.startBot$lambda$8(callback, th);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startBot$lambda$7(final String str, ConnectionsManager connectionsManager, final Function1 function1, String str2, TLObject tLObject, final TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            FileLog.e("Start bot " + str + " error, " + tL_error.code + " " + tL_error.text);
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TelegramBridge.startBot$lambda$7$lambda$1(function1, tL_error);
                }
            });
            return;
        }
        Intrinsics.checkNotNull(tLObject, "null cannot be cast to non-null type org.telegram.tgnet.TLRPC.TL_contacts_resolvedPeer");
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        long j = ((TLRPC.User) tL_contacts_resolvedPeer.users.get(0)).access_hash;
        long j2 = ((TLRPC.User) tL_contacts_resolvedPeer.users.get(0)).id;
        TLRPC.TL_messages_startBot tL_messages_startBot = new TLRPC.TL_messages_startBot();
        tL_messages_startBot.start_param = str2;
        tL_messages_startBot.random_id = Utilities.random.nextLong();
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tL_inputPeerUser.user_id = j2;
        tL_inputPeerUser.access_hash = j;
        tL_messages_startBot.peer = tL_inputPeerUser;
        TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
        tL_inputUser.user_id = j2;
        tL_inputUser.access_hash = j;
        tL_messages_startBot.bot = tL_inputUser;
        connectionsManager.sendRequest(tL_messages_startBot, new RequestDelegate() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda1
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                TelegramBridge.startBot$lambda$7$lambda$6(str, function1, tLObject2, tL_error2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startBot$lambda$7$lambda$1(Function1 function1, TLRPC.TL_error tL_error) {
        function1.invoke(ResultCompat.Companion.failure(new Throwable(tL_error.code + " " + tL_error.text)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startBot$lambda$7$lambda$6(final String str, final Function1 function1, TLObject tLObject, final TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                TelegramBridge.startBot$lambda$7$lambda$6$lambda$5(tL_error, str, function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startBot$lambda$7$lambda$6$lambda$5(TLRPC.TL_error tL_error, String str, Function1 function1) {
        if (tL_error != null) {
            FileLog.e("Start bot " + str + " error, " + tL_error.code + " " + tL_error.text);
            function1.invoke(ResultCompat.Companion.failure(new Throwable(tL_error.code + " " + tL_error.text)));
            return;
        }
        function1.invoke(ResultCompat.Companion.success(Unit.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startBot$lambda$8(Function1 function1, Throwable th) {
        function1.invoke(ResultCompat.Companion.failure(th));
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void joinToChannel(String channelName, final Function1 callback) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            final ConnectionsManager connectionsManager = ConnectionsManager.getInstance(UserConfig.selectedAccount);
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            tL_contacts_resolveUsername.username = channelName;
            connectionsManager.sendRequest(tL_contacts_resolveUsername, new RequestDelegate() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda6
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    TelegramBridge.joinToChannel$lambda$15(connectionsManager, callback, tLObject, tL_error);
                }
            });
        } catch (Throwable th) {
            FileLog.e("Channel joining error", th);
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    TelegramBridge.joinToChannel$lambda$16(callback, th);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void joinToChannel$lambda$15(ConnectionsManager connectionsManager, final Function1 function1, TLObject tLObject, final TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            FileLog.e("Resolve channel error, " + tL_error.code + " " + tL_error.text);
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    TelegramBridge.joinToChannel$lambda$15$lambda$10(function1, tL_error);
                }
            });
            return;
        }
        Intrinsics.checkNotNull(tLObject, "null cannot be cast to non-null type org.telegram.tgnet.TLRPC.TL_contacts_resolvedPeer");
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        long j = ((TLRPC.Chat) tL_contacts_resolvedPeer.chats.get(0)).access_hash;
        long j2 = ((TLRPC.Chat) tL_contacts_resolvedPeer.chats.get(0)).id;
        FileLog.d("Join to channel. Channel, id: " + j2 + ", hash: " + j);
        TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
        TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
        tL_inputChannel.channel_id = j2;
        tL_inputChannel.access_hash = j;
        tL_channels_joinChannel.channel = tL_inputChannel;
        connectionsManager.sendRequest(tL_channels_joinChannel, new RequestDelegate() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda10
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                TelegramBridge.joinToChannel$lambda$15$lambda$14(function1, tLObject2, tL_error2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void joinToChannel$lambda$15$lambda$10(Function1 function1, TLRPC.TL_error tL_error) {
        function1.invoke(ResultCompat.Companion.failure(new Throwable("Resolve error: " + tL_error.code + " " + tL_error.text)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void joinToChannel$lambda$15$lambda$14(final Function1 function1, TLObject tLObject, final TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                TelegramBridge.joinToChannel$lambda$15$lambda$14$lambda$13(tL_error, function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void joinToChannel$lambda$15$lambda$14$lambda$13(TLRPC.TL_error tL_error, Function1 function1) {
        if (tL_error != null) {
            FileLog.e("Joining error, " + tL_error.code + " " + tL_error.text);
            function1.invoke(ResultCompat.Companion.failure(new Throwable("Joining error, " + tL_error.code + " " + tL_error.text)));
            return;
        }
        FileLog.d("Joined successfully!");
        function1.invoke(ResultCompat.Companion.success(Unit.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void joinToChannel$lambda$16(Function1 function1, Throwable th) {
        function1.invoke(ResultCompat.Companion.failure(th));
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public AuthUser getAuthUser(long j) {
        TLRPC.User currentUser;
        int i = 0;
        while (true) {
            if (i >= 4) {
                i = 0;
                currentUser = null;
                break;
            }
            currentUser = AccountInstance.getInstance(i).getUserConfig().getCurrentUser();
            if (currentUser != null && currentUser.id == j) {
                break;
            }
            i++;
        }
        if (currentUser == null) {
            return null;
        }
        String str = currentUser.username;
        String str2 = currentUser.first_name;
        String str3 = currentUser.last_name;
        String str4 = currentUser.phone;
        String str5 = BuildVars.BUILD_VERSION_STRING;
        String language = LocaleController.getInstance().getCurrentLocale().getLanguage();
        String displayName = LocaleController.getInstance().getFormatterDay().getTimeZone().getDisplayName(TimeZone.getDefault().inDaylightTime(new Date()), 0);
        String authKeyId = ConnectionsManager.getInstance(i).getAuthKeyId();
        Intrinsics.checkNotNullExpressionValue(authKeyId, "getAuthKeyId(...)");
        return new AuthUser(str, str2, str3, str4, str5, language, displayName, null, null, null, null, ConnectionsManager.getInstance(i).getDcVersion(), authKeyId, 1920, null);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void loadMessages(long j, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        MessagesController messagesController = MessagesController.getInstance(UserConfig.selectedAccount);
        messagesController.loadMessages(j, 0L, false, i, i2, i3, z, 0, i4, i6, 0, 0, 0L, 0, i5, false);
        messagesController.loadFullChat(j < 0 ? -j : j, 0, false);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.bridge.TelegramBridge$getMessages$2, reason: invalid class name */
    /* JADX INFO: compiled from: TelegramBridge.kt */
    @DebugMetadata(c = "ru.dahl.messenger.bridge.TelegramBridge$getMessages$2", f = "TelegramBridge.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<MessageId> $ids;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<MessageId> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ids = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$ids, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<MessageObject>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return MessagesStorage.getInstance(UserConfig.selectedAccount).getMessages(this.$ids);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getMessages(java.util.List<ru.dahl.messenger.data.entity.MessageId> r6, kotlin.coroutines.Continuation<? super java.util.List<? extends ru.dahl.messenger.bridge.IDahlMessage>> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ru.dahl.messenger.bridge.TelegramBridge.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            ru.dahl.messenger.bridge.TelegramBridge$getMessages$1 r0 = (ru.dahl.messenger.bridge.TelegramBridge.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.dahl.messenger.bridge.TelegramBridge$getMessages$1 r0 = new ru.dahl.messenger.bridge.TelegramBridge$getMessages$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getIO()
            ru.dahl.messenger.bridge.TelegramBridge$getMessages$2 r2 = new ru.dahl.messenger.bridge.TelegramBridge$getMessages$2
            r4 = 0
            r2.<init>(r6, r4)
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            java.lang.String r6 = "withContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.bridge.TelegramBridge.getMessages(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void leaveChat(long j) {
        MessagesController messagesController = MessagesController.getInstance(UserConfig.selectedAccount);
        messagesController.deleteParticipantFromChat(j, messagesController.getUser(Long.valueOf(UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId())), (TLRPC.Chat) null, false, false);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public List<IDahlDialog> getChannels() {
        ArrayList<TLRPC.Dialog> dialogsChannelsOnly = MessagesController.getInstance(UserConfig.selectedAccount).dialogsChannelsOnly;
        Intrinsics.checkNotNullExpressionValue(dialogsChannelsOnly, "dialogsChannelsOnly");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(dialogsChannelsOnly, 10));
        for (TLRPC.Dialog dialog : dialogsChannelsOnly) {
            Intrinsics.checkNotNull(dialog);
            arrayList.add(new DahlDialog(dialog));
        }
        return arrayList;
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void markDialogAsRead(long j, int i, int i2, int i3) {
        MessagesController.getInstance(UserConfig.selectedAccount).markDialogAsRead(j, i, 0, i2, false, 0L, i3, true, 0);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public boolean isUserDialog(long j) {
        return DialogObject.isUserDialog(j);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public boolean isChatDialog(long j) {
        return DialogObject.isChatDialog(j);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public boolean isSupportUser(long j) {
        return MessagesController.isSupportUser(MessagesController.getInstance(UserConfig.selectedAccount).getUser(Long.valueOf(j)));
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public boolean isChannel(long j) {
        return ChatObject.isChannel(Math.abs(j), UserConfig.selectedAccount);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public boolean isGroup(long j) {
        return ChatObject.isMegagroup(UserConfig.selectedAccount, Math.abs(j));
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public boolean isBot(long j) {
        return UserObject.isBot(MessagesController.getInstance(UserConfig.selectedAccount).getUser(Long.valueOf(j)));
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void applySettingsChange(String key, Object value, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SettingsRepository.Companion.currentInstance().applySettingChange(key, value, z);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public <T> T getSetting(String key, T t) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) SettingsRepository.Companion.currentInstance().get(key, t);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void savePromo(Map<String, PromoData> map, Position.Type type) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedHashSet<String> dismissedPromos = getDismissedPromos(type);
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, PromoData> entry : map.entrySet()) {
                if (!dismissedPromos.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = null;
        }
        String json = Json.INSTANCE.getGson().toJson(linkedHashMap);
        SettingsRepository settingsRepositoryCurrentInstance = SettingsRepository.Companion.currentInstance();
        String str = "promo_" + type.getValue();
        Intrinsics.checkNotNull(json);
        settingsRepositoryCurrentInstance.putString(str, json);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void clearPromo(String id, Position.Type type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, PromoData> promo = getPromo(type);
        Map<String, PromoData> mutableMap = promo != null ? MapsKt.toMutableMap(promo) : null;
        if (mutableMap != null) {
            mutableMap.remove(id);
        }
        savePromo(mutableMap, type);
        LinkedHashSet<String> dismissedPromos = getDismissedPromos(type);
        dismissedPromos.remove(id);
        dismissedPromos.add(id);
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.drop(dismissedPromos, dismissedPromos.size() <= 25 ? 0 : dismissedPromos.size() - 25), ";", null, null, 0, null, null, 62, null);
        SettingsRepository.Companion.currentInstance().putString("dismissed_promos_" + type.getValue(), strJoinToString$default);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public int getLastPromoPriority(Position.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return SettingsRepository.Companion.currentInstance().getInt("last_promo_priority_" + type.getValue(), -1);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void setLastPromoPriority(Position.Type type, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        SettingsRepository.Companion.currentInstance().putInt("last_promo_priority_" + type.getValue(), i);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public Map<String, PromoData> getPromo(Position.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            return (Map) Json.INSTANCE.getGson().fromJson(SettingsRepository.Companion.currentInstance().getString("promo_" + type.getValue(), ""), new TypeToken<Map<String, ? extends PromoData>>() { // from class: ru.dahl.messenger.bridge.TelegramBridge$getPromo$mapType$1
            }.getType());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public boolean isVpnEnabled() {
        Object systemService = getApplicationContext().getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            return networkCapabilities.hasTransport(4);
        }
        return false;
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void logError(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (th == null) {
            FileLog.e(message);
        } else {
            FileLog.e(message, th);
        }
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void logDebug(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        FileLog.d(message);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void logWarn(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        FileLog.w(message);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public String getPushType() {
        return SharedConfig.pushType == 13 ? UserRepository.PUSH_TYPE_HUAWEI : UserRepository.PUSH_TYPE_FIREBASE;
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public String getPushToken() {
        return SharedConfig.pushString;
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public int getDevicePerformanceClass() {
        return SharedConfig.getDevicePerformanceClass();
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void logout(int i) {
        clearDismissedPromos();
        UserConfig.getInstance(i).clearConfig();
        MessagesController.getInstance(i).performLogout(0);
        ConnectionsManager.getInstance(i).cleanup(true);
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void clearLogInTokens() {
        AuthTokensHelper.clearLogInTokens();
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public int getCurrentAccount() {
        return UserConfig.selectedAccount;
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public boolean isTelegaMode(int i) {
        return ConnectionsManager.getInstance(i).isTelegaMode();
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public boolean isTelegaMode(long j) {
        Object next;
        Iterator it = RangesKt.until(0, 4).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (j == UserConfig.getInstance(((Number) next).intValue()).clientUserId) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            return isTelegaMode(num.intValue());
        }
        return false;
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public boolean isClientActivated(int i) {
        return UserConfig.getInstance(i).isClientActivated();
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public boolean isAppVisible() {
        return LaunchActivity.instance != null && LaunchActivity.isResumed;
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void loadBlockedPeers(long j, int i, int i2, final Function1 onComplete, final Function0 onError) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onError, "onError");
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = -1;
        int i3 = 0;
        while (true) {
            if (i3 >= 4) {
                break;
            }
            UserConfig userConfig = AccountInstance.getInstance(i3).getUserConfig();
            if (userConfig.isClientActivated() && userConfig.clientUserId == j) {
                ref$IntRef.element = i3;
                break;
            }
            i3++;
        }
        if (ref$IntRef.element >= 0) {
            TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = new TLRPC.TL_contacts_getBlocked();
            tL_contacts_getBlocked.offset = i;
            tL_contacts_getBlocked.limit = i2;
            ConnectionsManager.getInstance(ref$IntRef.element).sendRequest(tL_contacts_getBlocked, new RequestDelegate() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda5
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    TelegramBridge.loadBlockedPeers$lambda$27(ref$IntRef, onComplete, onError, tLObject, tL_error);
                }
            });
            return;
        }
        onComplete.invoke(CollectionsKt.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadBlockedPeers$lambda$27(final Ref$IntRef ref$IntRef, Function1 function1, Function0 function0, TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.contacts_Blocked contacts_blocked = tLObject instanceof TLRPC.contacts_Blocked ? (TLRPC.contacts_Blocked) tLObject : null;
        if (contacts_blocked == null) {
            function0.invoke();
            return;
        }
        ArrayList arrayList = new ArrayList(contacts_blocked.blocked.size());
        MessagesController messagesController = MessagesController.getInstance(ref$IntRef.element);
        messagesController.putUsers(contacts_blocked.users, false);
        messagesController.putChats(contacts_blocked.chats, false);
        ArrayList blocked = contacts_blocked.blocked;
        Intrinsics.checkNotNullExpressionValue(blocked, "blocked");
        Iterator it = blocked.iterator();
        while (it.hasNext()) {
            long peerId = MessageObject.getPeerId(((TLRPC.TL_peerBlocked) it.next()).peer_id);
            messagesController.blockePeers.put(peerId, 1);
            arrayList.add(Long.valueOf(peerId));
        }
        MessagesStorage.getInstance(ref$IntRef.element).putUsersAndChats(contacts_blocked.users, contacts_blocked.chats, true, true);
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.bridge.TelegramBridge$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                TelegramBridge.loadBlockedPeers$lambda$27$lambda$26(ref$IntRef);
            }
        });
        function1.invoke(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadBlockedPeers$lambda$27$lambda$26(Ref$IntRef ref$IntRef) {
        NotificationCenter.getInstance(ref$IntRef.element).lambda$postNotificationNameOnUIThread$1(NotificationCenter.blockedUsersDidLoad, new Object[0]);
    }

    private final LinkedHashSet<String> getDismissedPromos(Position.Type type) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        try {
            String string = SettingsRepository.Companion.currentInstance().getString("dismissed_promos_" + type.getValue(), "");
            if (StringsKt.isBlank(string)) {
                return linkedHashSet;
            }
            Iterator it = StringsKt.split$default((CharSequence) string, new String[]{";"}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                linkedHashSet.add((String) it.next());
            }
        } catch (Exception e) {
            FileLog.e("Error parsing dismissed promos", e);
        }
        return linkedHashSet;
    }

    @Override // ru.dahl.messenger.bridge.ITelegramBridge
    public void clearDismissedPromos() {
        for (Position.Type type : Position.Type.getEntries()) {
            SettingsRepository.Companion.currentInstance().putString("dismissed_promos_" + type.getValue(), "");
        }
    }
}
