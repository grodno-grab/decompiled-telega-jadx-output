package ru.ok.android.util;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FileUtilKt {
    public static final void deleteSafely(File file, Function1 function1) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        try {
            Files.delete(file);
        } catch (Exception e) {
            if (function1 != null) {
                function1.invoke("Exception during file deleting: " + e.getMessage());
            }
        }
    }

    public static final void ensureDirExist(File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "<this>");
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            throw new IOException("File " + file.getAbsolutePath() + " does not have a parent");
        }
        parentFile.mkdirs();
        if (parentFile.exists()) {
            return;
        }
        throw new IOException("Can not create directories for " + file.getAbsolutePath());
    }
}
