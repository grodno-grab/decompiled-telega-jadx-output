package ru.ok.android.externcalls.analytics.config;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UploadConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UploadConfig {
    public static final Companion Companion = new Companion(null);
    private final Function0 autoDetectFileCompressionProvider;
    private final Function0 compressContentProvider;
    private final Function0 disableUploadWhenCallIsActiveProvider;
    private final Function0 maxEventCountProvider;
    private final Function0 maxFileLengthKbProvider;
    private final Function0 maxLocalCacheFileCountProvider;
    private final long maxTimeToUploadMillis;
    private final long silenceToUploadMillis;
    private final Function0 timeToUploadNextMsProvider;
    private final Executor uploadExecutor;
    private final int uploadJobId;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadConfig)) {
            return false;
        }
        UploadConfig uploadConfig = (UploadConfig) obj;
        return this.uploadJobId == uploadConfig.uploadJobId && Intrinsics.areEqual(this.uploadExecutor, uploadConfig.uploadExecutor) && this.maxTimeToUploadMillis == uploadConfig.maxTimeToUploadMillis && this.silenceToUploadMillis == uploadConfig.silenceToUploadMillis && Intrinsics.areEqual(this.maxFileLengthKbProvider, uploadConfig.maxFileLengthKbProvider) && Intrinsics.areEqual(this.maxEventCountProvider, uploadConfig.maxEventCountProvider) && Intrinsics.areEqual(this.maxLocalCacheFileCountProvider, uploadConfig.maxLocalCacheFileCountProvider) && Intrinsics.areEqual(this.timeToUploadNextMsProvider, uploadConfig.timeToUploadNextMsProvider) && Intrinsics.areEqual(this.compressContentProvider, uploadConfig.compressContentProvider) && Intrinsics.areEqual(this.disableUploadWhenCallIsActiveProvider, uploadConfig.disableUploadWhenCallIsActiveProvider) && Intrinsics.areEqual(this.autoDetectFileCompressionProvider, uploadConfig.autoDetectFileCompressionProvider);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.uploadJobId) * 31;
        Executor executor = this.uploadExecutor;
        int iHashCode2 = (((((iHashCode + (executor == null ? 0 : executor.hashCode())) * 31) + Long.hashCode(this.maxTimeToUploadMillis)) * 31) + Long.hashCode(this.silenceToUploadMillis)) * 31;
        Function0 function0 = this.maxFileLengthKbProvider;
        int iHashCode3 = (iHashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0 function02 = this.maxEventCountProvider;
        int iHashCode4 = (iHashCode3 + (function02 == null ? 0 : function02.hashCode())) * 31;
        Function0 function03 = this.maxLocalCacheFileCountProvider;
        int iHashCode5 = (iHashCode4 + (function03 == null ? 0 : function03.hashCode())) * 31;
        Function0 function04 = this.timeToUploadNextMsProvider;
        int iHashCode6 = (iHashCode5 + (function04 == null ? 0 : function04.hashCode())) * 31;
        Function0 function05 = this.compressContentProvider;
        int iHashCode7 = (iHashCode6 + (function05 == null ? 0 : function05.hashCode())) * 31;
        Function0 function06 = this.disableUploadWhenCallIsActiveProvider;
        int iHashCode8 = (iHashCode7 + (function06 == null ? 0 : function06.hashCode())) * 31;
        Function0 function07 = this.autoDetectFileCompressionProvider;
        return iHashCode8 + (function07 != null ? function07.hashCode() : 0);
    }

    public String toString() {
        return "UploadConfig(uploadJobId=" + this.uploadJobId + ", uploadExecutor=" + this.uploadExecutor + ", maxTimeToUploadMillis=" + this.maxTimeToUploadMillis + ", silenceToUploadMillis=" + this.silenceToUploadMillis + ", maxFileLengthKbProvider=" + this.maxFileLengthKbProvider + ", maxEventCountProvider=" + this.maxEventCountProvider + ", maxLocalCacheFileCountProvider=" + this.maxLocalCacheFileCountProvider + ", timeToUploadNextMsProvider=" + this.timeToUploadNextMsProvider + ", compressContentProvider=" + this.compressContentProvider + ", disableUploadWhenCallIsActiveProvider=" + this.disableUploadWhenCallIsActiveProvider + ", autoDetectFileCompressionProvider=" + this.autoDetectFileCompressionProvider + ")";
    }

    public UploadConfig(int i, Executor executor, long j, long j2, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07) {
        this.uploadJobId = i;
        this.uploadExecutor = executor;
        this.maxTimeToUploadMillis = j;
        this.silenceToUploadMillis = j2;
        this.maxFileLengthKbProvider = function0;
        this.maxEventCountProvider = function02;
        this.maxLocalCacheFileCountProvider = function03;
        this.timeToUploadNextMsProvider = function04;
        this.compressContentProvider = function05;
        this.disableUploadWhenCallIsActiveProvider = function06;
        this.autoDetectFileCompressionProvider = function07;
    }

    public /* synthetic */ UploadConfig(int i, Executor executor, long j, long j2, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 3815413 : i, (i2 & 2) != 0 ? null : executor, (i2 & 4) != 0 ? Long.MAX_VALUE : j, (i2 & 8) != 0 ? 15000L : j2, (i2 & 16) != 0 ? null : function0, (i2 & 32) != 0 ? null : function02, (i2 & 64) != 0 ? null : function03, (i2 & 128) != 0 ? null : function04, (i2 & 256) != 0 ? null : function05, (i2 & 512) != 0 ? null : function06, (i2 & 1024) == 0 ? function07 : null);
    }

    public final int getUploadJobId() {
        return this.uploadJobId;
    }

    public final Executor getUploadExecutor() {
        return this.uploadExecutor;
    }

    public final long getSilenceToUploadMillis() {
        return this.silenceToUploadMillis;
    }

    public final int getFileLengthTriggerToUploadBytes() {
        Integer num;
        Function0 function0 = this.maxFileLengthKbProvider;
        return ((function0 == null || (num = (Integer) function0.invoke()) == null) ? 100 : num.intValue()) * 1000;
    }

    public final int getMaxLocalCacheFileCount() {
        Integer num;
        Function0 function0 = this.maxLocalCacheFileCountProvider;
        if (function0 == null || (num = (Integer) function0.invoke()) == null) {
            return 10;
        }
        return num.intValue();
    }

    public final Long getTimeToUploadNextMs() {
        Function0 function0 = this.timeToUploadNextMsProvider;
        if (function0 != null) {
            return (Long) function0.invoke();
        }
        return null;
    }

    public final boolean getCompressContent() {
        Boolean bool;
        Function0 function0 = this.compressContentProvider;
        if (function0 == null || (bool = (Boolean) function0.invoke()) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean getAutoDetectFileCompression() {
        Boolean bool;
        Function0 function0 = this.autoDetectFileCompressionProvider;
        if (function0 == null || (bool = (Boolean) function0.invoke()) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final boolean getDisableUploadWhenCallIsActive() {
        Boolean bool;
        Function0 function0 = this.disableUploadWhenCallIsActiveProvider;
        if (function0 == null || (bool = (Boolean) function0.invoke()) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: compiled from: UploadConfig.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
