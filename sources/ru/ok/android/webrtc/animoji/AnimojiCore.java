package ru.ok.android.webrtc.animoji;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import okcalls.a;
import org.json.JSONObject;
import org.webrtc.EglBase;
import org.webrtc.NativeDoubleArrayConsumer;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.SharedPeerConnectionFactory;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.animoji.recv.AnimojiReceiver;
import ru.ok.android.webrtc.animoji.recv.AnimojiRecvDataPackage;
import ru.ok.android.webrtc.animoji.render.AnimojiRenderDispatch;
import ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface;
import ru.ok.android.webrtc.animoji.send.AnimojiSender;
import ru.ok.android.webrtc.animoji.stats.AnimojiStatCollector;
import ru.ok.android.webrtc.animoji.util.AnimojiChannelBehavior;
import ru.ok.android.webrtc.animoji.util.ParticipantResolver;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;
import ru.ok.android.webrtc.videotracks.VideoTrackType;

/* JADX INFO: loaded from: classes5.dex */
public final class AnimojiCore {
    public final Call a;
    public final RTCLog b;
    public final MappingProcessor c;
    public final AnimojiDataSupplierInterface d;
    public final MutableMediaSettings e;
    public final AnimojiStatCollector f;
    public final AnimojiNativeControl g;
    public final CopyOnWriteArraySet h;
    public final AnimojiRenderDispatch i;
    public final boolean j;
    public volatile boolean k;
    public volatile Integer l;

    public AnimojiCore(Call call, SharedPeerConnectionFactory peerConnectionFactory, RTCLog logger, MappingProcessor mappingProcessor, AnimojiDataSupplierInterface animojiDataSupplier, MutableMediaSettings mutableMediaSettings, EglBase rootEglBase) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(peerConnectionFactory, "peerConnectionFactory");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(mappingProcessor, "mappingProcessor");
        Intrinsics.checkNotNullParameter(animojiDataSupplier, "animojiDataSupplier");
        Intrinsics.checkNotNullParameter(rootEglBase, "rootEglBase");
        this.a = call;
        this.b = logger;
        this.c = mappingProcessor;
        this.d = animojiDataSupplier;
        this.e = mutableMediaSettings;
        AnimojiStatCollector animojiStatCollector = new AnimojiStatCollector();
        this.f = animojiStatCollector;
        AnimojiNativeControl animojiNativeControl = new AnimojiNativeControl(this, peerConnectionFactory, animojiDataSupplier, animojiStatCollector);
        this.g = animojiNativeControl;
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.h = copyOnWriteArraySet;
        this.i = new AnimojiRenderDispatch(this, new ParticipantResolver(call, mappingProcessor), animojiDataSupplier, rootEglBase, animojiStatCollector, new a(this));
        this.j = animojiDataSupplier.enabled();
        animojiNativeControl.setConsumer(new NativeDoubleArrayConsumer.Consumer() { // from class: ru.ok.android.webrtc.animoji.AnimojiCore$$ExternalSyntheticLambda0
            @Override // org.webrtc.NativeDoubleArrayConsumer.Consumer
            public final void consume(Double[] dArr) {
                AnimojiCore.a(this.f$0, dArr);
            }
        });
        copyOnWriteArraySet.add(new AnimojiLandmarkConsumer() { // from class: ru.ok.android.webrtc.animoji.AnimojiCore.2
            @Override // ru.ok.android.webrtc.animoji.AnimojiLandmarkConsumer
            public void onBgColor(int i) {
                CallParticipant.ParticipantId participantId = AnimojiCore.this.a.getCurrentUserCallParticipant().getParticipantId();
                if (participantId != null) {
                    AnimojiCore.this.i.dispatchLocalBgColor$webrtc_android_sdk_release(i, participantId);
                }
            }

            @Override // ru.ok.android.webrtc.animoji.AnimojiLandmarkConsumer
            public void onEndOfStream() {
            }

            @Override // ru.ok.android.webrtc.animoji.AnimojiLandmarkConsumer
            public void onLandmarks(Double[] lmarks) {
                Intrinsics.checkNotNullParameter(lmarks, "lmarks");
                CallParticipant.ParticipantId participantId = AnimojiCore.this.a.getCurrentUserCallParticipant().getParticipantId();
                if (participantId != null) {
                    AnimojiCore animojiCore = AnimojiCore.this;
                    int length = lmarks.length;
                    float[] fArr = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr[i] = (float) lmarks[i].doubleValue();
                    }
                    animojiCore.i.dispatchLocalLandmarks$webrtc_android_sdk_release(fArr, participantId);
                }
            }
        });
    }

    public static final void a(AnimojiCore this$0, Double[] dArr) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(dArr);
        if (this$0.j && this$0.k) {
            Iterator it = this$0.h.iterator();
            while (it.hasNext()) {
                ((AnimojiLandmarkConsumer) it.next()).onLandmarks(dArr);
            }
        }
        this$0.f.onMlLandmarks();
    }

    public static final boolean access$shouldRenderLocally(AnimojiCore animojiCore, CallParticipant.ParticipantId participantId) {
        if (animojiCore.a.params.getExperiments().isBackendRenderVmojiEnabled() && animojiCore.a.topologyIdentity() == Topology.SERVER) {
            return Intrinsics.areEqual(participantId, animojiCore.a.getCurrentUserCallParticipant().getParticipantId());
        }
        return true;
    }

    public final void addLandmarkConsumer(AnimojiLandmarkConsumer consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        if (this.j) {
            this.h.add(consumer);
            Integer num = this.l;
            if (num != null) {
                consumer.onBgColor(num.intValue());
            }
        }
    }

    public final AnimojiChannelBehavior getBehavior() {
        return this.d.getBehavior();
    }

    public final RTCLog getLogger$webrtc_android_sdk_release() {
        return this.b;
    }

    public final void handleParticipantAnimojiChanged(JSONObject notification) {
        CallParticipant.ParticipantId participantIdFromStringValueSafe;
        Intrinsics.checkNotNullParameter(notification, "notification");
        if (this.j && (participantIdFromStringValueSafe = CallParticipant.ParticipantId.fromStringValueSafe(notification.optString("participantId"))) != null) {
            this.d.handleAnimojiChanged(participantIdFromStringValueSafe);
            this.i.handleAnimojiChanged(participantIdFromStringValueSafe);
        }
    }

    public final AnimojiReceiver makeReceiver() {
        return new AnimojiReceiver(this, this.f);
    }

    public final AnimojiSender makeSender(Integer num) {
        return new AnimojiSender(this, this.f, num);
    }

    public final void onMyAnimojiSettingsChanged(boolean z) {
        if (this.j) {
            this.k = z;
            AnimojiRenderDispatch animojiRenderDispatch = this.i;
            CallParticipant currentUserCallParticipant = this.a.getCurrentUserCallParticipant();
            Intrinsics.checkNotNullExpressionValue(currentUserCallParticipant, "getCurrentUserCallParticipant(...)");
            animojiRenderDispatch.onParticipantAnimojiStateChanged(currentUserCallParticipant, z);
            MutableMediaSettings mutableMediaSettings = this.e;
            if (mutableMediaSettings != null) {
                mutableMediaSettings.enableAnimoji(z);
            }
            if (z) {
                return;
            }
            this.l = null;
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                ((AnimojiLandmarkConsumer) it.next()).onEndOfStream();
            }
        }
    }

    public final void onParticipantAnimojiStateChanged(CallParticipant participant, boolean z) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        if (this.j) {
            this.i.onParticipantAnimojiStateChanged(participant, z);
        }
    }

    public final void onRemoteAnimojiData(AnimojiRecvDataPackage pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (this.j) {
            this.i.onPackage(pkg);
        }
    }

    public final void release() {
        this.g.setEnabled(false);
        this.i.release();
    }

    public final void removeConsumer(AnimojiLandmarkConsumer consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        if (this.j) {
            this.h.remove(consumer);
        }
    }

    public final void setEnabled(boolean z, boolean z2) {
        CallParticipant.ParticipantId participantId;
        if (this.j) {
            this.g.setEnabled(z);
            if (!z2 || (participantId = this.a.getCurrentUserCallParticipant().getParticipantId()) == null) {
                return;
            }
            this.d.handleAnimojiChanged(participantId);
            this.i.handleAnimojiChanged(participantId);
        }
    }

    public final void setRenderers(CallVideoTrackParticipantKey key, List renderers) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(renderers, "renderers");
        if (this.j && key.getType() == VideoTrackType.ANIMOJI) {
            AnimojiRenderDispatch animojiRenderDispatch = this.i;
            CallParticipant.ParticipantId participantId = key.getParticipantId();
            Intrinsics.checkNotNullExpressionValue(participantId, "getParticipantId(...)");
            animojiRenderDispatch.setVideoSinks(participantId, renderers);
        }
    }

    public final void updateDisplayLayout(List layouts) {
        Intrinsics.checkNotNullParameter(layouts, "layouts");
        if (this.j) {
            this.i.applyDisplayLayouts(layouts);
        }
    }
}
