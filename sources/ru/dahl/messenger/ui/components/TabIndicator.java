package ru.dahl.messenger.ui.components;

import android.content.Context;
import android.graphics.Color;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

/* JADX INFO: compiled from: TabIndicator.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TabIndicator extends LinearLayout {
    private final List<ImageView> indicators;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabIndicator(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.indicators = new ArrayList();
    }

    public final void inflate(ViewPager2 viewPager2, int i) {
        setGravity(1);
        Iterator it = new IntRange(0, i - 1).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            ImageView imageView = new ImageView(getContext());
            imageView.setBackground(Theme.createSimpleEnabledSelectorRoundRectDrawable(1000, Color.parseColor("#4DFFFFFF"), Color.parseColor("#FFFFFF")));
            imageView.setActivated(iNextInt == 0);
            this.indicators.add(imageView);
            addView(imageView, LayoutHelper.createLinear(5, 5, 16, 4, 0, 4, 0));
        }
        if (viewPager2 != null) {
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: ru.dahl.messenger.ui.components.TabIndicator.inflate.2
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int i2) {
                    Iterator it2 = TabIndicator.this.indicators.iterator();
                    while (it2.hasNext()) {
                        ((ImageView) it2.next()).setActivated(false);
                    }
                    ((ImageView) TabIndicator.this.indicators.get(i2)).setActivated(true);
                }
            });
        }
    }
}
