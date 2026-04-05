package ru.ok.android.webrtc.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class ColorUtils {
    public static final ColorUtils INSTANCE = new ColorUtils();

    public final String colorToHex(int i) {
        String string = Long.toString(((long) i) & 4294967295L, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.padStart(string, string.length() > 6 ? 8 : 6, '0');
    }
}
