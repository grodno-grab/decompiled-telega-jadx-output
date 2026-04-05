package ru.ok.android.webrtc.stat.screenshare;

import android.util.Size;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.VideoFrame;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.layout.CallDisplayLayoutItem;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.utils.time.TimeProvider;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;
import ru.ok.android.webrtc.videotracks.VideoTrackType;

/* JADX INFO: loaded from: classes5.dex */
public final class ScreenshareFirstFrameStat {
    public final CallEventualStatSender a;
    public final TimeProvider b;
    public final LinkedHashMap c;
    public final LinkedHashSet d;

    public ScreenshareFirstFrameStat(CallEventualStatSender eventualStatSender, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(eventualStatSender, "eventualStatSender");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.a = eventualStatSender;
        this.b = timeProvider;
        this.c = new LinkedHashMap();
        this.d = new LinkedHashSet();
    }

    public static final void a(ScreenshareFirstFrameStat this$0, CallParticipant.ParticipantId id, Size size, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(id, "$id");
        Intrinsics.checkNotNullParameter(size, "$size");
        this$0.a(id, size, j);
    }

    public final void onDisplayLayouts(final List layouts) {
        Intrinsics.checkNotNullParameter(layouts, "layouts");
        final long msSinceBoot = this.b.getMsSinceBoot();
        Schedulers.computation().scheduleDirect(new Runnable() { // from class: ru.ok.android.webrtc.stat.screenshare.ScreenshareFirstFrameStat$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ScreenshareFirstFrameStat.a(this.f$0, layouts, msSinceBoot);
            }
        });
    }

    public final void onScreenShareFrame(final CallParticipant.ParticipantId id, VideoFrame frame) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(frame, "frame");
        final long msSinceBoot = this.b.getMsSinceBoot();
        final Size size = new Size(frame.getRotatedWidth(), frame.getRotatedHeight());
        Schedulers.computation().scheduleDirect(new Runnable() { // from class: ru.ok.android.webrtc.stat.screenshare.ScreenshareFirstFrameStat$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ScreenshareFirstFrameStat.a(this.f$0, id, size, msSinceBoot);
            }
        });
    }

    public static final void a(ScreenshareFirstFrameStat this$0, List layouts, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(layouts, "$layouts");
        synchronized (this$0) {
            this$0.a(layouts, j);
            this$0.a(layouts);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void a(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CallDisplayLayoutItem callDisplayLayoutItem = (CallDisplayLayoutItem) it.next();
            if (callDisplayLayoutItem.getVideoTrackParticipantKey().getType() == VideoTrackType.SCREEN_CAPTURE) {
                CallParticipant.ParticipantId participantId = callDisplayLayoutItem.getVideoTrackParticipantKey().getParticipantId();
                Intrinsics.checkNotNullExpressionValue(participantId, "getParticipantId(...)");
                linkedHashSet.add(participantId);
            }
        }
        Iterator it2 = this.c.entrySet().iterator();
        while (it2.hasNext()) {
            CallParticipant.ParticipantId participantId2 = (CallParticipant.ParticipantId) ((Map.Entry) it2.next()).getKey();
            if (!linkedHashSet.contains(participantId2)) {
                this.d.add(participantId2);
                it2.remove();
            }
        }
    }

    public final void a(CallParticipant.ParticipantId participantId, Size size, long j) {
        synchronized (this) {
            try {
                if (this.d.contains(participantId)) {
                    return;
                }
                Long l = (Long) this.c.get(participantId);
                if (l != null) {
                    final long jLongValue = j - l.longValue();
                    final Map mapMapOf = MapsKt.mapOf(TuplesKt.to("width", EventItemValueKt.toEventItemValue(size.getWidth())), TuplesKt.to("height", EventItemValueKt.toEventItemValue(size.getHeight())));
                    AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: ru.ok.android.webrtc.stat.screenshare.ScreenshareFirstFrameStat$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ScreenshareFirstFrameStat.a(this.f$0, jLongValue, mapMapOf);
                        }
                    });
                    this.c.remove(participantId);
                    this.d.add(participantId);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void a(ScreenshareFirstFrameStat this$0, long j, Map params) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(params, "$params");
        this$0.a.send("screen_share_first_frame", EventItemValueKt.toEventItemValue(j), new EventItemsMap(params));
    }

    public final void a(List list, long j) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CallVideoTrackParticipantKey videoTrackParticipantKey = ((CallDisplayLayoutItem) it.next()).getVideoTrackParticipantKey();
            Intrinsics.checkNotNullExpressionValue(videoTrackParticipantKey, "getVideoTrackParticipantKey(...)");
            boolean z = videoTrackParticipantKey.getType() == VideoTrackType.SCREEN_CAPTURE;
            boolean zContainsKey = this.c.containsKey(videoTrackParticipantKey.getParticipantId());
            if (z && !zContainsKey) {
                LinkedHashMap linkedHashMap = this.c;
                CallParticipant.ParticipantId participantId = videoTrackParticipantKey.getParticipantId();
                Intrinsics.checkNotNullExpressionValue(participantId, "getParticipantId(...)");
                linkedHashMap.put(participantId, Long.valueOf(j));
            }
        }
    }
}
