package ru.ok.android.externcalls.sdk.api;

import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.api.request.HangupConversation$Response;
import ru.ok.android.webrtc.ConversationIdProvider;
import ru.ok.android.webrtc.HangupReason;
import ru.ok.android.webrtc.api.CallApiService;

/* JADX INFO: compiled from: CallApiServiceImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallApiServiceImpl implements CallApiService {
    private final String anonToken;
    private OkApiServiceInternal apiServiceImpl;
    private final ConversationIdProvider cidProvider;

    public CallApiServiceImpl(ConversationIdProvider cidProvider, String str) {
        Intrinsics.checkNotNullParameter(cidProvider, "cidProvider");
        this.cidProvider = cidProvider;
        this.anonToken = str;
    }

    public final void setApiServiceImpl(OkApiServiceInternal okApiServiceInternal) {
        this.apiServiceImpl = okApiServiceInternal;
    }

    @Override // ru.ok.android.webrtc.api.CallApiService
    public void hangupConversation(HangupReason reason) {
        Single singleHangupConversation;
        Single singleSubscribeOn;
        Intrinsics.checkNotNullParameter(reason, "reason");
        OkApiServiceInternal okApiServiceInternal = this.apiServiceImpl;
        if (okApiServiceInternal == null || (singleHangupConversation = okApiServiceInternal.hangupConversation(this.cidProvider.getConversationId(), reason, this.anonToken)) == null || (singleSubscribeOn = singleHangupConversation.subscribeOn(Schedulers.io())) == null) {
            return;
        }
        singleSubscribeOn.subscribe(new Consumer() { // from class: ru.ok.android.externcalls.sdk.api.CallApiServiceImpl.hangupConversation.1
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(HangupConversation$Response it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.api.CallApiServiceImpl.hangupConversation.2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
    }
}
