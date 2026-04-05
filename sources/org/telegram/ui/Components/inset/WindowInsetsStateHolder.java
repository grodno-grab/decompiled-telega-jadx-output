package org.telegram.ui.Components.inset;

import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import me.vkryl.android.animator.FactorAnimator;
import me.vkryl.android.animator.VariableFloat;
import me.vkryl.android.animator.VariableRect;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AdjustPanLayoutHelper;
import org.telegram.ui.Components.inset.KeyboardState;
import org.telegram.ui.Components.inset.WindowAnimatedInsetsProvider;

/* JADX INFO: loaded from: classes6.dex */
public class WindowInsetsStateHolder implements WindowInsetsProvider, WindowInsetsInAppController, WindowAnimatedInsetsProvider.Listener {
    private int animatedImeInset;
    private WindowAnimatedInsetsProvider animatedInsetsProvider;
    private View animatedInsetsProviderTarget;
    private int inAppKeyboardHeight;
    private int inAppKeyboardViewHeight;
    private final FactorAnimator insetsAnimator;
    private WindowInsetsCompat lastInsets;
    private final Runnable onUpdateListener;
    private final VariableFloat keyboardVisibility = new VariableFloat(0.0f);
    private final VariableRect insetsMaxRect = new VariableRect();
    private final VariableRect insetsImeRect = new VariableRect();
    private final KeyboardState keyboardState = new KeyboardState(new Utilities.Callback() { // from class: org.telegram.ui.Components.inset.WindowInsetsStateHolder$$ExternalSyntheticLambda0
        @Override // org.telegram.messenger.Utilities.Callback
        public final void run(Object obj) {
            this.f$0.onKeyboardStateChanged((KeyboardState.State) obj);
        }
    });
    private int inAppKeyboardState = 1;
    private final Runnable closeInAppKeyboard = new Runnable() { // from class: org.telegram.ui.Components.inset.WindowInsetsStateHolder$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.lambda$new$0();
        }
    };

    public WindowInsetsStateHolder(final Runnable runnable) {
        this.onUpdateListener = runnable;
        this.insetsAnimator = new FactorAnimator(0, new FactorAnimator.Target() { // from class: org.telegram.ui.Components.inset.WindowInsetsStateHolder.1
            @Override // me.vkryl.android.animator.FactorAnimator.Target
            public void onFactorChanged(int i, float f, float f2, FactorAnimator factorAnimator) {
                WindowInsetsStateHolder.this.insetsMaxRect.applyAnimation(f);
                WindowInsetsStateHolder.this.insetsImeRect.applyAnimation(f);
                WindowInsetsStateHolder.this.keyboardVisibility.applyAnimation(f);
                runnable.run();
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
            @Override // me.vkryl.android.animator.FactorAnimator.Target
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onFactorChangeFinished(int r3, float r4, me.vkryl.android.animator.FactorAnimator r5) {
                /*
                    r2 = this;
                    org.telegram.ui.Components.inset.WindowInsetsStateHolder r3 = org.telegram.ui.Components.inset.WindowInsetsStateHolder.this
                    float r3 = r3.getAnimatedImeBottomInset()
                    r5 = 0
                    int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    r5 = 1
                    if (r3 != 0) goto L15
                    org.telegram.ui.Components.inset.WindowInsetsStateHolder r3 = org.telegram.ui.Components.inset.WindowInsetsStateHolder.this
                    int r3 = org.telegram.ui.Components.inset.WindowInsetsStateHolder.m10135$$Nest$fgetinAppKeyboardState(r3)
                    r0 = 2
                    if (r3 == r0) goto L1e
                L15:
                    org.telegram.ui.Components.inset.WindowInsetsStateHolder r3 = org.telegram.ui.Components.inset.WindowInsetsStateHolder.this
                    int r3 = org.telegram.ui.Components.inset.WindowInsetsStateHolder.m10135$$Nest$fgetinAppKeyboardState(r3)
                    r0 = 3
                    if (r3 != r0) goto L25
                L1e:
                    org.telegram.ui.Components.inset.WindowInsetsStateHolder r3 = org.telegram.ui.Components.inset.WindowInsetsStateHolder.this
                    org.telegram.ui.Components.inset.WindowInsetsStateHolder.m10140$$Nest$fputinAppKeyboardState(r3, r5)
                    r3 = r5
                    goto L26
                L25:
                    r3 = 0
                L26:
                    r0 = 1065353216(0x3f800000, float:1.0)
                    int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                    if (r4 != 0) goto L3c
                    org.telegram.ui.Components.inset.WindowInsetsStateHolder r4 = org.telegram.ui.Components.inset.WindowInsetsStateHolder.this
                    int r0 = org.telegram.ui.Components.inset.WindowInsetsStateHolder.m10136$$Nest$fgetinAppKeyboardViewHeight(r4)
                    int r1 = org.telegram.ui.Components.inset.WindowInsetsStateHolder.m10134$$Nest$fgetinAppKeyboardHeight(r4)
                    if (r0 == r1) goto L3c
                    org.telegram.ui.Components.inset.WindowInsetsStateHolder.m10141$$Nest$fputinAppKeyboardViewHeight(r4, r1)
                    goto L3d
                L3c:
                    r5 = r3
                L3d:
                    if (r5 == 0) goto L44
                    java.lang.Runnable r3 = r2
                    r3.run()
                L44:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.inset.WindowInsetsStateHolder.AnonymousClass1.onFactorChangeFinished(int, float, me.vkryl.android.animator.FactorAnimator):void");
            }
        }, AdjustPanLayoutHelper.keyboardInterpolator, 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onKeyboardStateChanged(KeyboardState.State state) {
        int i;
        if (state == KeyboardState.State.STATE_FULLY_VISIBLE && ((i = this.inAppKeyboardState) == 2 || i == 3)) {
            this.inAppKeyboardState = 1;
        }
        this.onUpdateListener.run();
    }

    public void setInsets(WindowInsetsCompat windowInsetsCompat) {
        boolean z = this.lastInsets != null;
        this.lastInsets = windowInsetsCompat;
        Insets insets = windowInsetsCompat != null ? windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()) : Insets.NONE;
        Insets insets2 = windowInsetsCompat != null ? windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()) : Insets.NONE;
        KeyboardState.State state = this.keyboardState.getState();
        KeyboardState.State keyboardVisibility = this.keyboardState.setKeyboardVisibility(insets2.bottom > 0, !z, false);
        int i = this.inAppKeyboardState;
        if (i == 2) {
            this.inAppKeyboardHeight = 0;
        }
        if (i == 3 && insets2.bottom > 0) {
            this.inAppKeyboardHeight = 0;
        }
        Insets insetsMax = Insets.max(insets2, Insets.of(0, 0, 0, this.inAppKeyboardHeight));
        Insets insetsMax2 = Insets.max(insets, insetsMax);
        if (z) {
            if (!this.keyboardVisibility.differs(insetsMax.bottom > 0 ? 1.0f : 0.0f) && !this.insetsMaxRect.differs(insetsMax2.left, insetsMax2.top, insetsMax2.right, insetsMax2.bottom) && !this.insetsImeRect.differs(insetsMax.left, insetsMax.top, insetsMax.right, insetsMax.bottom)) {
                if (state != keyboardVisibility) {
                    this.onUpdateListener.run();
                    return;
                }
                return;
            }
            this.insetsAnimator.cancel();
            this.keyboardVisibility.finishAnimation(false);
            this.insetsMaxRect.finishAnimation(false);
            this.insetsImeRect.finishAnimation(false);
            this.keyboardVisibility.setTo(insetsMax.bottom > 0 ? 1.0f : 0.0f);
            this.insetsMaxRect.setTo(insetsMax2.left, insetsMax2.top, insetsMax2.right, insetsMax2.bottom);
            this.insetsImeRect.setTo(insetsMax.left, insetsMax.top, insetsMax.right, insetsMax.bottom);
            this.insetsAnimator.forceFactor(0.0f);
            this.insetsAnimator.animateTo(1.0f);
            return;
        }
        this.insetsAnimator.cancel();
        this.keyboardVisibility.set(insetsMax.bottom > 0 ? 1.0f : 0.0f);
        this.insetsMaxRect.set(insetsMax2.left, insetsMax2.top, insetsMax2.right, insetsMax2.bottom);
        this.insetsImeRect.set(insetsMax.left, insetsMax.top, insetsMax.right, insetsMax.bottom);
        this.onUpdateListener.run();
    }

    @Override // org.telegram.ui.Components.inset.WindowInsetsProvider
    public boolean inAppViewIsVisible() {
        return this.inAppKeyboardState != 1;
    }

    @Override // org.telegram.ui.Components.inset.WindowInsetsProvider
    public int getInAppKeyboardRecommendedViewHeight() {
        return this.inAppKeyboardViewHeight;
    }

    @Override // org.telegram.ui.Components.inset.WindowInsetsProvider
    public int getCurrentNavigationBarInset() {
        WindowInsetsCompat windowInsetsCompat = this.lastInsets;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
        }
        return 0;
    }

    public Insets getInsets(int i) {
        WindowInsetsCompat windowInsetsCompat = this.lastInsets;
        return windowInsetsCompat != null ? windowInsetsCompat.getInsets(i) : Insets.NONE;
    }

    @Override // org.telegram.ui.Components.inset.WindowInsetsProvider
    public float getAnimatedMaxBottomInset() {
        if (this.animatedInsetsProvider != null) {
            return Math.max(this.animatedImeInset, this.insetsMaxRect.getBottom());
        }
        return this.insetsMaxRect.getBottom();
    }

    public int getCurrentMaxBottomInset() {
        if (this.animatedInsetsProvider != null) {
            return Math.max(this.animatedImeInset, Math.max(getInsets(WindowInsetsCompat.Type.ime() | WindowInsetsCompat.Type.systemBars()).bottom, this.inAppKeyboardHeight));
        }
        return Math.max(getInsets(WindowInsetsCompat.Type.ime() | WindowInsetsCompat.Type.systemBars()).bottom, this.inAppKeyboardHeight);
    }

    @Override // org.telegram.ui.Components.inset.WindowInsetsProvider
    public float getAnimatedImeBottomInset() {
        if (this.animatedInsetsProvider != null) {
            return Math.max(this.animatedImeInset, this.insetsImeRect.getBottom());
        }
        return this.insetsImeRect.getBottom();
    }

    public float getAnimatedKeyboardVisibility() {
        return this.keyboardVisibility.get();
    }

    @Override // org.telegram.ui.Components.inset.WindowInsetsInAppController
    public void requestInAppKeyboardHeight(int i) {
        if (this.inAppKeyboardHeight == i && this.inAppKeyboardState == 0) {
            return;
        }
        AndroidUtilities.cancelRunOnUIThread(this.closeInAppKeyboard);
        this.inAppKeyboardViewHeight = Math.max(this.inAppKeyboardHeight, i);
        this.inAppKeyboardHeight = i;
        this.inAppKeyboardState = 0;
        setInsets(this.lastInsets);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        if (this.inAppKeyboardHeight != 0) {
            resetInAppKeyboardHeight(false);
        }
    }

    @Override // org.telegram.ui.Components.inset.WindowInsetsInAppController
    public void resetInAppKeyboardHeight(boolean z) {
        if (this.inAppKeyboardHeight == 0) {
            return;
        }
        AndroidUtilities.cancelRunOnUIThread(this.closeInAppKeyboard);
        this.inAppKeyboardState = z ? 3 : 2;
        setInsets(this.lastInsets);
        if (z) {
            AndroidUtilities.runOnUIThread(this.closeInAppKeyboard, 1000L);
        }
    }

    public void setupAnimatedInsetsProvider(WindowAnimatedInsetsProvider windowAnimatedInsetsProvider, View view) {
        this.animatedInsetsProvider = windowAnimatedInsetsProvider;
        this.animatedInsetsProviderTarget = view;
        windowAnimatedInsetsProvider.subscribeToWindowInsetsAnimation(this);
    }

    @Override // org.telegram.ui.Components.inset.WindowAnimatedInsetsProvider.Listener
    public View getAnimatedInsetsTargetView() {
        return this.animatedInsetsProviderTarget;
    }

    @Override // org.telegram.ui.Components.inset.WindowAnimatedInsetsProvider.Listener
    public void onAnimatedInsetsChanged(View view, WindowInsetsCompat windowInsetsCompat) {
        this.animatedImeInset = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        this.onUpdateListener.run();
    }
}
