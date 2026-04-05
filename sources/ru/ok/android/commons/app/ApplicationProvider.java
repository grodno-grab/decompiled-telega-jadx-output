package ru.ok.android.commons.app;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApplicationProvider extends ContentProvider {
    public static final Companion Companion = new Companion(null);
    private static final Lazy installerPackageName$delegate = LazyKt.lazy(new Function0() { // from class: ru.ok.android.commons.app.ApplicationProvider$Companion$installerPackageName$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return ApplicationKt.getInstallerPackageName(ApplicationProvider.Companion.getApplication());
        }
    });
    private static Application mApplication;
    private static Integer mVersionCode;
    private static String mVersionName;

    public static final Application getApplication() {
        return Companion.getApplication();
    }

    public static final String getPackageName() {
        return Companion.getPackageName();
    }

    public static final int getVersionCode() {
        return Companion.getVersionCode();
    }

    public static final String getVersionName() {
        return Companion.getVersionName();
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Application");
        mApplication = (Application) context;
        return true;
    }

    /* JADX INFO: compiled from: ApplicationProvider.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Application getApplication() {
            Application application = ApplicationProvider.mApplication;
            if (application != null) {
                return application;
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final String getPackageName() {
            String packageName = getApplication().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "application.packageName");
            return packageName;
        }

        public final int getVersionCode() throws PackageManager.NameNotFoundException {
            Integer num = ApplicationProvider.mVersionCode;
            if (num != null) {
                return num.intValue();
            }
            PackageInfo packageInfo = getApplication().getPackageManager().getPackageInfo(getPackageName(), 0);
            int i = packageInfo.versionCode;
            ApplicationProvider.mVersionCode = Integer.valueOf(i);
            if (ApplicationProvider.mVersionName == null) {
                ApplicationProvider.mVersionName = packageInfo.versionName;
            }
            return i;
        }

        public final String getVersionName() throws PackageManager.NameNotFoundException {
            String str = ApplicationProvider.mVersionName;
            if (str != null) {
                return str;
            }
            PackageInfo packageInfo = ApplicationKt.getPackageInfo(getApplication(), 0);
            String versionName = packageInfo.versionName;
            ApplicationProvider.mVersionName = versionName;
            if (ApplicationProvider.mVersionCode == null) {
                ApplicationProvider.mVersionCode = Integer.valueOf(packageInfo.versionCode);
            }
            Intrinsics.checkNotNullExpressionValue(versionName, "versionName");
            return versionName;
        }
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        throw new UnsupportedOperationException();
    }
}
