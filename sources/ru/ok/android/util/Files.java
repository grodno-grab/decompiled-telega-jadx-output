package ru.ok.android.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Files {
    public static final byte[] SEPARATOR = {44};
    private static final AtomicReference BUF = new AtomicReference();

    public static void cat(File file, File file2, boolean z) throws IOException {
        if (file == null || file.getParentFile() == null || file2 == null || length(file2) == 0) {
            return;
        }
        if (!file.exists()) {
            mkdirs(file.getParentFile());
            try {
                if (file2.renameTo(file)) {
                    return;
                }
            } catch (SecurityException e) {
                throw new IOException("Can't grab file due to security restrictions", e);
            }
        }
        InputStream fileInputStream = new FileInputStream(file2);
        if (z) {
            fileInputStream = new GZIPInputStream(fileInputStream);
        }
        try {
            long length = length(file);
            OutputStream fileOutputStream = new FileOutputStream(file, true);
            byte[] bArrObtainBuf = obtainBuf();
            if (z) {
                try {
                    fileOutputStream = new GZIPOutputStream(fileOutputStream, 4096, true);
                } finally {
                    releaseBuf(bArrObtainBuf);
                }
            }
            if (length > 0) {
                try {
                    fileOutputStream.write(SEPARATOR);
                } finally {
                }
            }
            while (true) {
                int i = fileInputStream.read(bArrObtainBuf);
                if (i >= 0) {
                    fileOutputStream.write(bArrObtainBuf, 0, i);
                } else {
                    fileOutputStream.close();
                    fileInputStream.close();
                    delete(file2);
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean isCompressed(File file) throws IOException {
        if (file != null && length(file) != 0) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    new GZIPInputStream(fileInputStream, 4096).close();
                    fileInputStream.close();
                    return true;
                } finally {
                }
            } catch (ZipException unused) {
            }
        }
        return false;
    }

    public static void delete(File file) throws IOException {
        if (file == null || deleteFile(file) || deleteFile(file)) {
            return;
        }
        throw new IOException("Cannot delete file " + file);
    }

    public static long length(File file) {
        if (file == null) {
            return 0L;
        }
        try {
            return file.length();
        } catch (SecurityException unused) {
            return 0L;
        }
    }

    public static long length(Collection collection) {
        long length = 0;
        if (collection == null) {
            return 0L;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            length += length((File) it.next());
        }
        return length;
    }

    public static void mkfile(File file) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            throw new IOException("missing parent file for " + file.getPath());
        }
        mkdirs(parentFile);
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

    public static List unzip(File file, File file2, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (z) {
            deleteFile(file);
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        ZipFile zipFile = new ZipFile(file2);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (!zipEntryNextElement.isDirectory()) {
                    File file3 = new File(file, zipEntryNextElement.getName());
                    File parentFile = file3.getParentFile();
                    if (parentFile != null && (parentFile.exists() || parentFile.mkdirs())) {
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                        try {
                            streamCopy(inputStream, fileOutputStream);
                            IOUtil.INSTANCE.close(inputStream, fileOutputStream);
                            arrayList.add(zipEntryNextElement.getName());
                        } catch (Throwable th) {
                            IOUtil.INSTANCE.close(inputStream, fileOutputStream);
                            throw th;
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to ensure directory: ");
                    sb.append(parentFile != null ? parentFile.getAbsolutePath() : null);
                    throw new FileNotFoundException(sb.toString());
                }
            }
            IOUtil.INSTANCE.close(zipFile);
            return arrayList;
        } catch (Throwable th2) {
            IOUtil.INSTANCE.close(zipFile);
            throw th2;
        }
    }

    public static void streamCopy(InputStream inputStream, OutputStream... outputStreamArr) {
        byte[] bArr = new byte[8192];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    return;
                }
                for (OutputStream outputStream : outputStreamArr) {
                    if (outputStream != null) {
                        outputStream.write(bArr, 0, i);
                    }
                }
            } finally {
                IOUtil.INSTANCE.flush(outputStreamArr);
            }
        }
    }

    private static boolean deleteFile(File file) {
        try {
            if (file.isDirectory()) {
                return deleteDirectory(file);
            }
            if (file.exists()) {
                return file.delete();
            }
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    private static boolean deleteDirectory(File file) {
        File[] fileArrListFiles;
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!deleteFile(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    private static void releaseBuf(byte[] bArr) {
        BUF.set(bArr);
    }

    private static byte[] obtainBuf() {
        byte[] bArr = (byte[]) BUF.getAndSet(null);
        return bArr != null ? bArr : new byte[4096];
    }
}
