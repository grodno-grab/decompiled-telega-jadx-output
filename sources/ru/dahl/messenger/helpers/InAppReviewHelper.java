package ru.dahl.messenger.helpers;

import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PorterDuff;
import android.text.InputFilter;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewException;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import io.github.aakira.napier.Napier;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.RLottieImageView;
import org.telegram.ui.Components.TextHelper;
import org.telegram.ui.Components.voip.RateCallLayout;
import org.telegram.ui.LaunchActivity;
import ru.dahl.messenger.data.entity.ReviewObject;
import ru.dahl.messenger.data.rest.ApiCallbackKt;
import ru.dahl.messenger.data.rest.RestClient;
import ru.dahl.messenger.helpers.InAppReviewHelper;
import ru.dahl.messenger.utils.ResultCompat;

/* JADX INFO: compiled from: InAppReviewHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class InAppReviewHelper {
    public static final InAppReviewHelper INSTANCE = new InAppReviewHelper();

    private InAppReviewHelper() {
    }

    public static /* synthetic */ void showInAppReviewSheet$default(BaseFragment baseFragment, Function0 function0, Theme.ResourcesProvider resourcesProvider, int i, Object obj) {
        if ((i & 4) != 0) {
            resourcesProvider = null;
        }
        showInAppReviewSheet(baseFragment, function0, resourcesProvider);
    }

    public static final void showInAppReviewSheet(BaseFragment fragment, Function0 onCompleteAction, Theme.ResourcesProvider resourcesProvider) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(onCompleteAction, "onCompleteAction");
        RateAppView rateAppView = new RateAppView(fragment, onCompleteAction, resourcesProvider);
        rateAppView.setDismiss(new AnonymousClass1(new BottomSheet.Builder(fragment.getContext(), true, resourcesProvider).setCustomView(rateAppView).show()));
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.helpers.InAppReviewHelper$showInAppReviewSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: InAppReviewHelper.kt */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        AnonymousClass1(Object obj) {
            super(0, obj, BottomSheet.class, "dismiss", "dismiss()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m18114invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m18114invoke() {
            ((BottomSheet) this.receiver).lambda$new$0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: InAppReviewHelper.kt */
    @SuppressLint({"ViewConstructor"})
    static final class RateAppView extends LinearLayout {
        private Context context;
        private Function0 dismiss;
        private final Button dismissButton;
        private final FrameLayout icon;
        private final Button ratingButton;
        private final TextView ratingHint;
        private final AppCompatEditText review;
        private final TextView secondaryButton;
        private int selectedRating;
        private final Button sendReviewButton;
        private final FrameLayout starsContainer;
        private final RateCallLayout.StarContainer[] starsViews;
        private State state;
        private final TextView subtitle;
        private final TextView title;

        /* JADX INFO: compiled from: InAppReviewHelper.kt */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[State.values().length];
                try {
                    iArr[State.INITIAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[State.REVIEW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[State.REVIEW_SENT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RateAppView(BaseFragment fragment, final Function0 onCompleteAction, Theme.ResourcesProvider resourcesProvider) {
            super(fragment.getContext());
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(onCompleteAction, "onCompleteAction");
            this.state = State.INITIAL;
            this.context = fragment.getContext();
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(300L);
            layoutTransition.setStartDelay(2, 100L);
            layoutTransition.setStartDelay(0, 100L);
            layoutTransition.setDuration(3, 0L);
            layoutTransition.setDuration(1, 0L);
            setLayoutTransition(layoutTransition);
            setOrientation(1);
            setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InAppReviewHelper.RateAppView._init_$lambda$1(this.f$0, view);
                }
            });
            setPadding(0, 0, 0, AndroidUtilities.dp(8.0f));
            ImageButton imageButton = new ImageButton(this.context);
            imageButton.setBackground(null);
            if (Theme.isCurrentThemeDark()) {
                imageButton.setImageResource(R.drawable.close_fill_24_grey);
            } else {
                imageButton.setImageResource(R.drawable.close_fill_24_bright);
            }
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InAppReviewHelper.RateAppView._init_$lambda$2(this.f$0, view);
                }
            });
            addView(imageButton, LayoutHelper.createLinear(24, 24, 8388661, 16, 16, 24, 0));
            FrameLayout frameLayout = new FrameLayout(this.context);
            this.icon = frameLayout;
            int iDp = AndroidUtilities.dp(80.0f);
            int i = Theme.key_featuredStickers_addButton;
            frameLayout.setBackground(Theme.createCircleDrawable(iDp, Theme.getColor(i, resourcesProvider)));
            ImageView imageView = new ImageView(this.context);
            imageView.setImageResource(R.drawable.message_star_outline_40);
            frameLayout.addView(imageView, LayoutHelper.createFrame(40, 40, 17));
            addView(frameLayout, LayoutHelper.createLinear(80, 80, 1, 0, -16, 0, 0));
            LinkSpanDrawable.LinksTextView linksTextViewMakeLinkTextView = TextHelper.makeLinkTextView(this.context, 20.0f, Theme.key_windowBackgroundWhiteBlackText, false, resourcesProvider);
            this.title = linksTextViewMakeLinkTextView;
            linksTextViewMakeLinkTextView.setText(LocaleController.getString(R.string.TelegaRateAppTitle));
            linksTextViewMakeLinkTextView.setGravity(81);
            addView(linksTextViewMakeLinkTextView, LayoutHelper.createLinear(-1, -2, 1, 16, 0, 16, 4));
            linksTextViewMakeLinkTextView.setPadding(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(32.0f), AndroidUtilities.dp(16.0f), 0);
            LinkSpanDrawable.LinksTextView linksTextViewMakeLinkTextView2 = TextHelper.makeLinkTextView(this.context, 14.0f, Theme.key_windowBackgroundWhiteGrayText, false, resourcesProvider);
            this.subtitle = linksTextViewMakeLinkTextView2;
            linksTextViewMakeLinkTextView2.setText(LocaleController.getString(R.string.TelegaRateAppInfo));
            linksTextViewMakeLinkTextView2.setGravity(17);
            addView(linksTextViewMakeLinkTextView2, LayoutHelper.createLinear(-1, -2, 1, 16, 0, 16, 0));
            this.starsContainer = new FrameLayout(this.context);
            final int color = Theme.getColor(i, resourcesProvider);
            int color2 = Theme.getColor(Theme.key_windowBackgroundWhiteGrayIcon, resourcesProvider);
            RateCallLayout.StarContainer[] starContainerArr = new RateCallLayout.StarContainer[5];
            int i2 = 0;
            for (int i3 = 5; i2 < i3; i3 = 5) {
                final RateCallLayout.StarContainer starContainer = new RateCallLayout.StarContainer(this.context, 48);
                starContainer.setColors(color, color2);
                starContainer.setAllStarsProvider(new RateCallLayout.StarContainer.AllStarsProvider() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda2
                    @Override // org.telegram.ui.Components.voip.RateCallLayout.StarContainer.AllStarsProvider
                    public final RateCallLayout.StarContainer[] getAllStartsViews() {
                        return this.f$0.starsViews;
                    }
                });
                starContainer.setOnSelectedStar(new RateCallLayout.StarContainer.OnSelectedStar() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda3
                    @Override // org.telegram.ui.Components.voip.RateCallLayout.StarContainer.OnSelectedStar
                    public final void onSelected(float f, float f2, int i4) {
                        InAppReviewHelper.RateAppView.lambda$7$lambda$6(starContainer, color, this, f, f2, i4);
                    }
                }, i2);
                this.starsContainer.addView(starContainer, LayoutHelper.createFrame(-2, -2.0f, 19, (i2 * 56) + 66, 0.0f, 0.0f, 0.0f));
                Unit unit = Unit.INSTANCE;
                starContainerArr[i2] = starContainer;
                i2++;
            }
            this.starsViews = starContainerArr;
            addView(this.starsContainer, LayoutHelper.createLinear(405, -2, 1, 0, 32, 0, 16));
            LinkSpanDrawable.LinksTextView linksTextViewMakeLinkTextView3 = TextHelper.makeLinkTextView(this.context, 12.0f, Theme.key_windowBackgroundWhiteGrayText, false, resourcesProvider);
            this.ratingHint = linksTextViewMakeLinkTextView3;
            linksTextViewMakeLinkTextView3.setText(AndroidUtilities.replaceTags(LocaleController.getString(R.string.TelegaRatingHint)));
            linksTextViewMakeLinkTextView3.setGravity(17);
            addView(linksTextViewMakeLinkTextView3, LayoutHelper.createLinear(-1, -2, 1, 0, -10, 0, 0));
            AppCompatEditText appCompatEditText = new AppCompatEditText(this.context);
            this.review = appCompatEditText;
            if (Theme.isCurrentThemeDark()) {
                appCompatEditText.setBackgroundResource(R.drawable.outline_background_light);
            } else {
                appCompatEditText.setBackgroundResource(R.drawable.outline_background);
            }
            appCompatEditText.setPadding(64, 64, 64, 64);
            appCompatEditText.setMaxLines(4);
            appCompatEditText.setTextSize(1, 14.0f);
            appCompatEditText.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
            appCompatEditText.setHintTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteHintText));
            appCompatEditText.setGravity(8388659);
            appCompatEditText.setTextAlignment(2);
            appCompatEditText.setInputType(180225);
            appCompatEditText.setFocusable(true);
            appCompatEditText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(500)});
            appCompatEditText.setHint(R.string.TelegaReviewHint);
            addView(appCompatEditText, LayoutHelper.createLinear(-1, 120, 1, 16, 16, 16, 0));
            Button button = new Button(this.context);
            this.ratingButton = button;
            button.setText(LocaleController.getString(R.string.TelegaSubmitRating));
            button.setPadding(AndroidUtilities.dp(34.0f), 0, AndroidUtilities.dp(34.0f), 0);
            button.setGravity(17);
            button.setTextSize(1, 16.0f);
            button.setTypeface(AndroidUtilities.bold());
            button.setAllCaps(false);
            button.setEnabled(false);
            button.setAlpha(0.5f);
            int i4 = Theme.key_featuredStickers_buttonText;
            button.setTextColor(Theme.getColor(i4));
            int iDp2 = AndroidUtilities.dp(6.0f);
            int i5 = Theme.key_dialogButton;
            int color3 = Theme.getColor(i5);
            int i6 = Theme.key_featuredStickers_addButtonPressed;
            button.setBackgroundDrawable(Theme.createSimpleSelectorRoundRectDrawable(iDp2, color3, Theme.getColor(i6)));
            button.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InAppReviewHelper.RateAppView._init_$lambda$8(this.f$0, onCompleteAction, view);
                }
            });
            addView(button, LayoutHelper.createLinear(-1, 48, 1, 16, 40, 16, 0));
            Button button2 = new Button(this.context);
            this.sendReviewButton = button2;
            button2.setText(LocaleController.getString(R.string.TelegaShareReview));
            button2.setPadding(AndroidUtilities.dp(34.0f), 0, AndroidUtilities.dp(34.0f), 0);
            button2.setGravity(17);
            button2.setTextSize(1, 16.0f);
            button2.setTypeface(AndroidUtilities.bold());
            button2.setAllCaps(false);
            button2.setTextColor(Theme.getColor(i4));
            button2.setBackgroundDrawable(Theme.createSimpleSelectorRoundRectDrawable(AndroidUtilities.dp(6.0f), Theme.getColor(i5), Theme.getColor(i6)));
            button2.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InAppReviewHelper.RateAppView._init_$lambda$9(this.f$0, onCompleteAction, view);
                }
            });
            addView(button2, LayoutHelper.createLinear(-1, 48, 1, 16, 48, 16, 0));
            Button button3 = new Button(this.context);
            this.dismissButton = button3;
            button3.setText(LocaleController.getString(R.string.Close));
            button3.setPadding(AndroidUtilities.dp(34.0f), 0, AndroidUtilities.dp(34.0f), 0);
            button3.setGravity(17);
            button3.setTextSize(1, 16.0f);
            button3.setTypeface(AndroidUtilities.bold());
            button3.setAllCaps(false);
            button3.setTextColor(Theme.getColor(i4));
            button3.setBackgroundDrawable(Theme.createSimpleSelectorRoundRectDrawable(AndroidUtilities.dp(6.0f), Theme.getColor(i5), Theme.getColor(i6)));
            button3.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InAppReviewHelper.RateAppView._init_$lambda$10(this.f$0, onCompleteAction, view);
                }
            });
            addView(button3, LayoutHelper.createLinear(-1, 48, 1, 16, 32, 16, 0));
            TextView textView = new TextView(this.context);
            this.secondaryButton = textView;
            textView.setText(LocaleController.getString(R.string.TelegaNotNow));
            textView.setPadding(AndroidUtilities.dp(34.0f), AndroidUtilities.dp(12.0f), AndroidUtilities.dp(34.0f), 0);
            textView.setGravity(17);
            textView.setTextSize(1, 16.0f);
            textView.setTypeface(AndroidUtilities.bold());
            textView.setTextColor(Theme.getColor(i5));
            textView.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InAppReviewHelper.RateAppView._init_$lambda$11(this.f$0, view);
                }
            });
            addView(textView, LayoutHelper.createLinear(-1, 48, 1, 16, 16, 16, 16));
            updateState(this.state);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: InAppReviewHelper.kt */
        public static final class State {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ State[] $VALUES;
            public static final State INITIAL = new State("INITIAL", 0);
            public static final State REVIEW = new State("REVIEW", 1);
            public static final State REVIEW_SENT = new State("REVIEW_SENT", 2);

            private static final /* synthetic */ State[] $values() {
                return new State[]{INITIAL, REVIEW, REVIEW_SENT};
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            private State(String str, int i) {
            }

            static {
                State[] stateArr$values = $values();
                $VALUES = stateArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
            }

            public static State valueOf(String str) {
                return (State) Enum.valueOf(State.class, str);
            }

            public static State[] values() {
                return (State[]) $VALUES.clone();
            }
        }

        public final Function0 getDismiss() {
            return this.dismiss;
        }

        public final void setDismiss(Function0 function0) {
            this.dismiss = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(RateAppView rateAppView, View view) {
            AndroidUtilities.hideKeyboard(rateAppView.review);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$2(RateAppView rateAppView, View view) {
            Function0 function0 = rateAppView.dismiss;
            if (function0 != null) {
                function0.invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void lambda$7$lambda$6(RateCallLayout.StarContainer starContainer, int i, final RateAppView rateAppView, float f, float f2, int i2) {
            if (i2 >= 4) {
                final RLottieImageView rLottieImageView = new RLottieImageView(starContainer.getContext());
                rLottieImageView.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                float f3 = 45;
                int iDp = AndroidUtilities.dp(f3);
                rLottieImageView.setAnimation(R.raw.rate, 45, 45);
                int[] iArr = new int[2];
                rateAppView.starsContainer.getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                rateAppView.starsContainer.addView(rLottieImageView, LayoutHelper.createFrame(45, f3));
                float f4 = iDp / 2.0f;
                rLottieImageView.setTranslationX((f - i3) - f4);
                rLottieImageView.setTranslationY((f2 - i4) - f4);
                rLottieImageView.setOnAnimationEndListener(new Runnable() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        InAppReviewHelper.RateAppView.lambda$7$lambda$6$lambda$5(this.f$0, rLottieImageView);
                    }
                });
                rLottieImageView.playAnimation();
            }
            rateAppView.selectedRating = i2;
            rateAppView.ratingButton.setEnabled(true);
            rateAppView.ratingButton.setAlpha(1.0f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void lambda$7$lambda$6$lambda$5(final RateAppView rateAppView, final RLottieImageView rLottieImageView) {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    InAppReviewHelper.RateAppView.lambda$7$lambda$6$lambda$5$lambda$4(this.f$0, rLottieImageView);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void lambda$7$lambda$6$lambda$5$lambda$4(RateAppView rateAppView, RLottieImageView rLottieImageView) {
            rateAppView.starsContainer.removeView(rLottieImageView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$8(RateAppView rateAppView, Function0 function0, View view) {
            if (rateAppView.selectedRating <= 3) {
                rateAppView.updateState(State.REVIEW);
                return;
            }
            rateAppView.sendReviewToServer();
            rateAppView.tryToInvokeGoogleInAppReview(function0);
            Function0 function02 = rateAppView.dismiss;
            if (function02 != null) {
                function02.invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$9(RateAppView rateAppView, Function0 function0, View view) {
            rateAppView.sendReviewToServer();
            function0.invoke();
            AndroidUtilities.hideKeyboard(rateAppView.review);
            rateAppView.updateState(State.REVIEW_SENT);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$10(RateAppView rateAppView, Function0 function0, View view) {
            Function0 function02 = rateAppView.dismiss;
            if (function02 != null) {
                function02.invoke();
            }
            function0.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$11(RateAppView rateAppView, View view) {
            if (rateAppView.state == State.REVIEW) {
                rateAppView.sendReviewToServer();
                rateAppView.updateState(State.REVIEW_SENT);
            } else {
                Function0 function0 = rateAppView.dismiss;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }

        private final void sendReviewToServer() {
            ApiCallbackKt.enqueueWith(RestClient.INSTANCE.getReviewService(UserConfig.getInstance(UserConfig.selectedAccount).clientUserId).sendReview(new ReviewObject(this.selectedRating, StringsKt.trim(String.valueOf(this.review.getText())).toString())), new Function1() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InAppReviewHelper.RateAppView.sendReviewToServer$lambda$12((ResultCompat) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit sendReviewToServer$lambda$12(ResultCompat it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }

        private final void tryToInvokeGoogleInAppReview(final Function0 function0) {
            final ReviewManager reviewManagerCreate = ReviewManagerFactory.create(this.context);
            Intrinsics.checkNotNullExpressionValue(reviewManagerCreate, "create(...)");
            Task taskRequestReviewFlow = reviewManagerCreate.requestReviewFlow();
            Intrinsics.checkNotNullExpressionValue(taskRequestReviewFlow, "requestReviewFlow(...)");
            taskRequestReviewFlow.addOnCompleteListener(new OnCompleteListener() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda11
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    InAppReviewHelper.RateAppView.tryToInvokeGoogleInAppReview$lambda$14(reviewManagerCreate, function0, task);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void tryToInvokeGoogleInAppReview$lambda$14(ReviewManager reviewManager, final Function0 function0, Task task) {
            Intrinsics.checkNotNullParameter(task, "task");
            if (task.isSuccessful()) {
                Task taskLaunchReviewFlow = reviewManager.launchReviewFlow(LaunchActivity.instance, (ReviewInfo) task.getResult());
                Intrinsics.checkNotNullExpressionValue(taskLaunchReviewFlow, "launchReviewFlow(...)");
                taskLaunchReviewFlow.addOnCompleteListener(new OnCompleteListener() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda8
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task2) {
                        InAppReviewHelper.RateAppView.tryToInvokeGoogleInAppReview$lambda$14$lambda$13(function0, task2);
                    }
                });
                return;
            }
            Exception exception = task.getException();
            Intrinsics.checkNotNull(exception, "null cannot be cast to non-null type com.google.android.play.core.review.ReviewException");
            ReviewException reviewException = (ReviewException) exception;
            Napier napier = Napier.INSTANCE;
            String message = reviewException.getMessage();
            if (message == null) {
                message = "";
            }
            Napier.e$default(napier, message, reviewException, null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void tryToInvokeGoogleInAppReview$lambda$14$lambda$13(Function0 function0, Task task) {
            Intrinsics.checkNotNullParameter(task, "<unused var>");
            function0.invoke();
        }

        private final void updateState(State state) {
            this.state = state;
            post(new Runnable() { // from class: ru.dahl.messenger.helpers.InAppReviewHelper$RateAppView$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    InAppReviewHelper.RateAppView.updateState$lambda$15(this.f$0);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void updateState$lambda$15(RateAppView rateAppView) {
            int i = WhenMappings.$EnumSwitchMapping$0[rateAppView.state.ordinal()];
            if (i == 1) {
                rateAppView.icon.setVisibility(0);
                rateAppView.title.setText(LocaleController.getString(R.string.TelegaRateAppTitle));
                rateAppView.subtitle.setText(LocaleController.getString(R.string.TelegaRateAppInfo));
                rateAppView.starsContainer.setVisibility(0);
                rateAppView.ratingHint.setVisibility(0);
                rateAppView.review.setVisibility(8);
                rateAppView.ratingButton.setVisibility(0);
                rateAppView.sendReviewButton.setVisibility(8);
                rateAppView.dismissButton.setVisibility(8);
                rateAppView.secondaryButton.setVisibility(0);
                rateAppView.ratingButton.setEnabled(rateAppView.selectedRating > 0);
                rateAppView.ratingButton.setAlpha(rateAppView.selectedRating > 0 ? 1.0f : 0.5f);
                return;
            }
            if (i == 2) {
                rateAppView.icon.setVisibility(8);
                rateAppView.title.setText(LocaleController.getString(R.string.TelegaBadRatingTitle));
                rateAppView.subtitle.setText(LocaleController.getString(R.string.TelegaBadRatingInfo));
                rateAppView.secondaryButton.setText(LocaleController.getString(R.string.ActionSkip));
                rateAppView.starsContainer.setVisibility(8);
                rateAppView.ratingHint.setVisibility(8);
                rateAppView.review.setVisibility(0);
                rateAppView.ratingButton.setVisibility(8);
                rateAppView.sendReviewButton.setVisibility(0);
                rateAppView.dismissButton.setVisibility(8);
                rateAppView.secondaryButton.setVisibility(0);
                return;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            rateAppView.icon.setVisibility(0);
            rateAppView.title.setText(LocaleController.getString(R.string.TelegaThanksForReview));
            rateAppView.subtitle.setVisibility(8);
            rateAppView.starsContainer.setVisibility(8);
            rateAppView.ratingHint.setVisibility(8);
            rateAppView.ratingButton.setVisibility(8);
            rateAppView.review.setVisibility(8);
            rateAppView.sendReviewButton.setVisibility(8);
            rateAppView.dismissButton.setVisibility(0);
            rateAppView.secondaryButton.setVisibility(8);
        }
    }
}
