package ru.ok.android.ext;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
abstract class DCheckProvider implements Provider {
    private volatile Object object;

    public abstract Object create();

    DCheckProvider() {
    }

    @Override // javax.inject.Provider
    public final Object get() {
        if (this.object == null) {
            synchronized (this) {
                try {
                    if (this.object == null) {
                        this.object = create();
                    }
                } finally {
                }
            }
        }
        return this.object;
    }
}
