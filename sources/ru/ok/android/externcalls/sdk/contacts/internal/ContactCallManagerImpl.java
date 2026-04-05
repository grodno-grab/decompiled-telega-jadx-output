package ru.ok.android.externcalls.sdk.contacts.internal;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.webrtc.listeners.CallContactCallListener;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: compiled from: ContactCallManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ContactCallManagerImpl implements CallContactCallListener {
    private boolean iAmAnonymous;
    private final boolean iWasInitiallyAnonymous;
    private final CopyOnWriteArraySet listeners;
    private final ParticipantStore participantsStore;

    public ContactCallManagerImpl(ParticipantStore participantsStore, boolean z) {
        Intrinsics.checkNotNullParameter(participantsStore, "participantsStore");
        this.participantsStore = participantsStore;
        this.listeners = new CopyOnWriteArraySet();
        this.iWasInitiallyAnonymous = z;
        this.iAmAnonymous = z;
    }

    public boolean getIAmAnonymous() {
        return this.iAmAnonymous;
    }

    @Override // ru.ok.android.webrtc.listeners.CallContactCallListener
    public void onDecorativeParticipantIdChanged(CallContactCallListener.DecorativeParticipantIdChanged info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ConversationParticipant me2 = this.participantsStore.getMe();
        CallParticipant callParticipant = me2 != null ? me2.getCallParticipant() : null;
        if (callParticipant != null && getIAmAnonymous() && Intrinsics.areEqual(info.getOriginalParticipantId(), callParticipant.getParticipantId())) {
            this.iAmAnonymous = false;
            notifyContactCallStateChanged();
        }
    }

    private final void notifyContactCallStateChanged() {
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }
}
