package ru.ok.android.onelog;

import java.io.Flushable;

/* JADX INFO: loaded from: classes5.dex */
public interface OneLogAppender extends Flushable {
    void append(OneLogItem oneLogItem);
}
