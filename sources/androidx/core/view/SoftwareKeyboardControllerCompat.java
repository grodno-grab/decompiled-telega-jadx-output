package androidx.core.view;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class SoftwareKeyboardControllerCompat {
    private final Impl mImpl;

    public SoftwareKeyboardControllerCompat(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.mImpl = new Impl30(view);
        } else {
            this.mImpl = new Impl20(view);
        }
    }

    private static class Impl {
        Impl() {
        }
    }

    private static class Impl20 extends Impl {
        private final View mView;

        Impl20(View view) {
            this.mView = view;
        }
    }

    private static class Impl30 extends Impl20 {
        private View mView;

        Impl30(View view) {
            super(view);
            this.mView = view;
        }
    }
}
