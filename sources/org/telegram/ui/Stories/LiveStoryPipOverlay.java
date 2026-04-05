package org.telegram.ui.Stories;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.math.MathUtils;
import androidx.core.view.GestureDetectorCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.pip.PipSource;
import org.telegram.messenger.pip.source.IPipSourceDelegate;
import org.telegram.messenger.pip.utils.PipUtils;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories$StoryItem;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.SimpleFloatPropertyCompat;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Stories.StoryViewer;
import org.telegram.ui.Stories.recorder.LivePlayerView;

/* JADX INFO: loaded from: classes6.dex */
public class LiveStoryPipOverlay implements NotificationCenter.NotificationCenterDelegate, IPipSourceDelegate {
    private static final FloatPropertyCompat PIP_X_PROPERTY = new SimpleFloatPropertyCompat("pipX", new SimpleFloatPropertyCompat.Getter() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay$$ExternalSyntheticLambda0
        @Override // org.telegram.ui.Components.SimpleFloatPropertyCompat.Getter
        public final float get(Object obj) {
            return ((LiveStoryPipOverlay) obj).pipX;
        }
    }, new SimpleFloatPropertyCompat.Setter() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay$$ExternalSyntheticLambda1
        @Override // org.telegram.ui.Components.SimpleFloatPropertyCompat.Setter
        public final void set(Object obj, float f) {
            LiveStoryPipOverlay.lambda$static$1((LiveStoryPipOverlay) obj, f);
        }
    });
    private static final FloatPropertyCompat PIP_Y_PROPERTY = new SimpleFloatPropertyCompat("pipY", new SimpleFloatPropertyCompat.Getter() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay$$ExternalSyntheticLambda2
        @Override // org.telegram.ui.Components.SimpleFloatPropertyCompat.Getter
        public final float get(Object obj) {
            return ((LiveStoryPipOverlay) obj).pipY;
        }
    }, new SimpleFloatPropertyCompat.Setter() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay$$ExternalSyntheticLambda3
        @Override // org.telegram.ui.Components.SimpleFloatPropertyCompat.Setter
        public final void set(Object obj, float f) {
            LiveStoryPipOverlay.lambda$static$3((LiveStoryPipOverlay) obj, f);
        }
    });
    private static LiveStoryPipOverlay instance = new LiveStoryPipOverlay();
    private Float aspectRatio;
    private BackupImageView avatarImageView;
    private View consumingChild;
    private FrameLayout contentFrameLayout;
    private ViewGroup contentView;
    private FrameLayout controlsView;
    private int currentAccount;
    private Runnable firstFrameCallback;
    private boolean firstFrameRendered;
    private View flickerView;
    private GestureDetectorCompat gestureDetector;
    private boolean isScrollDisallowed;
    private boolean isScrolling;
    private boolean isShowingControls;
    private boolean isVisible;
    private LivePlayer livePlayer;
    private int pipHeight;
    private PipSource pipSource;
    private LivePlayerView pipTextureView;
    private int pipWidth;
    private float pipX;
    private SpringAnimation pipXSpring;
    private float pipY;
    private SpringAnimation pipYSpring;
    private boolean postedDismissControls;
    private ValueAnimator scaleAnimator;
    private ScaleGestureDetector scaleGestureDetector;
    private LivePlayerView textureView;
    private WindowManager.LayoutParams windowLayoutParams;
    private WindowManager windowManager;
    private boolean windowViewSkipRender;
    private float minScaleFactor = 0.6f;
    private float maxScaleFactor = 1.4f;
    private boolean placeholderShown = true;
    private float scaleFactor = 1.0f;
    private Runnable dismissControlsCallback = new Runnable() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay$$ExternalSyntheticLambda5
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.lambda$new$4();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$1(LiveStoryPipOverlay liveStoryPipOverlay, float f) {
        WindowManager.LayoutParams layoutParams = liveStoryPipOverlay.windowLayoutParams;
        liveStoryPipOverlay.pipX = f;
        layoutParams.x = (int) f;
        AndroidUtilities.updateViewLayout(liveStoryPipOverlay.windowManager, liveStoryPipOverlay.contentView, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$3(LiveStoryPipOverlay liveStoryPipOverlay, float f) {
        WindowManager.LayoutParams layoutParams = liveStoryPipOverlay.windowLayoutParams;
        liveStoryPipOverlay.pipY = f;
        layoutParams.y = (int) f;
        AndroidUtilities.updateViewLayout(liveStoryPipOverlay.windowManager, liveStoryPipOverlay.contentView, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$4() {
        this.isShowingControls = false;
        toggleControls(false);
        this.postedDismissControls = false;
    }

    public static boolean isVisible() {
        return instance.isVisible;
    }

    public static boolean isVisible(LivePlayer livePlayer) {
        LiveStoryPipOverlay liveStoryPipOverlay = instance;
        return liveStoryPipOverlay.isVisible && liveStoryPipOverlay.livePlayer == livePlayer;
    }

    public static LivePlayer getLivePlayer() {
        return instance.livePlayer;
    }

    public static LivePlayer takeLivePlayer() {
        LiveStoryPipOverlay liveStoryPipOverlay = instance;
        LivePlayer livePlayer = liveStoryPipOverlay.livePlayer;
        liveStoryPipOverlay.livePlayer = null;
        return livePlayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getSuggestedWidth() {
        float fMin;
        float f;
        if (getRatio() >= 1.0f) {
            Point point = AndroidUtilities.displaySize;
            fMin = Math.min(point.x, point.y);
            f = 0.35f;
        } else {
            Point point2 = AndroidUtilities.displaySize;
            fMin = Math.min(point2.x, point2.y);
            f = 0.6f;
        }
        return (int) (fMin * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getSuggestedHeight() {
        return (int) (getSuggestedWidth() * getRatio());
    }

    private float getRatio() {
        if (this.aspectRatio == null) {
            this.aspectRatio = Float.valueOf(1.7777778f);
            Point point = AndroidUtilities.displaySize;
            this.maxScaleFactor = (Math.min(point.x, point.y) - AndroidUtilities.dp(32.0f)) / getSuggestedWidth();
        }
        return this.aspectRatio.floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleControls(boolean z) {
        ValueAnimator duration = ValueAnimator.ofFloat(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f).setDuration(200L);
        this.scaleAnimator = duration;
        duration.setInterpolator(CubicBezierInterpolator.DEFAULT);
        this.scaleAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay$$ExternalSyntheticLambda6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.lambda$toggleControls$5(valueAnimator);
            }
        });
        this.scaleAnimator.addListener(new AnimatorListenerAdapter() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LiveStoryPipOverlay.this.scaleAnimator = null;
            }
        });
        this.scaleAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toggleControls$5(ValueAnimator valueAnimator) {
        this.controlsView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static void dismiss() {
        instance.dismissInternal(true);
    }

    public static void dismiss(boolean z) {
        instance.dismissInternal(z);
    }

    private void dismissInternal(final boolean z) {
        if (this.isVisible) {
            this.isVisible = false;
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    LiveStoryPipOverlay.lambda$dismissInternal$6();
                }
            }, 100L);
            NotificationCenter.getInstance(this.currentAccount).removeObserver(this, NotificationCenter.liveStoryUpdated);
            ValueAnimator valueAnimator = this.scaleAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.postedDismissControls) {
                AndroidUtilities.cancelRunOnUIThread(this.dismissControlsCallback);
                this.postedDismissControls = false;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(CubicBezierInterpolator.DEFAULT);
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.contentView, (Property<ViewGroup, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.contentView, (Property<ViewGroup, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.contentView, (Property<ViewGroup, Float>) View.SCALE_Y, 0.1f));
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    LivePlayer livePlayer;
                    LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
                    liveStoryPipOverlay.windowManager.removeViewImmediate(liveStoryPipOverlay.contentView);
                    LiveStoryPipOverlay.this.textureView.release();
                    if (z && (livePlayer = LiveStoryPipOverlay.this.livePlayer) != null && livePlayer != LivePlayer.recording) {
                        livePlayer.destroy();
                    }
                    LiveStoryPipOverlay liveStoryPipOverlay2 = LiveStoryPipOverlay.this;
                    liveStoryPipOverlay2.livePlayer = null;
                    liveStoryPipOverlay2.placeholderShown = true;
                    liveStoryPipOverlay2.firstFrameRendered = false;
                    liveStoryPipOverlay2.consumingChild = null;
                    liveStoryPipOverlay2.isScrolling = false;
                }
            });
            animatorSet.start();
            PipSource pipSource = this.pipSource;
            if (pipSource != null) {
                pipSource.destroy();
                this.pipSource = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dismissInternal$6() {
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.groupCallVisibilityChanged, new Object[0]);
    }

    public static void show(Activity activity, LivePlayer livePlayer) {
        instance.showInternal(activity, livePlayer);
    }

    private void showInternal(Activity activity, final LivePlayer livePlayer) {
        if (livePlayer == null || this.isVisible) {
            return;
        }
        this.isVisible = true;
        this.livePlayer = livePlayer;
        int i = livePlayer.currentAccount;
        this.currentAccount = i;
        NotificationCenter.getInstance(i).addObserver(this, NotificationCenter.liveStoryUpdated);
        this.pipWidth = getSuggestedWidth();
        this.pipHeight = getSuggestedHeight();
        this.scaleFactor = 1.0f;
        this.isShowingControls = false;
        this.pipXSpring = new SpringAnimation(this, PIP_X_PROPERTY).setSpring(new SpringForce().setDampingRatio(0.75f).setStiffness(650.0f));
        this.pipYSpring = new SpringAnimation(this, PIP_Y_PROPERTY).setSpring(new SpringForce().setDampingRatio(0.75f).setStiffness(650.0f));
        final Context context = activity != null ? activity : ApplicationLoader.applicationContext;
        final int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, new AnonymousClass3());
        this.scaleGestureDetector = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        this.scaleGestureDetector.setStylusScaleEnabled(false);
        this.gestureDetector = new GestureDetectorCompat(context, new GestureDetector.SimpleOnGestureListener() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay.4
            private float startPipX;
            private float startPipY;

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                if (LiveStoryPipOverlay.this.isShowingControls) {
                    for (int i2 = 1; i2 < LiveStoryPipOverlay.this.contentFrameLayout.getChildCount(); i2++) {
                        View childAt = LiveStoryPipOverlay.this.contentFrameLayout.getChildAt(i2);
                        if (childAt.dispatchTouchEvent(motionEvent)) {
                            LiveStoryPipOverlay.this.consumingChild = childAt;
                            return true;
                        }
                    }
                }
                LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
                this.startPipX = liveStoryPipOverlay.pipX;
                this.startPipY = liveStoryPipOverlay.pipY;
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
                if (liveStoryPipOverlay.scaleAnimator != null) {
                    return true;
                }
                if (liveStoryPipOverlay.postedDismissControls) {
                    AndroidUtilities.cancelRunOnUIThread(liveStoryPipOverlay.dismissControlsCallback);
                    LiveStoryPipOverlay.this.postedDismissControls = false;
                }
                LiveStoryPipOverlay liveStoryPipOverlay2 = LiveStoryPipOverlay.this;
                boolean z = !liveStoryPipOverlay2.isShowingControls;
                liveStoryPipOverlay2.isShowingControls = z;
                liveStoryPipOverlay2.toggleControls(z);
                LiveStoryPipOverlay liveStoryPipOverlay3 = LiveStoryPipOverlay.this;
                if (liveStoryPipOverlay3.isShowingControls && !liveStoryPipOverlay3.postedDismissControls) {
                    AndroidUtilities.runOnUIThread(liveStoryPipOverlay3.dismissControlsCallback, 2500L);
                    LiveStoryPipOverlay.this.postedDismissControls = true;
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
                if (!liveStoryPipOverlay.isScrolling || liveStoryPipOverlay.isScrollDisallowed) {
                    return false;
                }
                SpringForce spring = ((SpringAnimation) ((SpringAnimation) liveStoryPipOverlay.pipXSpring.setStartVelocity(f)).setStartValue(LiveStoryPipOverlay.this.pipX)).getSpring();
                LiveStoryPipOverlay liveStoryPipOverlay2 = LiveStoryPipOverlay.this;
                spring.setFinalPosition((liveStoryPipOverlay2.pipX + (liveStoryPipOverlay2.pipWidth / 2.0f)) + (f / 7.0f) >= ((float) AndroidUtilities.displaySize.x) / 2.0f ? (r1 - r6) - AndroidUtilities.dp(16.0f) : AndroidUtilities.dp(16.0f));
                LiveStoryPipOverlay.this.pipXSpring.start();
                ((SpringAnimation) ((SpringAnimation) LiveStoryPipOverlay.this.pipYSpring.setStartVelocity(f)).setStartValue(LiveStoryPipOverlay.this.pipY)).getSpring().setFinalPosition(MathUtils.clamp(LiveStoryPipOverlay.this.pipY + (f2 / 10.0f), AndroidUtilities.dp(16.0f), (AndroidUtilities.displaySize.y - LiveStoryPipOverlay.this.pipHeight) - AndroidUtilities.dp(16.0f)));
                LiveStoryPipOverlay.this.pipYSpring.start();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
                if (!liveStoryPipOverlay.isScrolling && liveStoryPipOverlay.scaleAnimator == null && !liveStoryPipOverlay.isScrollDisallowed && (Math.abs(f) >= scaledTouchSlop || Math.abs(f2) >= scaledTouchSlop)) {
                    LiveStoryPipOverlay liveStoryPipOverlay2 = LiveStoryPipOverlay.this;
                    liveStoryPipOverlay2.isScrolling = true;
                    liveStoryPipOverlay2.pipXSpring.cancel();
                    LiveStoryPipOverlay.this.pipYSpring.cancel();
                }
                LiveStoryPipOverlay liveStoryPipOverlay3 = LiveStoryPipOverlay.this;
                if (liveStoryPipOverlay3.isScrolling) {
                    WindowManager.LayoutParams layoutParams = liveStoryPipOverlay3.windowLayoutParams;
                    float rawX = (this.startPipX + motionEvent2.getRawX()) - motionEvent.getRawX();
                    liveStoryPipOverlay3.pipX = rawX;
                    layoutParams.x = (int) rawX;
                    LiveStoryPipOverlay liveStoryPipOverlay4 = LiveStoryPipOverlay.this;
                    WindowManager.LayoutParams layoutParams2 = liveStoryPipOverlay4.windowLayoutParams;
                    float rawY = (this.startPipY + motionEvent2.getRawY()) - motionEvent.getRawY();
                    liveStoryPipOverlay4.pipY = rawY;
                    layoutParams2.y = (int) rawY;
                    LiveStoryPipOverlay liveStoryPipOverlay5 = LiveStoryPipOverlay.this;
                    AndroidUtilities.updateViewLayout(liveStoryPipOverlay5.windowManager, liveStoryPipOverlay5.contentView, liveStoryPipOverlay5.windowLayoutParams);
                }
                return true;
            }
        });
        this.contentFrameLayout = new FrameLayout(context) { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay.5
            private Path path = new Path();

            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (LiveStoryPipOverlay.this.consumingChild != null) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(LiveStoryPipOverlay.this.consumingChild.getX(), LiveStoryPipOverlay.this.consumingChild.getY());
                    boolean zDispatchTouchEvent = LiveStoryPipOverlay.this.consumingChild.dispatchTouchEvent(motionEvent);
                    motionEventObtain.recycle();
                    if (action == 1 || action == 3) {
                        LiveStoryPipOverlay.this.consumingChild = null;
                    }
                    if (zDispatchTouchEvent) {
                        return true;
                    }
                }
                MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                motionEventObtain2.offsetLocation(motionEvent.getRawX() - motionEvent.getX(), motionEvent.getRawY() - motionEvent.getY());
                boolean zOnTouchEvent = LiveStoryPipOverlay.this.scaleGestureDetector.onTouchEvent(motionEventObtain2);
                motionEventObtain2.recycle();
                boolean z = !LiveStoryPipOverlay.this.scaleGestureDetector.isInProgress() && LiveStoryPipOverlay.this.gestureDetector.onTouchEvent(motionEvent);
                if (action == 1 || action == 3) {
                    LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
                    liveStoryPipOverlay.isScrolling = false;
                    liveStoryPipOverlay.isScrollDisallowed = false;
                    if (!liveStoryPipOverlay.pipXSpring.isRunning()) {
                        LiveStoryPipOverlay liveStoryPipOverlay2 = LiveStoryPipOverlay.this;
                        SpringForce spring = ((SpringAnimation) liveStoryPipOverlay2.pipXSpring.setStartValue(liveStoryPipOverlay2.pipX)).getSpring();
                        LiveStoryPipOverlay liveStoryPipOverlay3 = LiveStoryPipOverlay.this;
                        spring.setFinalPosition(liveStoryPipOverlay3.pipX + (liveStoryPipOverlay3.pipWidth / 2.0f) >= ((float) AndroidUtilities.displaySize.x) / 2.0f ? (r7 - r2) - AndroidUtilities.dp(16.0f) : AndroidUtilities.dp(16.0f));
                        LiveStoryPipOverlay.this.pipXSpring.start();
                    }
                    if (!LiveStoryPipOverlay.this.pipYSpring.isRunning()) {
                        LiveStoryPipOverlay liveStoryPipOverlay4 = LiveStoryPipOverlay.this;
                        ((SpringAnimation) liveStoryPipOverlay4.pipYSpring.setStartValue(liveStoryPipOverlay4.pipY)).getSpring().setFinalPosition(MathUtils.clamp(LiveStoryPipOverlay.this.pipY, AndroidUtilities.dp(16.0f), (AndroidUtilities.displaySize.y - LiveStoryPipOverlay.this.pipHeight) - AndroidUtilities.dp(16.0f)));
                        LiveStoryPipOverlay.this.pipYSpring.start();
                    }
                }
                return zOnTouchEvent || z;
            }

            @Override // android.view.View
            protected void onConfigurationChanged(Configuration configuration) {
                AndroidUtilities.checkDisplaySize(getContext(), configuration);
                LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
                AndroidUtilities.setPreferredMaxRefreshRate(liveStoryPipOverlay.windowManager, liveStoryPipOverlay.contentView, liveStoryPipOverlay.windowLayoutParams);
                LiveStoryPipOverlay.this.bindTextureView();
            }

            @Override // android.view.View
            public void draw(Canvas canvas) {
                super.draw(canvas);
            }

            @Override // android.view.View
            protected void onSizeChanged(int i2, int i3, int i4, int i5) {
                super.onSizeChanged(i2, i3, i4, i5);
                this.path.rewind();
                RectF rectF = AndroidUtilities.rectTmp;
                rectF.set(0.0f, 0.0f, i2, i3);
                this.path.addRoundRect(rectF, AndroidUtilities.dp(10.0f), AndroidUtilities.dp(10.0f), Path.Direction.CW);
            }
        };
        ViewGroup viewGroup = new ViewGroup(context) { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay.6
            @Override // android.view.ViewGroup, android.view.View
            protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
                if (LiveStoryPipOverlay.this.contentFrameLayout.getParent() == this) {
                    LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
                    liveStoryPipOverlay.contentFrameLayout.layout(0, 0, liveStoryPipOverlay.pipWidth, liveStoryPipOverlay.pipHeight);
                }
            }

            @Override // android.view.View
            protected void onMeasure(int i2, int i3) {
                setMeasuredDimension(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i3));
                if (LiveStoryPipOverlay.this.contentFrameLayout.getParent() == this) {
                    LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
                    liveStoryPipOverlay.contentFrameLayout.measure(View.MeasureSpec.makeMeasureSpec(liveStoryPipOverlay.pipWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(LiveStoryPipOverlay.this.pipHeight, TLObject.FLAG_30));
                }
            }

            @Override // android.view.View
            public void draw(Canvas canvas) {
                if (LiveStoryPipOverlay.this.windowViewSkipRender) {
                    return;
                }
                super.draw(canvas);
            }
        };
        this.contentView = viewGroup;
        viewGroup.addView(this.contentFrameLayout, LayoutHelper.createFrame(-1, -1.0f));
        this.contentFrameLayout.setOutlineProvider(new ViewOutlineProvider(this) { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay.7
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), AndroidUtilities.dp(10.0f));
            }
        });
        this.contentFrameLayout.setClipToOutline(true);
        this.contentFrameLayout.setBackgroundColor(Theme.getColor(Theme.key_voipgroup_actionBar));
        BackupImageView backupImageView = new BackupImageView(context);
        this.avatarImageView = backupImageView;
        this.contentFrameLayout.addView(backupImageView, LayoutHelper.createFrame(-1, -1.0f));
        LivePlayerView livePlayerView = new LivePlayerView(context, this.currentAccount, false);
        this.textureView = livePlayerView;
        livePlayerView.setAlpha(0.0f);
        this.contentFrameLayout.addView(this.textureView, LayoutHelper.createFrame(-1, -1.0f));
        View view = new View(this, context) { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay.8
            @Override // android.view.View
            protected void onDraw(Canvas canvas) {
                if (getAlpha() == 0.0f) {
                    return;
                }
                AndroidUtilities.rectTmp.set(0.0f, 0.0f, getWidth(), getHeight());
                invalidate();
            }

            @Override // android.view.View
            protected void onSizeChanged(int i2, int i3, int i4, int i5) {
                super.onSizeChanged(i2, i3, i4, i5);
            }
        };
        this.flickerView = view;
        this.contentFrameLayout.addView(view, LayoutHelper.createFrame(-1, -1.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.controlsView = frameLayout;
        frameLayout.setAlpha(0.0f);
        View view2 = new View(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{1140850688, 0});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        view2.setBackground(gradientDrawable);
        this.controlsView.addView(view2, LayoutHelper.createFrame(-1, -1.0f));
        int iDp = AndroidUtilities.dp(8.0f);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.pip_video_close);
        int i2 = Theme.key_voipgroup_actionBarItems;
        imageView.setColorFilter(Theme.getColor(i2));
        int i3 = Theme.key_listSelector;
        imageView.setBackground(Theme.createSelectorDrawable(Theme.getColor(i3)));
        imageView.setPadding(iDp, iDp, iDp, iDp);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                LiveStoryPipOverlay.dismiss();
            }
        });
        float f = 38;
        float f2 = 4;
        this.controlsView.addView(imageView, LayoutHelper.createFrame(38, f, 5, 0.0f, f2, f2, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.pip_video_expand);
        imageView2.setColorFilter(Theme.getColor(i2));
        imageView2.setBackground(Theme.createSelectorDrawable(Theme.getColor(i3)));
        imageView2.setPadding(iDp, iDp, iDp, iDp);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                LiveStoryPipOverlay.lambda$showInternal$8(livePlayer, context, view3);
            }
        });
        this.controlsView.addView(imageView2, LayoutHelper.createFrame(38, f, 5, 0.0f, f2, 48, 0.0f));
        this.contentFrameLayout.addView(this.controlsView, LayoutHelper.createFrame(-1, -1.0f));
        this.windowManager = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParamsCreateWindowLayoutParams = PipUtils.createWindowLayoutParams(context, false);
        this.windowLayoutParams = layoutParamsCreateWindowLayoutParams;
        int i4 = this.pipWidth;
        layoutParamsCreateWindowLayoutParams.width = i4;
        layoutParamsCreateWindowLayoutParams.height = this.pipHeight;
        float fDp = (AndroidUtilities.displaySize.x - i4) - AndroidUtilities.dp(16.0f);
        this.pipX = fDp;
        layoutParamsCreateWindowLayoutParams.x = (int) fDp;
        WindowManager.LayoutParams layoutParams = this.windowLayoutParams;
        float fDp2 = (AndroidUtilities.displaySize.y - this.pipHeight) - AndroidUtilities.dp(16.0f);
        this.pipY = fDp2;
        layoutParams.y = (int) fDp2;
        WindowManager.LayoutParams layoutParams2 = this.windowLayoutParams;
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.flags = 520;
        this.contentView.setAlpha(0.0f);
        this.contentView.setScaleX(0.1f);
        this.contentView.setScaleY(0.1f);
        AndroidUtilities.setPreferredMaxRefreshRate(this.windowManager, this.contentView, this.windowLayoutParams);
        this.windowManager.addView(this.contentView, this.windowLayoutParams);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(250L);
        animatorSet.setInterpolator(CubicBezierInterpolator.DEFAULT);
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.contentView, (Property<ViewGroup, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(this.contentView, (Property<ViewGroup, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.contentView, (Property<ViewGroup, Float>) View.SCALE_Y, 1.0f));
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay.9
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z) {
                PipSource pipSource = LiveStoryPipOverlay.this.pipSource;
                if (pipSource != null) {
                    pipSource.invalidatePosition();
                }
            }
        });
        animatorSet.start();
        bindTextureView();
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.groupCallVisibilityChanged, new Object[0]);
        PipSource pipSource = this.pipSource;
        if (pipSource != null) {
            pipSource.destroy();
            this.pipSource = null;
        }
        if (activity == null || PipUtils.checkPermissions(activity) != 1) {
            return;
        }
        this.pipSource = new PipSource.Builder(activity, this).setTagPrefix("pip-live-story").setPriority(1).setCornerRadius(AndroidUtilities.dp(10.0f)).setContentView(this.contentView).setPlaceholderView(this.textureView.getPlaceholderView()).build();
    }

    /* JADX INFO: renamed from: org.telegram.ui.Stories.LiveStoryPipOverlay$3, reason: invalid class name */
    class AnonymousClass3 implements ScaleGestureDetector.OnScaleGestureListener {
        AnonymousClass3() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
            float scaleFactor = liveStoryPipOverlay.scaleFactor * scaleGestureDetector.getScaleFactor();
            LiveStoryPipOverlay liveStoryPipOverlay2 = LiveStoryPipOverlay.this;
            liveStoryPipOverlay.scaleFactor = MathUtils.clamp(scaleFactor, liveStoryPipOverlay2.minScaleFactor, liveStoryPipOverlay2.maxScaleFactor);
            LiveStoryPipOverlay liveStoryPipOverlay3 = LiveStoryPipOverlay.this;
            float suggestedWidth = liveStoryPipOverlay3.getSuggestedWidth();
            LiveStoryPipOverlay liveStoryPipOverlay4 = LiveStoryPipOverlay.this;
            liveStoryPipOverlay3.pipWidth = (int) (suggestedWidth * liveStoryPipOverlay4.scaleFactor);
            liveStoryPipOverlay4.pipHeight = (int) (liveStoryPipOverlay4.getSuggestedHeight() * LiveStoryPipOverlay.this.scaleFactor);
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onScale$0();
                }
            });
            LiveStoryPipOverlay liveStoryPipOverlay5 = LiveStoryPipOverlay.this;
            ((SpringAnimation) liveStoryPipOverlay5.pipXSpring.setStartValue(liveStoryPipOverlay5.pipX)).getSpring().setFinalPosition(scaleGestureDetector.getFocusX() >= ((float) AndroidUtilities.displaySize.x) / 2.0f ? (r2 - LiveStoryPipOverlay.this.pipWidth) - AndroidUtilities.dp(16.0f) : AndroidUtilities.dp(16.0f));
            if (!LiveStoryPipOverlay.this.pipXSpring.isRunning()) {
                LiveStoryPipOverlay.this.pipXSpring.start();
            }
            LiveStoryPipOverlay liveStoryPipOverlay6 = LiveStoryPipOverlay.this;
            ((SpringAnimation) liveStoryPipOverlay6.pipYSpring.setStartValue(liveStoryPipOverlay6.pipY)).getSpring().setFinalPosition(MathUtils.clamp(scaleGestureDetector.getFocusY() - (LiveStoryPipOverlay.this.pipHeight / 2.0f), AndroidUtilities.dp(16.0f), (AndroidUtilities.displaySize.y - LiveStoryPipOverlay.this.pipHeight) - AndroidUtilities.dp(16.0f)));
            if (LiveStoryPipOverlay.this.pipYSpring.isRunning()) {
                return true;
            }
            LiveStoryPipOverlay.this.pipYSpring.start();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onScale$0() {
            LiveStoryPipOverlay.this.contentFrameLayout.invalidate();
            if (LiveStoryPipOverlay.this.contentFrameLayout.isInLayout()) {
                return;
            }
            LiveStoryPipOverlay.this.contentFrameLayout.requestLayout();
            LiveStoryPipOverlay.this.contentView.requestLayout();
            LiveStoryPipOverlay.this.textureView.requestLayout();
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
            if (liveStoryPipOverlay.isScrolling) {
                liveStoryPipOverlay.isScrolling = false;
            }
            liveStoryPipOverlay.isScrollDisallowed = true;
            WindowManager.LayoutParams layoutParams = liveStoryPipOverlay.windowLayoutParams;
            float suggestedWidth = liveStoryPipOverlay.getSuggestedWidth();
            LiveStoryPipOverlay liveStoryPipOverlay2 = LiveStoryPipOverlay.this;
            layoutParams.width = (int) (suggestedWidth * liveStoryPipOverlay2.maxScaleFactor);
            WindowManager.LayoutParams layoutParams2 = liveStoryPipOverlay2.windowLayoutParams;
            float suggestedHeight = liveStoryPipOverlay2.getSuggestedHeight();
            LiveStoryPipOverlay liveStoryPipOverlay3 = LiveStoryPipOverlay.this;
            layoutParams2.height = (int) (suggestedHeight * liveStoryPipOverlay3.maxScaleFactor);
            AndroidUtilities.updateViewLayout(liveStoryPipOverlay3.windowManager, liveStoryPipOverlay3.contentView, liveStoryPipOverlay3.windowLayoutParams);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            if (LiveStoryPipOverlay.this.pipXSpring.isRunning() || LiveStoryPipOverlay.this.pipYSpring.isRunning()) {
                final ArrayList arrayList = new ArrayList();
                DynamicAnimation.OnAnimationEndListener onAnimationEndListener = new DynamicAnimation.OnAnimationEndListener() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay.3.1
                    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
                    public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                        dynamicAnimation.removeEndListener(this);
                        arrayList.add((SpringAnimation) dynamicAnimation);
                        if (arrayList.size() == 2) {
                            AnonymousClass3.this.updateLayout();
                        }
                    }
                };
                if (!LiveStoryPipOverlay.this.pipXSpring.isRunning()) {
                    arrayList.add(LiveStoryPipOverlay.this.pipXSpring);
                } else {
                    LiveStoryPipOverlay.this.pipXSpring.addEndListener(onAnimationEndListener);
                }
                if (!LiveStoryPipOverlay.this.pipYSpring.isRunning()) {
                    arrayList.add(LiveStoryPipOverlay.this.pipYSpring);
                    return;
                } else {
                    LiveStoryPipOverlay.this.pipYSpring.addEndListener(onAnimationEndListener);
                    return;
                }
            }
            updateLayout();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateLayout() {
            LiveStoryPipOverlay liveStoryPipOverlay = LiveStoryPipOverlay.this;
            WindowManager.LayoutParams layoutParams = liveStoryPipOverlay.windowLayoutParams;
            float suggestedWidth = liveStoryPipOverlay.getSuggestedWidth();
            LiveStoryPipOverlay liveStoryPipOverlay2 = LiveStoryPipOverlay.this;
            int i = (int) (suggestedWidth * liveStoryPipOverlay2.scaleFactor);
            layoutParams.width = i;
            liveStoryPipOverlay.pipWidth = i;
            WindowManager.LayoutParams layoutParams2 = liveStoryPipOverlay2.windowLayoutParams;
            float suggestedHeight = liveStoryPipOverlay2.getSuggestedHeight();
            LiveStoryPipOverlay liveStoryPipOverlay3 = LiveStoryPipOverlay.this;
            int i2 = (int) (suggestedHeight * liveStoryPipOverlay3.scaleFactor);
            layoutParams2.height = i2;
            liveStoryPipOverlay2.pipHeight = i2;
            AndroidUtilities.updateViewLayout(liveStoryPipOverlay3.windowManager, liveStoryPipOverlay3.contentView, liveStoryPipOverlay3.windowLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showInternal$8(LivePlayer livePlayer, Context context, View view) {
        if (livePlayer == null) {
            return;
        }
        int i = livePlayer.currentAccount;
        if (i != UserConfig.selectedAccount) {
            LaunchActivity launchActivity = LaunchActivity.instance;
            if (launchActivity == null) {
                return;
            } else {
                launchActivity.switchToAccount(i, true);
            }
        }
        BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
        if (safeLastFragment == null) {
            return;
        }
        TL_stories$StoryItem tL_stories$StoryItemFindStory = MessagesController.getInstance(livePlayer.currentAccount).getStoriesController().findStory(livePlayer.dialogId, livePlayer.storyId);
        if (tL_stories$StoryItemFindStory == null) {
            tL_stories$StoryItemFindStory = livePlayer.storyItem;
        }
        if (tL_stories$StoryItemFindStory == null) {
            return;
        }
        safeLastFragment.getOrCreateStoryViewer().open(livePlayer.currentAccount, context, tL_stories$StoryItemFindStory, (StoryViewer.PlaceProvider) null);
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.Stories.LiveStoryPipOverlay$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                LiveStoryPipOverlay.dismiss();
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindTextureView() {
        bindTextureView(false);
    }

    private void bindTextureView(boolean z) {
        LivePlayer livePlayer = this.livePlayer;
        if (livePlayer != null) {
            livePlayer.setVolume(1.0f);
            LivePlayerView livePlayerView = this.pipTextureView;
            if (livePlayerView != null) {
                this.livePlayer.setDisplaySink(livePlayerView.getSink());
            } else {
                this.livePlayer.setDisplaySink(this.textureView.getSink());
            }
        }
        if (this.placeholderShown) {
            this.flickerView.animate().cancel();
            ViewPropertyAnimator duration = this.flickerView.animate().alpha(0.0f).setDuration(150L);
            CubicBezierInterpolator cubicBezierInterpolator = CubicBezierInterpolator.DEFAULT;
            duration.setInterpolator(cubicBezierInterpolator).start();
            this.avatarImageView.animate().cancel();
            this.avatarImageView.animate().alpha(0.0f).setDuration(150L).setInterpolator(cubicBezierInterpolator).start();
            this.textureView.animate().cancel();
            this.textureView.animate().alpha(1.0f).setDuration(150L).setInterpolator(cubicBezierInterpolator).start();
            this.placeholderShown = false;
        }
        if (this.pipWidth == getSuggestedWidth() * this.scaleFactor && this.pipHeight == getSuggestedHeight() * this.scaleFactor) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.windowLayoutParams;
        int suggestedWidth = (int) (getSuggestedWidth() * this.scaleFactor);
        this.pipWidth = suggestedWidth;
        layoutParams.width = suggestedWidth;
        WindowManager.LayoutParams layoutParams2 = this.windowLayoutParams;
        int suggestedHeight = (int) (getSuggestedHeight() * this.scaleFactor);
        this.pipHeight = suggestedHeight;
        layoutParams2.height = suggestedHeight;
        AndroidUtilities.updateViewLayout(this.windowManager, this.contentView, this.windowLayoutParams);
        SpringForce spring = ((SpringAnimation) this.pipXSpring.setStartValue(this.pipX)).getSpring();
        float suggestedWidth2 = this.pipX + ((getSuggestedWidth() * this.scaleFactor) / 2.0f);
        float f = AndroidUtilities.displaySize.x;
        spring.setFinalPosition(suggestedWidth2 >= f / 2.0f ? (f - (getSuggestedWidth() * this.scaleFactor)) - AndroidUtilities.dp(16.0f) : AndroidUtilities.dp(16.0f));
        this.pipXSpring.start();
        ((SpringAnimation) this.pipYSpring.setStartValue(this.pipY)).getSpring().setFinalPosition(MathUtils.clamp(this.pipY, AndroidUtilities.dp(16.0f), (AndroidUtilities.displaySize.y - (getSuggestedHeight() * this.scaleFactor)) - AndroidUtilities.dp(16.0f)));
        this.pipYSpring.start();
    }

    @Override // org.telegram.messenger.NotificationCenter.NotificationCenterDelegate
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == NotificationCenter.didEndCall) {
            dismiss();
        } else if (i == NotificationCenter.groupCallUpdated) {
            bindTextureView();
        }
    }

    @Override // org.telegram.messenger.pip.source.IPipSourceDelegate
    public Bitmap pipCreatePrimaryWindowViewBitmap() {
        LivePlayerView livePlayerView = this.textureView;
        if (livePlayerView == null || !livePlayerView.isAvailable()) {
            return null;
        }
        return this.textureView.getBitmap();
    }

    @Override // org.telegram.messenger.pip.source.IPipSourceDelegate
    public View pipCreatePictureInPictureView() {
        LivePlayerView livePlayerView = new LivePlayerView(this.textureView.getContext(), this.currentAccount, false);
        this.pipTextureView = livePlayerView;
        return livePlayerView;
    }

    @Override // org.telegram.messenger.pip.source.IPipSourceDelegate
    public void pipHidePrimaryWindowView(Runnable runnable) {
        this.firstFrameCallback = runnable;
        bindTextureView(true);
        this.windowViewSkipRender = true;
        this.windowManager.removeView(this.contentView);
        this.contentView.invalidate();
    }

    @Override // org.telegram.messenger.pip.source.IPipSourceDelegate
    public Bitmap pipCreatePictureInPictureViewBitmap() {
        LivePlayerView livePlayerView = this.pipTextureView;
        if (livePlayerView == null || !livePlayerView.isAvailable()) {
            return null;
        }
        return this.pipTextureView.getBitmap();
    }

    @Override // org.telegram.messenger.pip.source.IPipSourceDelegate
    public void pipShowPrimaryWindowView(Runnable runnable) {
        this.firstFrameCallback = runnable;
        PipSource pipSource = this.pipSource;
        if (pipSource != null && pipSource.params.isValid()) {
            WindowManager.LayoutParams layoutParams = this.windowLayoutParams;
            int width = this.pipSource.params.getWidth();
            this.pipWidth = width;
            layoutParams.width = width;
            WindowManager.LayoutParams layoutParams2 = this.windowLayoutParams;
            int height = this.pipSource.params.getHeight();
            this.pipHeight = height;
            layoutParams2.height = height;
        }
        this.windowViewSkipRender = false;
        this.windowManager.addView(this.contentView, this.windowLayoutParams);
        this.contentView.invalidate();
        LivePlayerView livePlayerView = this.pipTextureView;
        if (livePlayerView != null) {
            livePlayerView.release();
            this.pipTextureView = null;
        }
        bindTextureView(true);
    }
}
