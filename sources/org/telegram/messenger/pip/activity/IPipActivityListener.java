package org.telegram.messenger.pip.activity;

/* JADX INFO: loaded from: classes4.dex */
public interface IPipActivityListener {
    default void onCompleteEnterToPip() {
    }

    default void onCompleteExitFromPip(boolean z) {
    }

    default void onStartEnterToPip() {
    }

    default void onStartExitFromPip(boolean z) {
    }
}
