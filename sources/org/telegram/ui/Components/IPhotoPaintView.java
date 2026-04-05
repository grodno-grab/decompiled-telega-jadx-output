package org.telegram.ui.Components;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public interface IPhotoPaintView {
    default void setOffsetTranslationX(float f) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    default View getView() {
        if (this instanceof View) {
            return (View) this;
        }
        throw new IllegalArgumentException("You should override getView() if you're not inheriting from it.");
    }
}
