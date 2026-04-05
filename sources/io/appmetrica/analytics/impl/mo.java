package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* JADX INFO: loaded from: classes4.dex */
public final class mo implements Ka {
    @Override // io.appmetrica.analytics.impl.Ka
    public final String a(Context context) {
        IdentifiersResult identifiersResultQ = new Ve(C0128b4.l().c(context).a(context)).q();
        if (TextUtils.isEmpty(identifiersResultQ.id)) {
            return null;
        }
        return identifiersResultQ.id;
    }
}
