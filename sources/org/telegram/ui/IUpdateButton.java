package org.telegram.ui;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import org.telegram.messenger.Utilities;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public abstract class IUpdateButton extends FrameLayout {
    @Keep
    public void onTranslationUpdate(Utilities.Callback<Float> callback) {
    }

    @Keep
    public void update(boolean z) {
    }

    @Keep
    public IUpdateButton(Context context) {
        super(context);
    }
}
