package io.appmetrica.analytics.impl;

import android.content.res.Configuration;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class Ib {
    public static List a(Configuration configuration) {
        return AndroidUtils.isApiAchieved(24) ? Jb.a(configuration) : CollectionsKt.listOf(Ge.a(configuration.locale));
    }
}
