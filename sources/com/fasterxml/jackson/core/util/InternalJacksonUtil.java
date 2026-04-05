package com.fasterxml.jackson.core.util;

import org.telegram.tgnet.ConnectionsManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class InternalJacksonUtil {
    public static int addOverflowSafe(int i, int i2) {
        int i3 = i + i2;
        return i3 < 0 ? ConnectionsManager.DEFAULT_DATACENTER_ID : i3;
    }
}
