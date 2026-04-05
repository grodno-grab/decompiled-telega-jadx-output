package ru.dahl.messenger.data.entity;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Service.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Service {
    private final String description;
    private final String id;
    private final String state;
    private final String title;

    public static /* synthetic */ Service copy$default(Service service, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = service.id;
        }
        if ((i & 2) != 0) {
            str2 = service.state;
        }
        if ((i & 4) != 0) {
            str3 = service.title;
        }
        if ((i & 8) != 0) {
            str4 = service.description;
        }
        return service.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.state;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.description;
    }

    public final Service copy(String id, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new Service(id, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Service)) {
            return false;
        }
        Service service = (Service) obj;
        return Intrinsics.areEqual(this.id, service.id) && Intrinsics.areEqual(this.state, service.state) && Intrinsics.areEqual(this.title, service.title) && Intrinsics.areEqual(this.description, service.description);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.state;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "Service(id=" + this.id + ", state=" + this.state + ", title=" + this.title + ", description=" + this.description + ")";
    }

    public Service(String id, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.state = str;
        this.title = str2;
        this.description = str3;
    }

    public final String getId() {
        return this.id;
    }

    public final String getState() {
        return this.state;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }
}
