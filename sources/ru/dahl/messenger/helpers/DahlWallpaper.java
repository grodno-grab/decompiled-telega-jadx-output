package ru.dahl.messenger.helpers;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: compiled from: DefaultWallpapersHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class DahlWallpaper {
    public static final Companion Companion = new Companion(null);
    private static final Lazy items$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.helpers.DahlWallpaper$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DahlWallpaper.items_delegate$lambda$0();
        }
    });
    private static final Lazy slugs$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.helpers.DahlWallpaper$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DahlWallpaper.slugs_delegate$lambda$2();
        }
    });
    private final int[] colors;
    private final int[] darkColors;
    private final String path;
    private final String slug;
    private final int svg;

    public /* synthetic */ DahlWallpaper(String str, int i, int[] iArr, int[] iArr2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, iArr, iArr2);
    }

    public static final List<TLRPC.TL_wallPaper> getPatterns(boolean z) {
        return Companion.getPatterns(z);
    }

    private DahlWallpaper(String str, int i, int[] iArr, int[] iArr2) {
        this.slug = str;
        this.svg = i;
        this.colors = iArr;
        this.darkColors = iArr2;
        this.path = ApplicationLoader.getFilesDirFixed().getPath() + "/" + str + ".png";
    }

    public final String getSlug() {
        return this.slug;
    }

    public final int getSvg() {
        return this.svg;
    }

    public final int[] getColors() {
        return this.colors;
    }

    public final int[] getDarkColors() {
        return this.darkColors;
    }

    /* JADX INFO: compiled from: DefaultWallpapersHelper.kt */
    public static final class Russia extends DahlWallpaper {
        public static final Russia INSTANCE = new Russia();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Russia);
        }

        public int hashCode() {
            return -543767506;
        }

        public String toString() {
            return "Russia";
        }

        private Russia() {
            super("dahl_russia", R.raw.dahl_wallpaper_russia, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-7676942, -7827988, -1859606, -9986835}, null);
        }
    }

    /* JADX INFO: compiled from: DefaultWallpapersHelper.kt */
    public static final class Kazan extends DahlWallpaper {
        public static final Kazan INSTANCE = new Kazan();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Kazan);
        }

        public int hashCode() {
            return 1499425470;
        }

        public String toString() {
            return "Kazan";
        }

        private Kazan() {
            super("dahl_kazan", R.raw.dahl_wallpaper_kazan, new int[]{-8404343, -1780365, -5253513, -999302}, new int[]{-8412287, -2619, -13406379, -269443}, null);
        }
    }

    /* JADX INFO: compiled from: DefaultWallpapersHelper.kt */
    public static final class Piter extends DahlWallpaper {
        public static final Piter INSTANCE = new Piter();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Piter);
        }

        public int hashCode() {
            return 1504275765;
        }

        public String toString() {
            return "Piter";
        }

        private Piter() {
            super("dahl_piter", R.raw.dahl_wallpaper_piter, new int[]{-2430261, -1258497, -1258497, -4594945}, new int[]{-80746, -6934593, -11576363, -80746}, null);
        }
    }

    /* JADX INFO: compiled from: DefaultWallpapersHelper.kt */
    public static final class Moscow extends DahlWallpaper {
        public static final Moscow INSTANCE = new Moscow();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Moscow);
        }

        public int hashCode() {
            return -692469555;
        }

        public String toString() {
            return "Moscow";
        }

        private Moscow() {
            super("dahl_moscow", R.raw.dahl_wallpaper_moscow, new int[]{-8404343, -1258497, -876865, -999302}, new int[]{-8412287, -7827988, -1859606, -80746}, null);
        }
    }

    /* JADX INFO: compiled from: DefaultWallpapersHelper.kt */
    public static final class Makhachkala extends DahlWallpaper {
        public static final Makhachkala INSTANCE = new Makhachkala();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Makhachkala);
        }

        public int hashCode() {
            return 2107731885;
        }

        public String toString() {
            return "Makhachkala";
        }

        private Makhachkala() {
            super("dahl_makhachkala", R.raw.dahl_wallpaper_makhachkala, new int[]{-2167089, -6114049, -8348673, -4594945}, new int[]{-330542, -3234200, -2247315, -4546207}, null);
        }
    }

    /* JADX INFO: compiled from: DefaultWallpapersHelper.kt */
    public static final class Groznyi extends DahlWallpaper {
        public static final Groznyi INSTANCE = new Groznyi();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Groznyi);
        }

        public int hashCode() {
            return -938896747;
        }

        public String toString() {
            return "Groznyi";
        }

        private Groznyi() {
            super("dahl_groznyi", R.raw.dahl_wallpaper_groznyi, new int[]{-2167089, -6114049, -8348673, -4594945}, new int[]{-330542, -3234200, -2247315, -4546207}, null);
        }
    }

    public final int[] getColors(boolean z) {
        return z ? this.darkColors : this.colors;
    }

    public final String getPath() {
        return this.path;
    }

    public final TLRPC.TL_wallPaper toPattern(boolean z) {
        TLRPC.TL_wallPaper tL_wallPaper = new TLRPC.TL_wallPaper();
        tL_wallPaper.id = fileId();
        tL_wallPaper.pattern = true;
        tL_wallPaper.isDefault = true;
        tL_wallPaper.dark = z;
        tL_wallPaper.slug = this.slug;
        TLRPC.TL_documentEmpty tL_documentEmpty = new TLRPC.TL_documentEmpty();
        tL_documentEmpty.localPath = this.path;
        tL_wallPaper.document = tL_documentEmpty;
        return tL_wallPaper;
    }

    private final long fileId() {
        if (Intrinsics.areEqual(this, Kazan.INSTANCE)) {
            return 231222124451L;
        }
        if (Intrinsics.areEqual(this, Russia.INSTANCE)) {
            return 241222124562L;
        }
        if (Intrinsics.areEqual(this, Piter.INSTANCE)) {
            return 251222124673L;
        }
        if (Intrinsics.areEqual(this, Moscow.INSTANCE)) {
            return 223442223441L;
        }
        if (Intrinsics.areEqual(this, Makhachkala.INSTANCE)) {
            return 223442223442L;
        }
        if (Intrinsics.areEqual(this, Groznyi.INSTANCE)) {
            return 223442223443L;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: compiled from: DefaultWallpapersHelper.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DahlWallpaper[] getItems() {
            return (DahlWallpaper[]) DahlWallpaper.items$delegate.getValue();
        }

        public final Set<String> getSlugs() {
            return (Set) DahlWallpaper.slugs$delegate.getValue();
        }

        public final List<TLRPC.TL_wallPaper> getPatterns(boolean z) {
            DahlWallpaper[] items = getItems();
            ArrayList arrayList = new ArrayList(items.length);
            for (DahlWallpaper dahlWallpaper : items) {
                arrayList.add(dahlWallpaper.toPattern(z));
            }
            return arrayList;
        }

        public final DahlWallpaper getBySlug(String slug) {
            Intrinsics.checkNotNullParameter(slug, "slug");
            for (DahlWallpaper dahlWallpaper : getItems()) {
                if (Intrinsics.areEqual(dahlWallpaper.getSlug(), slug)) {
                    return dahlWallpaper;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DahlWallpaper[] items_delegate$lambda$0() {
        return new DahlWallpaper[]{Russia.INSTANCE, Kazan.INSTANCE, Piter.INSTANCE, Moscow.INSTANCE, Makhachkala.INSTANCE, Groznyi.INSTANCE};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set slugs_delegate$lambda$2() {
        DahlWallpaper[] items = Companion.getItems();
        ArrayList arrayList = new ArrayList(items.length);
        for (DahlWallpaper dahlWallpaper : items) {
            arrayList.add(dahlWallpaper.slug);
        }
        return CollectionsKt.toSet(arrayList);
    }
}
