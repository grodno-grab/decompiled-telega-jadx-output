package ru.dahl.messenger.calls;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlurredTextureCopyHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BitmapPool {
    private static final int MAX_POOL_SIZE = 3;
    public static final BitmapPool INSTANCE = new BitmapPool();
    private static final List<Bitmap> pool = new ArrayList();

    private BitmapPool() {
    }

    public static /* synthetic */ Bitmap obtain$default(BitmapPool bitmapPool, int i, int i2, Bitmap.Config config, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        return bitmapPool.obtain(i, i2, config);
    }

    public final Bitmap obtain(int i, int i2, Bitmap.Config config) {
        Object next;
        Intrinsics.checkNotNullParameter(config, "config");
        List<Bitmap> list = pool;
        synchronized (list) {
            try {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Bitmap bitmap = (Bitmap) next;
                    if (bitmap.getWidth() == i && bitmap.getHeight() == i2 && bitmap.getConfig() == config) {
                        break;
                    }
                }
                Bitmap bitmap2 = (Bitmap) next;
                if (bitmap2 != null) {
                    pool.remove(bitmap2);
                    bitmap2.eraseColor(0);
                    return bitmap2;
                }
                return Bitmap.createBitmap(i, i2, config);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void recycle(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        List<Bitmap> list = pool;
        synchronized (list) {
            try {
                if (list.size() < 3) {
                    list.add(bitmap);
                } else {
                    bitmap.recycle();
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void clear() {
        List<Bitmap> list = pool;
        synchronized (list) {
            try {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((Bitmap) it.next()).recycle();
                }
                pool.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
