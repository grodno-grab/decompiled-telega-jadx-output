package ru.dahl.messenger.helpers;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Shader;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.SvgHelper;

/* JADX INFO: compiled from: DefaultWallpapersHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DefaultWallpapersHelper {
    public static final DefaultWallpapersHelper INSTANCE = new DefaultWallpapersHelper();
    private static final Set<String> cache = new LinkedHashSet();

    private DefaultWallpapersHelper() {
    }

    public static final void createWallpaperFiles() {
        for (DahlWallpaper dahlWallpaper : DahlWallpaper.Companion.getItems()) {
            Bitmap element = SvgHelper.getBitmap(dahlWallpaper.getSvg(), AndroidUtilities.dp(360.0f), AndroidUtilities.dp(640.0f), -16777216);
            Intrinsics.checkNotNullExpressionValue(element, "element");
            Point point = AndroidUtilities.displaySize;
            Bitmap bitmapCreateTiledBitmap = createTiledBitmap(element, point.x, point.y);
            FileOutputStream fileOutputStream = new FileOutputStream(dahlWallpaper.getPath());
            try {
                try {
                    Bitmap bitmapCopy = bitmapCreateTiledBitmap.copy(Bitmap.Config.ARGB_8888, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCopy, "copy(...)");
                    bitmapCopy.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                    bitmapCopy.recycle();
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e) {
                    FileLog.e(e);
                    Log.w("DefaultWallpapersHelper", "Create wallpaper " + dahlWallpaper.getSlug() + " error.", e);
                }
                CloseableKt.closeFinally(fileOutputStream, null);
                bitmapCreateTiledBitmap.recycle();
            } finally {
            }
        }
    }

    public static final String getCroppedBitmapPath(String path, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        String name = new File(path).getName();
        String str = ApplicationLoader.getFilesDirFixed().getPath() + "/" + i + "_" + i2 + "_" + name;
        File file = new File(str);
        Set<String> set = cache;
        if (set.contains(str) && file.exists()) {
            return str;
        }
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path);
        if (bitmapDecodeFile == null || i <= 0 || i2 <= 0 || i > bitmapDecodeFile.getWidth() || i2 > bitmapDecodeFile.getHeight()) {
            return path;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, z ? (bitmapDecodeFile.getWidth() - i) / 2 : 0, z ? (bitmapDecodeFile.getHeight() - i2) / 2 : 0, i, i2);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapDecodeFile.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        try {
            try {
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                bitmapCreateBitmap.recycle();
                set.add(str);
                path = str;
            } catch (Exception e) {
                if (BuildVars.LOGS_ENABLED) {
                    Log.w("DefaultWallpapersHelper", "Create crop error.", e);
                }
            }
            CloseableKt.closeFinally(fileOutputStream, null);
            return path;
        } finally {
        }
    }

    public static final Bitmap createTiledBitmap(Bitmap tile, int i, int i2) {
        Intrinsics.checkNotNullParameter(tile, "tile");
        if (tile.getWidth() >= i && tile.getHeight() >= i2) {
            return tile;
        }
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        BitmapShader bitmapShader = new BitmapShader(tile, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setShader(bitmapShader);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawRect(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), paint);
        tile.recycle();
        return bitmapCreateBitmap;
    }
}
