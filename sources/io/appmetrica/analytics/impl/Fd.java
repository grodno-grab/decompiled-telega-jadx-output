package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Function;
import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import kotlin.io.ByteStreamsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class Fd implements Function {
    public final Hd a;
    public final Ed b;

    public Fd(Hd hd, Ed ed) {
        this.a = hd;
        this.b = ed;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Function
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String apply(File file) {
        byte[] bytes;
        FileInputStream fileInputStream;
        try {
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                try {
                    fileInputStream = new FileInputStream(new File(absolutePath));
                } catch (Throwable unused) {
                    fileInputStream = null;
                }
                try {
                    bytes = ByteStreamsKt.readBytes(fileInputStream);
                    lo.a((Closeable) fileInputStream);
                } catch (Throwable unused2) {
                    lo.a((Closeable) fileInputStream);
                    bytes = null;
                }
            } else {
                bytes = null;
            }
            if (bytes == null) {
                return null;
            }
            if (bytes.length == 0) {
                bytes = null;
            }
            if (bytes != null) {
                return Base64Utils.compressBase64(MessageNano.toByteArray(this.b.fromModel(new Kd(bytes, this.a))));
            }
            return null;
        } catch (Throwable unused3) {
            return null;
        }
    }
}
