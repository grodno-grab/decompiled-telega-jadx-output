package ru.ok.android.webrtc.record;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.signaling.record.event.SignalingRecordInfo;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CallRecordDescriptionKt {
    public static final CallRecordDescription toCallRecordDescription(SignalingRecordInfo signalingRecordInfo) {
        Intrinsics.checkNotNullParameter(signalingRecordInfo, "<this>");
        return new CallRecordDescription(signalingRecordInfo.getRecordMovieId(), signalingRecordInfo.getRecordType(), signalingRecordInfo.getInitiator(), signalingRecordInfo.getRecordStartTime(), signalingRecordInfo.getRecordExternalMovieId(), signalingRecordInfo.getRecordExternalOwnerId());
    }
}
