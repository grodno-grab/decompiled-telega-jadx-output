package ru.ok.android.webrtc.media_settings;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.subjects.PublishSubject;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ru.ok.android.webrtc.signaling.media_settings.SignalingMediaSettings;

/* JADX INFO: loaded from: classes5.dex */
public class ThrottledMediaSettingsSender implements MediaSettingsSender {
    public final MediaSettingsSender a;
    public final PublishSubject b;
    public final Disposable c;

    public ThrottledMediaSettingsSender(final MediaSettingsSender mediaSettingsSender) {
        this.a = mediaSettingsSender;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        this.b = publishSubjectCreate;
        Observable observableObserveOn = publishSubjectCreate.throttleLast(50L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
        Objects.requireNonNull(mediaSettingsSender);
        this.c = observableObserveOn.forEach(new Consumer() { // from class: ru.ok.android.webrtc.media_settings.ThrottledMediaSettingsSender$$ExternalSyntheticLambda0
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                mediaSettingsSender.send((SignalingMediaSettings) obj);
            }
        });
    }

    @Override // ru.ok.android.webrtc.media_settings.MediaSettingsSender
    public void release() {
        this.c.dispose();
    }

    @Override // ru.ok.android.webrtc.media_settings.MediaSettingsSender
    public void send(SignalingMediaSettings signalingMediaSettings) {
        this.b.onNext(signalingMediaSettings);
    }

    @Override // ru.ok.android.webrtc.media_settings.MediaSettingsSender
    public void setActualSettings(SignalingMediaSettings signalingMediaSettings) {
        this.a.setActualSettings(signalingMediaSettings);
    }
}
