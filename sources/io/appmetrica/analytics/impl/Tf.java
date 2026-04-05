package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class Tf implements Runnable {
    public final File a;
    public final Function b;
    public final Consumer c;
    public final Consumer d;
    public final Z9 e;
    public final InterfaceC0119al f;

    public Tf(File file, Function function, Consumer consumer, Consumer consumer2, Z9 z9, InterfaceC0119al interfaceC0119al) {
        this.a = file;
        this.b = function;
        this.c = consumer;
        this.d = consumer2;
        this.e = z9;
        this.f = interfaceC0119al;
    }

    public static final void a(File file) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.exists()) {
            C0689x9 c0689x9B = this.e.b(this.a.getName());
            Consumer consumer = this.c;
            try {
                c0689x9B.a.lock();
                c0689x9B.b.a();
                if (!this.a.exists()) {
                    consumer.consume(this.a);
                    c0689x9B.c();
                    Z9 z9 = this.e;
                    String name = this.a.getName();
                    synchronized (z9) {
                        z9.b.remove(name);
                    }
                    return;
                }
                Object objApply = this.b.apply(this.a);
                if (objApply != null) {
                    if (this.f.a(objApply)) {
                        this.d.consume(objApply);
                    } else {
                        consumer = new Consumer() { // from class: io.appmetrica.analytics.impl.Tf$$ExternalSyntheticLambda0
                            @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
                            public final void consume(Object obj) {
                                Tf.a((File) obj);
                            }
                        };
                    }
                }
            } catch (Throwable unused) {
            }
            consumer.consume(this.a);
            c0689x9B.c();
            this.e.a(this.a.getName());
        }
    }
}
