package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.f7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0234f7 implements Converter {
    public final C0157c7 a;

    /* JADX WARN: Multi-variable type inference failed */
    public C0234f7() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ContentValues fromModel(C0208e7 c0208e7) {
        ContentValues contentValues = new ContentValues();
        Long l = c0208e7.a;
        if (l != null) {
            contentValues.put("session_id", Long.valueOf(l.longValue()));
        }
        Vk vk = c0208e7.b;
        if (vk != null) {
            contentValues.put("session_type", Integer.valueOf(vk.a));
        }
        Long l2 = c0208e7.c;
        if (l2 != null) {
            contentValues.put("number_in_session", Long.valueOf(l2.longValue()));
        }
        EnumC0135bb enumC0135bb = c0208e7.d;
        if (enumC0135bb != null) {
            contentValues.put(Tracker.InviteAnalyticsConstants.PARAM_TYPE, Integer.valueOf(enumC0135bb.a));
        }
        Long l3 = c0208e7.e;
        if (l3 != null) {
            contentValues.put("global_number", Long.valueOf(l3.longValue()));
        }
        Long l4 = c0208e7.f;
        if (l4 != null) {
            contentValues.put("time", Long.valueOf(l4.longValue()));
        }
        C0157c7 c0157c7 = this.a;
        contentValues.put("event_description", MessageNano.toByteArray(c0157c7.a.fromModel(c0208e7.g)));
        return contentValues;
    }

    public C0234f7(C0157c7 c0157c7) {
        this.a = c0157c7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0234f7(C0157c7 c0157c7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C0157c7(null, 1, 0 == true ? 1 : 0) : c0157c7);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0208e7 toModel(ContentValues contentValues) {
        Vk vk;
        Long asLong = contentValues.getAsLong("session_id");
        Integer asInteger = contentValues.getAsInteger("session_type");
        if (asInteger != null) {
            int iIntValue = asInteger.intValue();
            vk = Vk.FOREGROUND;
            if (iIntValue != 0 && iIntValue == 1) {
                vk = Vk.BACKGROUND;
            }
        } else {
            vk = null;
        }
        Long asLong2 = contentValues.getAsLong("number_in_session");
        Integer asInteger2 = contentValues.getAsInteger(Tracker.InviteAnalyticsConstants.PARAM_TYPE);
        return new C0208e7(asLong, vk, asLong2, asInteger2 != null ? EnumC0135bb.a(asInteger2.intValue()) : null, contentValues.getAsLong("global_number"), contentValues.getAsLong("time"), this.a.toModel(contentValues.getAsByteArray("event_description")));
    }
}
