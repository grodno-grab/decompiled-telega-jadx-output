package ru.ok.android.onelog;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes5.dex */
public abstract class OneLog {
    private static final ArrayList APPENDERS = new ArrayList();

    static {
        Iterator it = ServiceLoader.load(OneLogAppender.class, OneLogAppender.class.getClassLoader()).iterator();
        while (it.hasNext()) {
            APPENDERS.add((OneLogAppender) it.next());
        }
    }

    public static void log(OneLogItem oneLogItem) {
        Iterator it = APPENDERS.iterator();
        while (it.hasNext()) {
            ((OneLogAppender) it.next()).append(oneLogItem);
        }
    }
}
