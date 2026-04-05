package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@DoNotInline
@TargetApi(28)
public final class C0607u2 {
    public static final C0607u2 a = new C0607u2();

    private C0607u2() {
    }

    public static final C0682x2 a(Context context, final C0152c2 c0152c2) {
        return new C0682x2((EnumC0657w2) SystemServiceUtils.accessSystemServiceByNameSafely(context, "usagestats", "getting app standby bucket", "usageStatsManager", new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.u2$$ExternalSyntheticLambda2
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                return C0607u2.a(c0152c2, (UsageStatsManager) obj);
            }
        }), (Boolean) SystemServiceUtils.accessSystemServiceByNameSafely(context, "activity", "getting is background restricted", "activityManager", new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.u2$$ExternalSyntheticLambda3
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                return C0607u2.a((ActivityManager) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumC0657w2 a(C0152c2 c0152c2, UsageStatsManager usageStatsManager) {
        int appStandbyBucket = usageStatsManager.getAppStandbyBucket();
        c0152c2.getClass();
        if (AndroidUtils.isApiAchieved(28)) {
            if (AndroidUtils.isApiAchieved(30) && appStandbyBucket == 45) {
                return EnumC0657w2.RESTRICTED;
            }
            if (appStandbyBucket == 5) {
                return EnumC0657w2.EXEMPTED;
            }
            if (appStandbyBucket == 10) {
                return EnumC0657w2.ACTIVE;
            }
            if (appStandbyBucket == 30) {
                return EnumC0657w2.FREQUENT;
            }
            if (appStandbyBucket == 20) {
                return EnumC0657w2.WORKING_SET;
            }
            if (appStandbyBucket == 40) {
                return EnumC0657w2.RARE;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean a(ActivityManager activityManager) {
        return Boolean.valueOf(activityManager.isBackgroundRestricted());
    }
}
