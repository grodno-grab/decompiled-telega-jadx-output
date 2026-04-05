package ru.ok.android.webrtc.signaling.command.merge;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.signaling.command.SignalingCommand;
import ru.ok.android.webrtc.signaling.command.SignalingCommandChangeMediaSettings;
import ru.ok.android.webrtc.signaling.command.merge.SignalingCommandMerge;

/* JADX INFO: loaded from: classes5.dex */
public final class MergeCommandChangeMediaSettings extends SignalingCommandMerge {
    public final SignalingCommandChangeMediaSettings a;

    public MergeCommandChangeMediaSettings(SignalingCommandChangeMediaSettings command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.a = command;
    }

    @Override // ru.ok.android.webrtc.signaling.command.merge.SignalingCommandMerge
    public SignalingCommandMerge.Result mergeWith(SignalingCommand signalingCommand) {
        return signalingCommand instanceof SignalingCommandChangeMediaSettings ? new SignalingCommandMerge.Result.Replace(this.a) : SignalingCommandMerge.Result.Continue.INSTANCE;
    }
}
