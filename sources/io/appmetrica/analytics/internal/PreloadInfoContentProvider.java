package io.appmetrica.analytics.internal;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.impl.A5;
import io.appmetrica.analytics.impl.AbstractC0246fj;
import io.appmetrica.analytics.impl.B5;
import io.appmetrica.analytics.impl.C0211ea;
import io.appmetrica.analytics.impl.C0268gf;
import io.appmetrica.analytics.impl.C0294hf;
import io.appmetrica.analytics.impl.C0484p3;
import io.appmetrica.analytics.impl.C0509q3;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public class PreloadInfoContentProvider extends ContentProvider {
    private boolean a = false;
    private final UriMatcher b = new UriMatcher(-1);

    private void a(B5 b5, ContentValues contentValues) {
        Context context = getContext();
        Context applicationContext = context == null ? null : context.getApplicationContext();
        if (applicationContext != null) {
            try {
                Object objInvoke = b5.a.invoke(contentValues);
                if (objInvoke != null) {
                    b5.c.b(applicationContext);
                    if (((Boolean) b5.b.invoke(objInvoke)).booleanValue()) {
                        AbstractC0246fj.a("Successfully saved " + b5.d, new Object[0]);
                    } else {
                        AbstractC0246fj.a("Did not save " + b5.d + " because data is already present", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                ImportantLogger.INSTANCE.info("AppMetrica-Attribution", String.format("Unexpected error occurred", new Object[0]) + "\n" + StringUtils.throwableToString(th), new Object[0]);
            }
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        AbstractC0246fj.a("Deleting is not supported", new Object[0]);
        return -1;
    }

    public synchronized void disable() {
        this.a = true;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        synchronized (this) {
            try {
                if (this.a) {
                    return null;
                }
                if (contentValues != null) {
                    int iMatch = this.b.match(uri);
                    if (iMatch == 1) {
                        a(new B5(new C0268gf(), new C0294hf(), C0211ea.d, "preload info"), contentValues);
                    } else if (iMatch != 2) {
                        AbstractC0246fj.a("Bad content provider uri.", new Object[0]);
                    } else {
                        a(new B5(new C0484p3(), new C0509q3(), C0211ea.d, "clids"), contentValues);
                    }
                }
                CountDownLatch countDownLatch = A5.a;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        Context applicationContext = context == null ? null : context.getApplicationContext();
        String str = (applicationContext != null ? applicationContext.getPackageName() : "") + ".appmetrica.preloadinfo.retail";
        this.b.addURI(str, "preloadinfo", 1);
        this.b.addURI(str, "clids", 2);
        A5.a = new CountDownLatch(1);
        A5.b = this;
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        AbstractC0246fj.a("Query is not supported", new Object[0]);
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        AbstractC0246fj.a("Updating is not supported", new Object[0]);
        return -1;
    }
}
