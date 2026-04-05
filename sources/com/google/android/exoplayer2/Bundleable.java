package com.google.android.exoplayer2;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public interface Bundleable {

    public interface Creator {
        Bundleable fromBundle(Bundle bundle);
    }

    Bundle toBundle();
}
