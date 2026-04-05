package tech.kwik.agent15.log;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Logger {
    private static boolean enabled = false;

    static {
        String property = System.getProperty("tech.kwik.agent15.debug");
        if (property == null || !property.equals("true")) {
            return;
        }
        enabled = true;
    }

    public static void debug(String str) {
        if (enabled) {
            System.out.println(str);
        }
    }
}
