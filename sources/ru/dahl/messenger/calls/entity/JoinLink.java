package ru.dahl.messenger.calls.entity;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JoinLink.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class JoinLink {
    private final boolean isExisting;
    private final String link;

    public JoinLink(String link, boolean z) {
        Intrinsics.checkNotNullParameter(link, "link");
        this.link = link;
        this.isExisting = z;
    }

    public final String getLink() {
        return this.link;
    }

    public final boolean isExisting() {
        return this.isExisting;
    }
}
