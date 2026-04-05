package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0664w9 {
    public static final Set a;
    public static final EnumSet b;
    public static final EnumSet c;
    public static final EnumSet d;
    public static final EnumSet e;
    public static final EnumSet f;
    public static final EnumSet g;
    public static final EnumSet h;
    public static final List i;
    public static final List j;

    static {
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_EXCEPTION_USER_PROTOBUF;
        EnumC0135bb enumC0135bb2 = EnumC0135bb.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF;
        EnumC0135bb enumC0135bb3 = EnumC0135bb.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF;
        EnumC0135bb enumC0135bb4 = EnumC0135bb.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        EnumC0135bb enumC0135bb5 = EnumC0135bb.EVENT_TYPE_PREV_SESSION_EXCEPTION_UNHANDLED_FROM_FILE;
        EnumC0135bb enumC0135bb6 = EnumC0135bb.EVENT_TYPE_ANR;
        a = CollectionUtils.unmodifiableSetOf(5892, 5896, 5891, 5889, 5890, 5968);
        EnumC0135bb enumC0135bb7 = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        EnumC0135bb enumC0135bb8 = EnumC0135bb.EVENT_TYPE_PURGE_BUFFER;
        EnumC0135bb enumC0135bb9 = EnumC0135bb.EVENT_TYPE_SEND_REFERRER;
        EnumC0135bb enumC0135bb10 = EnumC0135bb.EVENT_TYPE_APP_ENVIRONMENT_UPDATED;
        EnumC0135bb enumC0135bb11 = EnumC0135bb.EVENT_TYPE_APP_ENVIRONMENT_CLEARED;
        EnumC0135bb enumC0135bb12 = EnumC0135bb.EVENT_TYPE_ACTIVATION;
        EnumC0135bb enumC0135bb13 = EnumC0135bb.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        EnumC0135bb enumC0135bb14 = EnumC0135bb.EVENT_TYPE_SET_SESSION_EXTRA;
        b = EnumSet.of(enumC0135bb7, enumC0135bb8, enumC0135bb9, enumC0135bb10, enumC0135bb11, enumC0135bb12, enumC0135bb13, enumC0135bb5, enumC0135bb14);
        EnumC0135bb enumC0135bb15 = EnumC0135bb.EVENT_TYPE_UPDATE_FOREGROUND_TIME;
        EnumC0135bb enumC0135bb16 = EnumC0135bb.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF;
        c = EnumSet.of(enumC0135bb15, enumC0135bb4, enumC0135bb5, enumC0135bb13, enumC0135bb16);
        EnumC0135bb enumC0135bb17 = EnumC0135bb.EVENT_TYPE_REGULAR;
        d = EnumSet.of(enumC0135bb4, enumC0135bb5, enumC0135bb3, enumC0135bb, enumC0135bb2, enumC0135bb16, enumC0135bb13, enumC0135bb17, EnumC0135bb.EVENT_CLIENT_EXTERNAL_ATTRIBUTION, EnumC0135bb.EVENT_TYPE_SEND_ECOMMERCE_EVENT, EnumC0135bb.EVENT_TYPE_SEND_REVENUE_EVENT, EnumC0135bb.EVENT_TYPE_SEND_AD_REVENUE_EVENT, enumC0135bb8, EnumC0135bb.EVENT_TYPE_INIT, EnumC0135bb.EVENT_TYPE_SEND_USER_PROFILE, EnumC0135bb.EVENT_TYPE_SET_USER_PROFILE_ID, enumC0135bb9, enumC0135bb10, enumC0135bb11, EnumC0135bb.EVENT_TYPE_FIRST_ACTIVATION, EnumC0135bb.EVENT_TYPE_START, EnumC0135bb.EVENT_TYPE_APP_OPEN, EnumC0135bb.EVENT_TYPE_APP_UPDATE, enumC0135bb6);
        e = EnumSet.of(enumC0135bb17);
        f = EnumSet.of(enumC0135bb17);
        g = EnumSet.of(enumC0135bb13);
        h = EnumSet.of(EnumC0135bb.EVENT_TYPE_ALIVE, enumC0135bb8, enumC0135bb14, enumC0135bb5, enumC0135bb13);
        i = Arrays.asList(0, 6145, 4097, 8224);
        j = Arrays.asList(12290);
    }
}
