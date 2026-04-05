package ru.ok.android.externcalls.sdk.id;

import android.os.Parcel;
import android.os.Parcelable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantId implements Parcelable, Serializable {
    public static final Parcelable.Creator<ParticipantId> CREATOR = new Parcelable.Creator() { // from class: ru.ok.android.externcalls.sdk.id.ParticipantId.1
        @Override // android.os.Parcelable.Creator
        public ParticipantId createFromParcel(Parcel parcel) {
            return new ParticipantId(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ParticipantId[] newArray(int i) {
            return new ParticipantId[i];
        }
    };
    public final int deviceIndex;
    public final String id;
    public final boolean isAnon;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ParticipantId(String str, boolean z, int i) {
        this.id = str;
        this.isAnon = z;
        this.deviceIndex = i;
    }

    private ParticipantId(Parcel parcel) {
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.id = string;
        this.isAnon = parcel.readByte() != 0;
        this.deviceIndex = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeByte(this.isAnon ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.deviceIndex);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ParticipantId.class != obj.getClass()) {
            return false;
        }
        ParticipantId participantId = (ParticipantId) obj;
        if (this.deviceIndex == participantId.deviceIndex && this.isAnon == participantId.isAnon) {
            return this.id.equals(participantId.id);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.id, Boolean.valueOf(this.isAnon), Integer.valueOf(this.deviceIndex));
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.isAnon) {
            str = "anon{" + this.id + "}";
        } else {
            str = "{" + this.id + "}";
        }
        sb.append(str);
        sb.append(":d");
        sb.append(this.deviceIndex);
        return sb.toString();
    }

    public String toStringValue() {
        return this.id + StringUtils.PROCESS_POSTFIX_DELIMITER + this.deviceIndex;
    }

    public static ParticipantId fromStringValue(String str) {
        String[] strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        return new ParticipantId(strArrSplit[0], false, strArrSplit.length > 1 ? Integer.parseInt(strArrSplit[1]) : 0);
    }

    public static ParticipantId withoutDeviceId(String str, boolean z) {
        return new ParticipantId(str, z, 0);
    }

    public static ParticipantId authorized(String str) {
        return new ParticipantId(str, false, 0);
    }
}
