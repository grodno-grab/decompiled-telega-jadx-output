package io.appmetrica.analytics.impl;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC0715ya implements Callable {
    public final /* synthetic */ C0740za a;

    public CallableC0715ya(C0740za c0740za) {
        this.a = c0740za;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Uri uri = Uri.parse("content://com.huawei.appmarket.commondata/item/5");
        ContentResolver contentResolver = this.a.a.getContentResolver();
        C0740za c0740za = this.a;
        c0740za.b = contentResolver.query(uri, null, null, new String[]{c0740za.a.getPackageName()}, null);
        Cursor cursor = this.a.b;
        if (cursor != null && cursor.moveToFirst()) {
            String string = this.a.b.getString(0);
            if (!TextUtils.isEmpty(string)) {
                return new C0447ng(string, this.a.b.getLong(1), this.a.b.getLong(2), EnumC0422mg.d);
            }
        }
        return null;
    }
}
