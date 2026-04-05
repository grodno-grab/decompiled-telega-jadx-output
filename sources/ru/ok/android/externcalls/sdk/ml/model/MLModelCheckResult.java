package ru.ok.android.externcalls.sdk.ml.model;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MLModelCheckResult.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface MLModelCheckResult {

    /* JADX INFO: compiled from: MLModelCheckResult.kt */
    public interface Enabled extends MLModelCheckResult {
        File getFile();

        /* JADX INFO: compiled from: MLModelCheckResult.kt */
        public static final class ExistentModel implements Enabled {
            private final File file;

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ExistentModel) && Intrinsics.areEqual(this.file, ((ExistentModel) obj).file);
            }

            public int hashCode() {
                return this.file.hashCode();
            }

            public String toString() {
                return "ExistentModel(file=" + this.file + ")";
            }

            public ExistentModel(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                this.file = file;
            }

            @Override // ru.ok.android.externcalls.sdk.ml.model.MLModelCheckResult.Enabled
            public File getFile() {
                return this.file;
            }
        }

        /* JADX INFO: compiled from: MLModelCheckResult.kt */
        public static final class UpdatedModel implements Enabled {
            private final long downloadDurationMs;
            private final File file;
            private final String version;

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof UpdatedModel)) {
                    return false;
                }
                UpdatedModel updatedModel = (UpdatedModel) obj;
                return Intrinsics.areEqual(this.file, updatedModel.file) && Intrinsics.areEqual(this.version, updatedModel.version) && this.downloadDurationMs == updatedModel.downloadDurationMs;
            }

            public int hashCode() {
                return (((this.file.hashCode() * 31) + this.version.hashCode()) * 31) + Long.hashCode(this.downloadDurationMs);
            }

            public String toString() {
                return "UpdatedModel(file=" + this.file + ", version=" + this.version + ", downloadDurationMs=" + this.downloadDurationMs + ")";
            }

            public UpdatedModel(File file, String version, long j) {
                Intrinsics.checkNotNullParameter(file, "file");
                Intrinsics.checkNotNullParameter(version, "version");
                this.file = file;
                this.version = version;
                this.downloadDurationMs = j;
            }

            @Override // ru.ok.android.externcalls.sdk.ml.model.MLModelCheckResult.Enabled
            public File getFile() {
                return this.file;
            }

            public final String getVersion() {
                return this.version;
            }

            public final long getDownloadDurationMs() {
                return this.downloadDurationMs;
            }
        }
    }

    /* JADX INFO: compiled from: MLModelCheckResult.kt */
    public static final class Disabled implements MLModelCheckResult {
        public static final Disabled INSTANCE = new Disabled();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Disabled);
        }

        public int hashCode() {
            return -1300392114;
        }

        public String toString() {
            return "Disabled";
        }

        private Disabled() {
        }
    }
}
