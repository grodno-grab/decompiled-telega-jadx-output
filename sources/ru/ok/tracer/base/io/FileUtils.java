package ru.ok.tracer.base.io;

import java.io.File;
import java.io.IOException;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FileUtils {
    public static final File mkdirsChecked(File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "<this>");
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException(file + " is not a directory");
            }
        } else if (!file.mkdirs()) {
            throw new IOException("Can't create " + file);
        }
        return file;
    }

    public static final File deleteChecked(File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "<this>");
        if (!file.exists() || FilesKt.deleteRecursively(file)) {
            return file;
        }
        throw new IOException("Can't delete " + file);
    }

    public static final File renameToChecked(File file, File dest) throws IOException {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (file.renameTo(dest)) {
            return file;
        }
        throw new IOException("Can't rename " + file + " to " + dest);
    }
}
