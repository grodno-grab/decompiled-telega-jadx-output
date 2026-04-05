package ru.ok.android.sdk.api;

import android.net.Uri;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.sdk.api.config.SdkApiConfig;
import ru.ok.android.sdk.api.session.ApiSessionStore;

/* JADX INFO: compiled from: ExternApiConfigProviderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ExternApiConfigProviderImpl implements ExternApiConfigProvider {
    private final ApiAppKeyProvider appKeyProvider;
    private final CompositeDisposable compositeDisposable;
    private volatile SdkApiConfig config;
    private final ReentrantLock lock;
    private final ApiSessionStore store;

    public ExternApiConfigProviderImpl(ApiSessionStore store, ApiAppKeyProvider appKeyProvider) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(appKeyProvider, "appKeyProvider");
        this.store = store;
        this.appKeyProvider = appKeyProvider;
        this.compositeDisposable = new CompositeDisposable();
        this.lock = new ReentrantLock();
    }

    @Override // ru.ok.android.sdk.api.ExternApiConfigProvider
    public SdkApiConfig getApiConfig() {
        SdkApiConfig sdkApiConfig = this.config;
        if (sdkApiConfig == null) {
            sdkApiConfig = read();
        }
        this.config = sdkApiConfig;
        return sdkApiConfig;
    }

    @Override // ru.ok.android.sdk.api.ExternApiConfigProvider
    public void setApiConfig(SdkApiConfig apiConfig) {
        Intrinsics.checkNotNullParameter(apiConfig, "apiConfig");
        this.config = apiConfig;
        writeAsync(apiConfig);
    }

    private final void writeAsync(final SdkApiConfig sdkApiConfig) {
        doAsyncWithLock(new Function0() { // from class: ru.ok.android.sdk.api.ExternApiConfigProviderImpl.writeAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18489invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18489invoke() {
                ExternApiConfigProviderImpl.this.write(sdkApiConfig);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void write(SdkApiConfig sdkApiConfig) {
        Uri uri = sdkApiConfig.getUri("api");
        this.store.setSessionInfo(new ApiSessionStore.SessionInfo(sdkApiConfig.getSessionKey(), sdkApiConfig.getSessionSecret(), uri != null ? uri.toString() : null));
    }

    private final SdkApiConfig read() {
        ApiSessionStore.SessionInfo sessionInfo = this.store.getSessionInfo();
        SdkApiConfig sdkApiConfigWithApplication = SdkApiConfig.EMPTY.withApplication(this.appKeyProvider.getAppKey());
        if ((sessionInfo != null ? sessionInfo.getApiEndpoint() : null) != null) {
            sdkApiConfigWithApplication = sdkApiConfigWithApplication.withUri("api", Uri.parse(sessionInfo.getApiEndpoint()));
        }
        if ((sessionInfo != null ? sessionInfo.getSessionKey() : null) != null && sessionInfo.getSessionSecret() != null) {
            sdkApiConfigWithApplication = sdkApiConfigWithApplication.withSession(sessionInfo.getSessionKey(), sessionInfo.getSessionSecret());
        }
        Intrinsics.checkNotNull(sdkApiConfigWithApplication);
        return sdkApiConfigWithApplication;
    }

    @Override // ru.ok.android.sdk.api.ExternApiConfigProvider
    public void clearSession() {
        clearSessionInfoAsync();
        SdkApiConfig sdkApiConfigWithApplication = SdkApiConfig.EMPTY.withApplication(this.appKeyProvider.getAppKey());
        Intrinsics.checkNotNull(sdkApiConfigWithApplication);
        setApiConfig(sdkApiConfigWithApplication);
    }

    private final void clearSessionInfoAsync() {
        doAsyncWithLock(new Function0() { // from class: ru.ok.android.sdk.api.ExternApiConfigProviderImpl.clearSessionInfoAsync.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18488invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18488invoke() {
                ExternApiConfigProviderImpl.this.clearSessionInfo();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearSessionInfo() {
        this.store.setSessionInfo(null);
    }

    private final void doAsyncWithLock(final Function0 function0) {
        Disposable disposableSubscribe = Completable.fromCallable(new Callable() { // from class: ru.ok.android.sdk.api.ExternApiConfigProviderImpl$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ExternApiConfigProviderImpl.doAsyncWithLock$lambda$0(this.f$0, function0);
            }
        }).subscribeOn(Schedulers.io()).subscribe();
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.compositeDisposable.add(disposableSubscribe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit doAsyncWithLock$lambda$0(ExternApiConfigProviderImpl this$0, Function0 action) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(action, "$action");
        ReentrantLock reentrantLock = this$0.lock;
        reentrantLock.lock();
        try {
            action.invoke();
            reentrantLock.unlock();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
