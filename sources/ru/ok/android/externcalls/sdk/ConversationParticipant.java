package ru.ok.android.externcalls.sdk;

import java.util.Collections;
import java.util.List;
import ru.ok.android.externcalls.sdk.capabilities.ClientCapabilities;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.id.local.LocalIdMappings;
import ru.ok.android.externcalls.sdk.id.local.LocalParticipantId;
import ru.ok.android.externcalls.sdk.log.GlobalRTCLogger;
import ru.ok.android.webrtc.media_options.MediaOptionState;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.NetworkStatus;

/* JADX INFO: loaded from: classes5.dex */
public class ConversationParticipant {
    private CallParticipant callParticipant;
    private ParticipantId externalId;
    private CallParticipant.ParticipantId internalId;
    private boolean reported;
    private final LocalParticipantId localParticipantId = LocalParticipantId.nextId();
    private int capabilities = 0;

    private ConversationParticipant() {
    }

    static ConversationParticipant fromExternal(ParticipantId participantId, IdMappingWrapper idMappingWrapper) {
        ConversationParticipant conversationParticipant = new ConversationParticipant();
        conversationParticipant.setExternalId(participantId);
        CallParticipant.ParticipantId byExternal = idMappingWrapper.getByExternal(participantId);
        if (byExternal != null) {
            conversationParticipant.setInternalId(byExternal);
        }
        return conversationParticipant;
    }

    static ConversationParticipant fromInternal(CallParticipant.ParticipantId participantId, IdMappingWrapper idMappingWrapper) {
        ConversationParticipant conversationParticipant = new ConversationParticipant();
        conversationParticipant.setInternalId(participantId);
        ParticipantId byInternal = idMappingWrapper.getByInternal(participantId);
        if (byInternal != null) {
            conversationParticipant.setExternalId(byInternal);
        }
        return conversationParticipant;
    }

    public boolean isUseable() {
        CallParticipant callParticipant;
        return (!isReported() || (callParticipant = this.callParticipant) == null || callParticipant.getParticipantId() == null) ? false : true;
    }

    boolean isReported() {
        return this.reported;
    }

    void setReported(boolean z) {
        this.reported = z;
    }

    public CallParticipant getCallParticipant() {
        return this.callParticipant;
    }

    void setCallParticipant(CallParticipant callParticipant, LocalIdMappings localIdMappings) {
        this.callParticipant = callParticipant;
        if (callParticipant != null) {
            this.internalId = callParticipant.getParticipantId();
        }
        localIdMappings.addMappings(this);
    }

    void deAnonymize(CallParticipant callParticipant, ParticipantId participantId, ParticipantId participantId2, LocalIdMappings localIdMappings) {
        this.externalId = participantId2;
        this.callParticipant = callParticipant;
        localIdMappings.deAnonymizeMapping(participantId, this);
    }

    public ParticipantId getExternalId() {
        return this.externalId;
    }

    void setExternalId(ParticipantId participantId) {
        this.externalId = participantId;
    }

    public CallParticipant.ParticipantId getInternalId() {
        return this.internalId;
    }

    void setInternalId(CallParticipant.ParticipantId participantId) {
        this.internalId = participantId;
        CallParticipant callParticipant = this.callParticipant;
        if (callParticipant != null) {
            callParticipant.updateId(participantId);
        }
    }

    public ClientCapabilities getCapabilities() {
        int i;
        CallParticipant callParticipant = this.callParticipant;
        int capabilities = callParticipant != null ? callParticipant.getCapabilities() : 0;
        if (capabilities == 0 && (i = this.capabilities) != 0) {
            capabilities = i;
        }
        return ClientCapabilities.from(capabilities);
    }

    void setCapabilities(ClientCapabilities clientCapabilities) {
        this.capabilities = clientCapabilities.getValue();
    }

    public MediaOptionState getAudioOptionState() {
        CallParticipant callParticipant = this.callParticipant;
        return callParticipant != null ? callParticipant.getAudioOptionState() : MediaOptionState.UNMUTED;
    }

    public MediaOptionState getVideoOptionState() {
        CallParticipant callParticipant = this.callParticipant;
        return callParticipant != null ? callParticipant.getVideoOptionState() : MediaOptionState.UNMUTED;
    }

    public MediaOptionState getScreenshareOptionState() {
        CallParticipant callParticipant = this.callParticipant;
        return callParticipant != null ? callParticipant.getScreenshareOptionState() : MediaOptionState.UNMUTED;
    }

    public boolean isVideoEnabled() {
        CallParticipant callParticipant = this.callParticipant;
        return callParticipant != null && callParticipant.isVideoEnabled();
    }

    public boolean isAudioEnabled() {
        CallParticipant callParticipant = this.callParticipant;
        return callParticipant != null && callParticipant.isAudioEnabled();
    }

    public boolean isScreenCaptureEnabled() {
        CallParticipant callParticipant = this.callParticipant;
        return callParticipant != null && callParticipant.mediaSettings.isScreenCaptureEnabled();
    }

    public boolean isTalking() {
        CallParticipant callParticipant = this.callParticipant;
        return callParticipant != null && callParticipant.isTalkingWithAudioCheck();
    }

    public boolean isPrimarySpeaker() {
        CallParticipant callParticipant = this.callParticipant;
        return callParticipant != null && callParticipant.isPrimarySpeaker();
    }

    public boolean isAdmin() {
        CallParticipant callParticipant = this.callParticipant;
        return callParticipant != null && callParticipant.getRoles().contains(CallParticipant.Role.ADMIN);
    }

    public boolean isCreator() {
        CallParticipant callParticipant = this.callParticipant;
        return callParticipant != null && callParticipant.getRoles().contains(CallParticipant.Role.CREATOR);
    }

    public NetworkStatus getNetworkStatus() {
        CallParticipant callParticipant = this.callParticipant;
        if (callParticipant == null) {
            return NetworkStatus.GOOD;
        }
        return callParticipant.getNetworkStatus();
    }

    public List getMovies() {
        CallParticipant callParticipant = this.callParticipant;
        if (callParticipant == null) {
            return Collections.emptyList();
        }
        return callParticipant.getMovies();
    }

    LocalParticipantId getLocalParticipantId() {
        return this.localParticipantId;
    }

    public String toString() {
        return this.externalId + "|" + this.internalId + "|" + this.callParticipant;
    }

    public void setDeviceIndex(int i, LocalIdMappings localIdMappings) {
        GlobalRTCLogger globalRTCLogger = GlobalRTCLogger.INSTANCE;
        GlobalRTCLogger.log("ConversationParticipant", "updateDeviceIndex " + i + " for " + this.externalId);
        if (this.externalId != null) {
            ParticipantId participantId = this.externalId;
            this.externalId = new ParticipantId(participantId.id, participantId.isAnon, i);
        }
        CallParticipant.ParticipantId participantId2 = this.internalId;
        if (participantId2 != null) {
            this.internalId = new CallParticipant.ParticipantId(participantId2.id, participantId2.type, i);
        }
        CallParticipant callParticipant = this.callParticipant;
        if (callParticipant != null) {
            callParticipant.setDeviceIndex(i);
        }
        localIdMappings.addMappings(this);
    }
}
