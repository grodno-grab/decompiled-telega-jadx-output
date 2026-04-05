package ru.dahl.messenger.calls.entity;

import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.ok.android.externcalls.sdk.ConversationParticipant;

/* JADX INFO: compiled from: Participant.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Participant {
    private final boolean audioEnabled;
    private final MediaOptionState audioState;
    private final String displayName;
    private final String id;
    private final boolean isAdmin;
    private final boolean isCreator;
    private final boolean isPrimarySpeaker;
    private final boolean isTalking;
    private final NetworkStatus networkStatus;
    private final boolean screenCaptureEnabled;
    private final MediaOptionState screenShareState;
    private final boolean videoEnabled;
    private final MediaOptionState videoState;

    /* JADX INFO: compiled from: Participant.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ru.ok.android.webrtc.participant.NetworkStatus.values().length];
            try {
                iArr[ru.ok.android.webrtc.participant.NetworkStatus.GOOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ru.ok.android.webrtc.participant.NetworkStatus.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ru.ok.android.webrtc.participant.NetworkStatus.BAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.isAdmin;
    }

    public final boolean component11() {
        return this.isCreator;
    }

    public final NetworkStatus component12() {
        return this.networkStatus;
    }

    public final String component13() {
        return this.displayName;
    }

    public final MediaOptionState component2() {
        return this.audioState;
    }

    public final MediaOptionState component3() {
        return this.videoState;
    }

    public final MediaOptionState component4() {
        return this.screenShareState;
    }

    public final boolean component5() {
        return this.videoEnabled;
    }

    public final boolean component6() {
        return this.audioEnabled;
    }

    public final boolean component7() {
        return this.screenCaptureEnabled;
    }

    public final boolean component8() {
        return this.isTalking;
    }

    public final boolean component9() {
        return this.isPrimarySpeaker;
    }

    public final Participant copy(String id, MediaOptionState audioState, MediaOptionState videoState, MediaOptionState screenShareState, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, NetworkStatus networkStatus, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(audioState, "audioState");
        Intrinsics.checkNotNullParameter(videoState, "videoState");
        Intrinsics.checkNotNullParameter(screenShareState, "screenShareState");
        Intrinsics.checkNotNullParameter(networkStatus, "networkStatus");
        return new Participant(id, audioState, videoState, screenShareState, z, z2, z3, z4, z5, z6, z7, networkStatus, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Participant)) {
            return false;
        }
        Participant participant = (Participant) obj;
        return Intrinsics.areEqual(this.id, participant.id) && this.audioState == participant.audioState && this.videoState == participant.videoState && this.screenShareState == participant.screenShareState && this.videoEnabled == participant.videoEnabled && this.audioEnabled == participant.audioEnabled && this.screenCaptureEnabled == participant.screenCaptureEnabled && this.isTalking == participant.isTalking && this.isPrimarySpeaker == participant.isPrimarySpeaker && this.isAdmin == participant.isAdmin && this.isCreator == participant.isCreator && this.networkStatus == participant.networkStatus && Intrinsics.areEqual(this.displayName, participant.displayName);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.id.hashCode() * 31) + this.audioState.hashCode()) * 31) + this.videoState.hashCode()) * 31) + this.screenShareState.hashCode()) * 31) + Boolean.hashCode(this.videoEnabled)) * 31) + Boolean.hashCode(this.audioEnabled)) * 31) + Boolean.hashCode(this.screenCaptureEnabled)) * 31) + Boolean.hashCode(this.isTalking)) * 31) + Boolean.hashCode(this.isPrimarySpeaker)) * 31) + Boolean.hashCode(this.isAdmin)) * 31) + Boolean.hashCode(this.isCreator)) * 31) + this.networkStatus.hashCode()) * 31;
        String str = this.displayName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "Participant(id=" + this.id + ", audioState=" + this.audioState + ", videoState=" + this.videoState + ", screenShareState=" + this.screenShareState + ", videoEnabled=" + this.videoEnabled + ", audioEnabled=" + this.audioEnabled + ", screenCaptureEnabled=" + this.screenCaptureEnabled + ", isTalking=" + this.isTalking + ", isPrimarySpeaker=" + this.isPrimarySpeaker + ", isAdmin=" + this.isAdmin + ", isCreator=" + this.isCreator + ", networkStatus=" + this.networkStatus + ", displayName=" + this.displayName + ")";
    }

    public Participant(String id, MediaOptionState audioState, MediaOptionState videoState, MediaOptionState screenShareState, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, NetworkStatus networkStatus, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(audioState, "audioState");
        Intrinsics.checkNotNullParameter(videoState, "videoState");
        Intrinsics.checkNotNullParameter(screenShareState, "screenShareState");
        Intrinsics.checkNotNullParameter(networkStatus, "networkStatus");
        this.id = id;
        this.audioState = audioState;
        this.videoState = videoState;
        this.screenShareState = screenShareState;
        this.videoEnabled = z;
        this.audioEnabled = z2;
        this.screenCaptureEnabled = z3;
        this.isTalking = z4;
        this.isPrimarySpeaker = z5;
        this.isAdmin = z6;
        this.isCreator = z7;
        this.networkStatus = networkStatus;
        this.displayName = str;
    }

    public /* synthetic */ Participant(String str, MediaOptionState mediaOptionState, MediaOptionState mediaOptionState2, MediaOptionState mediaOptionState3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, NetworkStatus networkStatus, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, mediaOptionState, mediaOptionState2, mediaOptionState3, z, z2, z3, z4, z5, z6, z7, networkStatus, (i & 4096) != 0 ? null : str2);
    }

    public final String getId() {
        return this.id;
    }

    public final MediaOptionState getAudioState() {
        return this.audioState;
    }

    public final MediaOptionState getVideoState() {
        return this.videoState;
    }

    public final MediaOptionState getScreenShareState() {
        return this.screenShareState;
    }

    public final boolean getVideoEnabled() {
        return this.videoEnabled;
    }

    public final boolean getAudioEnabled() {
        return this.audioEnabled;
    }

    public final boolean getScreenCaptureEnabled() {
        return this.screenCaptureEnabled;
    }

    public final boolean isTalking() {
        return this.isTalking;
    }

    public final boolean isPrimarySpeaker() {
        return this.isPrimarySpeaker;
    }

    public final boolean isAdmin() {
        return this.isAdmin;
    }

    public final boolean isCreator() {
        return this.isCreator;
    }

    public final NetworkStatus getNetworkStatus() {
        return this.networkStatus;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Participant(ConversationParticipant participant, Map<Long, String> displayNames) {
        NetworkStatus networkStatus;
        Intrinsics.checkNotNullParameter(participant, "participant");
        Intrinsics.checkNotNullParameter(displayNames, "displayNames");
        String id = participant.getExternalId().id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        ru.ok.android.webrtc.media_options.MediaOptionState audioOptionState = participant.getAudioOptionState();
        Intrinsics.checkNotNullExpressionValue(audioOptionState, "getAudioOptionState(...)");
        MediaOptionState mediaOptionState = ParticipantKt.getMediaOptionState(audioOptionState);
        ru.ok.android.webrtc.media_options.MediaOptionState videoOptionState = participant.getVideoOptionState();
        Intrinsics.checkNotNullExpressionValue(videoOptionState, "getVideoOptionState(...)");
        MediaOptionState mediaOptionState2 = ParticipantKt.getMediaOptionState(videoOptionState);
        ru.ok.android.webrtc.media_options.MediaOptionState screenshareOptionState = participant.getScreenshareOptionState();
        Intrinsics.checkNotNullExpressionValue(screenshareOptionState, "getScreenshareOptionState(...)");
        MediaOptionState mediaOptionState3 = ParticipantKt.getMediaOptionState(screenshareOptionState);
        boolean zIsVideoEnabled = participant.isVideoEnabled();
        boolean zIsAudioEnabled = participant.isAudioEnabled();
        boolean zIsScreenCaptureEnabled = participant.isScreenCaptureEnabled();
        boolean zIsTalking = participant.isTalking();
        boolean zIsPrimarySpeaker = participant.isPrimarySpeaker();
        boolean zIsAdmin = participant.isAdmin();
        boolean zIsCreator = participant.isCreator();
        int i = WhenMappings.$EnumSwitchMapping$0[participant.getNetworkStatus().ordinal()];
        if (i == 1) {
            networkStatus = NetworkStatus.GOOD;
        } else if (i == 2) {
            networkStatus = NetworkStatus.MEDIUM;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            networkStatus = NetworkStatus.BAD;
        }
        String id2 = participant.getExternalId().id;
        Intrinsics.checkNotNullExpressionValue(id2, "id");
        Long longOrNull = StringsKt.toLongOrNull(id2);
        this(id, mediaOptionState, mediaOptionState2, mediaOptionState3, zIsVideoEnabled, zIsAudioEnabled, zIsScreenCaptureEnabled, zIsTalking, zIsPrimarySpeaker, zIsAdmin, zIsCreator, networkStatus, longOrNull != null ? displayNames.get(Long.valueOf(longOrNull.longValue())) : null);
    }
}
