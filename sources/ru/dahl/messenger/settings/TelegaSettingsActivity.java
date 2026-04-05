package ru.dahl.messenger.settings;

import android.animation.LayoutTransition;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BackDrawable;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.SizeNotifierFrameLayout;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.ProxyListActivity;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.ui.cells.CustomTextSettingsCell;
import ru.dahl.messenger.ui.debugmenu.DebugMenuFragment;
import ru.dahl.messenger.utils.DahlUtils;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: TelegaSettingsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TelegaSettingsActivity extends BaseFragment {
    public static final int CHANNEL = 6;
    public static final int CHATS = 3;
    public static final int CONNECTIONS = 5;
    public static final int DEBUG_MENU = 99;
    public static final int FAQ = 9;
    public static final int GENERAL = 1;
    public static final int INVITE = 8;
    public static final int SUPPORT = 4;
    public static final int WEBPAGE = 7;
    private float currentProgress;
    private LinearLayout header;
    private int headerViewHeight;
    private AppCompatTextView info;
    private UniversalRecyclerView listView;
    private AppCompatImageView logo;
    private int scrollOffset;
    private AppCompatTextView title;
    public static final Companion Companion = new Companion(null);
    private static final int EXPANDED_LOGO_SIZE = AndroidUtilities.dp(64.0f);
    private int savedScrollPosition = -1;
    private final FeatureManager fm = FeatureManager.Companion.currentInstance();

    /* JADX INFO: compiled from: TelegaSettingsActivity.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getEXPANDED_LOGO_SIZE() {
            return TelegaSettingsActivity.EXPANDED_LOGO_SIZE;
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public ActionBar createActionBar(Context context) {
        ActionBar actionBarCreateActionBar = super.createActionBar(context);
        actionBarCreateActionBar.setAddToContainer(false);
        actionBarCreateActionBar.setCastShadows(false);
        actionBarCreateActionBar.setBackButtonDrawable(new BackDrawable(false));
        int i = Theme.key_windowBackgroundWhiteBlackText;
        actionBarCreateActionBar.setTitleColor(Theme.getColor(i));
        actionBarCreateActionBar.setItemsColor(Theme.getColor(i), false);
        actionBarCreateActionBar.setBackgroundColor(0);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{LocaleController.getString(R.string.TelegaAppName), BuildVars.BUILD_VERSION_STRING}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        actionBarCreateActionBar.setTitle(str);
        actionBarCreateActionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() { // from class: ru.dahl.messenger.settings.TelegaSettingsActivity.createActionBar.1
            @Override // org.telegram.ui.ActionBar.ActionBar.ActionBarMenuOnItemClick
            public void onItemClick(int i2) {
                if (i2 == -1) {
                    TelegaSettingsActivity.this.lambda$onBackPressed$342();
                }
            }
        });
        Intrinsics.checkNotNull(actionBarCreateActionBar);
        return actionBarCreateActionBar;
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public View createView(final Context context) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(context, "context");
        SizeNotifierFrameLayout sizeNotifierFrameLayout = new SizeNotifierFrameLayout(context) { // from class: ru.dahl.messenger.settings.TelegaSettingsActivity$createView$contentView$1
            @Override // android.widget.FrameLayout, android.view.View
            protected void onMeasure(int i, int i2) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
            }
        };
        sizeNotifierFrameLayout.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray));
        sizeNotifierFrameLayout.setLayoutTransition(new LayoutTransition());
        UniversalRecyclerView universalRecyclerView = new UniversalRecyclerView(new Utilities.Callback2() { // from class: ru.dahl.messenger.settings.TelegaSettingsActivity$$ExternalSyntheticLambda1
            @Override // org.telegram.messenger.Utilities.Callback2
            public final void run(Object obj, Object obj2) {
                TelegaSettingsActivity.createView$lambda$0(this.f$0, (ArrayList) obj, (UniversalAdapter) obj2);
            }
        }, new Utilities.Callback5() { // from class: ru.dahl.messenger.settings.TelegaSettingsActivity$$ExternalSyntheticLambda2
            @Override // org.telegram.messenger.Utilities.Callback5
            public final void run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                TelegaSettingsActivity.createView$lambda$1(this.f$0, (UItem) obj, (View) obj2, (Integer) obj3, (Float) obj4, (Float) obj5);
            }
        }, new Utilities.Callback5Return() { // from class: ru.dahl.messenger.settings.TelegaSettingsActivity$$ExternalSyntheticLambda3
            @Override // org.telegram.messenger.Utilities.Callback5Return
            public final Object run(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return TelegaSettingsActivity.createView$lambda$2((UItem) obj, (View) obj2, (Integer) obj3, (Float) obj4, (Float) obj5);
            }
        }) { // from class: ru.dahl.messenger.settings.TelegaSettingsActivity.createView.1
            @Override // org.telegram.ui.Components.RecyclerListView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
            protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
                super.onLayout(z, i, i2, i3, i4);
                TelegaSettingsActivity.this.savedScrollPosition = -1;
                TelegaSettingsActivity.this.scrollOffset = 0;
            }
        };
        this.listView = universalRecyclerView;
        sizeNotifierFrameLayout.addView(universalRecyclerView, LayoutHelper.createFrame(-1, -1.0f));
        sizeNotifierFrameLayout.addView(createHeader(), LayoutHelper.createLinear(-1, -2, 48));
        sizeNotifierFrameLayout.addView(this.actionBar);
        LinearLayout linearLayout = this.header;
        if (linearLayout != null && (viewTreeObserver = linearLayout.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: ru.dahl.messenger.settings.TelegaSettingsActivity.createView.5
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    UniversalAdapter universalAdapter;
                    ViewTreeObserver viewTreeObserver2;
                    LinearLayout linearLayout2 = TelegaSettingsActivity.this.header;
                    if (linearLayout2 != null && (viewTreeObserver2 = linearLayout2.getViewTreeObserver()) != null) {
                        viewTreeObserver2.removeOnGlobalLayoutListener(this);
                    }
                    TelegaSettingsActivity telegaSettingsActivity = TelegaSettingsActivity.this;
                    LinearLayout linearLayout3 = telegaSettingsActivity.header;
                    telegaSettingsActivity.headerViewHeight = linearLayout3 != null ? linearLayout3.getHeight() : 0;
                    TelegaSettingsActivity.this.updateViews(0);
                    UniversalRecyclerView universalRecyclerView2 = TelegaSettingsActivity.this.listView;
                    if (universalRecyclerView2 != null && (universalAdapter = universalRecyclerView2.adapter) != null) {
                        universalAdapter.update(false);
                    }
                    UniversalRecyclerView universalRecyclerView3 = TelegaSettingsActivity.this.listView;
                    if (universalRecyclerView3 != null) {
                        final TelegaSettingsActivity telegaSettingsActivity2 = TelegaSettingsActivity.this;
                        universalRecyclerView3.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: ru.dahl.messenger.settings.TelegaSettingsActivity$createView$5$onGlobalLayout$1
                            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                                TelegaSettingsActivity telegaSettingsActivity3 = telegaSettingsActivity2;
                                telegaSettingsActivity3.scrollOffset = Math.max(0, telegaSettingsActivity3.scrollOffset + i2);
                                TelegaSettingsActivity telegaSettingsActivity4 = telegaSettingsActivity2;
                                telegaSettingsActivity4.updateViews(telegaSettingsActivity4.scrollOffset);
                            }

                            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                                if (i == 0) {
                                    telegaSettingsActivity2.scrollOffset = recyclerView.computeVerticalScrollOffset();
                                    TelegaSettingsActivity telegaSettingsActivity3 = telegaSettingsActivity2;
                                    telegaSettingsActivity3.updateViews(telegaSettingsActivity3.scrollOffset);
                                }
                            }
                        });
                    }
                }
            });
        }
        this.fragmentView = sizeNotifierFrameLayout;
        return sizeNotifierFrameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$0(TelegaSettingsActivity telegaSettingsActivity, ArrayList arrayList, UniversalAdapter universalAdapter) {
        Intrinsics.checkNotNull(arrayList);
        telegaSettingsActivity.fillItems(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createView$lambda$1(TelegaSettingsActivity telegaSettingsActivity, UItem uItem, View view, Integer num, Float f, Float f2) {
        Intrinsics.checkNotNull(uItem);
        telegaSettingsActivity.onClick(uItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean createView$lambda$2(UItem uItem, View view, Integer num, Float f, Float f2) {
        return Boolean.FALSE;
    }

    private final void fillItems(ArrayList<UItem> arrayList) {
        arrayList.add(UItem.asSpace(this.headerViewHeight));
        arrayList.add(UItem.asShadow(-3, null));
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.Categories)));
        if (this.fm.isConnectionSettingsEnabled()) {
            arrayList.add(UItem.asButton(5, R.drawable.ic_connect, LocaleController.getString(R.string.ConnectionSettings)));
        }
        arrayList.add(UItem.asButton(1, R.drawable.msg_media, LocaleController.getString(R.string.General)));
        arrayList.add(UItem.asButton(3, R.drawable.msg2_discussion, LocaleController.getString(R.string.ChatsSettings)));
        arrayList.add(UItem.asShadow(-3, null));
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.Links)));
        Activity parentActivity = getParentActivity();
        Intrinsics.checkNotNullExpressionValue(parentActivity, "getParentActivity(...)");
        CustomTextSettingsCell customTextSettingsCell = new CustomTextSettingsCell(parentActivity, null, 0, 6, null);
        customTextSettingsCell.setTextAndValueAndIcon(LocaleController.getString(R.string.Support), "@" + LocaleController.getString(R.string.SupportBotLink), ContextCompat.getDrawable(getParentActivity(), R.drawable.support_message));
        customTextSettingsCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
        arrayList.add(UItem.asCustom(4, customTextSettingsCell));
        arrayList.add(UItem.asButton(6, R.drawable.msg_channel, LocaleController.getString(R.string.OfficialChannel)));
        arrayList.add(UItem.asButton(7, R.drawable.msg2_language, LocaleController.getString(R.string.WebPage)));
        arrayList.add(UItem.asButton(9, R.drawable.msg2_ask_question, LocaleController.getString(R.string.TelegaFaq)));
        if (FeatureManager.Companion.currentInstance().isInviteInSettingsEnabled()) {
            arrayList.add(UItem.asButton(8, R.drawable.ic_user_share_tg, LocaleController.getString(R.string.InviteToTelega)));
        }
        arrayList.add(UItem.asLargeShadow(""));
    }

    private final void onClick(UItem uItem) {
        int i = uItem.id;
        if (i == 1) {
            presentFragment(new GeneralSettingsActivity());
            return;
        }
        if (i != 99) {
            switch (i) {
                case 3:
                    presentFragment(new ChatsSettingsActivity());
                    break;
                case 4:
                    showSupportAlert();
                    break;
                case 5:
                    presentFragment(new ProxyListActivity(Boolean.TRUE));
                    break;
                case 6:
                    MessagesController.getInstance(this.currentAccount).openByUserName("dahlmessenger", this, 1);
                    break;
                case 7:
                    Browser.openUrl(getContext(), getContext().getString(R.string.TelegaWebsiteLink));
                    break;
                case 8:
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    DahlUtils.showInviteToTelegaShareAlert$default(context, this, Tracker.InviteAnalyticsConstants.SOURCE_SETTINGS_SCREEN, false, null, null, 56, null);
                    break;
                case 9:
                    Browser.openUrl(getContext(), getContext().getString(R.string.TelegaFaqLink));
                    break;
            }
            return;
        }
        presentFragment(new DebugMenuFragment());
    }

    private final void showSupportAlert() {
        showDialog(new AlertDialog.Builder(getParentActivity()).setTitle(LocaleController.getString(R.string.ContactSupport)).setMessage(LocaleController.getString(R.string.DahlSupportInfo)).setNegativeButton(LocaleController.getString(R.string.Cancel), null).setPositiveButton(LocaleController.getString(R.string.SendMessage), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.settings.TelegaSettingsActivity$$ExternalSyntheticLambda0
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i) {
                TelegaSettingsActivity.showSupportAlert$lambda$5(this.f$0, alertDialog, i);
            }
        }).create());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSupportAlert$lambda$5(TelegaSettingsActivity telegaSettingsActivity, AlertDialog alertDialog, int i) {
        MessagesController.getInstance(telegaSettingsActivity.currentAccount).openByUserName(LocaleController.getString(R.string.SupportBotLink), telegaSettingsActivity, 1);
    }

    private final View createHeader() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.header = linearLayout;
        AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
        this.logo = appCompatImageView;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.title = appCompatTextView;
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(getContext());
        this.info = appCompatTextView2;
        float currentActionBarHeight = AndroidUtilities.statusBarHeight + ActionBar.getCurrentActionBarHeight();
        int i = EXPANDED_LOGO_SIZE;
        linearLayout.setOrientation(1);
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.logo_round);
        appCompatImageView.setImageDrawable(drawable != null ? drawable.mutate() : null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        layoutParams.topMargin = (int) currentActionBarHeight;
        layoutParams.gravity = 49;
        linearLayout.addView(appCompatImageView, layoutParams);
        appCompatTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        appCompatTextView.setTypeface(AndroidUtilities.getTypeface(AndroidUtilities.TYPEFACE_ROBOTO_MEDIUM));
        appCompatTextView.setTextSize(1, 20.0f);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{LocaleController.getString(R.string.TelegaAppName), BuildVars.BUILD_VERSION_STRING}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        appCompatTextView.setText(str);
        appCompatTextView.setLines(1);
        appCompatTextView.setMaxLines(1);
        appCompatTextView.setSingleLine(true);
        appCompatTextView.setPadding(0, 0, 0, 0);
        appCompatTextView.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.setMargins(AndroidUtilities.dp(21.0f), AndroidUtilities.dp(18.0f), AndroidUtilities.dp(21.0f), 0);
        linearLayout.addView(appCompatTextView, layoutParams2);
        appCompatTextView2.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText));
        appCompatTextView2.setTypeface(AndroidUtilities.getTypeface(AndroidUtilities.TYPEFACE_ROBOTO_MEDIUM));
        appCompatTextView2.setTextSize(1, 14.0f);
        appCompatTextView2.setText(AndroidUtilities.replaceTags(LocaleController.getString(R.string.DahlAppInfo)));
        appCompatTextView2.setLines(2);
        appCompatTextView2.setMaxLines(2);
        appCompatTextView2.setPadding(0, 0, 0, AndroidUtilities.dp(16.0f));
        appCompatTextView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMarginStart(AndroidUtilities.dp(21.0f));
        layoutParams3.setMarginEnd(AndroidUtilities.dp(21.0f));
        linearLayout.addView(appCompatTextView2, layoutParams3);
        linearLayout.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void updateViews(int i) {
        LinearLayout linearLayout;
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView = this.logo;
        if (appCompatImageView == null || (linearLayout = this.header) == null || (appCompatTextView = this.title) == null) {
            return;
        }
        int currentActionBarHeight = ActionBar.getCurrentActionBarHeight() - this.headerViewHeight;
        float fMax = Math.max(-i, currentActionBarHeight);
        float fAbs = Math.abs(fMax / currentActionBarHeight);
        int i2 = this.headerViewHeight;
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, Math.max(i2 - ((int) (i2 * fAbs)), ActionBar.getCurrentActionBarHeight() + AndroidUtilities.statusBarHeight)));
        linearLayout.requestLayout();
        float f = EXPANDED_LOGO_SIZE;
        int i3 = (int) (f - (f * fAbs));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
        float f2 = fMax * fAbs;
        layoutParams.topMargin = (ActionBar.getCurrentActionBarHeight() + AndroidUtilities.statusBarHeight) - ((int) f2);
        layoutParams.gravity = 49;
        appCompatImageView.setLayoutParams(layoutParams);
        appCompatImageView.setTranslationY(f2);
        float f3 = 1.0f - fAbs;
        appCompatImageView.setAlpha(f3);
        appCompatImageView.requestLayout();
        appCompatTextView.setScaleX(f3);
        appCompatTextView.setScaleY(f3);
        appCompatTextView.setAlpha(f3);
        appCompatTextView.setVisibility(fAbs < 0.7f ? 0 : 8);
        AppCompatTextView appCompatTextView2 = this.info;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setScaleX(f3);
        }
        AppCompatTextView appCompatTextView3 = this.info;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setScaleY(f3);
        }
        AppCompatTextView appCompatTextView4 = this.info;
        if (appCompatTextView4 != null) {
            appCompatTextView4.setAlpha(f3);
        }
        AppCompatTextView appCompatTextView5 = this.info;
        if (appCompatTextView5 != null) {
            appCompatTextView5.setVisibility(fAbs < 0.7f ? 0 : 8);
        }
        if (fAbs > 0.7f) {
            String title = this.actionBar.getTitle();
            if (title == null || title.length() == 0) {
                ActionBar actionBar = this.actionBar;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%s %s", Arrays.copyOf(new Object[]{LocaleController.getString(R.string.TelegaAppName), BuildVars.BUILD_VERSION_STRING}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                actionBar.setTitle(str);
                return;
            }
            return;
        }
        String title2 = this.actionBar.getTitle();
        if (title2 == null || title2.length() == 0) {
            return;
        }
        this.actionBar.setTitle("");
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onResume() {
        super.onResume();
        if (Theme.isCurrentThemeDay()) {
            WindowCompat.getInsetsController(getParentActivity().getWindow(), this.fragmentView).setAppearanceLightStatusBars(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onPause() {
        super.onPause();
        if (Theme.isCurrentThemeDay()) {
            WindowCompat.getInsetsController(getParentActivity().getWindow(), this.fragmentView).setAppearanceLightStatusBars(false);
        }
    }
}
