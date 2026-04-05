package ru.ok.android.onelog;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
abstract class Files {
    public static final byte[] SEPARATOR = {44};
    private static AtomicReference BUF = new AtomicReference();

    public static void cat(File file, File file2) throws IOException {
        if (!file2.exists() || file2.length() == 0) {
            return;
        }
        if (!file.exists()) {
            mkdirs(file.getParentFile());
            if (file2.renameTo(file)) {
                return;
            }
        }
        FileInputStream fileInputStream = new FileInputStream(file2);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, true);
            byte[] bArrObtainBuf = obtainBuf();
            try {
                fileOutputStream.write(SEPARATOR);
                while (true) {
                    int i = fileInputStream.read(bArrObtainBuf);
                    if (i >= 0) {
                        fileOutputStream.write(bArrObtainBuf, 0, i);
                    } else {
                        fileInputStream.close();
                        delete(file2);
                        return;
                    }
                }
            } finally {
                releaseBuf(bArrObtainBuf);
                fileOutputStream.close();
            }
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    public static void delete(File file) throws IOException {
        if (file.delete()) {
            return;
        }
        throw new IOException("Cannot delete file " + file);
    }

    public static void mkfile(File file) throws IOException {
        mkdirs(file.getParentFile());
        if (!file.exists() || file.isFile()) {
            return;
        }
        throw new IOException(file.getAbsolutePath() + " is expected to be a file");
    }

    public static void mkdirs(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            throw new IOException(file.getAbsolutePath() + " is expected to be a directory");
        }
        if (file.mkdirs()) {
            return;
        }
        throw new IOException("Cannot create directory " + file.getAbsolutePath());
    }

    private static void releaseBuf(byte[] bArr) {
        BUF.set(bArr);
    }

    private static byte[] obtainBuf() {
        byte[] bArr = (byte[]) BUF.getAndSet(null);
        return bArr != null ? bArr : new byte[4098];
    }
}
