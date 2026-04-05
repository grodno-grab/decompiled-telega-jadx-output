package ru.ok.android.webrtc.enumerator.camera;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CameraInfo {
    public final String a;
    public final List b;

    public static final class Back extends CameraInfo {
        public final String c;
        public final List d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Back(String cameraId, List cameraParameterList) {
            super(cameraId, cameraParameterList, null);
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            Intrinsics.checkNotNullParameter(cameraParameterList, "cameraParameterList");
            this.c = cameraId;
            this.d = cameraParameterList;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Back)) {
                return false;
            }
            Back back = (Back) obj;
            return Intrinsics.areEqual(this.c, back.c) && Intrinsics.areEqual(this.d, back.d);
        }

        @Override // ru.ok.android.webrtc.enumerator.camera.CameraInfo
        public String getCameraId() {
            return this.c;
        }

        @Override // ru.ok.android.webrtc.enumerator.camera.CameraInfo
        public List getCameraParameterList() {
            return this.d;
        }

        public int hashCode() {
            return this.d.hashCode() + (this.c.hashCode() * 31);
        }

        public String toString() {
            return "Back(cameraId=" + this.c + ", cameraParameterList=" + this.d + ")";
        }
    }

    public static final class Front extends CameraInfo {
        public final String c;
        public final List d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Front(String cameraId, List cameraParameterList) {
            super(cameraId, cameraParameterList, null);
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            Intrinsics.checkNotNullParameter(cameraParameterList, "cameraParameterList");
            this.c = cameraId;
            this.d = cameraParameterList;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Front)) {
                return false;
            }
            Front front = (Front) obj;
            return Intrinsics.areEqual(this.c, front.c) && Intrinsics.areEqual(this.d, front.d);
        }

        @Override // ru.ok.android.webrtc.enumerator.camera.CameraInfo
        public String getCameraId() {
            return this.c;
        }

        @Override // ru.ok.android.webrtc.enumerator.camera.CameraInfo
        public List getCameraParameterList() {
            return this.d;
        }

        public int hashCode() {
            return this.d.hashCode() + (this.c.hashCode() * 31);
        }

        public String toString() {
            return "Front(cameraId=" + this.c + ", cameraParameterList=" + this.d + ")";
        }
    }

    public static final class Unknown extends CameraInfo {
        public final String c;
        public final List d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unknown(String cameraId, List cameraParameterList) {
            super(cameraId, cameraParameterList, null);
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            Intrinsics.checkNotNullParameter(cameraParameterList, "cameraParameterList");
            this.c = cameraId;
            this.d = cameraParameterList;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Unknown)) {
                return false;
            }
            Unknown unknown = (Unknown) obj;
            return Intrinsics.areEqual(this.c, unknown.c) && Intrinsics.areEqual(this.d, unknown.d);
        }

        @Override // ru.ok.android.webrtc.enumerator.camera.CameraInfo
        public String getCameraId() {
            return this.c;
        }

        @Override // ru.ok.android.webrtc.enumerator.camera.CameraInfo
        public List getCameraParameterList() {
            return this.d;
        }

        public int hashCode() {
            return this.d.hashCode() + (this.c.hashCode() * 31);
        }

        public String toString() {
            return "Unknown(cameraId=" + this.c + ", cameraParameterList=" + this.d + ")";
        }
    }

    public CameraInfo(String str, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this.a = str;
        this.b = list;
    }

    public abstract String getCameraId();

    public abstract List getCameraParameterList();
}
