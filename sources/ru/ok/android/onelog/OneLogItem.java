package ru.ok.android.onelog;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class OneLogItem implements Parcelable, Serializable {
    public static final Parcelable.Creator<OneLogItem> CREATOR = new Creator();
    private final String collector;
    private final int count;
    private final List customKeys;
    private final List customValues;
    private final List data;
    private final List groups;
    private final String network;
    private final String operation;
    private final long time;
    private final long timestamp;
    private final int type;
    private final String uid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private OneLogItem(String str, int i, String str2, int i2, long j, String str3, String str4, List list, List list2, List list3, List list4) {
        this.collector = str;
        this.type = i;
        this.operation = str2;
        this.count = i2;
        this.time = j;
        this.uid = str3;
        this.network = str4;
        this.groups = list;
        this.data = list2;
        this.customKeys = list3;
        this.customValues = list4;
        this.timestamp = System.currentTimeMillis();
    }

    private OneLogItem(Parcel parcel) {
        this.collector = parcel.readString();
        this.timestamp = parcel.readLong();
        this.type = parcel.readInt();
        this.operation = parcel.readString();
        this.count = parcel.readInt();
        this.time = parcel.readLong();
        this.uid = parcel.readString();
        this.network = parcel.readString();
        this.groups = parcel.createStringArrayList();
        this.data = parcel.createStringArrayList();
        this.customKeys = parcel.createStringArrayList();
        this.customValues = parcel.createStringArrayList();
    }

    public static Builder builder() {
        return new Builder();
    }

    public String collector() {
        return this.collector;
    }

    public int type() {
        return this.type;
    }

    public String operation() {
        return this.operation;
    }

    public int count() {
        return this.count;
    }

    public long time() {
        return this.time;
    }

    public long timestamp() {
        return this.timestamp;
    }

    public String uid() {
        return this.uid;
    }

    public String network() {
        return this.network;
    }

    public int groupsCount() {
        return this.groups.size();
    }

    public String group(int i) {
        return (String) this.groups.get(i);
    }

    public int dataCount() {
        return this.data.size();
    }

    public String datum(int i) {
        return (String) this.data.get(i);
    }

    public int customCount() {
        return this.customKeys.size();
    }

    public String customKey(int i) {
        return (String) this.customKeys.get(i);
    }

    public String customValue(int i) {
        return (String) this.customValues.get(i);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{collector: ");
        sb.append(this.collector);
        sb.append(", timetamp: ");
        sb.append(this.timestamp);
        sb.append(", type: ");
        sb.append(this.type);
        sb.append(", operation: ");
        sb.append(this.operation);
        sb.append(", time: ");
        sb.append(this.time);
        if (this.uid != null) {
            sb.append(", uid: ");
            sb.append(this.uid);
        }
        if (this.network != null) {
            sb.append(", network: ");
            sb.append(this.network);
        }
        if (this.count != 1) {
            sb.append(", count: ");
            sb.append(this.count);
            sb.append(", ");
        }
        if (!this.data.isEmpty()) {
            sb.append(", data: [");
            for (int i = 0; i < this.data.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append((String) this.data.get(i));
            }
            sb.append("]");
        }
        if (!this.groups.isEmpty()) {
            sb.append(", groups: [");
            for (int i2 = 0; i2 < this.groups.size(); i2++) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append((String) this.groups.get(i2));
            }
            sb.append("]");
        }
        if (!this.customKeys.isEmpty()) {
            sb.append(", custom: {");
            for (int i3 = 0; i3 < this.customKeys.size(); i3++) {
                if (i3 > 0) {
                    sb.append(", ");
                }
                sb.append((String) this.customKeys.get(i3));
                sb.append(": ");
                sb.append((String) this.customValues.get(i3));
            }
            sb.append("}");
        }
        sb.append("}");
        return sb.toString();
    }

    public void log() {
        OneLog.log(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.collector);
        parcel.writeLong(this.timestamp);
        parcel.writeInt(this.type);
        parcel.writeString(this.operation);
        parcel.writeInt(this.count);
        parcel.writeLong(this.time);
        parcel.writeString(this.uid);
        parcel.writeString(this.network);
        parcel.writeStringList(this.groups);
        parcel.writeStringList(this.data);
        parcel.writeStringList(this.customKeys);
        parcel.writeStringList(this.customValues);
    }

    private static final class Creator implements Parcelable.Creator {
        private Creator() {
        }

        @Override // android.os.Parcelable.Creator
        public OneLogItem createFromParcel(Parcel parcel) {
            return new OneLogItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public OneLogItem[] newArray(int i) {
            return new OneLogItem[i];
        }
    }

    public static final class Builder {
        private String collector;
        private int count;
        private ArrayList customKeys;
        private ArrayList customValues;
        private ArrayList data;
        private ArrayList groups;
        private String network;
        private boolean networkIsSet;
        private String operation;
        private long time;
        private int type;
        private String uid;
        private boolean uidIsSet;

        private Builder() {
            init();
        }

        private void init() {
            this.collector = null;
            this.type = -1;
            this.operation = null;
            this.count = 1;
            this.time = 0L;
            this.uid = null;
            this.uidIsSet = false;
            this.network = null;
            this.networkIsSet = false;
            this.groups = null;
            this.data = null;
            this.customKeys = null;
            this.customValues = null;
        }

        public Builder setCollector(String str) {
            this.collector = str;
            return this;
        }

        public Builder setType(int i) {
            this.type = i;
            return this;
        }

        public Builder setOperation(String str) {
            this.operation = str;
            return this;
        }

        public Builder setCount(int i) {
            if (i < 1) {
                throw new IllegalArgumentException("Illegal count " + i);
            }
            this.count = i;
            return this;
        }

        public Builder setTime(long j) {
            if (j < 0) {
                throw new IllegalArgumentException("Illegal time " + j);
            }
            this.time = j;
            return this;
        }

        public Builder setUid(String str) {
            this.uid = str;
            this.uidIsSet = true;
            return this;
        }

        public Builder setCustom(String str, String str2) {
            int iIndexOf;
            ArrayList arrayList = this.customKeys;
            ArrayList arrayList2 = this.customValues;
            if (str2 == null) {
                if (arrayList != null && (iIndexOf = arrayList.indexOf(str)) >= 0) {
                    arrayList.remove(iIndexOf);
                    arrayList2.remove(iIndexOf);
                }
            } else if (arrayList != null) {
                int iIndexOf2 = arrayList.indexOf(str);
                if (iIndexOf2 >= 0) {
                    arrayList2.set(iIndexOf2, str2);
                } else {
                    arrayList.add(str);
                    arrayList2.add(str2);
                }
            } else {
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                arrayList3.add(str);
                arrayList4.add(str2);
                this.customKeys = arrayList3;
                this.customValues = arrayList4;
            }
            return this;
        }

        public OneLogItem build() {
            String str = this.collector;
            int i = this.type;
            String str2 = this.operation;
            int i2 = this.count;
            long j = this.time;
            String strBuildUserId = buildUserId();
            String strBuildNetworkClass = buildNetworkClass();
            List listMoveNonNullList = moveNonNullList(this.groups);
            List listMoveNonNullList2 = moveNonNullList(this.data);
            List listMoveNonNullList3 = moveNonNullList(this.customKeys);
            List listMoveNonNullList4 = moveNonNullList(this.customValues);
            init();
            if (str == null) {
                throw new IllegalStateException("Collector not set");
            }
            if (str2 == null) {
                throw new IllegalStateException("Operation not set");
            }
            return new OneLogItem(str, i, str2, i2, j, strBuildUserId, strBuildNetworkClass, listMoveNonNullList, listMoveNonNullList2, listMoveNonNullList3, listMoveNonNullList4);
        }

        private String buildUserId() {
            if (this.uidIsSet) {
                return this.uid;
            }
            return null;
        }

        private String buildNetworkClass() {
            if (this.networkIsSet) {
                return this.network;
            }
            return null;
        }

        private static List moveNonNullList(List list) {
            return list == null ? Collections.emptyList() : list;
        }
    }
}
