package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0376kk {
    public final C0350jk a;
    public volatile C0739z9 b;
    public volatile C0739z9 c;
    public volatile C0739z9 d;
    public volatile C0739z9 e;
    public volatile C0739z9 f;
    public volatile C0739z9 g;
    public volatile ExecutorC0324ik h;

    public C0376kk() {
        this(new C0350jk());
    }

    public final IHandlerExecutor a() {
        if (this.g == null) {
            synchronized (this) {
                try {
                    if (this.g == null) {
                        this.a.getClass();
                        HandlerThreadC0161cb handlerThreadC0161cbA = C0739z9.a("IAA-SDE");
                        this.g = new C0739z9(handlerThreadC0161cbA, handlerThreadC0161cbA.getLooper(), new Handler(handlerThreadC0161cbA.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.g;
    }

    public final IHandlerExecutor b() {
        if (this.d == null) {
            synchronized (this) {
                try {
                    if (this.d == null) {
                        this.a.getClass();
                        HandlerThreadC0161cb handlerThreadC0161cbA = C0739z9.a("IAA-SMH-1");
                        this.d = new C0739z9(handlerThreadC0161cbA, handlerThreadC0161cbA.getLooper(), new Handler(handlerThreadC0161cbA.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.d;
    }

    public final IHandlerExecutor c() {
        if (this.e == null) {
            synchronized (this) {
                try {
                    if (this.e == null) {
                        this.a.getClass();
                        HandlerThreadC0161cb handlerThreadC0161cbA = C0739z9.a("IAA-SNTPE");
                        this.e = new C0739z9(handlerThreadC0161cbA, handlerThreadC0161cbA.getLooper(), new Handler(handlerThreadC0161cbA.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.e;
    }

    public final IHandlerExecutor d() {
        if (this.c == null) {
            synchronized (this) {
                try {
                    if (this.c == null) {
                        this.a.getClass();
                        HandlerThreadC0161cb handlerThreadC0161cbA = C0739z9.a("IAA-STE");
                        this.c = new C0739z9(handlerThreadC0161cbA, handlerThreadC0161cbA.getLooper(), new Handler(handlerThreadC0161cbA.getLooper()));
                    }
                } finally {
                }
            }
        }
        return this.c;
    }

    public C0376kk(C0350jk c0350jk) {
        new HashMap();
        this.a = c0350jk;
    }
}
