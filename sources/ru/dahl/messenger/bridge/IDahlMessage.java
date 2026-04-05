package ru.dahl.messenger.bridge;

/* JADX INFO: compiled from: IDahlMessage.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface IDahlMessage {
    int getDate();

    long getDialogId();

    boolean getForceAvatar();

    long getGroupId();

    int getId();

    boolean hasValidGroupIdFast();

    boolean isUnread();

    boolean isWallMessage();

    void resetLayout();

    void setForceAvatar(boolean z);

    void setIsRead();

    void setWallMessage(boolean z);
}
