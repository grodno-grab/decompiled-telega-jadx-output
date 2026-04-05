package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0587t7 implements Converter {
    public final C0513q7 a;

    /* JADX WARN: Multi-variable type inference failed */
    public C0587t7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ContentValues fromModel(C0562s7 c0562s7) {
        ContentValues contentValues = new ContentValues();
        Long l = c0562s7.a;
        if (l != null) {
            contentValues.put("id", Long.valueOf(l.longValue()));
        }
        Vk vk = c0562s7.b;
        if (vk != null) {
            contentValues.put(Tracker.InviteAnalyticsConstants.PARAM_TYPE, Integer.valueOf(vk.a));
        }
        String str = c0562s7.c;
        if (str != null) {
            contentValues.put("report_request_parameters", str);
        }
        C0513q7 c0513q7 = this.a;
        contentValues.put("session_description", MessageNano.toByteArray(c0513q7.a.fromModel(c0562s7.d)));
        return contentValues;
    }

    public C0587t7(C0513q7 c0513q7) {
        this.a = c0513q7;
    }

    public /* synthetic */ C0587t7(C0513q7 c0513q7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C0513q7(null, 1, null) : c0513q7);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0562s7 toModel(ContentValues contentValues) {
        Vk vk;
        Long asLong = contentValues.getAsLong("id");
        Integer asInteger = contentValues.getAsInteger(Tracker.InviteAnalyticsConstants.PARAM_TYPE);
        if (asInteger != null) {
            int iIntValue = asInteger.intValue();
            vk = Vk.FOREGROUND;
            if (iIntValue != 0 && iIntValue == 1) {
                vk = Vk.BACKGROUND;
            }
        } else {
            vk = null;
        }
        return new C0562s7(asLong, vk, contentValues.getAsString("report_request_parameters"), this.a.toModel(contentValues.getAsByteArray("session_description")));
    }
}
