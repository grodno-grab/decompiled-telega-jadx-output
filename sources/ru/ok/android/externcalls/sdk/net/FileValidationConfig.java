package ru.ok.android.externcalls.sdk.net;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.hash.HashAlgorithm;

/* JADX INFO: compiled from: FileValidationConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FileValidationConfig {
    private final String expectedChecksum;
    private final HashAlgorithm hashAlgorithm;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileValidationConfig)) {
            return false;
        }
        FileValidationConfig fileValidationConfig = (FileValidationConfig) obj;
        return Intrinsics.areEqual(this.expectedChecksum, fileValidationConfig.expectedChecksum) && this.hashAlgorithm == fileValidationConfig.hashAlgorithm;
    }

    public int hashCode() {
        return (this.expectedChecksum.hashCode() * 31) + this.hashAlgorithm.hashCode();
    }

    public String toString() {
        return "FileValidationConfig(expectedChecksum=" + this.expectedChecksum + ", hashAlgorithm=" + this.hashAlgorithm + ")";
    }

    public FileValidationConfig(String expectedChecksum, HashAlgorithm hashAlgorithm) {
        Intrinsics.checkNotNullParameter(expectedChecksum, "expectedChecksum");
        Intrinsics.checkNotNullParameter(hashAlgorithm, "hashAlgorithm");
        this.expectedChecksum = expectedChecksum;
        this.hashAlgorithm = hashAlgorithm;
    }

    public final String getExpectedChecksum() {
        return this.expectedChecksum;
    }

    public final HashAlgorithm getHashAlgorithm() {
        return this.hashAlgorithm;
    }
}
