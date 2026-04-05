package ru.ok.android.externcalls.analytics.internal.event;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent;

/* JADX INFO: compiled from: EventChannel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class EventChannel implements Parcelable {
    private final String apiMethod;
    private final String application;
    private final String collector;
    private final boolean isExternal;
    private final String key;
    private final String platform;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<EventChannel> CREATOR = new Parcelable.Creator() { // from class: ru.ok.android.externcalls.analytics.internal.event.EventChannel$Companion$CREATOR$1
        @Override // android.os.Parcelable.Creator
        public EventChannel createFromParcel(Parcel parcel) {
            if (parcel == null) {
                return null;
            }
            String string = parcel.readString();
            if (string == null) {
                string = "";
            }
            return new EventChannel(string, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() > 0);
        }

        @Override // android.os.Parcelable.Creator
        public EventChannel[] newArray(int i) {
            return new EventChannel[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventChannel)) {
            return false;
        }
        EventChannel eventChannel = (EventChannel) obj;
        return Intrinsics.areEqual(this.apiMethod, eventChannel.apiMethod) && Intrinsics.areEqual(this.collector, eventChannel.collector) && Intrinsics.areEqual(this.application, eventChannel.application) && Intrinsics.areEqual(this.platform, eventChannel.platform) && this.isExternal == eventChannel.isExternal;
    }

    public int hashCode() {
        int iHashCode = this.apiMethod.hashCode() * 31;
        String str = this.collector;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.application;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.platform;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.isExternal);
    }

    public String toString() {
        return "EventChannel(apiMethod=" + this.apiMethod + ", collector=" + this.collector + ", application=" + this.application + ", platform=" + this.platform + ", isExternal=" + this.isExternal + ")";
    }

    public EventChannel(String apiMethod, String str, String str2, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(apiMethod, "apiMethod");
        this.apiMethod = apiMethod;
        this.collector = str;
        this.application = str2;
        this.platform = str3;
        this.isExternal = z;
        this.key = "m_" + apiMethod + "_c_" + (str == null ? "" : str);
    }

    public /* synthetic */ EventChannel(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? false : z);
    }

    public final String getApiMethod() {
        return this.apiMethod;
    }

    public final String getCollector() {
        return this.collector;
    }

    public final String getApplication() {
        return this.application;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final boolean isExternal() {
        return this.isExternal;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean matches(CallAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return Intrinsics.areEqual(event.getApiMethodName(), this.apiMethod) && Intrinsics.areEqual(event.getCollector(), this.collector);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.apiMethod);
        dest.writeString(this.collector);
        dest.writeString(this.application);
        dest.writeString(this.platform);
        dest.writeInt(this.isExternal ? 1 : 0);
    }

    /* JADX INFO: compiled from: EventChannel.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
