package ru.dahl.messenger.calls.entity;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Participant.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantKt {

    /* JADX INFO: compiled from: Participant.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ru.ok.android.webrtc.media_options.MediaOptionState.values().length];
            try {
                iArr[ru.ok.android.webrtc.media_options.MediaOptionState.UNMUTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ru.ok.android.webrtc.media_options.MediaOptionState.UNMUTED_BUT_MUTED_ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ru.ok.android.webrtc.media_options.MediaOptionState.MUTED_PERMANENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ru.ok.android.webrtc.media_options.MediaOptionState.MUTED_PERMANENT_BUT_UNMUTED_ONCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaOptionState getMediaOptionState(ru.ok.android.webrtc.media_options.MediaOptionState mediaOptionState) {
        int i = WhenMappings.$EnumSwitchMapping$0[mediaOptionState.ordinal()];
        if (i == 1) {
            return MediaOptionState.UNMUTED;
        }
        if (i == 2) {
            return MediaOptionState.UNMUTED_BUT_MUTED_ONCE;
        }
        if (i == 3) {
            return MediaOptionState.MUTED_PERMANENT;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return MediaOptionState.MUTED_PERMANENT_BUT_UNMUTED_ONCE;
    }
}
