package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: loaded from: classes4.dex */
public final class R3 {
    public final Q3 a;
    public volatile C0739z9 b;
    public volatile C0739z9 c;

    public R3() {
        this(new Q3());
    }

    public final IHandlerExecutor a() {
        if (this.b == null) {
            synchronized (this) {
                try {
                    if (this.b == null) {
                        this.a.getClass();
                        HandlerThreadC0161cb handlerThreadC0161cbA = C0739z9.a("IAA-CDE");
                        this.b = new C0739z9(handlerThreadC0161cbA, handlerThreadC0161cbA.getLooper(), new Handler(handlerThreadC0161cbA.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.b;
    }

    public final ICommonExecutor b() {
        if (this.c == null) {
            synchronized (this) {
                try {
                    if (this.c == null) {
                        this.a.getClass();
                        HandlerThreadC0161cb handlerThreadC0161cbA = C0739z9.a("IAA-CRS");
                        this.c = new C0739z9(handlerThreadC0161cbA, handlerThreadC0161cbA.getLooper(), new Handler(handlerThreadC0161cbA.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.c;
    }

    public R3(Q3 q3) {
        this.a = q3;
    }
}
