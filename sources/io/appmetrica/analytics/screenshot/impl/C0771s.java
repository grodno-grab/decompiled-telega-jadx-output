package io.appmetrica.analytics.screenshot.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0771s extends Lambda implements Function0 {
    public final /* synthetic */ C0774v a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0771s(C0774v c0774v) {
        super(0);
        this.a = c0774v;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((C0776x) this.a.b).a("ContentObserverScreenshotCaptor");
        return Unit.INSTANCE;
    }
}
