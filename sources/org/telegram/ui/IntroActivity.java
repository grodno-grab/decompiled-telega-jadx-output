package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.graphics.ColorUtils;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Intro;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeDescription;
import org.telegram.ui.Cells.DrawerProfileCell;
import org.telegram.ui.Components.BottomPagesView;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RLottieDrawable;
import org.telegram.ui.Components.RLottieImageView;
import org.telegram.ui.Components.SimpleThemeDescription;
import org.telegram.ui.Components.voip.CellFlickerDrawable;
import ru.dahl.messenger.ui.waitlist.WaitlistFragment;
import ru.dahl.messenger.utils.DahlUtils;
import ru.dahl.messenger.utils.Tracker;
import ru.dahl.messenger.waitlist.WaitlistRepository;

/* JADX INFO: loaded from: classes3.dex */
public class IntroActivity extends BaseFragment implements NotificationCenter.NotificationCenterDelegate {
    private BottomPagesView bottomPages;
    private int currentViewPagerPage;
    private RLottieDrawable darkThemeDrawable;
    private boolean destroyed;
    private boolean dragging;
    private Integer[] drawables;
    private FrameLayout frameContainerView;
    private FrameLayout frameLayout2;
    private IntroAdapter introAdapter;
    private boolean isOnLogout;
    private boolean justEndDragging;
    private LocaleController.LocaleInfo localeInfo;
    private Integer[] messages;
    private TextView privacyTextView;
    private TextView secondaryStartMessagingButton;
    private int startDragX;
    private TextView startMessagingButton;
    private TextView switchLanguageTextView;
    private String[] titles;
    private ViewPager viewPager;
    private final Object pagerHeaderTag = new Object();
    private final Object pagerMessageTag = new Object();
    private int currentAccount = UserConfig.selectedAccount;
    private int lastPage = 0;
    private boolean justCreated = false;
    private boolean startPressed = false;

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public boolean onFragmentCreate() {
        MessagesController.getGlobalMainSettings().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.titles = new String[]{LocaleController.getString(R.string.Dahl), LocaleController.getString(R.string.Slide2Title), LocaleController.getString(R.string.Slide3Title)};
        this.messages = new Integer[]{Integer.valueOf(R.string.Slide1Message), Integer.valueOf(R.string.Slide2Message), Integer.valueOf(R.string.Slide3Message)};
        this.drawables = new Integer[]{Integer.valueOf(R.drawable.slide1), Integer.valueOf(R.drawable.slide2), Integer.valueOf(R.drawable.slide3)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public View createView(Context context) {
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        final RLottieImageView rLottieImageView = new RLottieImageView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(rLottieImageView, LayoutHelper.createFrame(28, 28, 17));
        FrameLayout frameLayout2 = new FrameLayout(context) { // from class: org.telegram.ui.IntroActivity.1
            @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
            protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
                super.onLayout(z, i, i2, i3, i4);
                int i5 = (i4 - i2) / 4;
                int iDp = ((i5 * 3) - AndroidUtilities.dp(275.0f)) / 2;
                FrameLayout frameLayout3 = IntroActivity.this.frameLayout2;
                frameLayout3.layout(0, iDp, frameLayout3.getMeasuredWidth(), IntroActivity.this.frameLayout2.getMeasuredHeight() + iDp);
                int imageAndTextHeight = ((int) IntroActivity.this.getImageAndTextHeight()) + AndroidUtilities.dp(36.0f);
                int measuredWidth = (getMeasuredWidth() - IntroActivity.this.bottomPages.getMeasuredWidth()) / 2;
                BottomPagesView bottomPagesView = IntroActivity.this.bottomPages;
                bottomPagesView.layout(measuredWidth, imageAndTextHeight, bottomPagesView.getMeasuredWidth() + measuredWidth, IntroActivity.this.bottomPages.getMeasuredHeight() + imageAndTextHeight);
                ViewPager viewPager = IntroActivity.this.viewPager;
                viewPager.layout(0, 0, viewPager.getMeasuredWidth(), IntroActivity.this.viewPager.getMeasuredHeight());
                int measuredHeight = (i5 * 2) + (i5 / 2) + IntroActivity.this.startMessagingButton.getMeasuredHeight() + AndroidUtilities.dp(10.0f);
                int measuredWidth2 = (getMeasuredWidth() - IntroActivity.this.startMessagingButton.getMeasuredWidth()) / 2;
                TextView textView = IntroActivity.this.startMessagingButton;
                textView.layout(measuredWidth2, measuredHeight, textView.getMeasuredWidth() + measuredWidth2, IntroActivity.this.startMessagingButton.getMeasuredHeight() + measuredHeight);
                int iDp2 = measuredHeight + AndroidUtilities.dp(30.0f) + IntroActivity.this.startMessagingButton.getMeasuredHeight();
                int measuredWidth3 = (getMeasuredWidth() - IntroActivity.this.secondaryStartMessagingButton.getMeasuredWidth()) / 2;
                TextView textView2 = IntroActivity.this.secondaryStartMessagingButton;
                textView2.layout(measuredWidth3, iDp2, textView2.getMeasuredWidth() + measuredWidth3, IntroActivity.this.secondaryStartMessagingButton.getMeasuredHeight() + iDp2);
            }
        };
        this.frameContainerView = frameLayout2;
        scrollView.addView(frameLayout2, LayoutHelper.createScroll(-1, -2, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        int i = R.raw.sun;
        RLottieDrawable rLottieDrawable = new RLottieDrawable(i, String.valueOf(i), AndroidUtilities.dp(28.0f), AndroidUtilities.dp(28.0f), true, null);
        this.darkThemeDrawable = rLottieDrawable;
        rLottieDrawable.setPlayInDirectionOfCustomEndFrame(true);
        this.darkThemeDrawable.beginApplyLayerColors();
        this.darkThemeDrawable.commitApplyLayerColors();
        this.darkThemeDrawable.setCustomEndFrame(Theme.getCurrentTheme().isDark() ? this.darkThemeDrawable.getFramesCount() - 1 : 0);
        this.darkThemeDrawable.setCurrentFrame(Theme.getCurrentTheme().isDark() ? this.darkThemeDrawable.getFramesCount() - 1 : 0, false);
        rLottieImageView.setContentDescription(LocaleController.getString(Theme.getCurrentTheme().isDark() ? R.string.AccDescrSwitchToDayTheme : R.string.AccDescrSwitchToNightTheme));
        rLottieImageView.setAnimation(this.darkThemeDrawable);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.IntroActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$createView$0(rLottieImageView, view);
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.frameLayout2 = frameLayout3;
        this.frameContainerView.addView(frameLayout3, LayoutHelper.createFrame(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        this.viewPager = new ViewPager(context);
        IntroAdapter introAdapter = new IntroAdapter();
        this.introAdapter = introAdapter;
        this.viewPager.setAdapter(introAdapter);
        this.viewPager.setPageMargin(0);
        this.viewPager.setOffscreenPageLimit(1);
        float imageAndTextHeight = getImageAndTextHeight() + AndroidUtilities.dp(250.0f);
        this.frameContainerView.addView(this.viewPager, LayoutHelper.createFrame(-1, imageAndTextHeight > ((float) AndroidUtilities.getScreenHeight(getParentActivity())) ? imageAndTextHeight / AndroidUtilities.density : -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: org.telegram.ui.IntroActivity.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i2, float f, int i3) {
                IntroActivity.this.bottomPages.setPageOffset(i2, f);
                float measuredWidth = IntroActivity.this.viewPager.getMeasuredWidth();
                if (measuredWidth == 0.0f) {
                    return;
                }
                Intro.setScrollOffset((((i2 * measuredWidth) + i3) - (IntroActivity.this.currentViewPagerPage * measuredWidth)) / measuredWidth);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                IntroActivity introActivity = IntroActivity.this;
                introActivity.currentViewPagerPage = i2;
                introActivity.onIntroPageSelected(i2);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i2) {
                if (i2 == 1) {
                    IntroActivity introActivity = IntroActivity.this;
                    introActivity.dragging = true;
                    introActivity.startDragX = introActivity.viewPager.getCurrentItem() * IntroActivity.this.viewPager.getMeasuredWidth();
                } else if (i2 == 0 || i2 == 2) {
                    IntroActivity introActivity2 = IntroActivity.this;
                    if (introActivity2.dragging) {
                        introActivity2.justEndDragging = true;
                        introActivity2.dragging = false;
                    }
                    if (introActivity2.lastPage != introActivity2.viewPager.getCurrentItem()) {
                        IntroActivity introActivity3 = IntroActivity.this;
                        introActivity3.lastPage = introActivity3.viewPager.getCurrentItem();
                    }
                }
            }
        });
        AppCompatTextView appCompatTextView = new AppCompatTextView(this, context) { // from class: org.telegram.ui.IntroActivity.3
            CellFlickerDrawable cellFlickerDrawable;

            @Override // android.widget.TextView, android.view.View
            protected void onDraw(Canvas canvas) {
                super.onDraw(canvas);
                if (this.cellFlickerDrawable == null) {
                    CellFlickerDrawable cellFlickerDrawable = new CellFlickerDrawable();
                    this.cellFlickerDrawable = cellFlickerDrawable;
                    cellFlickerDrawable.drawFrame = false;
                    cellFlickerDrawable.repeatProgress = 2.0f;
                }
                this.cellFlickerDrawable.setParentWidth(getMeasuredWidth());
                RectF rectF = AndroidUtilities.rectTmp;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.cellFlickerDrawable.draw(canvas, rectF, AndroidUtilities.dp(4.0f), null);
                invalidate();
            }

            @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
            protected void onMeasure(int i2, int i3) {
                if (View.MeasureSpec.getSize(i2) > AndroidUtilities.dp(320.0f)) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(320.0f), TLObject.FLAG_30), i3);
                } else {
                    super.onMeasure(i2, i3);
                }
            }
        };
        this.startMessagingButton = appCompatTextView;
        appCompatTextView.setText(LocaleController.getString(R.string.OnboardingNext));
        this.startMessagingButton.setGravity(17);
        this.startMessagingButton.setTypeface(AndroidUtilities.bold());
        this.startMessagingButton.setTextSize(1, 15.0f);
        this.startMessagingButton.setPadding(AndroidUtilities.dp(34.0f), 0, AndroidUtilities.dp(34.0f), 0);
        this.frameContainerView.addView(this.startMessagingButton, LayoutHelper.createFrame(-1, 50.0f, 81, 16.0f, 0.0f, 16.0f, 26.0f));
        this.startMessagingButton.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.IntroActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$createView$1(view);
            }
        });
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
        this.secondaryStartMessagingButton = appCompatTextView2;
        appCompatTextView2.setText(LocaleController.getString(R.string.SignInDahl));
        this.secondaryStartMessagingButton.setGravity(17);
        this.secondaryStartMessagingButton.setTextSize(2, 16.0f);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            this.secondaryStartMessagingButton.setTypeface(Typeface.create(Typeface.DEFAULT, 500, false));
        }
        this.frameContainerView.addView(this.secondaryStartMessagingButton, LayoutHelper.createFrame(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.secondaryStartMessagingButton.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.IntroActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$createView$2(view);
            }
        });
        BottomPagesView bottomPagesView = new BottomPagesView(context, this.viewPager, this.titles.length);
        this.bottomPages = bottomPagesView;
        this.frameContainerView.addView(bottomPagesView, LayoutHelper.createFrame(33, 5.0f, 49, 0.0f, 544.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.switchLanguageTextView = textView;
        textView.setGravity(17);
        this.switchLanguageTextView.setTextSize(2, 16.0f);
        if (i2 >= 28) {
            this.switchLanguageTextView.setTypeface(Typeface.create(Typeface.DEFAULT, 500, false));
        }
        this.switchLanguageTextView.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.IntroActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$createView$3(view);
            }
        });
        float f = 4;
        this.frameContainerView.addView(frameLayout, LayoutHelper.createFrame(64, 64.0f, 53, 0.0f, f + (AndroidUtilities.isTablet() ? 0.0f : AndroidUtilities.statusBarHeight / AndroidUtilities.density), f, 0.0f));
        TextView textView2 = new TextView(context);
        this.privacyTextView = textView2;
        textView2.setGravity(17);
        this.privacyTextView.setTextSize(2, 9.0f);
        if (i2 >= 28) {
            this.privacyTextView.setTypeface(Typeface.create(Typeface.DEFAULT, 400, false));
        }
        this.privacyTextView.setText(DahlUtils.removeLinksUnderline(DahlUtils.getLocalizedResources(getParentActivity(), LocaleController.getInstance().getCurrentLocale()).getText(R.string.DahlPrivacyPolicy)));
        this.privacyTextView.setPadding(AndroidUtilities.dp(16.0f), 0, AndroidUtilities.dp(16.0f), 0);
        this.privacyTextView.setMovementMethod(LinkMovementMethod.getInstance());
        this.frameContainerView.addView(this.privacyTextView, LayoutHelper.createFrame(-1, 52.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
        this.fragmentView = scrollView;
        NotificationCenter.getGlobalInstance().addObserver(this, NotificationCenter.suggestedLangpack);
        NotificationCenter.getInstance(this.currentAccount).addObserver(this, NotificationCenter.configLoaded);
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        LocaleController.getInstance().loadRemoteLanguages(this.currentAccount);
        checkContinueText();
        this.justCreated = true;
        updateColors(false);
        Tracker.trackEvent(Tracker.EVENT_ONBOARDING_START);
        return this.fragmentView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createView$0(RLottieImageView rLottieImageView, View view) {
        Theme.ThemeInfo theme;
        if (DrawerProfileCell.switchingTheme) {
            return;
        }
        DrawerProfileCell.switchingTheme = true;
        boolean zIsCurrentThemeDark = Theme.isCurrentThemeDark();
        boolean z = !zIsCurrentThemeDark;
        if (!zIsCurrentThemeDark) {
            theme = Theme.getTheme("Night");
        } else {
            theme = Theme.getTheme("Day");
        }
        Theme.ThemeInfo themeInfo = theme;
        Theme.selectedAutoNightType = 0;
        Theme.saveAutoNightThemeConfig();
        Theme.cancelAutoNightThemeCallbacks();
        RLottieDrawable rLottieDrawable = this.darkThemeDrawable;
        rLottieDrawable.setCustomEndFrame(!zIsCurrentThemeDark ? rLottieDrawable.getFramesCount() - 1 : 0);
        rLottieImageView.playAnimation();
        int[] iArr = new int[2];
        rLottieImageView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + (rLottieImageView.getMeasuredWidth() / 2);
        iArr[1] = iArr[1] + (rLottieImageView.getMeasuredHeight() / 2);
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.needSetDayNightTheme, themeInfo, Boolean.FALSE, iArr, -1, Boolean.valueOf(z), rLottieImageView);
        rLottieImageView.setContentDescription(LocaleController.getString(!zIsCurrentThemeDark ? R.string.AccDescrSwitchToDayTheme : R.string.AccDescrSwitchToNightTheme));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createView$1(View view) {
        int i = this.currentViewPagerPage;
        if (i == this.titles.length - 1) {
            if (this.startPressed) {
                return;
            }
            this.startPressed = true;
            showLoginScreen(true);
        } else {
            this.viewPager.setCurrentItem(i + 1);
        }
        this.destroyed = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createView$2(View view) {
        if (this.startPressed) {
            return;
        }
        this.startPressed = true;
        showLoginScreen(false);
        this.destroyed = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createView$3(View view) {
        if (this.startPressed || this.localeInfo == null) {
            return;
        }
        this.startPressed = true;
        AlertDialog alertDialog = new AlertDialog(view.getContext(), 3);
        alertDialog.setCanCancel(false);
        alertDialog.showDelayed(1000L);
        NotificationCenter.getGlobalInstance().addObserver(new AnonymousClass4(alertDialog), NotificationCenter.reloadInterface);
        LocaleController.getInstance().applyLanguage(this.localeInfo, true, false, this.currentAccount);
    }

    /* JADX INFO: renamed from: org.telegram.ui.IntroActivity$4, reason: invalid class name */
    class AnonymousClass4 implements NotificationCenter.NotificationCenterDelegate {
        final /* synthetic */ AlertDialog val$loaderDialog;

        AnonymousClass4(AlertDialog alertDialog) {
            this.val$loaderDialog = alertDialog;
        }

        @Override // org.telegram.messenger.NotificationCenter.NotificationCenterDelegate
        public void didReceivedNotification(int i, int i2, Object... objArr) {
            if (i == NotificationCenter.reloadInterface) {
                this.val$loaderDialog.dismiss();
                IntroActivity.this.introAdapter.notifyDataSetChanged();
                NotificationCenter.getGlobalInstance().removeObserver(this, i);
                AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.IntroActivity$4$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$didReceivedNotification$0();
                    }
                }, 100L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$didReceivedNotification$0() {
            IntroActivity introActivity = IntroActivity.this;
            LoginActivity loginActivity = new LoginActivity();
            IntroActivity introActivity2 = IntroActivity.this;
            introActivity.presentFragment(loginActivity.setIntroView(introActivity2.frameContainerView, introActivity2.startMessagingButton), true);
            IntroActivity.this.destroyed = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onIntroPageSelected(int i) {
        if (i == this.introAdapter.getCount() - 1) {
            this.secondaryStartMessagingButton.setVisibility(8);
            this.startMessagingButton.setText(R.string.SignInDahl);
        } else {
            this.secondaryStartMessagingButton.setText(R.string.SignInDahl);
            this.secondaryStartMessagingButton.setVisibility(0);
            this.startMessagingButton.setText(R.string.OnboardingNext);
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onResume() {
        Activity parentActivity;
        super.onResume();
        if (this.justCreated) {
            if (LocaleController.isRTL) {
                this.viewPager.setCurrentItem(this.titles.length);
                this.lastPage = this.titles.length;
            } else {
                this.viewPager.setCurrentItem(0);
                this.lastPage = 0;
            }
            this.justCreated = false;
        }
        if (AndroidUtilities.isTablet() || (parentActivity = getParentActivity()) == null) {
            return;
        }
        parentActivity.setRequestedOrientation(1);
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onPause() {
        Activity parentActivity;
        super.onPause();
        if (AndroidUtilities.isTablet() || (parentActivity = getParentActivity()) == null) {
            return;
        }
        parentActivity.setRequestedOrientation(-1);
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.destroyed = true;
        NotificationCenter.getGlobalInstance().removeObserver(this, NotificationCenter.suggestedLangpack);
        NotificationCenter.getInstance(this.currentAccount).removeObserver(this, NotificationCenter.configLoaded);
        MessagesController.getGlobalMainSettings().edit().putLong("intro_crashed_time", 0L).apply();
    }

    private void checkContinueText() {
        LocaleController.LocaleInfo currentLocaleInfo = LocaleController.getInstance().getCurrentLocaleInfo();
        final String language = MessagesController.getInstance(this.currentAccount).suggestedLangCode;
        if ((language == null || (language.equals("ru") && LocaleController.getInstance().getSystemDefaultLocale().getLanguage() != null && !LocaleController.getInstance().getSystemDefaultLocale().getLanguage().equals("ru"))) && (language = LocaleController.getInstance().getSystemDefaultLocale().getLanguage()) == null) {
            language = "ru";
        }
        String str = language.contains("-") ? language.split("-")[0] : language;
        String localeAlias = LocaleController.getLocaleAlias(str);
        LocaleController.LocaleInfo localeInfo = null;
        LocaleController.LocaleInfo localeInfo2 = null;
        for (int i = 0; i < LocaleController.getInstance().languages.size(); i++) {
            LocaleController.LocaleInfo localeInfo3 = LocaleController.getInstance().languages.get(i);
            if (localeInfo3.shortName.equals("ru")) {
                localeInfo = localeInfo3;
            }
            if (localeInfo3.shortName.replace("_", "-").equals(language) || localeInfo3.shortName.equals(str) || localeInfo3.shortName.equals(localeAlias)) {
                localeInfo2 = localeInfo3;
            }
            if (localeInfo != null && localeInfo2 != null) {
                break;
            }
        }
        if (localeInfo == null || localeInfo2 == null || localeInfo == localeInfo2) {
            return;
        }
        TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
        if (localeInfo2 != currentLocaleInfo) {
            tL_langpack_getStrings.lang_code = localeInfo2.getLangCode();
            this.localeInfo = localeInfo2;
        } else {
            tL_langpack_getStrings.lang_code = localeInfo.getLangCode();
            this.localeInfo = localeInfo;
        }
        tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_langpack_getStrings, new RequestDelegate() { // from class: org.telegram.ui.IntroActivity$$ExternalSyntheticLambda5
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                this.f$0.lambda$checkContinueText$5(language, tLObject, tL_error);
            }
        }, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkContinueText$5(final String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            if (vector.objects.isEmpty()) {
                return;
            }
            final TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
            if (langPackString instanceof TLRPC.TL_langPackString) {
                AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.IntroActivity$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$checkContinueText$4(langPackString, str);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkContinueText$4(TLRPC.LangPackString langPackString, String str) {
        if (this.destroyed) {
            return;
        }
        this.switchLanguageTextView.setText(langPackString.value);
        MessagesController.getGlobalMainSettings().edit().putString("language_showed2", str.toLowerCase()).apply();
    }

    @Override // org.telegram.messenger.NotificationCenter.NotificationCenterDelegate
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == NotificationCenter.suggestedLangpack || i == NotificationCenter.configLoaded) {
            checkContinueText();
        }
    }

    public IntroActivity setOnLogout() {
        this.isOnLogout = true;
        return this;
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!this.isOnLogout) {
            return null;
        }
        AnimatorSet duration = new AnimatorSet().setDuration(50L);
        duration.playTogether(ValueAnimator.ofFloat(new float[0]));
        return duration;
    }

    private class IntroAdapter extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Parcelable saveState() {
            return null;
        }

        private IntroAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return IntroActivity.this.titles.length;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            TextView textView = new TextView(viewGroup.getContext());
            textView.setTag(IntroActivity.this.pagerHeaderTag);
            textView.setTypeface(AndroidUtilities.getTypeface(AndroidUtilities.TYPEFACE_ROBOTO_SEMI_BOLD));
            TextView textView2 = new TextView(viewGroup.getContext());
            textView2.setTag(IntroActivity.this.pagerMessageTag);
            textView2.setTypeface(AndroidUtilities.getTypeface(AndroidUtilities.TYPEFACE_ROBOTO_REGULAR));
            ImageView imageView = new ImageView(viewGroup.getContext());
            imageView.setImageResource(IntroActivity.this.drawables[i].intValue());
            int i2 = Theme.key_windowBackgroundWhiteBlackText;
            textView.setTextColor(Theme.getColor(i2));
            textView.setTextSize(2, 32.0f);
            textView.setGravity(17);
            textView2.setTextColor(Theme.getColor(i2));
            textView2.setTextSize(2, 14.0f);
            textView2.setGravity(17);
            textView.setText(IntroActivity.this.titles[i]);
            CharSequence text = IntroActivity.this.getContext().getText(IntroActivity.this.messages[i].intValue());
            if (i == 0) {
                SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(text);
                String string = IntroActivity.this.getContext().getString(R.string.Slide1MessageAppend);
                spannableStringBuilderValueOf.append((CharSequence) string);
                spannableStringBuilderValueOf.setSpan(DahlUtils.createClickableSpan(IntroActivity.this.getContext(), "https://github.com/Telegru/Telegram-Android?tab=License-1-ov-file", true), spannableStringBuilderValueOf.toString().indexOf(string), spannableStringBuilderValueOf.toString().length(), 33);
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
                textView2.setText(spannableStringBuilderValueOf);
            } else {
                textView2.setText(text);
            }
            LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(-1, (int) IntroActivity.this.getImageHeight()));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(AndroidUtilities.dp(18.0f), AndroidUtilities.dp(30.0f), AndroidUtilities.dp(18.0f), 0);
            linearLayout.addView(textView, layoutParams);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.setMargins(AndroidUtilities.dp(32.0f), AndroidUtilities.dp(12.0f), AndroidUtilities.dp(32.0f), 0);
            linearLayout.addView(textView2, layoutParams2);
            linearLayout.requestLayout();
            viewGroup.addView(linearLayout, 0);
            return linearLayout;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
            super.setPrimaryItem(viewGroup, i, obj);
            IntroActivity.this.bottomPages.setCurrentPage(i);
            IntroActivity.this.currentViewPagerPage = i;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view.equals(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getThemeDescriptions$6() {
        updateColors(true);
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public ArrayList getThemeDescriptions() {
        return SimpleThemeDescription.createThemeDescriptions(new ThemeDescription.ThemeDescriptionDelegate() { // from class: org.telegram.ui.IntroActivity$$ExternalSyntheticLambda0
            @Override // org.telegram.ui.ActionBar.ThemeDescription.ThemeDescriptionDelegate
            public final void didSetColor() {
                this.f$0.lambda$getThemeDescriptions$6();
            }
        }, Theme.key_windowBackgroundWhite, Theme.key_windowBackgroundWhiteBlueText4, Theme.key_chats_actionBackground, Theme.key_chats_actionPressedBackground, Theme.key_featuredStickers_buttonText, Theme.key_windowBackgroundWhiteBlackText, Theme.key_windowBackgroundWhiteGrayText3);
    }

    private void updateColors(boolean z) {
        View view = this.fragmentView;
        int i = Theme.key_windowBackgroundWhite;
        view.setBackgroundColor(Theme.getColor(i));
        this.secondaryStartMessagingButton.setTextColor(Theme.isCurrentThemeDark() ? -1 : Theme.getColor(Theme.key_featuredStickers_addButton));
        this.startMessagingButton.setTextColor(Theme.getColor(Theme.key_featuredStickers_buttonText));
        this.startMessagingButton.setBackground(Theme.createSimpleSelectorRoundRectDrawable(AndroidUtilities.dp(6.0f), Theme.isCurrentThemeDark() ? -8681789 : Theme.getColor(Theme.key_featuredStickers_addButton), Theme.getColor(Theme.key_featuredStickers_addButtonPressed)));
        this.darkThemeDrawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.bottomPages.setColor(-1, Theme.isCurrentThemeDark() ? Theme.key_windowBackgroundWhiteBlackText : -1);
        this.bottomPages.invalidate();
        this.privacyTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        this.privacyTextView.setLinkTextColor(Theme.isCurrentThemeDark() ? -8681789 : Theme.getColor(Theme.key_windowBackgroundWhiteBlueText));
        if (z) {
            for (int i2 = 0; i2 < this.viewPager.getChildCount(); i2++) {
                View childAt = this.viewPager.getChildAt(i2);
                TextView textView = (TextView) childAt.findViewWithTag(this.pagerHeaderTag);
                int i3 = Theme.key_windowBackgroundWhiteBlackText;
                textView.setTextColor(Theme.getColor(i3));
                ((TextView) childAt.findViewWithTag(this.pagerMessageTag)).setTextColor(Theme.getColor(i3));
            }
            return;
        }
        Intro.setBackgroundColor(Theme.getColor(i));
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public boolean isLightStatusBar() {
        return ColorUtils.calculateLuminance(Theme.getColor(Theme.key_windowBackgroundWhite, null, true)) > 0.699999988079071d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageAndTextHeight() {
        return getImageHeight() + AndroidUtilities.dp(18.0f) + DahlUtils.getTextHeight(this.titles[2], 32.0f, AndroidUtilities.getRealScreenSize().x - (AndroidUtilities.dp(18.0f) * 2)) + AndroidUtilities.dp(12.0f) + DahlUtils.getTextHeight(getContext().getText(this.messages[2].intValue()), 14.0f, AndroidUtilities.getRealScreenSize().x - (AndroidUtilities.dp(32.0f) * 2)) + AndroidUtilities.dp(20.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        float fMin = AndroidUtilities.getRealScreenSize().x;
        if (AndroidUtilities.isTablet()) {
            fMin = Math.min(AndroidUtilities.dp(516.0f), fMin - AndroidUtilities.dp(86.0f));
        }
        float f = fMin * 0.864f;
        return getParentActivity().getResources().getConfiguration().orientation == 2 ? Math.min(f, AndroidUtilities.dp(344.0f)) : f;
    }

    private void showLoginScreen(boolean z) {
        if (UserConfig.getActivatedAccountsCount() == 0 && WaitlistRepository.isInWaitlist()) {
            presentFragment(new WaitlistFragment(), true);
            return;
        }
        presentFragment(new LoginActivity().setIntroView(this.frameContainerView, this.startMessagingButton), true);
        if (z) {
            Tracker.trackEvent(Tracker.EVENT_ONBOARDING_FINISH);
        } else {
            Tracker.trackEvent(Tracker.EVENT_ONBOARDING_SKIP, new HashMap() { // from class: org.telegram.ui.IntroActivity.5
                {
                    put(Tracker.PARAM_ONBOARDING_STEP_NUMBER, String.valueOf(IntroActivity.this.currentViewPagerPage));
                }
            });
        }
        if (WaitlistRepository.isWaitlistShown()) {
            Tracker.trackEvent(Tracker.WaitlistConstants.EVENT_WAITLIST_PASSED_FLOW);
            WaitlistRepository.setWaitlistShown(false);
        }
    }
}
