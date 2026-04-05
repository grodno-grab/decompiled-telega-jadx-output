package ru.ok.android.webrtc.animoji.render.api;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.animoji.util.AnimojiChannelBehavior;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public interface AnimojiDataSupplierInterface {

    public static final class Disabled implements AnimojiDataSupplierInterface {
        public static final Disabled INSTANCE = new Disabled();

        @Override // ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface
        public void addOnReadyCallback(Function0 onReady) {
            Intrinsics.checkNotNullParameter(onReady, "onReady");
        }

        @Override // ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface
        public boolean enabled() {
            return false;
        }

        @Override // ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface
        public AnimojiChannelBehavior getBehavior() {
            return AnimojiChannelBehavior.NONE;
        }

        @Override // ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface
        public String getLibPath() {
            throw new UnsupportedOperationException("noop supplier");
        }

        @Override // ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface
        public String getModelPath() {
            throw new UnsupportedOperationException("noop supplier");
        }

        @Override // ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface
        public String getResourcePackPath() {
            throw new UnsupportedOperationException("noop supplier");
        }

        @Override // ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface
        public AnimojiSvgResource getSvg(CallParticipant.ParticipantId key) {
            Intrinsics.checkNotNullParameter(key, "key");
            throw new UnsupportedOperationException("noop supplier");
        }

        @Override // ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface
        public void handleAnimojiChanged(CallParticipant.ParticipantId participantId) {
            Intrinsics.checkNotNullParameter(participantId, "participantId");
        }

        @Override // ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface
        public void release() {
        }

        @Override // ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface
        public boolean requestResolveParticipantIdFromInternal(CallParticipant.ParticipantId id) {
            Intrinsics.checkNotNullParameter(id, "id");
            throw new UnsupportedOperationException("noop supplier");
        }

        @Override // ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface
        /* JADX INFO: renamed from: createRender, reason: merged with bridge method [inline-methods] */
        public Void mo18490createRender(Function1 onCreated) {
            Intrinsics.checkNotNullParameter(onCreated, "onCreated");
            throw new UnsupportedOperationException("noop supplier");
        }
    }

    void addOnReadyCallback(Function0 function0);

    /* JADX INFO: renamed from: createRender */
    void mo18490createRender(Function1 function1);

    boolean enabled();

    AnimojiChannelBehavior getBehavior();

    String getLibPath();

    String getModelPath();

    String getResourcePackPath();

    AnimojiSvgResource getSvg(CallParticipant.ParticipantId participantId);

    void handleAnimojiChanged(CallParticipant.ParticipantId participantId);

    void release();

    boolean requestResolveParticipantIdFromInternal(CallParticipant.ParticipantId participantId);
}
