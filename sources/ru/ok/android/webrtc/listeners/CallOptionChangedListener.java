package ru.ok.android.webrtc.listeners;

/* JADX INFO: loaded from: classes5.dex */
public interface CallOptionChangedListener {
    void onAdminInCallChanged();

    void onAnonJoinForbiddenChanged();

    void onAsrOnlineAvailableChanged();

    void onFeedbackEnabledChanged();

    void onRecurringChanged();

    void onWaitForAdminChanged();

    void onWaitingHallEnabledChanged();
}
