package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class O5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        EnumC0415m9 enumC0415m9;
        Bundle bundle = parcel.readBundle(B6.class.getClassLoader());
        if (bundle.containsKey("CounterReport.Source")) {
            int i = bundle.getInt("CounterReport.Source");
            EnumC0415m9[] enumC0415m9ArrValues = EnumC0415m9.values();
            int length = enumC0415m9ArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    enumC0415m9 = EnumC0415m9.NATIVE;
                    break;
                }
                enumC0415m9 = enumC0415m9ArrValues[i2];
                if (enumC0415m9.a == i) {
                    break;
                }
                i2++;
            }
        } else {
            enumC0415m9 = null;
        }
        P5 p5 = new P5("", "", 0);
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        p5.d = bundle.getInt("CounterReport.Type", -1);
        p5.e = bundle.getInt("CounterReport.CustomType");
        p5.b = StringUtils.ifIsNullToDef(bundle.getString("CounterReport.Value"), "");
        p5.c = bundle.getString("CounterReport.Environment");
        p5.a = bundle.getString("CounterReport.Event");
        p5.f = P5.a(bundle);
        p5.g = bundle.getInt("CounterReport.TRUNCATED");
        p5.h = bundle.getString("CounterReport.ProfileID");
        p5.i = bundle.getLong("CounterReport.CreationElapsedRealtime");
        p5.j = bundle.getLong("CounterReport.CreationTimestamp");
        p5.k = EnumC0186da.a(Integer.valueOf(bundle.getInt("CounterReport.UniquenessStatus")));
        p5.l = enumC0415m9;
        p5.m = bundle.getBundle("CounterReport.Payload");
        p5.n = bundle.containsKey("CounterReport.AttributionIdChanged") ? Boolean.valueOf(bundle.getBoolean("CounterReport.AttributionIdChanged")) : null;
        p5.o = bundle.containsKey("CounterReport.OpenId") ? Integer.valueOf(bundle.getInt("CounterReport.OpenId")) : null;
        p5.p = CollectionUtils.bundleToMap(bundle.getBundle("CounterReport.Extras"));
        return p5;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new P5[i];
    }
}
