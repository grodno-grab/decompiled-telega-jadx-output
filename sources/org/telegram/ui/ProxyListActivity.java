package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.util.Consumer;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.DownloadController;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.ProxyRotationController;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.ActionBarMenu;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BackDrawable;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeDescription;
import org.telegram.ui.Cells.HeaderCell;
import org.telegram.ui.Cells.ShadowSectionCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Cells.TextInfoPrivacyCell;
import org.telegram.ui.Cells.TextSettingsCell;
import org.telegram.ui.Components.CheckBox2;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.SlideChooseView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.ProxyListActivity;
import ru.dahl.messenger.bridge.ProxyBridgeKt;
import ru.dahl.messenger.proxy.ProxyRepository;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.DahlProxySettings;
import ru.dahl.messenger.ui.cells.CustomTextSettingsCell;
import ru.dahl.messenger.utils.DahlUtils;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: loaded from: classes3.dex */
public class ProxyListActivity extends BaseFragment implements NotificationCenter.NotificationCenterDelegate {
    private int callsDetailRow;
    private int callsRow;
    private int connectionTypeHeaderRow;
    private int connectionsHeaderRow;
    private int currentConnectionState;
    private int dahlProxyGifRow;
    private int dahlProxyInfoRow;
    private int deleteAllRow;
    private ActionBarMenuItem deleteMenuItem;
    private final FeatureManager fm;
    private LinearLayoutManager layoutManager;
    private ListAdapter listAdapter;
    private RecyclerListView listView;
    private int p2pHeaderRow;
    private int p2pInfoRow;
    private int p2pRow;
    private int proxyAddRow;
    private int proxyEndRow;
    private int proxyShadowRow;
    private int proxyStartRow;
    private int redirectCallsRow;
    private int rotationRow;
    private int rotationTimeoutInfoRow;
    private int rotationTimeoutRow;
    private int rowCount;
    private NumberTextView selectedCountTextView;
    private int shadowBeforeProxyRow;
    private ActionBarMenuItem shareMenuItem;
    private final boolean showCallsSettingsRows;
    private int stableCallsSettingsHeaderRow;
    private int turnServerEnableRow;
    private int useDahlProxyRow;
    private int useDahlStableCallsRow;
    private boolean useProxyForCalls;
    private int useProxyRow;
    private boolean useProxySettings;
    private int useProxyShadowRow;
    private boolean wasCheckedAllList;
    private boolean isP2pEnabling = false;
    private List selectedItems = new ArrayList();
    private List proxyList = new ArrayList();
    private SharedConfig.ProxyInfo dahlProxy = ProxyBridgeKt.toProxyInfo(ProxyRepository.getCurrentProxy());

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$createView$3(View view, MotionEvent motionEvent) {
        return true;
    }

    public ProxyListActivity(Boolean bool) {
        boolean z = false;
        FeatureManager featureManagerCurrentInstance = FeatureManager.currentInstance();
        this.fm = featureManagerCurrentInstance;
        if (bool.booleanValue() && featureManagerCurrentInstance.isStableCallsEnabled()) {
            z = true;
        }
        this.showCallsSettingsRows = z;
        if (bool.booleanValue()) {
            ContactsController.getInstance(this.currentAccount).loadPrivacySettings();
        }
    }

    public class TextDetailProxyCell extends FrameLayout {
        private Switch aSwitch;
        private CheckBox2 checkBox;
        private Drawable checkDrawable;
        private ImageView checkImageView;
        private int color;
        private SharedConfig.ProxyInfo currentInfo;
        private boolean drawLine;
        private boolean isSelected;
        private boolean isSelectionEnabled;
        private TextView textView;
        private TextView valueTextView;

        public TextDetailProxyCell(Context context, boolean z) {
            super(context);
            this.drawLine = z;
            TextView textView = new TextView(context);
            this.textView = textView;
            textView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
            this.textView.setTextSize(1, 16.0f);
            this.textView.setLines(1);
            this.textView.setMaxLines(1);
            this.textView.setSingleLine(true);
            TextView textView2 = this.textView;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView2.setEllipsize(truncateAt);
            this.textView.setGravity((LocaleController.isRTL ? 5 : 3) | 16);
            TextView textView3 = this.textView;
            boolean z2 = LocaleController.isRTL;
            addView(textView3, LayoutHelper.createFrame(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 56 : 21, 10.0f, z2 ? 21 : 56, 0.0f));
            TextView textView4 = new TextView(context);
            this.valueTextView = textView4;
            textView4.setTextSize(1, 13.0f);
            this.valueTextView.setGravity(LocaleController.isRTL ? 5 : 3);
            this.valueTextView.setLines(1);
            this.valueTextView.setMaxLines(1);
            this.valueTextView.setSingleLine(true);
            this.valueTextView.setCompoundDrawablePadding(AndroidUtilities.dp(6.0f));
            this.valueTextView.setEllipsize(truncateAt);
            this.valueTextView.setPadding(0, 0, 0, 0);
            TextView textView5 = this.valueTextView;
            boolean z3 = LocaleController.isRTL;
            addView(textView5, LayoutHelper.createFrame(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 56 : 21, 35.0f, z3 ? 21 : 56, 0.0f));
            ImageView imageView = new ImageView(context);
            this.checkImageView = imageView;
            imageView.setImageResource(R.drawable.msg_info);
            this.checkImageView.setColorFilter(new PorterDuffColorFilter(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText3), PorterDuff.Mode.MULTIPLY));
            this.checkImageView.setScaleType(ImageView.ScaleType.CENTER);
            this.checkImageView.setContentDescription(LocaleController.getString(R.string.Edit));
            this.checkImageView.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.ProxyListActivity$TextDetailProxyCell$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$0(view);
                }
            });
            CheckBox2 checkBox2 = new CheckBox2(context, 21);
            this.checkBox = checkBox2;
            checkBox2.setColor(Theme.key_checkbox, Theme.key_radioBackground, Theme.key_checkboxCheck);
            this.checkBox.setDrawBackgroundAsArc(14);
            this.checkBox.setVisibility(8);
            addView(this.checkBox, LayoutHelper.createFrame(24, 24.0f, (LocaleController.isRTL ? 5 : 3) | 16, 16.0f, 0.0f, 8.0f, 0.0f));
            Switch r3 = new Switch(context, ((BaseFragment) ProxyListActivity.this).resourceProvider);
            this.aSwitch = r3;
            int i = Theme.key_switchTrack;
            int i2 = Theme.key_switchTrackChecked;
            int i3 = Theme.key_windowBackgroundWhite;
            r3.setColors(i, i2, i3, i3);
            addView(this.aSwitch, LayoutHelper.createFrame(37, 20.0f, (LocaleController.isRTL ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
            this.aSwitch.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.ProxyListActivity$TextDetailProxyCell$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$new$1(view);
                }
            });
            setWillNotDraw(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(View view) {
            ProxyListActivity.this.presentFragment(new ProxySettingsActivity(this.currentInfo));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$1(View view) {
            boolean z = SharedConfig.currentProxy != this.currentInfo;
            FileLog.d("ProxyListActivity, onSwitchClicked: " + this.currentInfo.getLink() + ", " + z);
            if (z) {
                SharedConfig.ProxyInfo proxyInfo = this.currentInfo;
                ProxyListActivity.this.useProxySettings = true;
                SharedPreferences.Editor editorEdit = MessagesController.getGlobalMainSettings().edit();
                editorEdit.putString("proxy_ip", proxyInfo.address);
                editorEdit.putString("proxy_pass", proxyInfo.password);
                editorEdit.putString("proxy_user", proxyInfo.username);
                editorEdit.putInt("proxy_port", proxyInfo.port);
                editorEdit.putString("proxy_secret", proxyInfo.secret);
                editorEdit.putBoolean("proxy_enabled", ProxyListActivity.this.useProxySettings);
                if (!proxyInfo.secret.isEmpty()) {
                    ProxyListActivity.this.useProxyForCalls = false;
                    editorEdit.putBoolean("proxy_enabled_calls", false);
                }
                editorEdit.commit();
                SharedConfig.currentProxy = proxyInfo;
                ProxyListActivity.this.updateProxyStatuses();
                ProxyListActivity.this.updateRows(true);
                boolean z2 = ProxyListActivity.this.useProxySettings;
                SharedConfig.ProxyInfo proxyInfo2 = SharedConfig.currentProxy;
                ConnectionsManager.setProxySettings(z2, proxyInfo2.address, proxyInfo2.port, proxyInfo2.username, proxyInfo2.password, proxyInfo2.secret);
            } else {
                ProxyListActivity.this.useProxySettings = false;
                MessagesController.getGlobalMainSettings().edit().putBoolean("proxy_enabled", ProxyListActivity.this.useProxySettings).putString("proxy_ip", "").putString("proxy_pass", "").putString("proxy_user", "").putInt("proxy_port", 1080).putString("proxy_secret", "").putBoolean("proxy_enabled_calls", false).commit();
                SharedConfig.currentProxy = null;
                ConnectionsManager.setProxySettings(ProxyListActivity.this.useProxySettings, "", 0, "", "", "");
                NotificationCenter globalInstance = NotificationCenter.getGlobalInstance();
                ProxyListActivity proxyListActivity = ProxyListActivity.this;
                int i = NotificationCenter.proxySettingsChanged;
                globalInstance.removeObserver(proxyListActivity, i);
                NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(i, new Object[0]);
                NotificationCenter.getGlobalInstance().addObserver(ProxyListActivity.this, i);
                ProxyListActivity.this.updateRows(true);
                ProxyListActivity.this.updateProxyStatuses();
            }
            updateStatus();
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(64.0f) + 1, TLObject.FLAG_30));
        }

        public void setProxy(SharedConfig.ProxyInfo proxyInfo) {
            if (proxyInfo.getLink().equals(ProxyListActivity.this.dahlProxy.getLink())) {
                this.textView.setText(LocaleController.getString(R.string.ProxyDahl));
            } else {
                this.textView.setText(proxyInfo.address + StringUtils.PROCESS_POSTFIX_DELIMITER + proxyInfo.port);
            }
            this.checkImageView.setVisibility(8);
            this.currentInfo = proxyInfo;
        }

        public void updateStatus() {
            int i;
            SharedConfig.ProxyInfo proxyInfo = SharedConfig.currentProxy;
            if (proxyInfo != null && ((ProxyListActivity.this.useProxySettings || ProxyRepository.isProxyEnabled()) && proxyInfo.getLink().equals(this.currentInfo.getLink()))) {
                int i2 = ProxyListActivity.this.currentConnectionState;
                if (i2 == 3 || i2 == 5) {
                    i = Theme.key_windowBackgroundWhiteBlueText6;
                    if (this.currentInfo.ping != 0) {
                        this.valueTextView.setText(LocaleController.getString(R.string.Connected) + ", " + LocaleController.formatString("Ping", R.string.Ping, Long.valueOf(this.currentInfo.ping)));
                    } else {
                        this.valueTextView.setText(LocaleController.getString(R.string.Connected));
                    }
                    SharedConfig.ProxyInfo proxyInfo2 = this.currentInfo;
                    if (!proxyInfo2.checking && !proxyInfo2.available) {
                        proxyInfo2.availableCheckTime = 0L;
                    }
                } else {
                    i = Theme.key_windowBackgroundWhiteGrayText2;
                    this.valueTextView.setText(LocaleController.getString(R.string.Connecting));
                }
                this.aSwitch.setChecked(true, true);
            } else {
                SharedConfig.ProxyInfo proxyInfo3 = this.currentInfo;
                if (proxyInfo3.checking) {
                    this.valueTextView.setText(LocaleController.getString(R.string.Checking));
                    i = Theme.key_windowBackgroundWhiteGrayText2;
                } else if (proxyInfo3.available) {
                    if (proxyInfo3.ping != 0) {
                        this.valueTextView.setText(LocaleController.getString(R.string.Available) + ", " + LocaleController.formatString("Ping", R.string.Ping, Long.valueOf(this.currentInfo.ping)));
                    } else {
                        this.valueTextView.setText(LocaleController.getString(R.string.Available));
                    }
                    i = Theme.key_windowBackgroundWhiteGreenText;
                } else {
                    this.valueTextView.setText(LocaleController.getString(R.string.Unavailable));
                    i = Theme.key_text_RedRegular;
                }
                this.aSwitch.setChecked(false, true);
            }
            this.color = Theme.getColor(i);
            this.valueTextView.setTag(Integer.valueOf(i));
            this.valueTextView.setTextColor(this.color);
            Drawable drawable = this.checkDrawable;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(this.color, PorterDuff.Mode.MULTIPLY));
            }
        }

        public void setSelectionEnabled(final boolean z, boolean z2) {
            if (this.isSelectionEnabled == z && z2) {
                return;
            }
            this.isSelectionEnabled = z;
            final float fDp = LocaleController.isRTL ? -AndroidUtilities.dp(32.0f) : AndroidUtilities.dp(32.0f);
            final float f = 0.0f;
            if (!z2) {
                if (!z) {
                    fDp = 0.0f;
                }
                this.textView.setTranslationX(fDp);
                this.valueTextView.setTranslationX(fDp);
                this.checkImageView.setTranslationX(fDp);
                CheckBox2 checkBox2 = this.checkBox;
                boolean z3 = LocaleController.isRTL;
                int iDp = AndroidUtilities.dp(32.0f);
                if (!z3) {
                    iDp = -iDp;
                }
                checkBox2.setTranslationX(iDp + fDp);
                this.checkImageView.setVisibility(z ? 8 : 0);
                this.checkImageView.setAlpha(1.0f);
                this.checkImageView.setScaleX(1.0f);
                this.checkImageView.setScaleY(1.0f);
                this.checkBox.setVisibility(z ? 0 : 8);
                this.checkBox.setAlpha(1.0f);
                this.checkBox.setScaleX(1.0f);
                this.checkBox.setScaleY(1.0f);
                this.aSwitch.setVisibility(z ? 8 : 0);
                this.aSwitch.setAlpha(1.0f);
                this.aSwitch.setScaleX(1.0f);
                this.aSwitch.setScaleY(1.0f);
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f).setDuration(200L);
            duration.setInterpolator(CubicBezierInterpolator.DEFAULT);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: org.telegram.ui.ProxyListActivity$TextDetailProxyCell$$ExternalSyntheticLambda2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.lambda$setSelectionEnabled$2(f, fDp, valueAnimator);
                }
            });
            duration.addListener(new AnimatorListenerAdapter() { // from class: org.telegram.ui.ProxyListActivity.TextDetailProxyCell.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    if (z) {
                        TextDetailProxyCell.this.checkBox.setAlpha(0.0f);
                        TextDetailProxyCell.this.checkBox.setVisibility(0);
                    } else {
                        TextDetailProxyCell.this.checkImageView.setAlpha(0.0f);
                        TextDetailProxyCell.this.checkImageView.setVisibility(z ? 8 : 0);
                        TextDetailProxyCell.this.aSwitch.setVisibility(z ? 8 : 0);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (z) {
                        TextDetailProxyCell.this.checkImageView.setVisibility(8);
                        TextDetailProxyCell.this.aSwitch.setVisibility(8);
                    } else {
                        TextDetailProxyCell.this.checkBox.setVisibility(8);
                    }
                }
            });
            duration.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setSelectionEnabled$2(float f, float f2, ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float fLerp = AndroidUtilities.lerp(f, f2, fFloatValue);
            this.textView.setTranslationX(fLerp);
            this.valueTextView.setTranslationX(fLerp);
            this.checkImageView.setTranslationX(fLerp);
            this.aSwitch.setTranslationX(fLerp);
            this.checkBox.setTranslationX((LocaleController.isRTL ? AndroidUtilities.dp(32.0f) : -AndroidUtilities.dp(32.0f)) + fLerp);
            float f3 = (fFloatValue * 0.5f) + 0.5f;
            this.checkBox.setScaleX(f3);
            this.checkBox.setScaleY(f3);
            this.checkBox.setAlpha(fFloatValue);
            float f4 = 1.0f - fFloatValue;
            float f5 = (f4 * 0.5f) + 0.5f;
            this.checkImageView.setScaleX(f5);
            this.checkImageView.setScaleY(f5);
            this.checkImageView.setAlpha(f4);
            this.aSwitch.setScaleX(f5);
            this.aSwitch.setScaleY(f5);
            this.aSwitch.setAlpha(f4);
        }

        public void setItemSelected(boolean z, boolean z2) {
            if (z == this.isSelected && z2) {
                return;
            }
            this.isSelected = z;
            this.checkBox.setChecked(z, z2);
        }

        public void setChecked(boolean z) {
            if (z) {
                if (this.checkDrawable == null) {
                    this.checkDrawable = getResources().getDrawable(R.drawable.proxy_check).mutate();
                }
                Drawable drawable = this.checkDrawable;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(this.color, PorterDuff.Mode.MULTIPLY));
                }
                if (LocaleController.isRTL) {
                    this.valueTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.checkDrawable, (Drawable) null);
                    return;
                } else {
                    this.valueTextView.setCompoundDrawablesWithIntrinsicBounds(this.checkDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
                    return;
                }
            }
            this.valueTextView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }

        public void setValue(CharSequence charSequence) {
            this.valueTextView.setText(charSequence);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            updateStatus();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            canvas.drawLine(LocaleController.isRTL ? 0.0f : AndroidUtilities.dp(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (LocaleController.isRTL ? AndroidUtilities.dp(20.0f) : 0), getMeasuredHeight() - 1, Theme.dividerPaint);
            if (this.drawLine) {
                int iDp = LocaleController.isRTL ? AndroidUtilities.dp(76.0f) : (getMeasuredWidth() - AndroidUtilities.dp(76.0f)) - 1;
                canvas.drawRect(iDp, (getMeasuredHeight() - AndroidUtilities.dp(22.0f)) / 2, iDp + 2, r1 + AndroidUtilities.dp(22.0f), Theme.dividerPaint);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public boolean onFragmentCreate() {
        super.onFragmentCreate();
        SharedConfig.loadProxyList();
        ProxyRepository.fixSharedConfigProxyList();
        this.currentConnectionState = ConnectionsManager.getInstance(this.currentAccount).getConnectionState();
        NotificationCenter.getGlobalInstance().addObserver(this, NotificationCenter.proxyChangedByRotation);
        NotificationCenter.getGlobalInstance().addObserver(this, NotificationCenter.proxySettingsChanged);
        NotificationCenter.getGlobalInstance().addObserver(this, NotificationCenter.proxyCheckDone);
        NotificationCenter.getInstance(this.currentAccount).addObserver(this, NotificationCenter.didUpdateConnectionState);
        SharedPreferences globalMainSettings = MessagesController.getGlobalMainSettings();
        this.useProxySettings = (!globalMainSettings.getBoolean("proxy_enabled", false) || SharedConfig.proxyList.isEmpty() || ProxyRepository.isProxyEnabled()) ? false : true;
        this.useProxyForCalls = globalMainSettings.getBoolean("proxy_enabled_calls", false);
        updateRows(true);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        NotificationCenter.getGlobalInstance().removeObserver(this, NotificationCenter.proxyChangedByRotation);
        NotificationCenter.getGlobalInstance().removeObserver(this, NotificationCenter.proxySettingsChanged);
        NotificationCenter.getGlobalInstance().removeObserver(this, NotificationCenter.proxyCheckDone);
        NotificationCenter.getInstance(this.currentAccount).removeObserver(this, NotificationCenter.didUpdateConnectionState);
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public View createView(Context context) {
        this.actionBar.setBackButtonDrawable(new BackDrawable(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(LocaleController.getString(this.fm.isConnectionSettingsEnabled() ? R.string.ConnectionSettings : R.string.ProxySettings));
        if (AndroidUtilities.isTablet()) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() { // from class: org.telegram.ui.ProxyListActivity.1
            @Override // org.telegram.ui.ActionBar.ActionBar.ActionBarMenuOnItemClick
            public void onItemClick(int i) {
                if (i == -1) {
                    ProxyListActivity.this.lambda$onBackPressed$342();
                }
            }
        });
        this.listAdapter = new ListAdapter(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        frameLayout.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray));
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        RecyclerListView recyclerListView = new RecyclerListView(context) { // from class: org.telegram.ui.ProxyListActivity.2
            @Override // org.telegram.ui.Components.RecyclerListView, android.view.ViewGroup, android.view.View
            protected void dispatchDraw(Canvas canvas) {
                ProxyListActivity proxyListActivity = ProxyListActivity.this;
                drawSectionBackground(canvas, proxyListActivity.proxyStartRow, proxyListActivity.proxyEndRow, Theme.getColor(Theme.key_windowBackgroundWhite));
                super.dispatchDraw(canvas);
            }
        };
        this.listView = recyclerListView;
        ((DefaultItemAnimator) recyclerListView.getItemAnimator()).setDelayAnimations(false);
        ((DefaultItemAnimator) this.listView.getItemAnimator()).setTranslationInterpolator(CubicBezierInterpolator.DEFAULT);
        this.listView.setVerticalScrollBarEnabled(false);
        RecyclerListView recyclerListView2 = this.listView;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 1, false);
        this.layoutManager = linearLayoutManager;
        recyclerListView2.setLayoutManager(linearLayoutManager);
        frameLayout2.addView(this.listView, LayoutHelper.createFrame(-1, -1, 51));
        this.listView.setAdapter(this.listAdapter);
        this.listView.setOnItemClickListener(new RecyclerListView.OnItemClickListener() { // from class: org.telegram.ui.ProxyListActivity$$ExternalSyntheticLambda1
            @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListener
            public final void onItemClick(View view, int i) {
                this.f$0.lambda$createView$1(view, i);
            }
        });
        this.listView.setOnItemLongClickListener(new RecyclerListView.OnItemLongClickListener() { // from class: org.telegram.ui.ProxyListActivity$$ExternalSyntheticLambda2
            @Override // org.telegram.ui.Components.RecyclerListView.OnItemLongClickListener
            public final boolean onItemClick(View view, int i) {
                return this.f$0.lambda$createView$2(view, i);
            }
        });
        ActionBarMenu actionBarMenuCreateActionMode = this.actionBar.createActionMode();
        NumberTextView numberTextView = new NumberTextView(actionBarMenuCreateActionMode.getContext());
        this.selectedCountTextView = numberTextView;
        numberTextView.setTextSize(18);
        this.selectedCountTextView.setTypeface(AndroidUtilities.bold());
        this.selectedCountTextView.setTextColor(Theme.getColor(Theme.key_actionBarActionModeDefaultIcon));
        actionBarMenuCreateActionMode.addView(this.selectedCountTextView, LayoutHelper.createLinear(0, -1, 1.0f, 72, 0, 0, 0));
        this.selectedCountTextView.setOnTouchListener(new View.OnTouchListener() { // from class: org.telegram.ui.ProxyListActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ProxyListActivity.lambda$createView$3(view, motionEvent);
            }
        });
        this.shareMenuItem = actionBarMenuCreateActionMode.addItemWithWidth(1, R.drawable.msg_share, AndroidUtilities.dp(54.0f));
        this.deleteMenuItem = actionBarMenuCreateActionMode.addItemWithWidth(0, R.drawable.msg_delete, AndroidUtilities.dp(54.0f));
        this.actionBar.setActionBarMenuOnItemClick(new AnonymousClass3(context));
        return this.fragmentView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createView$1(View view, int i) {
        if (i == this.useDahlProxyRow) {
            boolean zIsProxyEnabled = ProxyRepository.isProxyEnabled();
            boolean z = !zIsProxyEnabled;
            if (!zIsProxyEnabled) {
                Tracker.trackEvent(Tracker.EVENT_PROXY_PRE_AUTH_MANUAL_START);
            }
            ProxyRepository.setProxyEnabled(z);
            this.useProxySettings = zIsProxyEnabled;
            updateRows(true);
            NotificationCenter globalInstance = NotificationCenter.getGlobalInstance();
            int i2 = NotificationCenter.proxySettingsChanged;
            globalInstance.removeObserver(this, i2);
            NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(i2, new Object[0]);
            NotificationCenter.getGlobalInstance().addObserver(this, i2);
            updateProxyStatuses();
            return;
        }
        if (i == this.useDahlStableCallsRow) {
            if (DahlProxySettings.isStableCallsEnabled()) {
                DahlProxySettings.setStableCallsEnabled(false);
            } else {
                DahlProxySettings.setStableCallsEnabled(true);
                DahlProxySettings.setRedirectCallsEnabled(true);
                this.isP2pEnabling = true;
                DahlUtils.enableP2PCalls(this.currentAccount);
            }
            updateRows(true);
            return;
        }
        if (i == this.useProxyRow) {
            if (SharedConfig.currentProxy == null) {
                if (!this.proxyList.isEmpty()) {
                    SharedConfig.currentProxy = (SharedConfig.ProxyInfo) this.proxyList.get(0);
                    if (!this.useProxySettings) {
                        SharedPreferences.Editor editorEdit = MessagesController.getGlobalMainSettings().edit();
                        editorEdit.putString("proxy_ip", SharedConfig.currentProxy.address);
                        editorEdit.putString("proxy_pass", SharedConfig.currentProxy.password);
                        editorEdit.putString("proxy_user", SharedConfig.currentProxy.username);
                        editorEdit.putInt("proxy_port", SharedConfig.currentProxy.port);
                        editorEdit.putString("proxy_secret", SharedConfig.currentProxy.secret);
                        editorEdit.commit();
                    }
                } else {
                    presentFragment(new ProxySettingsActivity());
                    return;
                }
            }
            this.useProxySettings = !this.useProxySettings;
            updateRows(true);
            ((TextCheckCell) view).setChecked(this.useProxySettings);
            if (!this.useProxySettings) {
                RecyclerListView.Holder holder = (RecyclerListView.Holder) this.listView.findViewHolderForAdapterPosition(this.callsRow);
                if (holder != null) {
                    ((TextCheckCell) holder.itemView).setChecked(false);
                }
                this.useProxyForCalls = false;
            }
            SharedPreferences.Editor editorEdit2 = MessagesController.getGlobalMainSettings().edit();
            editorEdit2.putBoolean("proxy_enabled", this.useProxySettings);
            editorEdit2.commit();
            boolean z2 = this.useProxySettings;
            SharedConfig.ProxyInfo proxyInfo = SharedConfig.currentProxy;
            ConnectionsManager.setProxySettings(z2, proxyInfo.address, proxyInfo.port, proxyInfo.username, proxyInfo.password, proxyInfo.secret);
            NotificationCenter globalInstance2 = NotificationCenter.getGlobalInstance();
            int i3 = NotificationCenter.proxySettingsChanged;
            globalInstance2.removeObserver(this, i3);
            NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(i3, new Object[0]);
            NotificationCenter.getGlobalInstance().addObserver(this, i3);
            updateProxyStatuses();
            return;
        }
        if (i == this.rotationRow) {
            boolean z3 = !SharedConfig.proxyRotationEnabled;
            SharedConfig.proxyRotationEnabled = z3;
            ((TextCheckCell) view).setChecked(z3);
            SharedConfig.saveConfig();
            updateRows(true);
            return;
        }
        if (i == this.callsRow) {
            boolean z4 = !this.useProxyForCalls;
            this.useProxyForCalls = z4;
            ((TextCheckCell) view).setChecked(z4);
            SharedPreferences.Editor editorEdit3 = MessagesController.getGlobalMainSettings().edit();
            editorEdit3.putBoolean("proxy_enabled_calls", this.useProxyForCalls);
            editorEdit3.commit();
            return;
        }
        if (i >= this.proxyStartRow && i < this.proxyEndRow) {
            if (!this.selectedItems.isEmpty()) {
                this.listAdapter.toggleSelected(i);
                return;
            } else {
                presentFragment(new ProxySettingsActivity(((TextDetailProxyCell) view).currentInfo));
                return;
            }
        }
        if (i == this.proxyAddRow) {
            presentFragment(new ProxySettingsActivity());
            return;
        }
        if (i == this.p2pRow) {
            presentFragment(new PrivacyControlActivity(3));
            return;
        }
        if (i == this.deleteAllRow) {
            AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity());
            builder.setMessage(LocaleController.getString(R.string.DeleteAllProxiesConfirm));
            builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
            builder.setTitle(LocaleController.getString(R.string.DeleteProxyTitle));
            builder.setPositiveButton(LocaleController.getString(R.string.Delete), new AlertDialog.OnButtonClickListener() { // from class: org.telegram.ui.ProxyListActivity$$ExternalSyntheticLambda6
                @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                public final void onClick(AlertDialog alertDialog, int i4) {
                    this.f$0.lambda$createView$0(alertDialog, i4);
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            showDialog(alertDialogCreate);
            TextView textView = (TextView) alertDialogCreate.getButton(-1);
            if (textView != null) {
                textView.setTextColor(Theme.getColor(Theme.key_text_RedBold));
                return;
            }
            return;
        }
        if (i == this.turnServerEnableRow) {
            DahlProxySettings.setStableCallsEnabled(!DahlProxySettings.isStableCallsEnabled());
            updateStableCallsEnabledRow(null);
            updateRows(true);
        } else if (i == this.redirectCallsRow) {
            DahlProxySettings.setRedirectCallsEnabled(!DahlProxySettings.isRedirectCallsEnabled());
            updateStableCallsEnabledRow(null);
            updateRows(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createView$0(AlertDialog alertDialog, int i) {
        Iterator it = this.proxyList.iterator();
        while (it.hasNext()) {
            SharedConfig.deleteProxy((SharedConfig.ProxyInfo) it.next());
        }
        this.useProxyForCalls = false;
        this.useProxySettings = false;
        NotificationCenter globalInstance = NotificationCenter.getGlobalInstance();
        int i2 = NotificationCenter.proxySettingsChanged;
        globalInstance.removeObserver(this, i2);
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(i2, new Object[0]);
        NotificationCenter.getGlobalInstance().addObserver(this, i2);
        updateRows(true);
        ListAdapter listAdapter = this.listAdapter;
        if (listAdapter != null) {
            listAdapter.notifyItemChanged(this.useProxyRow, 0);
            this.listAdapter.notifyItemChanged(this.callsRow, 0);
            this.listAdapter.clearSelected();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$createView$2(View view, int i) {
        if (i < this.proxyStartRow || i >= this.proxyEndRow) {
            return false;
        }
        this.listAdapter.toggleSelected(i);
        return true;
    }

    /* JADX INFO: renamed from: org.telegram.ui.ProxyListActivity$3, reason: invalid class name */
    class AnonymousClass3 extends ActionBar.ActionBarMenuOnItemClick {
        final /* synthetic */ Context val$context;

        AnonymousClass3(Context context) {
            this.val$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onItemClick$0(AlertDialog alertDialog, int i) {
            Iterator it = ProxyListActivity.this.selectedItems.iterator();
            while (it.hasNext()) {
                SharedConfig.deleteProxy((SharedConfig.ProxyInfo) it.next());
            }
            if (SharedConfig.currentProxy == null) {
                ProxyListActivity proxyListActivity = ProxyListActivity.this;
                proxyListActivity.useProxyForCalls = false;
                proxyListActivity.useProxySettings = false;
            }
            NotificationCenter globalInstance = NotificationCenter.getGlobalInstance();
            ProxyListActivity proxyListActivity2 = ProxyListActivity.this;
            int i2 = NotificationCenter.proxySettingsChanged;
            globalInstance.removeObserver(proxyListActivity2, i2);
            NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(i2, new Object[0]);
            NotificationCenter.getGlobalInstance().addObserver(ProxyListActivity.this, i2);
            ProxyListActivity.this.updateRows(true);
            ProxyListActivity proxyListActivity3 = ProxyListActivity.this;
            ListAdapter listAdapter = proxyListActivity3.listAdapter;
            if (listAdapter != null) {
                if (SharedConfig.currentProxy == null) {
                    listAdapter.notifyItemChanged(proxyListActivity3.useProxyRow, 0);
                    ProxyListActivity proxyListActivity4 = ProxyListActivity.this;
                    proxyListActivity4.listAdapter.notifyItemChanged(proxyListActivity4.callsRow, 0);
                }
                ProxyListActivity.this.listAdapter.clearSelected();
            }
        }

        @Override // org.telegram.ui.ActionBar.ActionBar.ActionBarMenuOnItemClick
        public void onItemClick(int i) {
            if (i == -1) {
                if (ProxyListActivity.this.selectedItems.isEmpty()) {
                    ProxyListActivity.this.lambda$onBackPressed$342();
                    return;
                } else {
                    ProxyListActivity.this.listAdapter.clearSelected();
                    return;
                }
            }
            if (i == 0) {
                AlertDialog.Builder builder = new AlertDialog.Builder(ProxyListActivity.this.getParentActivity());
                builder.setMessage(LocaleController.getString(ProxyListActivity.this.selectedItems.size() > 1 ? R.string.DeleteProxyMultiConfirm : R.string.DeleteProxyConfirm));
                builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
                builder.setTitle(LocaleController.getString(R.string.DeleteProxyTitle));
                builder.setPositiveButton(LocaleController.getString(R.string.Delete), new AlertDialog.OnButtonClickListener() { // from class: org.telegram.ui.ProxyListActivity$3$$ExternalSyntheticLambda0
                    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
                    public final void onClick(AlertDialog alertDialog, int i2) {
                        this.f$0.lambda$onItemClick$0(alertDialog, i2);
                    }
                });
                AlertDialog alertDialogCreate = builder.create();
                ProxyListActivity.this.showDialog(alertDialogCreate);
                TextView textView = (TextView) alertDialogCreate.getButton(-1);
                if (textView != null) {
                    textView.setTextColor(Theme.getColor(Theme.key_text_RedBold));
                    return;
                }
                return;
            }
            if (i != 1) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (SharedConfig.ProxyInfo proxyInfo : ProxyListActivity.this.selectedItems) {
                if (sb.length() > 0) {
                    sb.append("\n\n");
                }
                sb.append(proxyInfo.getLink());
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", sb.toString());
            Intent intentCreateChooser = Intent.createChooser(intent, LocaleController.getString(ProxyListActivity.this.selectedItems.size() > 1 ? R.string.ShareLinks : R.string.ShareLink));
            intentCreateChooser.setFlags(TLObject.FLAG_28);
            this.val$context.startActivity(intentCreateChooser);
            ListAdapter listAdapter = ProxyListActivity.this.listAdapter;
            if (listAdapter != null) {
                listAdapter.clearSelected();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public boolean onBackPressed() {
        if (this.selectedItems.isEmpty()) {
            return true;
        }
        this.listAdapter.clearSelected();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateProxyStatuses() {
        RecyclerListView.Holder holder;
        SharedConfig.ProxyInfo proxyInfo = SharedConfig.currentProxy;
        for (int i = this.proxyStartRow; i < this.proxyEndRow; i++) {
            RecyclerListView.Holder holder2 = (RecyclerListView.Holder) this.listView.findViewHolderForAdapterPosition(i);
            if (holder2 != null) {
                TextDetailProxyCell textDetailProxyCell = (TextDetailProxyCell) holder2.itemView;
                textDetailProxyCell.setChecked(textDetailProxyCell.currentInfo == proxyInfo);
                textDetailProxyCell.updateStatus();
            }
        }
        SharedConfig.ProxyInfo proxyInfo2 = this.dahlProxy;
        if (!proxyInfo2.checking && !proxyInfo2.available) {
            proxyInfo2.availableCheckTime = 0L;
        }
        int i2 = this.useDahlProxyRow;
        if (i2 < 0 || (holder = (RecyclerListView.Holder) this.listView.findViewHolderForAdapterPosition(i2)) == null) {
            return;
        }
        updateDahlProxyRow(holder, proxyInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRows(boolean z) {
        boolean z2;
        ListAdapter listAdapter;
        SharedConfig.ProxyInfo proxyInfo;
        final boolean z3;
        this.connectionTypeHeaderRow = -1;
        this.dahlProxyGifRow = -1;
        this.useDahlProxyRow = -1;
        this.useProxyRow = -1;
        this.useDahlStableCallsRow = -1;
        this.dahlProxyInfoRow = -1;
        ProxyRepository.fixSharedConfigProxyList();
        this.rowCount = 0;
        if (!isTelegaMode()) {
            if (this.fm.isNoVPNModeEnabled()) {
                int i = this.rowCount;
                this.connectionTypeHeaderRow = i;
                this.dahlProxyGifRow = i + 1;
                this.rowCount = i + 3;
                this.useDahlProxyRow = i + 2;
            } else {
                int i2 = this.rowCount;
                this.rowCount = i2 + 1;
                this.useProxyRow = i2;
            }
        }
        if (this.showCallsSettingsRows) {
            int i3 = this.rowCount;
            this.rowCount = i3 + 1;
            this.useDahlStableCallsRow = i3;
        }
        if (this.fm.isNoVPNModeEnabled() || this.fm.isStableCallsEnabled()) {
            int i4 = this.rowCount;
            this.rowCount = i4 + 1;
            this.dahlProxyInfoRow = i4;
        }
        if (this.showCallsSettingsRows) {
            int i5 = this.rowCount;
            this.stableCallsSettingsHeaderRow = i5;
            this.turnServerEnableRow = i5 + 1;
            this.p2pRow = i5 + 2;
            this.rowCount = i5 + 4;
            this.redirectCallsRow = i5 + 3;
        } else {
            this.stableCallsSettingsHeaderRow = -1;
            this.turnServerEnableRow = -1;
            this.p2pRow = -1;
            this.redirectCallsRow = -1;
        }
        if (z) {
            this.proxyList.clear();
            this.proxyList.addAll(SharedConfig.proxyList);
            if (this.wasCheckedAllList) {
                z3 = false;
            } else {
                for (SharedConfig.ProxyInfo proxyInfo2 : this.proxyList) {
                    if (proxyInfo2.checking || proxyInfo2.availableCheckTime == 0) {
                        z3 = true;
                        break;
                    }
                }
                z3 = false;
                if (this.dahlProxy.checking) {
                    z3 = true;
                }
                if (!z3) {
                    this.wasCheckedAllList = true;
                }
            }
            Collections.sort(this.proxyList, new Comparator() { // from class: org.telegram.ui.ProxyListActivity$$ExternalSyntheticLambda4
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ProxyListActivity.lambda$updateRows$4(z3, (SharedConfig.ProxyInfo) obj, (SharedConfig.ProxyInfo) obj2);
                }
            });
        }
        if (ProxyRepository.isProxyEnabled() || isTelegaMode()) {
            this.shadowBeforeProxyRow = -1;
            this.connectionsHeaderRow = -1;
            this.proxyStartRow = -1;
            this.proxyEndRow = -1;
            this.proxyAddRow = -1;
            this.proxyShadowRow = -1;
        } else {
            int i6 = this.rowCount;
            this.shadowBeforeProxyRow = i6;
            this.rowCount = i6 + 2;
            this.connectionsHeaderRow = i6 + 1;
            if (!this.proxyList.isEmpty()) {
                int i7 = this.rowCount;
                this.proxyStartRow = i7;
                int size = i7 + this.proxyList.size();
                this.rowCount = size;
                this.proxyEndRow = size;
            }
            int i8 = this.rowCount;
            this.proxyAddRow = i8;
            this.rowCount = i8 + 2;
            this.proxyShadowRow = i8 + 1;
        }
        if (!isTelegaMode() && ((proxyInfo = SharedConfig.currentProxy) == null || TextUtils.isEmpty(proxyInfo.secret))) {
            z2 = this.callsRow == -1;
            int i9 = this.rowCount;
            this.callsRow = i9;
            this.rowCount = i9 + 2;
            this.callsDetailRow = i9 + 1;
            if (!z && z2) {
                this.listAdapter.notifyItemChanged(this.proxyShadowRow);
                this.listAdapter.notifyItemRangeInserted(this.proxyShadowRow + 1, 2);
            }
        } else {
            z2 = this.callsRow != -1;
            this.callsRow = -1;
            this.callsDetailRow = -1;
            if (!z && z2) {
                this.listAdapter.notifyItemChanged(this.proxyShadowRow);
                this.listAdapter.notifyItemRangeRemoved(this.proxyShadowRow + 1, 2);
            }
        }
        if (this.proxyList.size() >= 10) {
            int i10 = this.rowCount;
            this.rowCount = i10 + 1;
            this.deleteAllRow = i10;
        } else {
            this.deleteAllRow = -1;
        }
        checkProxyList();
        if (this.useProxySettings && SharedConfig.currentProxy != null && SharedConfig.proxyList.size() > 1) {
            int i11 = this.rowCount;
            int i12 = i11 + 1;
            this.rowCount = i12;
            this.rotationRow = i11;
            if (SharedConfig.proxyRotationEnabled) {
                this.rotationTimeoutRow = i12;
                this.rowCount = i11 + 3;
                this.rotationTimeoutInfoRow = i11 + 2;
            } else {
                this.rotationTimeoutRow = -1;
                this.rotationTimeoutInfoRow = -1;
            }
        } else {
            this.rotationRow = -1;
            this.rotationTimeoutRow = -1;
            this.rotationTimeoutInfoRow = -1;
        }
        if (this.rotationTimeoutInfoRow == -1 && this.rotationRow > 0) {
            int i13 = this.rowCount;
            this.rowCount = i13 + 1;
            this.useProxyShadowRow = i13;
        } else {
            this.useProxyShadowRow = -1;
        }
        if (!z || (listAdapter = this.listAdapter) == null) {
            return;
        }
        listAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$updateRows$4(boolean z, SharedConfig.ProxyInfo proxyInfo, SharedConfig.ProxyInfo proxyInfo2) {
        SharedConfig.ProxyInfo proxyInfo3 = SharedConfig.currentProxy;
        long j = proxyInfo3 == proxyInfo ? -200000L : 0L;
        if (!proxyInfo.available) {
            j += 100000;
        }
        long j2 = proxyInfo3 == proxyInfo2 ? -200000L : 0L;
        if (!proxyInfo2.available) {
            j2 += 100000;
        }
        return Long.compare((!z || proxyInfo == proxyInfo3) ? j + proxyInfo.ping : ((long) SharedConfig.proxyList.indexOf(proxyInfo)) * 10000, (!z || proxyInfo2 == SharedConfig.currentProxy) ? proxyInfo2.ping + j2 : ((long) SharedConfig.proxyList.indexOf(proxyInfo2)) * 10000);
    }

    private void checkProxyList() {
        this.dahlProxy = ProxyBridgeKt.toProxyInfo(ProxyRepository.getCurrentProxy());
        ArrayList arrayList = new ArrayList(this.proxyList.size() + 1);
        arrayList.add(this.dahlProxy);
        arrayList.addAll(this.proxyList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            final SharedConfig.ProxyInfo proxyInfo = (SharedConfig.ProxyInfo) arrayList.get(i);
            if (!proxyInfo.checking && SystemClock.elapsedRealtime() - proxyInfo.availableCheckTime >= 120000) {
                proxyInfo.checking = true;
                proxyInfo.proxyCheckPingId = ConnectionsManager.getInstance(this.currentAccount).checkProxy(proxyInfo.address, proxyInfo.port, proxyInfo.username, proxyInfo.password, proxyInfo.secret, new RequestTimeDelegate() { // from class: org.telegram.ui.ProxyListActivity$$ExternalSyntheticLambda5
                    @Override // org.telegram.tgnet.RequestTimeDelegate
                    public final void run(long j) {
                        ProxyListActivity.lambda$checkProxyList$6(proxyInfo, j);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$checkProxyList$6(final SharedConfig.ProxyInfo proxyInfo, final long j) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.ProxyListActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                ProxyListActivity.lambda$checkProxyList$5(proxyInfo, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$checkProxyList$5(SharedConfig.ProxyInfo proxyInfo, long j) {
        proxyInfo.availableCheckTime = SystemClock.elapsedRealtime();
        proxyInfo.checking = false;
        if (j == -1) {
            proxyInfo.available = false;
            proxyInfo.ping = 0L;
        } else {
            proxyInfo.ping = j;
            proxyInfo.available = true;
        }
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.proxyCheckDone, proxyInfo);
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    protected void onDialogDismiss(Dialog dialog) {
        DownloadController.getInstance(this.currentAccount).checkAutodownloadSettings();
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onResume() {
        super.onResume();
        ListAdapter listAdapter = this.listAdapter;
        if (listAdapter != null) {
            listAdapter.notifyDataSetChanged();
        }
    }

    @Override // org.telegram.messenger.NotificationCenter.NotificationCenterDelegate
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        RecyclerListView.Holder holder;
        boolean z = false;
        if (i == NotificationCenter.privacyRulesUpdated) {
            this.isP2pEnabling = false;
            updateRows(true);
            updateStableCallsEnabledRow(null);
        }
        if (i == NotificationCenter.proxyChangedByRotation) {
            this.listView.forAllChild(new Consumer() { // from class: org.telegram.ui.ProxyListActivity$$ExternalSyntheticLambda0
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$didReceivedNotification$7((View) obj);
                }
            });
            updateRows(false);
            return;
        }
        if (i == NotificationCenter.proxySettingsChanged) {
            updateRows(true);
            return;
        }
        if (i == NotificationCenter.didUpdateConnectionState) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            if (this.currentConnectionState != connectionState) {
                this.currentConnectionState = connectionState;
                if (this.listView == null || SharedConfig.currentProxy == null) {
                    return;
                }
                updateProxyStatuses();
                if (this.currentConnectionState == 3) {
                    updateRows(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != NotificationCenter.proxyCheckDone || this.listView == null) {
            return;
        }
        SharedConfig.ProxyInfo proxyInfo = (SharedConfig.ProxyInfo) objArr[0];
        if (this.useDahlProxyRow >= 0 && proxyInfo != null && proxyInfo.getLink().equals(this.dahlProxy.getLink())) {
            RecyclerListView.Holder holder2 = (RecyclerListView.Holder) this.listView.findViewHolderForAdapterPosition(this.useDahlProxyRow);
            if (holder2 != null) {
                updateDahlProxyRow(holder2, proxyInfo);
            }
        } else {
            int iIndexOf = this.proxyList.indexOf(proxyInfo);
            if (iIndexOf >= 0 && (holder = (RecyclerListView.Holder) this.listView.findViewHolderForAdapterPosition(iIndexOf + this.proxyStartRow)) != null) {
                View view = holder.itemView;
                if (view instanceof TextDetailProxyCell) {
                    ((TextDetailProxyCell) view).updateStatus();
                }
            }
        }
        if (!this.wasCheckedAllList) {
            for (SharedConfig.ProxyInfo proxyInfo2 : this.proxyList) {
                if (proxyInfo2.checking || proxyInfo2.availableCheckTime == 0) {
                    z = true;
                    break;
                }
            }
            if (this.dahlProxy.checking) {
                z = true;
            }
            if (!z) {
                this.wasCheckedAllList = true;
            }
        }
        if (z) {
            return;
        }
        updateRows(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$didReceivedNotification$7(View view) {
        View view2 = this.listView.getChildViewHolder(view).itemView;
        if (view2 instanceof TextDetailProxyCell) {
            TextDetailProxyCell textDetailProxyCell = (TextDetailProxyCell) view2;
            textDetailProxyCell.setChecked(textDetailProxyCell.currentInfo == SharedConfig.currentProxy);
            textDetailProxyCell.updateStatus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class ListAdapter extends RecyclerListView.SelectionAdapter {
        private final Context mContext;

        public ListAdapter(Context context) {
            this.mContext = context;
            setHasStableIds(true);
        }

        public void toggleSelected(int i) {
            ProxyListActivity proxyListActivity = ProxyListActivity.this;
            int i2 = proxyListActivity.proxyStartRow;
            if (i < i2 || i >= proxyListActivity.proxyEndRow) {
                return;
            }
            SharedConfig.ProxyInfo proxyInfo = (SharedConfig.ProxyInfo) proxyListActivity.proxyList.get(i - i2);
            if (ProxyListActivity.this.selectedItems.contains(proxyInfo)) {
                ProxyListActivity.this.selectedItems.remove(proxyInfo);
            } else {
                ProxyListActivity.this.selectedItems.add(proxyInfo);
            }
            notifyItemChanged(i, 1);
            checkActionMode();
        }

        public void clearSelected() {
            ProxyListActivity.this.selectedItems.clear();
            ProxyListActivity proxyListActivity = ProxyListActivity.this;
            int i = proxyListActivity.proxyStartRow;
            notifyItemRangeChanged(i, proxyListActivity.proxyEndRow - i, 1);
            checkActionMode();
        }

        private void checkActionMode() {
            int size = ProxyListActivity.this.selectedItems.size();
            boolean zIsActionModeShowed = ((BaseFragment) ProxyListActivity.this).actionBar.isActionModeShowed();
            if (size <= 0) {
                if (zIsActionModeShowed) {
                    ((BaseFragment) ProxyListActivity.this).actionBar.hideActionMode();
                    ProxyListActivity proxyListActivity = ProxyListActivity.this;
                    int i = proxyListActivity.proxyStartRow;
                    notifyItemRangeChanged(i, proxyListActivity.proxyEndRow - i, 2);
                    return;
                }
                return;
            }
            ProxyListActivity.this.selectedCountTextView.setNumber(size, zIsActionModeShowed);
            if (zIsActionModeShowed) {
                return;
            }
            ((BaseFragment) ProxyListActivity.this).actionBar.showActionMode();
            ProxyListActivity proxyListActivity2 = ProxyListActivity.this;
            int i2 = proxyListActivity2.proxyStartRow;
            notifyItemRangeChanged(i2, proxyListActivity2.proxyEndRow - i2, 2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return ProxyListActivity.this.rowCount;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            String rulesString;
            switch (viewHolder.getItemViewType()) {
                case 0:
                    ProxyListActivity proxyListActivity = ProxyListActivity.this;
                    if (i == proxyListActivity.proxyShadowRow && proxyListActivity.callsRow == -1) {
                        viewHolder.itemView.setBackgroundDrawable(Theme.getThemedDrawableByKey(this.mContext, R.drawable.greydivider_bottom, Theme.key_windowBackgroundGrayShadow));
                    } else {
                        viewHolder.itemView.setBackgroundDrawable(Theme.getThemedDrawableByKey(this.mContext, R.drawable.greydivider, Theme.key_windowBackgroundGrayShadow));
                    }
                    break;
                case 1:
                    TextSettingsCell textSettingsCell = (TextSettingsCell) viewHolder.itemView;
                    textSettingsCell.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
                    ProxyListActivity proxyListActivity2 = ProxyListActivity.this;
                    if (i == proxyListActivity2.proxyAddRow) {
                        textSettingsCell.setText(LocaleController.getString(R.string.AddProxy), ProxyListActivity.this.deleteAllRow != -1);
                    } else if (i == proxyListActivity2.deleteAllRow) {
                        textSettingsCell.setTextColor(Theme.getColor(Theme.key_text_RedRegular));
                        textSettingsCell.setText(LocaleController.getString(R.string.DeleteAllProxies), false);
                    }
                    break;
                case 2:
                    HeaderCell headerCell = (HeaderCell) viewHolder.itemView;
                    ProxyListActivity proxyListActivity3 = ProxyListActivity.this;
                    if (i == proxyListActivity3.connectionsHeaderRow) {
                        headerCell.setText(LocaleController.getString(proxyListActivity3.fm.isConnectionSettingsEnabled() ? R.string.SavedProxies : R.string.ProxyConnections));
                    } else if (i == proxyListActivity3.connectionTypeHeaderRow) {
                        headerCell.setText(LocaleController.getString(R.string.ProxyDahl));
                    } else if (i == proxyListActivity3.p2pHeaderRow) {
                        headerCell.setText(LocaleController.getString(R.string.P2PHeader));
                    } else if (i == proxyListActivity3.stableCallsSettingsHeaderRow) {
                        headerCell.setText(LocaleController.getString(R.string.TelegaCallsSettings));
                    }
                    break;
                case 3:
                    TextCheckCell textCheckCell = (TextCheckCell) viewHolder.itemView;
                    ProxyListActivity proxyListActivity4 = ProxyListActivity.this;
                    if (i == proxyListActivity4.useDahlProxyRow) {
                        proxyListActivity4.updateDahlProxyRow(viewHolder, SharedConfig.currentProxy);
                    } else if (i == proxyListActivity4.useProxyRow) {
                        String string = LocaleController.getString(proxyListActivity4.fm.isConnectionSettingsEnabled() ? R.string.DahlUseYourProxySettings : R.string.UseProxy);
                        ProxyListActivity proxyListActivity5 = ProxyListActivity.this;
                        textCheckCell.setTextAndCheck(string, proxyListActivity5.useProxySettings, proxyListActivity5.rotationRow != -1);
                    } else if (i == proxyListActivity4.callsRow) {
                        textCheckCell.setTextAndCheck(LocaleController.getString(R.string.UseProxyForCalls), ProxyListActivity.this.useProxyForCalls, false);
                    } else if (i == proxyListActivity4.rotationRow) {
                        textCheckCell.setTextAndCheck(LocaleController.getString(R.string.UseProxyRotation), SharedConfig.proxyRotationEnabled, true);
                    } else if (i == proxyListActivity4.useDahlStableCallsRow) {
                        proxyListActivity4.updateStableCallsEnabledRow(viewHolder);
                    } else if (i == proxyListActivity4.turnServerEnableRow) {
                        textCheckCell.setTextAndValueAndCheck(LocaleController.getString(R.string.StableCallsSettings), LocaleController.getString(R.string.StableCallsSettingsInfo), DahlProxySettings.isStableCallsEnabled(), true, true);
                    } else if (i == proxyListActivity4.redirectCallsRow) {
                        textCheckCell.setTextAndValueAndCheck(LocaleController.getString(R.string.RedirectCalls), LocaleController.getString(R.string.RedirectCallsInfo), DahlProxySettings.isRedirectCallsEnabled(), true, true);
                    }
                    break;
                case 4:
                    TextInfoPrivacyCell textInfoPrivacyCell = (TextInfoPrivacyCell) viewHolder.itemView;
                    ProxyListActivity proxyListActivity6 = ProxyListActivity.this;
                    if (i == proxyListActivity6.callsDetailRow) {
                        textInfoPrivacyCell.setText(LocaleController.getString(R.string.UseProxyForCallsInfo));
                        textInfoPrivacyCell.setBackground(Theme.getThemedDrawableByKey(this.mContext, R.drawable.greydivider_bottom, Theme.key_windowBackgroundGrayShadow));
                    } else if (i == proxyListActivity6.rotationTimeoutInfoRow) {
                        textInfoPrivacyCell.setText(LocaleController.getString(R.string.ProxyRotationTimeoutInfo));
                        textInfoPrivacyCell.setBackground(Theme.getThemedDrawableByKey(this.mContext, R.drawable.greydivider_bottom, Theme.key_windowBackgroundGrayShadow));
                    } else if (i == proxyListActivity6.dahlProxyInfoRow && !proxyListActivity6.isTelegaMode()) {
                        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(LocaleController.getString(R.string.NoVPNInfo));
                        String string2 = LocaleController.getString(R.string.ProxyDahlSupportAppend);
                        spannableStringBuilderValueOf.setSpan(DahlUtils.createClickableSpan(ProxyListActivity.this.getContext(), this.mContext.getString(R.string.TelegaProxySupportLink), false), spannableStringBuilderValueOf.toString().indexOf(string2), spannableStringBuilderValueOf.toString().indexOf(string2) + string2.length(), 33);
                        textInfoPrivacyCell.getTextView().setMovementMethod(LinkMovementMethod.getInstance());
                        textInfoPrivacyCell.setText(spannableStringBuilderValueOf);
                        textInfoPrivacyCell.setBackground(Theme.getThemedDrawableByKey(this.mContext, R.drawable.greydivider_bottom, Theme.key_windowBackgroundGrayShadow));
                    } else if (i == ProxyListActivity.this.p2pInfoRow) {
                        textInfoPrivacyCell.setText(LocaleController.getString(R.string.P2PInfo));
                        textInfoPrivacyCell.setBackground(Theme.getThemedDrawableByKey(this.mContext, R.drawable.greydivider_bottom, Theme.key_windowBackgroundGrayShadow));
                    }
                    break;
                case 5:
                    TextDetailProxyCell textDetailProxyCell = (TextDetailProxyCell) viewHolder.itemView;
                    ProxyListActivity proxyListActivity7 = ProxyListActivity.this;
                    SharedConfig.ProxyInfo proxyInfo = (SharedConfig.ProxyInfo) proxyListActivity7.proxyList.get(i - proxyListActivity7.proxyStartRow);
                    textDetailProxyCell.setProxy(proxyInfo);
                    textDetailProxyCell.setChecked(SharedConfig.currentProxy == proxyInfo);
                    ProxyListActivity proxyListActivity8 = ProxyListActivity.this;
                    textDetailProxyCell.setItemSelected(proxyListActivity8.selectedItems.contains(proxyListActivity8.proxyList.get(i - proxyListActivity8.proxyStartRow)), false);
                    textDetailProxyCell.setSelectionEnabled(!ProxyListActivity.this.selectedItems.isEmpty(), false);
                    break;
                case 6:
                    if (i == ProxyListActivity.this.rotationTimeoutRow) {
                        SlideChooseView slideChooseView = (SlideChooseView) viewHolder.itemView;
                        ArrayList arrayList = new ArrayList(ProxyRotationController.ROTATION_TIMEOUTS);
                        String[] strArr = new String[arrayList.size()];
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            strArr[i2] = LocaleController.formatString(R.string.ProxyRotationTimeoutSeconds, arrayList.get(i2));
                        }
                        slideChooseView.setCallback(new SlideChooseView.Callback() { // from class: org.telegram.ui.ProxyListActivity$ListAdapter$$ExternalSyntheticLambda0
                            @Override // org.telegram.ui.Components.SlideChooseView.Callback
                            public final void onOptionSelected(int i3) {
                                ProxyListActivity.ListAdapter.lambda$onBindViewHolder$0(i3);
                            }
                        });
                        slideChooseView.setOptions(SharedConfig.proxyRotationTimeout, strArr);
                    }
                    break;
                case 7:
                    TextDetailProxyCell textDetailProxyCell2 = (TextDetailProxyCell) viewHolder.itemView;
                    textDetailProxyCell2.setProxy(ProxyListActivity.this.dahlProxy);
                    SharedConfig.ProxyInfo proxyInfo2 = SharedConfig.currentProxy;
                    textDetailProxyCell2.setChecked(proxyInfo2 != null && proxyInfo2.getLink().equals(ProxyListActivity.this.dahlProxy.getLink()));
                    textDetailProxyCell2.setItemSelected(false, false);
                    textDetailProxyCell2.setSelectionEnabled(false, false);
                    break;
                case 8:
                    CustomTextSettingsCell customTextSettingsCell = (CustomTextSettingsCell) viewHolder.itemView;
                    ProxyListActivity proxyListActivity9 = ProxyListActivity.this;
                    if (i == proxyListActivity9.p2pRow) {
                        if (ContactsController.getInstance(((BaseFragment) proxyListActivity9).currentAccount).getLoadingPrivacyInfo(3)) {
                            rulesString = LocaleController.getString(R.string.Loading);
                        } else {
                            rulesString = PrivacySettingsActivity.formatRulesString(ProxyListActivity.this.getAccountInstance(), 3);
                        }
                        customTextSettingsCell.setTextAndValueAndInfo(LocaleController.getString(R.string.PrivacyP2P2), rulesString, LocaleController.getString(R.string.P2pInfoText));
                    }
                    break;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onBindViewHolder$0(int i) {
            SharedConfig.proxyRotationTimeout = i;
            SharedConfig.saveConfig();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
            if (viewHolder.getItemViewType() == 5 && !list.isEmpty()) {
                TextDetailProxyCell textDetailProxyCell = (TextDetailProxyCell) viewHolder.itemView;
                if (list.contains(1)) {
                    ProxyListActivity proxyListActivity = ProxyListActivity.this;
                    textDetailProxyCell.setItemSelected(proxyListActivity.selectedItems.contains(proxyListActivity.proxyList.get(i - proxyListActivity.proxyStartRow)), true);
                }
                if (list.contains(2)) {
                    textDetailProxyCell.setSelectionEnabled(!ProxyListActivity.this.selectedItems.isEmpty(), true);
                    return;
                }
                return;
            }
            if (viewHolder.getItemViewType() == 3 && list.contains(0)) {
                TextCheckCell textCheckCell = (TextCheckCell) viewHolder.itemView;
                ProxyListActivity proxyListActivity2 = ProxyListActivity.this;
                if (i == proxyListActivity2.useDahlProxyRow) {
                    proxyListActivity2.updateDahlProxyRow(viewHolder, SharedConfig.currentProxy);
                    return;
                }
                if (i == proxyListActivity2.useDahlStableCallsRow) {
                    proxyListActivity2.updateStableCallsEnabledRow(viewHolder);
                    return;
                } else if (i == proxyListActivity2.callsRow) {
                    textCheckCell.setChecked(proxyListActivity2.useProxyForCalls);
                    return;
                } else {
                    if (i == proxyListActivity2.rotationRow) {
                        textCheckCell.setChecked(SharedConfig.proxyRotationEnabled);
                        return;
                    }
                    return;
                }
            }
            super.onBindViewHolder(viewHolder, i, list);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder.getItemViewType() == 3) {
                TextCheckCell textCheckCell = (TextCheckCell) viewHolder.itemView;
                int adapterPosition = viewHolder.getAdapterPosition();
                ProxyListActivity proxyListActivity = ProxyListActivity.this;
                if (adapterPosition == proxyListActivity.useDahlProxyRow) {
                    textCheckCell.setTextAndCheck(LocaleController.getString(R.string.NoVPN), ProxyRepository.isProxyEnabled(), true);
                    ProxyListActivity.this.useProxySettings = !ProxyRepository.isProxyEnabled();
                    ProxyListActivity.this.updateDahlProxyRow(viewHolder, SharedConfig.currentProxy);
                    return;
                }
                if (adapterPosition == proxyListActivity.useProxyRow) {
                    textCheckCell.setChecked(proxyListActivity.useProxySettings);
                    return;
                }
                if (adapterPosition == proxyListActivity.callsRow) {
                    textCheckCell.setChecked(proxyListActivity.useProxyForCalls);
                } else if (adapterPosition == proxyListActivity.rotationRow) {
                    textCheckCell.setChecked(SharedConfig.proxyRotationEnabled);
                } else if (adapterPosition == proxyListActivity.useDahlStableCallsRow) {
                    proxyListActivity.updateStableCallsEnabledRow(viewHolder);
                }
            }
        }

        @Override // org.telegram.ui.Components.RecyclerListView.SelectionAdapter
        public boolean isEnabled(RecyclerView.ViewHolder viewHolder) {
            int adapterPosition = viewHolder.getAdapterPosition();
            ProxyListActivity proxyListActivity = ProxyListActivity.this;
            return adapterPosition == proxyListActivity.useDahlProxyRow || adapterPosition == proxyListActivity.useDahlStableCallsRow || adapterPosition == proxyListActivity.useProxyRow || adapterPosition == proxyListActivity.rotationRow || adapterPosition == proxyListActivity.callsRow || adapterPosition == proxyListActivity.proxyAddRow || adapterPosition == proxyListActivity.deleteAllRow || adapterPosition == proxyListActivity.p2pRow || (adapterPosition >= proxyListActivity.proxyStartRow && adapterPosition < proxyListActivity.proxyEndRow) || adapterPosition == proxyListActivity.redirectCallsRow || adapterPosition == proxyListActivity.turnServerEnableRow;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View dahlProxyGifCell;
            if (i == 999) {
                dahlProxyGifCell = new DahlProxyGifCell(this.mContext);
                dahlProxyGifCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            } else if (i == 0) {
                dahlProxyGifCell = new ShadowSectionCell(this.mContext);
            } else if (i == 1) {
                dahlProxyGifCell = new TextSettingsCell(this.mContext);
                dahlProxyGifCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            } else if (i == 2) {
                dahlProxyGifCell = new HeaderCell(this.mContext);
                dahlProxyGifCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            } else if (i == 3) {
                dahlProxyGifCell = new TextCheckCell(this.mContext);
                dahlProxyGifCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            } else if (i == 4) {
                dahlProxyGifCell = new TextInfoPrivacyCell(this.mContext);
                dahlProxyGifCell.setBackground(Theme.getThemedDrawableByKey(this.mContext, R.drawable.greydivider, Theme.key_windowBackgroundGrayShadow));
            } else if (i == 6) {
                dahlProxyGifCell = new SlideChooseView(this.mContext);
                dahlProxyGifCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            } else if (i == 7) {
                dahlProxyGifCell = ProxyListActivity.this.new TextDetailProxyCell(this.mContext, false);
                dahlProxyGifCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            } else if (i == 8) {
                dahlProxyGifCell = new CustomTextSettingsCell(this.mContext);
                dahlProxyGifCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            } else {
                dahlProxyGifCell = ProxyListActivity.this.new TextDetailProxyCell(this.mContext, true);
                dahlProxyGifCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
            }
            dahlProxyGifCell.setLayoutParams(new RecyclerView.LayoutParams(-1, i != 999 ? -2 : ((int) (ProxyListActivity.this.getFragmentView().getWidth() * 0.52f)) + AndroidUtilities.dp(4.0f)));
            return new RecyclerListView.Holder(dahlProxyGifCell);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i) {
            ProxyListActivity proxyListActivity = ProxyListActivity.this;
            if (i == proxyListActivity.useProxyShadowRow) {
                return -1L;
            }
            if (i == proxyListActivity.proxyShadowRow) {
                return -2L;
            }
            if (i == proxyListActivity.proxyAddRow) {
                return -3L;
            }
            if (i == proxyListActivity.useProxyRow) {
                return -4L;
            }
            if (i == proxyListActivity.callsRow) {
                return -5L;
            }
            if (i == proxyListActivity.connectionsHeaderRow) {
                return -6L;
            }
            if (i == proxyListActivity.deleteAllRow) {
                return -8L;
            }
            if (i == proxyListActivity.rotationRow) {
                return -9L;
            }
            if (i == proxyListActivity.rotationTimeoutRow) {
                return -10L;
            }
            if (i == proxyListActivity.rotationTimeoutInfoRow) {
                return -11L;
            }
            if (i == proxyListActivity.useDahlProxyRow) {
                return -12L;
            }
            if (i == proxyListActivity.useDahlStableCallsRow) {
                return -14L;
            }
            if (i == proxyListActivity.dahlProxyInfoRow) {
                return -15L;
            }
            if (i == proxyListActivity.connectionTypeHeaderRow) {
                return -16L;
            }
            if (i == proxyListActivity.p2pHeaderRow) {
                return -17L;
            }
            if (i == proxyListActivity.p2pRow) {
                return -18L;
            }
            if (i == proxyListActivity.p2pInfoRow) {
                return -19L;
            }
            if (i == proxyListActivity.stableCallsSettingsHeaderRow) {
                return -20L;
            }
            if (i == proxyListActivity.turnServerEnableRow) {
                return -21L;
            }
            if (i == proxyListActivity.redirectCallsRow) {
                return -22L;
            }
            if (i == proxyListActivity.shadowBeforeProxyRow) {
                return -23L;
            }
            if (i < proxyListActivity.proxyStartRow || i >= proxyListActivity.proxyEndRow) {
                return -7L;
            }
            return ((SharedConfig.ProxyInfo) proxyListActivity.proxyList.get(i - r1)).hashCode();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            ProxyListActivity proxyListActivity = ProxyListActivity.this;
            if (i == proxyListActivity.useProxyShadowRow || i == proxyListActivity.proxyShadowRow || i == proxyListActivity.shadowBeforeProxyRow) {
                return 0;
            }
            if (i == proxyListActivity.dahlProxyInfoRow && (!proxyListActivity.fm.isNoVPNModeEnabled() || ProxyListActivity.this.isTelegaMode())) {
                return 0;
            }
            ProxyListActivity proxyListActivity2 = ProxyListActivity.this;
            if (i == proxyListActivity2.proxyAddRow || i == proxyListActivity2.deleteAllRow) {
                return 1;
            }
            if (i == proxyListActivity2.useProxyRow || i == proxyListActivity2.rotationRow || i == proxyListActivity2.callsRow || i == proxyListActivity2.useDahlProxyRow || i == proxyListActivity2.useDahlStableCallsRow || i == proxyListActivity2.turnServerEnableRow || i == proxyListActivity2.redirectCallsRow) {
                return 3;
            }
            if (i == proxyListActivity2.connectionsHeaderRow || i == proxyListActivity2.connectionTypeHeaderRow || i == proxyListActivity2.p2pHeaderRow || i == proxyListActivity2.stableCallsSettingsHeaderRow) {
                return 2;
            }
            if (i == proxyListActivity2.rotationTimeoutRow) {
                return 6;
            }
            if (i >= proxyListActivity2.proxyStartRow && i < proxyListActivity2.proxyEndRow) {
                return 5;
            }
            if (i == proxyListActivity2.dahlProxyGifRow) {
                return 999;
            }
            return i == proxyListActivity2.p2pRow ? 8 : 4;
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_CELLBACKGROUNDCOLOR, new Class[]{TextSettingsCell.class, TextCheckCell.class, HeaderCell.class, TextDetailProxyCell.class}, null, null, null, Theme.key_windowBackgroundWhite));
        arrayList.add(new ThemeDescription(this.fragmentView, ThemeDescription.FLAG_BACKGROUND, null, null, null, null, Theme.key_windowBackgroundGray));
        ActionBar actionBar = this.actionBar;
        int i = ThemeDescription.FLAG_BACKGROUND;
        int i2 = Theme.key_actionBarDefault;
        arrayList.add(new ThemeDescription(actionBar, i, null, null, null, null, i2));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_LISTGLOWCOLOR, null, null, null, null, i2));
        arrayList.add(new ThemeDescription(this.actionBar, ThemeDescription.FLAG_AB_ITEMSCOLOR, null, null, null, null, Theme.key_actionBarDefaultIcon));
        arrayList.add(new ThemeDescription(this.actionBar, ThemeDescription.FLAG_AB_TITLECOLOR, null, null, null, null, Theme.key_actionBarDefaultTitle));
        arrayList.add(new ThemeDescription(this.actionBar, ThemeDescription.FLAG_AB_SELECTORCOLOR, null, null, null, null, Theme.key_actionBarDefaultSelector));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_SELECTOR, null, null, null, null, Theme.key_listSelector));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{View.class}, Theme.dividerPaint, null, null, Theme.key_divider));
        int i3 = Theme.key_windowBackgroundGrayShadow;
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_BACKGROUNDFILTER, new Class[]{ShadowSectionCell.class}, null, null, null, i3));
        int i4 = Theme.key_windowBackgroundWhiteBlackText;
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{TextSettingsCell.class}, new String[]{"textView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, i4));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{TextSettingsCell.class}, new String[]{"valueTextView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_windowBackgroundWhiteValueText));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{TextDetailProxyCell.class}, new String[]{"textView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, i4));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_TEXTCOLOR | ThemeDescription.FLAG_CHECKTAG | ThemeDescription.FLAG_IMAGECOLOR, new Class[]{TextDetailProxyCell.class}, new String[]{"valueTextView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_windowBackgroundWhiteBlueText6));
        int i5 = Theme.key_windowBackgroundWhiteGrayText2;
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_TEXTCOLOR | ThemeDescription.FLAG_CHECKTAG | ThemeDescription.FLAG_IMAGECOLOR, new Class[]{TextDetailProxyCell.class}, new String[]{"valueTextView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, i5));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_TEXTCOLOR | ThemeDescription.FLAG_CHECKTAG | ThemeDescription.FLAG_IMAGECOLOR, new Class[]{TextDetailProxyCell.class}, new String[]{"valueTextView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_windowBackgroundWhiteGreenText));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_TEXTCOLOR | ThemeDescription.FLAG_CHECKTAG | ThemeDescription.FLAG_IMAGECOLOR, new Class[]{TextDetailProxyCell.class}, new String[]{"valueTextView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_text_RedRegular));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_IMAGECOLOR, new Class[]{TextDetailProxyCell.class}, new String[]{"checkImageView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_windowBackgroundWhiteGrayText3));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{HeaderCell.class}, new String[]{"textView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_windowBackgroundWhiteBlueHeader));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{TextCheckCell.class}, new String[]{"textView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, i4));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{TextCheckCell.class}, new String[]{"valueTextView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, i5));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{TextCheckCell.class}, new String[]{"checkBox"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_switchTrack));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{TextCheckCell.class}, new String[]{"checkBox"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_switchTrackChecked));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_BACKGROUNDFILTER, new Class[]{TextInfoPrivacyCell.class}, null, null, null, i3));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{TextInfoPrivacyCell.class}, new String[]{"textView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_windowBackgroundWhiteGrayText4));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDahlProxyRow(RecyclerView.ViewHolder viewHolder, SharedConfig.ProxyInfo proxyInfo) {
        if (isTelegaMode()) {
            return;
        }
        TextCheckCell textCheckCell = (TextCheckCell) viewHolder.itemView;
        textCheckCell.setHeight(64);
        TextView textView = textCheckCell.valueTextView;
        int i = Theme.key_windowBackgroundWhiteBlueText6;
        if (proxyInfo != null && ProxyRepository.isProxyEnabled() && proxyInfo.getLink().equals(this.dahlProxy.getLink())) {
            int i2 = this.currentConnectionState;
            if (i2 != 3 && i2 != 5) {
                i = Theme.key_windowBackgroundWhiteGrayText2;
                textCheckCell.setTextAndValueAndCheck(LocaleController.getString(R.string.NoVPN), LocaleController.getString(R.string.Connecting), true, false, true);
            } else if (this.dahlProxy.ping != 0) {
                textCheckCell.setTextAndValueAndCheck(LocaleController.getString(R.string.NoVPN), "✓" + LocaleController.getString(R.string.Connected) + ", " + LocaleController.formatString(R.string.Ping, Long.valueOf(this.dahlProxy.ping)), true, false, true);
            } else {
                textCheckCell.setTextAndValueAndCheck(LocaleController.getString(R.string.NoVPN), LocaleController.getString(R.string.Connected), true, false, true);
            }
        } else {
            textCheckCell.setTextAndCheck(LocaleController.getString(R.string.NoVPN), false, true);
        }
        int color = Theme.getColor(i);
        textView.setTag(Integer.valueOf(i));
        textView.setTextColor(color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateStableCallsEnabledRow(RecyclerView.ViewHolder viewHolder) {
        DahlProxySettings.StableCallsStatus stableCallsSettingsState = getStableCallsSettingsState();
        RecyclerListView recyclerListView = this.listView;
        if (recyclerListView == null) {
            return;
        }
        if (viewHolder == null) {
            viewHolder = recyclerListView.findViewHolderForAdapterPosition(this.useDahlStableCallsRow);
        }
        if (viewHolder != null) {
            View view = viewHolder.itemView;
            if (view instanceof TextCheckCell) {
                TextCheckCell textCheckCell = (TextCheckCell) view;
                int i = AnonymousClass4.$SwitchMap$ru$dahl$messenger$settings$DahlProxySettings$StableCallsStatus[stableCallsSettingsState.ordinal()];
                if (i == 1) {
                    textCheckCell.setTextAndCheck(LocaleController.getString(R.string.StableCalls), true, false);
                    return;
                }
                if (i == 2) {
                    textCheckCell.setTextAndValueAndCheck(LocaleController.getString(R.string.StableCalls), LocaleController.getString(R.string.StableCallsPartiallyEnabled), true, false, false);
                    textCheckCell.setTextValueColor(Color.parseColor("#DFB046"));
                } else {
                    if (i != 3) {
                        return;
                    }
                    textCheckCell.setTextAndCheck(LocaleController.getString(R.string.StableCalls), false, false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: org.telegram.ui.ProxyListActivity$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$ru$dahl$messenger$settings$DahlProxySettings$StableCallsStatus;

        static {
            int[] iArr = new int[DahlProxySettings.StableCallsStatus.values().length];
            $SwitchMap$ru$dahl$messenger$settings$DahlProxySettings$StableCallsStatus = iArr;
            try {
                iArr[DahlProxySettings.StableCallsStatus.FullyEnabled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$ru$dahl$messenger$settings$DahlProxySettings$StableCallsStatus[DahlProxySettings.StableCallsStatus.PartiallyEnabled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$ru$dahl$messenger$settings$DahlProxySettings$StableCallsStatus[DahlProxySettings.StableCallsStatus.Disabled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public DahlProxySettings.StableCallsStatus getStableCallsSettingsState() {
        boolean zIsRedirectCallsEnabled = DahlProxySettings.isRedirectCallsEnabled();
        boolean zIsStableCallsEnabled = DahlProxySettings.isStableCallsEnabled();
        boolean z = ContactsController.getInstance(this.currentAccount).getLoadingPrivacyInfo(3) ? true : true ^ (getAccountInstance().getContactsController().getPrivacyRules(3).get(0) instanceof TLRPC.TL_privacyValueDisallowAll);
        if (!zIsStableCallsEnabled) {
            return DahlProxySettings.StableCallsStatus.Disabled;
        }
        if (this.isP2pEnabling || (z && zIsRedirectCallsEnabled)) {
            this.isP2pEnabling = false;
            return DahlProxySettings.StableCallsStatus.FullyEnabled;
        }
        return DahlProxySettings.StableCallsStatus.PartiallyEnabled;
    }

    private static class DahlProxyGifCell extends FrameLayout {
        public DahlProxyGifCell(Context context) {
            super(context);
            init(context);
        }

        private void init(Context context) {
            View.inflate(context, R.layout.item_dahl_proxy, this);
            ImageView imageView = (ImageView) findViewById(R.id.dahl_proxy_image);
            RequestBuilder requestBuilderLoad = Glide.with(this).load(context.getString(R.string.ProxyGifSettingsLink));
            int i = R.drawable.telega_proxy_settings_placeholder;
            ((RequestBuilder) ((RequestBuilder) requestBuilderLoad.placeholder(i)).error(i)).into(imageView);
        }
    }
}
