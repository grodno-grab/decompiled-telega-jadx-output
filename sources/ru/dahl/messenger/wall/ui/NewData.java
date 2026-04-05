package ru.dahl.messenger.wall.ui;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.bridge.IDahlMessage;

/* JADX INFO: compiled from: WallState.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NewData {
    private final boolean clearOld;
    private final List<IDahlMessage> messages;

    /* JADX WARN: Multi-variable type inference failed */
    public NewData() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewData copy$default(NewData newData, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = newData.clearOld;
        }
        if ((i & 2) != 0) {
            list = newData.messages;
        }
        return newData.copy(z, list);
    }

    public final boolean component1() {
        return this.clearOld;
    }

    public final List<IDahlMessage> component2() {
        return this.messages;
    }

    public final NewData copy(boolean z, List<? extends IDahlMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new NewData(z, messages);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewData)) {
            return false;
        }
        NewData newData = (NewData) obj;
        return this.clearOld == newData.clearOld && Intrinsics.areEqual(this.messages, newData.messages);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.clearOld) * 31) + this.messages.hashCode();
    }

    public String toString() {
        return "NewData(clearOld=" + this.clearOld + ", messages=" + this.messages + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NewData(boolean z, List<? extends IDahlMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.clearOld = z;
        this.messages = messages;
    }

    public final boolean getClearOld() {
        return this.clearOld;
    }

    public /* synthetic */ NewData(boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<IDahlMessage> getMessages() {
        return this.messages;
    }
}
