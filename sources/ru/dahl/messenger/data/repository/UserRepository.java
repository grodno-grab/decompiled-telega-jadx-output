package ru.dahl.messenger.data.repository;

import io.github.aakira.napier.Napier;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.bridge.ITelegramBridge;
import ru.dahl.messenger.data.auth.TokenHolder;
import ru.dahl.messenger.data.entity.AuthRequest;
import ru.dahl.messenger.data.entity.AuthToken;
import ru.dahl.messenger.data.entity.AuthUser;
import ru.dahl.messenger.data.entity.DahlUser;
import ru.dahl.messenger.data.entity.PushTokenData;
import ru.dahl.messenger.data.entity.ReferrerData;
import ru.dahl.messenger.data.rest.ApiCallbackKt;
import ru.dahl.messenger.data.rest.ApiError;
import ru.dahl.messenger.data.rest.ApiResult;
import ru.dahl.messenger.data.rest.RestClient;
import ru.dahl.messenger.data.rest.RestService;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.ResultCompat;
import ru.dahl.messenger.utils.Utils;

/* JADX INFO: compiled from: UserRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UserRepository {
    public static final String PUSH_TYPE_FIREBASE = "fcm";
    public static final String PUSH_TYPE_HUAWEI = "hms";
    private final ITelegramBridge bridge;
    private final AtomicBoolean isPushTokenRegistering;
    private final AtomicBoolean isSigningIn;
    private final List<Listener> listeners;
    private final RestService restService;
    private final long userId;
    public static final Companion Companion = new Companion(null);
    private static final ConcurrentHashMap<Long, UserRepository> instances = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: UserRepository.kt */
    public interface Listener {
        void onProfileSent();
    }

    public static final UserRepository currentInstance() {
        return Companion.currentInstance();
    }

    public static final UserRepository getInstance(long j) {
        return Companion.getInstance(j);
    }

    public UserRepository(long j, ITelegramBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.userId = j;
        this.bridge = bridge;
        this.restService = RestClient.INSTANCE.getRestService(j);
        this.isSigningIn = new AtomicBoolean(false);
        this.isPushTokenRegistering = new AtomicBoolean(false);
        this.listeners = new ArrayList();
    }

    /* JADX INFO: compiled from: UserRepository.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UserRepository currentInstance() {
            return getInstance(DahlInitializer.INSTANCE.getBridge().getCurrentUserId());
        }

        public final UserRepository getInstance(long j) {
            Object objPutIfAbsent;
            ConcurrentHashMap concurrentHashMap = UserRepository.instances;
            Long lValueOf = Long.valueOf(j);
            Object userRepository = concurrentHashMap.get(lValueOf);
            if (userRepository == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (userRepository = new UserRepository(j, DahlInitializer.INSTANCE.getBridge())))) != null) {
                userRepository = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(userRepository, "getOrPut(...)");
            return (UserRepository) userRepository;
        }
    }

    private static final void auth$sendUserData(final UserRepository userRepository, AuthUser authUser, final Function1 function1) {
        userRepository.registerPushToken(userRepository.bridge.getPushType(), userRepository.bridge.getPushToken());
        ApiCallbackKt.enqueueWith(userRepository.restService.sendAccount(authUser.copy((8063 & 1) != 0 ? authUser.username : null, (8063 & 2) != 0 ? authUser.firstName : null, (8063 & 4) != 0 ? authUser.lastName : null, (8063 & 8) != 0 ? authUser.phone : null, (8063 & 16) != 0 ? authUser.appVersion : null, (8063 & 32) != 0 ? authUser.language : null, (8063 & 64) != 0 ? authUser.timezone : null, (8063 & 128) != 0 ? authUser.ip : userRepository.getIPAddress(true), (8063 & 256) != 0 ? authUser.platform : null, (8063 & 512) != 0 ? authUser.deviceModel : null, (8063 & 1024) != 0 ? authUser.systemVersion : null, (8063 & 2048) != 0 ? authUser.dcVersion : 0, (8063 & 4096) != 0 ? authUser.authKeyId : null)), new Function1() { // from class: ru.dahl.messenger.data.repository.UserRepository$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserRepository.auth$sendUserData$lambda$0(this.f$0, function1, (ApiResult) obj);
            }
        }, new Function1() { // from class: ru.dahl.messenger.data.repository.UserRepository$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserRepository.auth$sendUserData$lambda$1(this.f$0, function1, (ApiError) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit auth$sendUserData$lambda$0(UserRepository userRepository, Function1 function1, ApiResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        userRepository.isSigningIn.set(false);
        if (result.getData() != null) {
            DahlSettings.INSTANCE.setProfile(userRepository.userId, (DahlUser) result.getData());
            function1.invoke(ResultCompat.Companion.success(result.getData()));
            userRepository.notifyProfileSent();
        } else {
            function1.invoke(ResultCompat.Companion.failure(new Throwable(result.getMessage())));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit auth$sendUserData$lambda$1(UserRepository userRepository, Function1 function1, ApiError it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Napier.e$default(Napier.INSTANCE, "UserRepository, auth error: " + it.getMessage(), null, null, 6, null);
        userRepository.isSigningIn.set(false);
        function1.invoke(ResultCompat.Companion.failure(new Throwable(it.getMessage())));
        return Unit.INSTANCE;
    }

    public final void auth(final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.isSigningIn.get()) {
            Napier.w$default(Napier.INSTANCE, "Auth process has already started!", null, null, 6, null);
            callback.invoke(ResultCompat.Companion.failure(new Throwable("Auth process has already started!")));
            return;
        }
        this.isSigningIn.set(true);
        final AuthUser authUser = this.bridge.getAuthUser(this.userId);
        if (authUser == null) {
            this.isSigningIn.set(false);
            callback.invoke(ResultCompat.Companion.failure(new Throwable("No user with id: " + this.userId)));
            return;
        }
        joinToDahlChannel(this.userId);
        BlockedPeersRepository.Companion.getInstance(this.userId).update();
        if (!StringsKt.isBlank(TokenHolder.INSTANCE.getRefreshToken(this.userId))) {
            auth$sendUserData(this, authUser, callback);
        } else {
            authWithBot(authUser, new Function1() { // from class: ru.dahl.messenger.data.repository.UserRepository$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UserRepository.auth$lambda$2(authUser, callback, this, (ResultCompat) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit auth$lambda$2(AuthUser authUser, Function1 function1, UserRepository userRepository, ResultCompat res) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.isSuccess()) {
            auth$sendUserData(userRepository, authUser, function1);
        } else {
            userRepository.isSigningIn.set(false);
            ResultCompat.Companion companion = ResultCompat.Companion;
            Throwable thExceptionOrNull = res.exceptionOrNull();
            if (thExceptionOrNull == null) {
                thExceptionOrNull = new Throwable();
            }
            function1.invoke(companion.failure(thExceptionOrNull));
        }
        return Unit.INSTANCE;
    }

    public final boolean isProfileSent() {
        return !Intrinsics.areEqual(DahlSettings.getProfile(this.userId), DahlUser.Companion.getEmpty());
    }

    public final void logout() {
        DahlInitializer.INSTANCE.getBridge().clearDismissedPromos();
        TokenHolder.INSTANCE.clear(this.userId);
        DahlSettings.INSTANCE.removeProfile(this.userId);
        setRegisteredToken("");
        this.isPushTokenRegistering.set(false);
    }

    private final void authWithBot(final AuthUser authUser, final Function1 function1) {
        String str;
        if (DahlSettings.INSTANCE.isTestBaseUrl()) {
            str = "dal_auth_bot";
        } else {
            str = "dahl_auth_bot";
        }
        this.bridge.startBot(str, authUser.getAuthKeyId(), new Function1() { // from class: ru.dahl.messenger.data.repository.UserRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserRepository.authWithBot$lambda$5(function1, authUser, this, (ResultCompat) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit authWithBot$lambda$5(final Function1 function1, AuthUser authUser, final UserRepository userRepository, ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!result.isSuccess()) {
            function1.invoke(result);
            return Unit.INSTANCE;
        }
        ApiCallbackKt.enqueueWith(RestClient.INSTANCE.getAuthService().auth(new AuthRequest(authUser.getAuthKeyId(), userRepository.userId)), new Function1() { // from class: ru.dahl.messenger.data.repository.UserRepository$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserRepository.authWithBot$lambda$5$lambda$3(this.f$0, function1, (AuthToken) obj);
            }
        }, new Function1() { // from class: ru.dahl.messenger.data.repository.UserRepository$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserRepository.authWithBot$lambda$5$lambda$4(function1, (ApiError) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit authWithBot$lambda$5$lambda$3(UserRepository userRepository, Function1 function1, AuthToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        TokenHolder.INSTANCE.putToken(userRepository.userId, token);
        ResultCompat.Companion companion = ResultCompat.Companion;
        Unit unit = Unit.INSTANCE;
        function1.invoke(companion.success(unit));
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit authWithBot$lambda$5$lambda$4(Function1 function1, ApiError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        function1.invoke(ResultCompat.Companion.failure(new Throwable(error.getMessage())));
        return Unit.INSTANCE;
    }

    private final void joinToDahlChannel(final long j) {
        if (DahlSettings.isJoinedToDahlChannel(j) || !FeatureManager.Companion.currentInstance().isAutoSubscriptionEnabled()) {
            return;
        }
        this.bridge.joinToChannel("dahlmessenger", new Function1() { // from class: ru.dahl.messenger.data.repository.UserRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserRepository.joinToDahlChannel$lambda$6(j, (ResultCompat) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit joinToDahlChannel$lambda$6(long j, ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            DahlSettings.setJoinedToDahlChannel(j, true);
        }
        return Unit.INSTANCE;
    }

    private final String getIPAddress(boolean z) {
        Enumeration<NetworkInterface> networkInterfaces;
        try {
            networkInterfaces = NetworkInterface.getNetworkInterfaces();
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "Get IP address error!", e, null, 4, null);
        }
        while (networkInterfaces.hasMoreElements()) {
            Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
            while (inetAddresses.hasMoreElements()) {
                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                if (!inetAddressNextElement.isLoopbackAddress()) {
                    String hostAddress = inetAddressNextElement.getHostAddress();
                    if (hostAddress == null) {
                        hostAddress = "";
                    }
                    boolean z2 = StringsKt.indexOf$default((CharSequence) hostAddress, ':', 0, false, 6, (Object) null) < 0;
                    if (!z) {
                        if (!z2) {
                            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) hostAddress, '%', 0, false, 6, (Object) null);
                            if (iIndexOf$default < 0) {
                                return hostAddress;
                            }
                            String strSubstring = hostAddress.substring(0, iIndexOf$default);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            return strSubstring;
                        }
                        return "";
                    }
                    if (z2) {
                        return hostAddress;
                    }
                }
            }
        }
        return "";
    }

    public final void registerPushToken(String pushType, final String str) {
        Intrinsics.checkNotNullParameter(pushType, "pushType");
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        try {
            if (Intrinsics.areEqual(getRegisteredToken(), str)) {
                return;
            }
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "UserRepository, registerPushToken error.", e, null, 4, null);
        }
        TokenHolder tokenHolder = TokenHolder.INSTANCE;
        if (StringsKt.isBlank(tokenHolder.getAccessToken(this.userId)) || tokenHolder.isTokenExpired(this.userId) || this.isPushTokenRegistering.get()) {
            return;
        }
        this.isPushTokenRegistering.set(true);
        setRegisteredToken("");
        this.restService.registerPushToken(new PushTokenData(null, null, str, pushType, 3, null)).enqueue(new Callback() { // from class: ru.dahl.messenger.data.repository.UserRepository.registerPushToken.1
            @Override // retrofit2.Callback
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                UserRepository.this.isPushTokenRegistering.set(false);
                if (response.isSuccessful()) {
                    UserRepository.this.setRegisteredToken(str);
                    return;
                }
                Napier.e$default(Napier.INSTANCE, "Push token registration error!", new Throwable(response.code() + " " + response.message()), null, 4, null);
            }

            @Override // retrofit2.Callback
            public void onFailure(Call<ResponseBody> call, Throwable error) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(error, "error");
                UserRepository.this.isPushTokenRegistering.set(false);
                Napier.e$default(Napier.INSTANCE, "Push token registration error!", error, null, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerReferrer$lambda$7(ResultCompat it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void registerReferrer(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        ApiCallbackKt.enqueueWith(this.restService.registerReferrer(new ReferrerData(uuid)), new Function1() { // from class: ru.dahl.messenger.data.repository.UserRepository$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserRepository.registerReferrer$lambda$7((ResultCompat) obj);
            }
        });
    }

    private final String getRegisteredToken() {
        return DahlSettings.INSTANCE.getString("push_token_" + this.userId, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRegisteredToken(String str) {
        DahlSettings.INSTANCE.putString("push_token_" + this.userId, str);
    }

    public final void addListener(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    public final void removeListener(Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.remove(listener);
    }

    private final void notifyProfileSent() {
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.data.repository.UserRepository$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                UserRepository.notifyProfileSent$lambda$9(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyProfileSent$lambda$9(UserRepository userRepository) {
        Iterator<T> it = userRepository.listeners.iterator();
        while (it.hasNext()) {
            ((Listener) it.next()).onProfileSent();
        }
    }
}
