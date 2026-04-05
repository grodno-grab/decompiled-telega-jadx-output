package com.googlecode.mp4parser.util;

import android.util.Log;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidLogger extends Logger {
    String name;

    public AndroidLogger(String str) {
        this.name = str;
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void logDebug(String str) {
        Log.d("isoparser", String.valueOf(this.name) + StringUtils.PROCESS_POSTFIX_DELIMITER + str);
    }
}
