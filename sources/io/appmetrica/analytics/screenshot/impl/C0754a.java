package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0754a extends Lambda implements Function0 {
    public final /* synthetic */ C0757d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0754a(C0757d c0757d) {
        super(0);
        this.a = c0757d;
    }

    public static final void a(C0757d c0757d) {
        ((C0776x) c0757d.b).a("AndroidApiScreenshotCaptor");
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Activity.ScreenCaptureCallback invoke() {
        final C0757d c0757d = this.a;
        return new Activity.ScreenCaptureCallback() { // from class: io.appmetrica.analytics.screenshot.impl.a$$ExternalSyntheticLambda0
            @Override // android.app.Activity.ScreenCaptureCallback
            public final void onScreenCaptured() {
                C0754a.a(c0757d);
            }
        };
    }
}
