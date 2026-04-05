package ru.ok.android.externcalls.sdk.settings;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.core.SingleEmitter;
import io.reactivex.rxjava3.core.SingleOnSubscribe;
import io.reactivex.rxjava3.core.SingleSource;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Cancellable;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.functions.Function;
import io.reactivex.rxjava3.functions.Predicate;
import io.reactivex.rxjava3.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.api.OkApiServiceInternal;
import ru.ok.android.externcalls.sdk.api.RemoteSettings;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: RemoteSettingsImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RemoteSettingsImpl implements RemoteSettings {
    private static final Companion Companion = new Companion(null);
    private final Map cachedSettings;
    private final CopyOnWriteArrayList listeners;
    private final RTCLog log;
    private final OkApiServiceInternal okApiService;
    private final Disposable requestSettingsDisposable;
    private final BehaviorSubject wantedSettings;

    public RemoteSettingsImpl(OkApiServiceInternal okApiService, RTCLog log) {
        Intrinsics.checkNotNullParameter(okApiService, "okApiService");
        Intrinsics.checkNotNullParameter(log, "log");
        this.okApiService = okApiService;
        this.log = log;
        this.cachedSettings = new LinkedHashMap();
        this.listeners = new CopyOnWriteArrayList();
        BehaviorSubject behaviorSubjectCreateDefault = BehaviorSubject.createDefault(SetsKt.emptySet());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.wantedSettings = behaviorSubjectCreateDefault;
        Disposable disposableSubscribe = behaviorSubjectCreateDefault.throttleLast(100L, TimeUnit.MILLISECONDS).filter(new Predicate() { // from class: ru.ok.android.externcalls.sdk.settings.RemoteSettingsImpl.1
            @Override // io.reactivex.rxjava3.functions.Predicate
            public final boolean test(Set set) {
                Intrinsics.checkNotNull(set);
                return !set.isEmpty();
            }
        }).flatMapSingle(new Function() { // from class: ru.ok.android.externcalls.sdk.settings.RemoteSettingsImpl.2
            @Override // io.reactivex.rxjava3.functions.Function
            public final SingleSource apply(Set set) {
                RemoteSettingsImpl.this.log.log("RemoteSettings", "Will now read settings by keys " + set);
                OkApiServiceInternal okApiServiceInternal = RemoteSettingsImpl.this.okApiService;
                Intrinsics.checkNotNull(set);
                return okApiServiceInternal.getSettings(set);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: ru.ok.android.externcalls.sdk.settings.RemoteSettingsImpl.3
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Map settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                RemoteSettingsImpl.this.log.log("RemoteSettings", settings.size() + " keys were loaded");
                RemoteSettingsImpl.this.cachedSettings.putAll(settings);
                RemoteSettingsImpl.this.drainEmitters();
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.settings.RemoteSettingsImpl.4
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                RemoteSettingsImpl.this.log.reportException("RemoteSettings", "Error reading remote SDK settings", it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.requestSettingsDisposable = disposableSubscribe;
    }

    @Override // ru.ok.android.externcalls.sdk.api.RemoteSettings
    public Single get(final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.log.log("RemoteSettings", "Request for a key " + key);
        Single singleObserveOn = Single.create(new SingleOnSubscribe() { // from class: ru.ok.android.externcalls.sdk.settings.RemoteSettingsImpl$$ExternalSyntheticLambda0
            @Override // io.reactivex.rxjava3.core.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                RemoteSettingsImpl.get$lambda$1(key, this, singleEmitter);
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        return singleObserveOn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void get$lambda$1(String key, final RemoteSettingsImpl this$0, SingleEmitter emitter) {
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final KeyListener keyListener = new KeyListener(key, emitter);
        if (this$0.cachedSettings.containsKey(key)) {
            keyListener.emit(this$0.cachedSettings);
            return;
        }
        this$0.listeners.add(keyListener);
        emitter.setCancellable(new Cancellable() { // from class: ru.ok.android.externcalls.sdk.settings.RemoteSettingsImpl$$ExternalSyntheticLambda1
            @Override // io.reactivex.rxjava3.functions.Cancellable
            public final void cancel() {
                RemoteSettingsImpl.get$lambda$1$lambda$0(this.f$0, keyListener);
            }
        });
        this$0.requestReadSettings();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void get$lambda$1$lambda$0(RemoteSettingsImpl this$0, KeyListener listener) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        this$0.listeners.remove(listener);
    }

    public final void release() {
        this.requestSettingsDisposable.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drainEmitters() {
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            ((KeyListener) it.next()).emit(this.cachedSettings);
        }
        this.listeners.clear();
    }

    private final void requestReadSettings() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.listeners;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(((KeyListener) it.next()).getKey());
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set.isEmpty()) {
            return;
        }
        this.wantedSettings.onNext(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RemoteSettingsImpl.kt */
    static final class KeyListener {
        private final SingleEmitter emitter;
        private final String key;

        public KeyListener(String key, SingleEmitter emitter) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(emitter, "emitter");
            this.key = key;
            this.emitter = emitter;
        }

        public final String getKey() {
            return this.key;
        }

        public final void emit(Map values) {
            Intrinsics.checkNotNullParameter(values, "values");
            SingleEmitter singleEmitter = this.emitter;
            String str = (String) values.get(this.key);
            if (str == null) {
                str = "";
            }
            singleEmitter.onSuccess(str);
        }
    }

    /* JADX INFO: compiled from: RemoteSettingsImpl.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
