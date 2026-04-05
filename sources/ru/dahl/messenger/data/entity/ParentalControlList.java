package ru.dahl.messenger.data.entity;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Service.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ParentalControlList {
    private final Set<Long> bots;
    private final Set<Long> channels;
    private final Set<Long> chats;
    private final Set<Long> users;

    public ParentalControlList() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParentalControlList copy$default(ParentalControlList parentalControlList, Set set, Set set2, Set set3, Set set4, int i, Object obj) {
        if ((i & 1) != 0) {
            set = parentalControlList.users;
        }
        if ((i & 2) != 0) {
            set2 = parentalControlList.chats;
        }
        if ((i & 4) != 0) {
            set3 = parentalControlList.bots;
        }
        if ((i & 8) != 0) {
            set4 = parentalControlList.channels;
        }
        return parentalControlList.copy(set, set2, set3, set4);
    }

    public final Set<Long> component1() {
        return this.users;
    }

    public final Set<Long> component2() {
        return this.chats;
    }

    public final Set<Long> component3() {
        return this.bots;
    }

    public final Set<Long> component4() {
        return this.channels;
    }

    public final ParentalControlList copy(Set<Long> users, Set<Long> chats, Set<Long> bots, Set<Long> channels) {
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(chats, "chats");
        Intrinsics.checkNotNullParameter(bots, "bots");
        Intrinsics.checkNotNullParameter(channels, "channels");
        return new ParentalControlList(users, chats, bots, channels);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParentalControlList)) {
            return false;
        }
        ParentalControlList parentalControlList = (ParentalControlList) obj;
        return Intrinsics.areEqual(this.users, parentalControlList.users) && Intrinsics.areEqual(this.chats, parentalControlList.chats) && Intrinsics.areEqual(this.bots, parentalControlList.bots) && Intrinsics.areEqual(this.channels, parentalControlList.channels);
    }

    public int hashCode() {
        return (((((this.users.hashCode() * 31) + this.chats.hashCode()) * 31) + this.bots.hashCode()) * 31) + this.channels.hashCode();
    }

    public String toString() {
        return "ParentalControlList(users=" + this.users + ", chats=" + this.chats + ", bots=" + this.bots + ", channels=" + this.channels + ")";
    }

    public ParentalControlList(Set<Long> users, Set<Long> chats, Set<Long> bots, Set<Long> channels) {
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(chats, "chats");
        Intrinsics.checkNotNullParameter(bots, "bots");
        Intrinsics.checkNotNullParameter(channels, "channels");
        this.users = users;
        this.chats = chats;
        this.bots = bots;
        this.channels = channels;
    }

    public /* synthetic */ ParentalControlList(Set set, Set set2, Set set3, Set set4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SetsKt.emptySet() : set, (i & 2) != 0 ? SetsKt.emptySet() : set2, (i & 4) != 0 ? SetsKt.emptySet() : set3, (i & 8) != 0 ? SetsKt.emptySet() : set4);
    }

    public final Set<Long> getUsers() {
        return this.users;
    }

    public final Set<Long> getChats() {
        return this.chats;
    }

    public final Set<Long> getBots() {
        return this.bots;
    }

    public final Set<Long> getChannels() {
        return this.channels;
    }
}
