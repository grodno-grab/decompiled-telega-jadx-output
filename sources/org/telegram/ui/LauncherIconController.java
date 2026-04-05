package org.telegram.ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class LauncherIconController {
    public static void tryFixLauncherIconIfNeeded() {
        for (LauncherIcon launcherIcon : LauncherIcon.values()) {
            if (isEnabled(launcherIcon)) {
                return;
            }
        }
        setIcon(LauncherIcon.DEFAULT);
    }

    public static boolean isEnabled(LauncherIcon launcherIcon) {
        Context context = ApplicationLoader.applicationContext;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(launcherIcon.getComponentName(context));
        if (componentEnabledSetting != 1) {
            return componentEnabledSetting == 0 && launcherIcon == LauncherIcon.DEFAULT;
        }
        return true;
    }

    public static void setIcon(LauncherIcon launcherIcon) {
        Context context = ApplicationLoader.applicationContext;
        PackageManager packageManager = context.getPackageManager();
        LauncherIcon[] launcherIconArrValues = LauncherIcon.values();
        int length = launcherIconArrValues.length;
        for (int i = 0; i < length; i++) {
            LauncherIcon launcherIcon2 = launcherIconArrValues[i];
            packageManager.setComponentEnabledSetting(launcherIcon2.getComponentName(context), launcherIcon2 == launcherIcon ? 1 : 2, 1);
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DEFAULT' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class LauncherIcon {
        private static final /* synthetic */ LauncherIcon[] $VALUES;
        public static final LauncherIcon BLACK;
        public static final LauncherIcon DEFAULT;
        public static final LauncherIcon INVERTED;
        public static final LauncherIcon METALLIC;
        public static final LauncherIcon NOX;
        public static final LauncherIcon RUSSIA;
        public static final LauncherIcon SILVER;
        public static final LauncherIcon SPARKLING;
        public static final LauncherIcon TATARSTAN;
        public static final LauncherIcon TITANIUM;
        public static final LauncherIcon TRIANGLE;
        public static final LauncherIcon UNICORN;
        public static final LauncherIcon VINTAGE;
        public static final LauncherIcon WHITE;
        public static final LauncherIcon WINTER;
        public final int background;
        private ComponentName componentName;
        public final int foreground;
        public final String key;
        public final boolean premium;
        public final int title;

        private static /* synthetic */ LauncherIcon[] $values() {
            return new LauncherIcon[]{DEFAULT, VINTAGE, BLACK, METALLIC, SILVER, INVERTED, WHITE, UNICORN, NOX, TITANIUM, SPARKLING, RUSSIA, TRIANGLE, TATARSTAN, WINTER};
        }

        public static LauncherIcon valueOf(String str) {
            return (LauncherIcon) Enum.valueOf(LauncherIcon.class, str);
        }

        public static LauncherIcon[] values() {
            return (LauncherIcon[]) $VALUES.clone();
        }

        static {
            int i = R.drawable.ic_launcher_background_telega_main;
            int i2 = R.mipmap.icon_foreground_telega_sa;
            DEFAULT = new LauncherIcon("DEFAULT", 0, "DefaultIcon", i, i2, R.string.AppIconDefault);
            VINTAGE = new LauncherIcon("VINTAGE", 1, "VintageIcon", R.drawable.icon_telega_background_vintage, i2, R.string.AppIconVintage);
            BLACK = new LauncherIcon("BLACK", 2, "BlackIcon", R.drawable.ic_launcher_background_telega_black, i2, R.string.AppIconBlack);
            METALLIC = new LauncherIcon("METALLIC", 3, "MetallicIcon", R.drawable.ic_launcher_background_telega_metallic, i2, R.string.AppIconMetallic);
            SILVER = new LauncherIcon("SILVER", 4, "SilverIcon", R.drawable.ic_launcher_background_telega_silver, i2, R.string.AppIconSilver);
            INVERTED = new LauncherIcon("INVERTED", 5, "InvertedIcon", R.drawable.icon_telega_background_inverted, R.mipmap.icon_foreground_telega_inverted_sa, R.string.AppIconInverted);
            WHITE = new LauncherIcon("WHITE", 6, "WhiteIcon", R.drawable.icon_telega_background_white, R.mipmap.icon_foreground_telega_white_sa, R.string.AppIconWhite);
            UNICORN = new LauncherIcon("UNICORN", 7, "UnicornIcon", R.drawable.ic_launcher_background_telega_unicorn, R.mipmap.icon_foreground_telega_unicorn_sa, R.string.AppIconUnicorn);
            NOX = new LauncherIcon("NOX", 8, "NoxIcon", R.mipmap.ic_launcher_telega_night_background, R.mipmap.icon_foreground_telega_night_sa, R.string.AppIconNox);
            TITANIUM = new LauncherIcon("TITANIUM", 9, "TitaniumIcon", R.drawable.ic_launcher_background_telega_titanium, i2, R.string.AppIconTitanium);
            SPARKLING = new LauncherIcon("SPARKLING", 10, "SparklingIcon", R.mipmap.ic_launcher_background_telega_sparkling, R.mipmap.icon_foreground_telega_sparkling_sa, R.string.AppIconSparkling);
            RUSSIA = new LauncherIcon("RUSSIA", 11, "RussiaIcon", R.drawable.ic_launcher_background_telega_russia, i2, R.string.AppIconRussia);
            TRIANGLE = new LauncherIcon("TRIANGLE", 12, "TriangleIcon", R.drawable.icon_telega_background_triangle, R.mipmap.icon_foreground_telega_triangle_sa, R.string.AppIconTriangle);
            TATARSTAN = new LauncherIcon("TATARSTAN", 13, "TatarstanIcon", R.drawable.ic_launcher_background_telega_tatarstan, R.mipmap.icon_foreground_telega_tatarstan_sa, R.string.AppIconTatarstan);
            WINTER = new LauncherIcon("WINTER", 14, "WinterIcon", R.mipmap.ic_launcher_background_telega_winter, R.mipmap.icon_foreground_telega_winter_sa, R.string.AppIconWinter);
            $VALUES = $values();
        }

        public ComponentName getComponentName(Context context) {
            if (this.componentName == null) {
                this.componentName = new ComponentName(context.getPackageName(), "org.telegram.messenger." + this.key);
            }
            return this.componentName;
        }

        private LauncherIcon(String str, int i, String str2, int i2, int i3, int i4) {
            this(str, i, str2, i2, i3, i4, false);
        }

        private LauncherIcon(String str, int i, String str2, int i2, int i3, int i4, boolean z) {
            this.key = str2;
            this.background = i2;
            this.foreground = i3;
            this.title = i4;
            this.premium = z;
        }
    }
}
