package org.telegram.ui.Components.inset;

/* JADX INFO: loaded from: classes6.dex */
public interface WindowInsetsProvider {
    float getAnimatedImeBottomInset();

    float getAnimatedMaxBottomInset();

    int getCurrentNavigationBarInset();

    int getInAppKeyboardRecommendedViewHeight();

    boolean inAppViewIsVisible();
}
