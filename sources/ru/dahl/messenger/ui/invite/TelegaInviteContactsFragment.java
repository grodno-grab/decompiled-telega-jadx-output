package ru.dahl.messenger.ui.invite;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeDescription;
import org.telegram.ui.Cells.GroupCreateSectionCell;
import org.telegram.ui.Cells.InviteTextCell;
import org.telegram.ui.Cells.UserCell;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.FlickerLoadingView;
import org.telegram.ui.Components.GroupCreateDividerItemDecoration;
import org.telegram.ui.Components.GroupCreateSpan;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.StickerEmptyView;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.DahlUtils;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: loaded from: classes5.dex */
public class TelegaInviteContactsFragment extends BaseFragment implements NotificationCenter.NotificationCenterDelegate, View.OnClickListener {
    private InviteAdapter adapter;
    private int containerHeight;
    private TextView counterTextView;
    private FrameLayout counterView;
    private GroupCreateSpan currentDeletingSpan;
    private GroupCreateDividerItemDecoration decoration;
    private EditTextBoldCursor editText;
    private StickerEmptyView emptyView;
    private int fieldY;
    private boolean ignoreScrollEvent;
    private TextView infoTextView;
    private RecyclerListView listView;
    private ArrayList<TLRPC.User> phoneBookContacts;
    private ScrollView scrollView;
    private boolean searchWas;
    private boolean searching;
    private SpansContainer spansContainer;
    private TextView textView;
    private final HashMap<String, GroupCreateSpan> selectedContacts = new HashMap<>();
    private final ArrayList<GroupCreateSpan> allSpans = new ArrayList<>();

    private class SpansContainer extends ViewGroup {
        private View addingSpan;
        private boolean animationStarted;
        private final ArrayList<Animator> animators;
        private AnimatorSet currentAnimation;
        private View removingSpan;

        public SpansContainer(Context context) {
            super(context);
            this.animators = new ArrayList<>();
        }

        @Override // android.view.View
        protected void onMeasure(int i, int i2) {
            int iMin;
            boolean z;
            float f;
            float f2;
            int i3;
            char c;
            int childCount = getChildCount();
            int size = View.MeasureSpec.getSize(i);
            float f3 = 32.0f;
            int iDp = size - AndroidUtilities.dp(32.0f);
            int iDp2 = AndroidUtilities.dp(12.0f);
            int iDp3 = AndroidUtilities.dp(12.0f);
            int i4 = 0;
            int measuredWidth = 0;
            int measuredWidth2 = 0;
            while (i4 < childCount) {
                View childAt = getChildAt(i4);
                if (childAt instanceof GroupCreateSpan) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(f3), TLObject.FLAG_30));
                    if (childAt == this.removingSpan || childAt.getMeasuredWidth() + measuredWidth <= iDp) {
                        f = 12.0f;
                    } else {
                        f = 12.0f;
                        iDp2 += childAt.getMeasuredHeight() + AndroidUtilities.dp(12.0f);
                        measuredWidth = 0;
                    }
                    if (childAt.getMeasuredWidth() + measuredWidth2 > iDp) {
                        iDp3 += childAt.getMeasuredHeight() + AndroidUtilities.dp(f);
                        f2 = 16.0f;
                        measuredWidth2 = 0;
                    } else {
                        f2 = 16.0f;
                    }
                    int iDp4 = AndroidUtilities.dp(f2) + measuredWidth;
                    if (!this.animationStarted) {
                        View view = this.removingSpan;
                        if (childAt == view) {
                            childAt.setTranslationX(AndroidUtilities.dp(f2) + measuredWidth2);
                            childAt.setTranslationY(iDp3);
                        } else if (view != null) {
                            float f4 = iDp4;
                            if (childAt.getTranslationX() != f4) {
                                i3 = 1;
                                c = 0;
                                this.animators.add(ObjectAnimator.ofFloat(childAt, "translationX", f4));
                            } else {
                                i3 = 1;
                                c = 0;
                            }
                            float f5 = iDp2;
                            if (childAt.getTranslationY() != f5) {
                                ArrayList<Animator> arrayList = this.animators;
                                float[] fArr = new float[i3];
                                fArr[c] = f5;
                                arrayList.add(ObjectAnimator.ofFloat(childAt, "translationY", fArr));
                            }
                        } else {
                            childAt.setTranslationX(iDp4);
                            childAt.setTranslationY(iDp2);
                        }
                    }
                    if (childAt != this.removingSpan) {
                        measuredWidth += childAt.getMeasuredWidth() + AndroidUtilities.dp(9.0f);
                    }
                    measuredWidth2 += childAt.getMeasuredWidth() + AndroidUtilities.dp(9.0f);
                }
                i4++;
                f3 = 32.0f;
            }
            if (AndroidUtilities.isTablet()) {
                iMin = AndroidUtilities.dp(366.0f) / 3;
            } else {
                Point point = AndroidUtilities.displaySize;
                iMin = (Math.min(point.x, point.y) - AndroidUtilities.dp(164.0f)) / 3;
            }
            if (iDp - measuredWidth < iMin) {
                iDp2 += AndroidUtilities.dp(44.0f);
                measuredWidth = 0;
            }
            if (iDp - measuredWidth2 < iMin) {
                iDp3 += AndroidUtilities.dp(44.0f);
            }
            TelegaInviteContactsFragment.this.editText.measure(View.MeasureSpec.makeMeasureSpec(iDp - measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(32.0f), TLObject.FLAG_30));
            if (!this.animationStarted) {
                int iDp5 = iDp3 + AndroidUtilities.dp(44.0f);
                int iDp6 = measuredWidth + AndroidUtilities.dp(16.0f);
                TelegaInviteContactsFragment telegaInviteContactsFragment = TelegaInviteContactsFragment.this;
                telegaInviteContactsFragment.fieldY = iDp2;
                if (this.currentAnimation != null) {
                    int iDp7 = iDp2 + AndroidUtilities.dp(44.0f);
                    TelegaInviteContactsFragment telegaInviteContactsFragment2 = TelegaInviteContactsFragment.this;
                    if (telegaInviteContactsFragment2.containerHeight != iDp7) {
                        this.animators.add(ObjectAnimator.ofInt(telegaInviteContactsFragment2, "containerHeight", iDp7));
                    }
                    float f6 = iDp6;
                    if (TelegaInviteContactsFragment.this.editText.getTranslationX() != f6) {
                        this.animators.add(ObjectAnimator.ofFloat(TelegaInviteContactsFragment.this.editText, "translationX", f6));
                    }
                    float translationY = TelegaInviteContactsFragment.this.editText.getTranslationY();
                    TelegaInviteContactsFragment telegaInviteContactsFragment3 = TelegaInviteContactsFragment.this;
                    float f7 = telegaInviteContactsFragment3.fieldY;
                    if (translationY != f7) {
                        z = false;
                        this.animators.add(ObjectAnimator.ofFloat(telegaInviteContactsFragment3.editText, "translationY", f7));
                    } else {
                        z = false;
                    }
                    TelegaInviteContactsFragment.this.editText.setAllowDrawCursor(z);
                    this.currentAnimation.playTogether(this.animators);
                    this.currentAnimation.start();
                    this.animationStarted = true;
                } else {
                    telegaInviteContactsFragment.containerHeight = iDp5;
                    telegaInviteContactsFragment.editText.setTranslationX(iDp6);
                    TelegaInviteContactsFragment.this.editText.setTranslationY(r1.fieldY);
                }
            } else if (this.currentAnimation != null) {
                TelegaInviteContactsFragment telegaInviteContactsFragment4 = TelegaInviteContactsFragment.this;
                if (!telegaInviteContactsFragment4.ignoreScrollEvent && this.removingSpan == null) {
                    EditTextBoldCursor editTextBoldCursor = telegaInviteContactsFragment4.editText;
                    editTextBoldCursor.bringPointIntoView(editTextBoldCursor.getSelectionStart());
                }
            }
            setMeasuredDimension(size, TelegaInviteContactsFragment.this.containerHeight);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
            }
        }

        public void addSpan(GroupCreateSpan groupCreateSpan) {
            TelegaInviteContactsFragment.this.allSpans.add(groupCreateSpan);
            TelegaInviteContactsFragment.this.selectedContacts.put(String.valueOf(((TLRPC.User) groupCreateSpan.getObject()).id), groupCreateSpan);
            EditTextBoldCursor editTextBoldCursor = TelegaInviteContactsFragment.this.editText;
            editTextBoldCursor.setHintVisible(false, TextUtils.isEmpty(editTextBoldCursor.getText()));
            AnimatorSet animatorSet = this.currentAnimation;
            if (animatorSet != null) {
                animatorSet.setupEndValues();
                this.currentAnimation.cancel();
            }
            this.animationStarted = false;
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.currentAnimation = animatorSet2;
            animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.SpansContainer.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    SpansContainer spansContainer = SpansContainer.this;
                    spansContainer.addingSpan = null;
                    spansContainer.currentAnimation = null;
                    spansContainer.animationStarted = false;
                    TelegaInviteContactsFragment.this.editText.setAllowDrawCursor(true);
                }
            });
            this.currentAnimation.setDuration(150L);
            this.addingSpan = groupCreateSpan;
            this.animators.clear();
            this.animators.add(ObjectAnimator.ofFloat(this.addingSpan, "scaleX", 0.01f, 1.0f));
            this.animators.add(ObjectAnimator.ofFloat(this.addingSpan, "scaleY", 0.01f, 1.0f));
            this.animators.add(ObjectAnimator.ofFloat(this.addingSpan, "alpha", 0.0f, 1.0f));
            addView(groupCreateSpan);
        }

        public void removeSpan(final GroupCreateSpan groupCreateSpan) {
            TelegaInviteContactsFragment.this.ignoreScrollEvent = true;
            TelegaInviteContactsFragment.this.selectedContacts.remove(String.valueOf(((TLRPC.User) groupCreateSpan.getObject()).id));
            TelegaInviteContactsFragment.this.allSpans.remove(groupCreateSpan);
            groupCreateSpan.setOnClickListener(null);
            AnimatorSet animatorSet = this.currentAnimation;
            if (animatorSet != null && animatorSet.isRunning()) {
                this.currentAnimation.setupEndValues();
                this.currentAnimation.cancel();
            }
            this.animationStarted = false;
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.currentAnimation = animatorSet2;
            animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.SpansContainer.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    SpansContainer.this.removeView(groupCreateSpan);
                    SpansContainer spansContainer = SpansContainer.this;
                    spansContainer.removingSpan = null;
                    spansContainer.currentAnimation = null;
                    spansContainer.animationStarted = false;
                    TelegaInviteContactsFragment.this.editText.setAllowDrawCursor(true);
                    if (TelegaInviteContactsFragment.this.allSpans.isEmpty()) {
                        TelegaInviteContactsFragment.this.editText.setHintVisible(true, true);
                    }
                }
            });
            this.currentAnimation.setDuration(150L);
            this.removingSpan = groupCreateSpan;
            this.animators.clear();
            this.animators.add(ObjectAnimator.ofFloat(this.removingSpan, "scaleX", 1.0f, 0.01f));
            this.animators.add(ObjectAnimator.ofFloat(this.removingSpan, "scaleY", 1.0f, 0.01f));
            this.animators.add(ObjectAnimator.ofFloat(this.removingSpan, "alpha", 1.0f, 0.0f));
            requestLayout();
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public boolean onFragmentCreate() {
        NotificationCenter.getInstance(this.currentAccount).addObserver(this, NotificationCenter.contactsImported);
        NotificationCenter.getInstance(this.currentAccount).addObserver(this, NotificationCenter.contactsDidLoad);
        fetchContacts();
        if (!UserConfig.getInstance(this.currentAccount).contactsReimported) {
            ContactsController.getInstance(this.currentAccount).forceImportContacts();
            UserConfig.getInstance(this.currentAccount).contactsReimported = true;
            UserConfig.getInstance(this.currentAccount).saveConfig(false);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        NotificationCenter.getInstance(this.currentAccount).removeObserver(this, NotificationCenter.contactsImported);
        NotificationCenter.getInstance(this.currentAccount).removeObserver(this, NotificationCenter.contactsDidLoad);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        GroupCreateSpan groupCreateSpan = (GroupCreateSpan) view;
        if (groupCreateSpan.isDeleting()) {
            this.currentDeletingSpan = null;
            this.spansContainer.removeSpan(groupCreateSpan);
            updateHint();
            checkVisibleRows();
            return;
        }
        GroupCreateSpan groupCreateSpan2 = this.currentDeletingSpan;
        if (groupCreateSpan2 != null) {
            groupCreateSpan2.cancelDeleteAnimation();
        }
        this.currentDeletingSpan = groupCreateSpan;
        groupCreateSpan.startDeleteAnimation();
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public View createView(final Context context) {
        this.searching = false;
        this.searchWas = false;
        this.allSpans.clear();
        this.selectedContacts.clear();
        this.currentDeletingSpan = null;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        ActionBar actionBar = this.actionBar;
        int i = R.string.InviteToTelega;
        actionBar.setTitle(LocaleController.getString(i));
        this.actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.1
            @Override // org.telegram.ui.ActionBar.ActionBar.ActionBarMenuOnItemClick
            public void onItemClick(int i2) {
                if (i2 == -1) {
                    HashMap map = new HashMap();
                    map.put("source", Tracker.InviteAnalyticsConstants.SOURCE_CONTACTS_SCREEN);
                    Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_FLOW_CANCELLED, map);
                    TelegaInviteContactsFragment.this.lambda$onBackPressed$342();
                }
            }
        });
        ViewGroup viewGroup = new ViewGroup(context) { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.2
            @Override // android.view.View
            protected void onMeasure(int i2, int i3) {
                int iDp;
                int measuredHeight;
                int size = View.MeasureSpec.getSize(i2);
                int size2 = View.MeasureSpec.getSize(i3);
                setMeasuredDimension(size, size2);
                if (AndroidUtilities.isTablet() || size2 > size) {
                    iDp = AndroidUtilities.dp(144.0f);
                } else {
                    iDp = AndroidUtilities.dp(56.0f);
                }
                TelegaInviteContactsFragment.this.infoTextView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(iDp, Integer.MIN_VALUE));
                TelegaInviteContactsFragment.this.counterView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(48.0f), TLObject.FLAG_30));
                if (TelegaInviteContactsFragment.this.infoTextView.getVisibility() == 0) {
                    measuredHeight = TelegaInviteContactsFragment.this.infoTextView.getMeasuredHeight();
                } else {
                    measuredHeight = TelegaInviteContactsFragment.this.counterView.getMeasuredHeight();
                }
                TelegaInviteContactsFragment.this.scrollView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(iDp, Integer.MIN_VALUE));
                TelegaInviteContactsFragment.this.listView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - TelegaInviteContactsFragment.this.scrollView.getMeasuredHeight()) - measuredHeight, TLObject.FLAG_30));
                TelegaInviteContactsFragment.this.emptyView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((size2 - TelegaInviteContactsFragment.this.scrollView.getMeasuredHeight()) - measuredHeight, TLObject.FLAG_30));
            }

            @Override // android.view.ViewGroup, android.view.View
            protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
                ScrollView scrollView = TelegaInviteContactsFragment.this.scrollView;
                scrollView.layout(0, 0, scrollView.getMeasuredWidth(), TelegaInviteContactsFragment.this.scrollView.getMeasuredHeight());
                TelegaInviteContactsFragment telegaInviteContactsFragment = TelegaInviteContactsFragment.this;
                telegaInviteContactsFragment.listView.layout(0, telegaInviteContactsFragment.scrollView.getMeasuredHeight(), TelegaInviteContactsFragment.this.listView.getMeasuredWidth(), TelegaInviteContactsFragment.this.scrollView.getMeasuredHeight() + TelegaInviteContactsFragment.this.listView.getMeasuredHeight());
                TelegaInviteContactsFragment telegaInviteContactsFragment2 = TelegaInviteContactsFragment.this;
                telegaInviteContactsFragment2.emptyView.layout(0, telegaInviteContactsFragment2.scrollView.getMeasuredHeight() + (TelegaInviteContactsFragment.this.searching ? 0 : AndroidUtilities.dp(72.0f)), TelegaInviteContactsFragment.this.emptyView.getMeasuredWidth(), TelegaInviteContactsFragment.this.scrollView.getMeasuredHeight() + TelegaInviteContactsFragment.this.emptyView.getMeasuredHeight());
                int i6 = i5 - i3;
                int measuredHeight = i6 - TelegaInviteContactsFragment.this.infoTextView.getMeasuredHeight();
                TextView textView = TelegaInviteContactsFragment.this.infoTextView;
                textView.layout(0, measuredHeight, textView.getMeasuredWidth(), TelegaInviteContactsFragment.this.infoTextView.getMeasuredHeight() + measuredHeight);
                int measuredHeight2 = i6 - TelegaInviteContactsFragment.this.counterView.getMeasuredHeight();
                FrameLayout frameLayout = TelegaInviteContactsFragment.this.counterView;
                frameLayout.layout(0, measuredHeight2, frameLayout.getMeasuredWidth(), TelegaInviteContactsFragment.this.counterView.getMeasuredHeight() + measuredHeight2);
            }

            @Override // android.view.ViewGroup
            protected boolean drawChild(Canvas canvas, View view, long j) {
                boolean zDrawChild = super.drawChild(canvas, view, j);
                TelegaInviteContactsFragment telegaInviteContactsFragment = TelegaInviteContactsFragment.this;
                if (view == telegaInviteContactsFragment.listView || view == telegaInviteContactsFragment.emptyView) {
                    ((BaseFragment) telegaInviteContactsFragment).parentLayout.drawHeaderShadow(canvas, TelegaInviteContactsFragment.this.scrollView.getMeasuredHeight());
                }
                return zDrawChild;
            }
        };
        this.fragmentView = viewGroup;
        ScrollView scrollView = new ScrollView(context) { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.3
            @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
            public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
                TelegaInviteContactsFragment telegaInviteContactsFragment = TelegaInviteContactsFragment.this;
                if (telegaInviteContactsFragment.ignoreScrollEvent) {
                    telegaInviteContactsFragment.ignoreScrollEvent = false;
                    return false;
                }
                rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
                rect.top += TelegaInviteContactsFragment.this.fieldY + AndroidUtilities.dp(20.0f);
                rect.bottom += TelegaInviteContactsFragment.this.fieldY + AndroidUtilities.dp(50.0f);
                return super.requestChildRectangleOnScreen(view, rect, z);
            }
        };
        this.scrollView = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        AndroidUtilities.setScrollViewEdgeEffectColor(this.scrollView, Theme.getColor(Theme.key_windowBackgroundWhite));
        viewGroup.addView(this.scrollView);
        SpansContainer spansContainer = new SpansContainer(context);
        this.spansContainer = spansContainer;
        this.scrollView.addView(spansContainer, LayoutHelper.createFrame(-1, -2.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context) { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.4
            @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                GroupCreateSpan groupCreateSpan = TelegaInviteContactsFragment.this.currentDeletingSpan;
                if (groupCreateSpan != null) {
                    groupCreateSpan.cancelDeleteAnimation();
                    TelegaInviteContactsFragment.this.currentDeletingSpan = null;
                }
                if (motionEvent.getAction() == 0 && !AndroidUtilities.showKeyboard(this)) {
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            }
        };
        this.editText = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        this.editText.setHintColor(Theme.getColor(Theme.key_groupcreate_hintText));
        this.editText.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        this.editText.setCursorColor(Theme.getColor(Theme.key_groupcreate_cursor));
        this.editText.setCursorWidth(1.5f);
        this.editText.setInputType(655536);
        this.editText.setSingleLine(true);
        this.editText.setBackgroundDrawable(null);
        this.editText.setVerticalScrollBarEnabled(false);
        this.editText.setHorizontalScrollBarEnabled(false);
        this.editText.setTextIsSelectable(false);
        this.editText.setPadding(0, 0, 0, 0);
        this.editText.setImeOptions(268435462);
        this.editText.setGravity((LocaleController.isRTL ? 5 : 3) | 16);
        this.spansContainer.addView(this.editText);
        this.editText.setHintText(LocaleController.getString(R.string.SearchFriends));
        this.editText.setCustomSelectionActionModeCallback(new ActionMode.Callback(this) { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.5
            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode actionMode) {
            }

            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }
        });
        this.editText.setOnKeyListener(new View.OnKeyListener() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.6
            private boolean wasEmpty;

            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i2, KeyEvent keyEvent) {
                if (keyEvent.getAction() == 0) {
                    this.wasEmpty = TelegaInviteContactsFragment.this.editText.length() == 0;
                } else if (keyEvent.getAction() == 1 && this.wasEmpty && !TelegaInviteContactsFragment.this.allSpans.isEmpty()) {
                    TelegaInviteContactsFragment telegaInviteContactsFragment = TelegaInviteContactsFragment.this;
                    SpansContainer spansContainer2 = telegaInviteContactsFragment.spansContainer;
                    ArrayList arrayList = telegaInviteContactsFragment.allSpans;
                    spansContainer2.removeSpan((GroupCreateSpan) arrayList.get(arrayList.size() - 1));
                    TelegaInviteContactsFragment.this.updateHint();
                    TelegaInviteContactsFragment.this.checkVisibleRows();
                    return true;
                }
                return false;
            }
        });
        this.editText.addTextChangedListener(new TextWatcher() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.7
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (TelegaInviteContactsFragment.this.editText.length() != 0) {
                    TelegaInviteContactsFragment telegaInviteContactsFragment = TelegaInviteContactsFragment.this;
                    telegaInviteContactsFragment.searching = true;
                    telegaInviteContactsFragment.searchWas = true;
                    telegaInviteContactsFragment.adapter.setSearching(true);
                    TelegaInviteContactsFragment telegaInviteContactsFragment2 = TelegaInviteContactsFragment.this;
                    telegaInviteContactsFragment2.adapter.searchDialogs(telegaInviteContactsFragment2.editText.getText().toString());
                    TelegaInviteContactsFragment.this.listView.setFastScrollVisible(false);
                    TelegaInviteContactsFragment.this.listView.setVerticalScrollBarEnabled(true);
                    TelegaInviteContactsFragment.this.emptyView.showProgress(true);
                    TelegaInviteContactsFragment.this.emptyView.setStickerType(1);
                    TelegaInviteContactsFragment.this.emptyView.title.setText(LocaleController.getString(R.string.NoResult));
                    TelegaInviteContactsFragment.this.emptyView.subtitle.setText(LocaleController.getString(R.string.SearchEmptyViewFilteredSubtitle2));
                    return;
                }
                TelegaInviteContactsFragment.this.closeSearch();
            }
        });
        FlickerLoadingView flickerLoadingView = new FlickerLoadingView(context);
        flickerLoadingView.setViewType(6);
        flickerLoadingView.showDate(false);
        StickerEmptyView stickerEmptyView = new StickerEmptyView(context, flickerLoadingView, 0);
        this.emptyView = stickerEmptyView;
        stickerEmptyView.addView(flickerLoadingView, 0);
        this.emptyView.setAnimateLayoutChange(true);
        this.emptyView.title.setText(LocaleController.getString(R.string.NoContacts));
        this.emptyView.subtitle.setText("");
        this.emptyView.showProgress(ContactsController.getInstance(this.currentAccount).isLoadingContacts());
        viewGroup.addView(this.emptyView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 1, false);
        this.adapter = new InviteAdapter(context) { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.8
            @Override // ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.InviteAdapter
            protected void onSearchFinished() {
                TelegaInviteContactsFragment.this.emptyView.showProgress(false);
            }
        };
        RecyclerListView recyclerListView = new RecyclerListView(context) { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.9
            @Override // android.view.View
            public void setPadding(int i2, int i3, int i4, int i5) {
                super.setPadding(i2, i3, i4, i5);
                StickerEmptyView stickerEmptyView2 = TelegaInviteContactsFragment.this.emptyView;
                if (stickerEmptyView2 != null) {
                    stickerEmptyView2.setPadding(i2, i3, i4, i5);
                }
            }
        };
        this.listView = recyclerListView;
        recyclerListView.setEmptyView(this.emptyView);
        this.listView.setAdapter(this.adapter);
        this.listView.setLayoutManager(linearLayoutManager);
        this.listView.setVerticalScrollBarEnabled(true);
        this.listView.setVerticalScrollbarPosition(LocaleController.isRTL ? 1 : 2);
        RecyclerListView recyclerListView2 = this.listView;
        GroupCreateDividerItemDecoration groupCreateDividerItemDecoration = new GroupCreateDividerItemDecoration();
        this.decoration = groupCreateDividerItemDecoration;
        recyclerListView2.addItemDecoration(groupCreateDividerItemDecoration);
        viewGroup.addView(this.listView);
        this.listView.setOnItemClickListener(new RecyclerListView.OnItemClickListener() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment$$ExternalSyntheticLambda2
            @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListener
            public final void onItemClick(View view, int i2) {
                this.f$0.lambda$createView$0(view, i2);
            }
        });
        this.listView.setOnScrollListener(new RecyclerView.OnScrollListener() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.10
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                if (i2 == 1) {
                    AndroidUtilities.hideKeyboard(TelegaInviteContactsFragment.this.editText);
                }
            }
        });
        TextView textView = new TextView(context);
        this.infoTextView = textView;
        int i2 = Theme.key_contacts_inviteBackground;
        textView.setBackgroundColor(Theme.getColor(i2));
        TextView textView2 = this.infoTextView;
        int i3 = Theme.key_contacts_inviteText;
        textView2.setTextColor(Theme.getColor(i3));
        this.infoTextView.setGravity(17);
        this.infoTextView.setText(LocaleController.getString(R.string.TelegaInviteFriendsHelp));
        this.infoTextView.setTextSize(1, 13.0f);
        this.infoTextView.setTypeface(AndroidUtilities.bold());
        this.infoTextView.setPadding(AndroidUtilities.dp(17.0f), AndroidUtilities.dp(9.0f), AndroidUtilities.dp(17.0f), AndroidUtilities.dp(9.0f));
        viewGroup.addView(this.infoTextView, LayoutHelper.createFrame(-1, -2, 83));
        FrameLayout frameLayout = new FrameLayout(context);
        this.counterView = frameLayout;
        frameLayout.setBackgroundColor(Theme.getColor(i2));
        this.counterView.setVisibility(4);
        viewGroup.addView(this.counterView, LayoutHelper.createFrame(-1, 48, 83));
        this.counterView.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$createView$1(context, view);
            }
        });
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        this.counterView.addView(linearLayout, LayoutHelper.createFrame(-2, -1, 17));
        TextView textView3 = new TextView(context);
        this.counterTextView = textView3;
        textView3.setTypeface(AndroidUtilities.bold());
        this.counterTextView.setTextSize(1, 14.0f);
        this.counterTextView.setTextColor(Theme.getColor(i2));
        this.counterTextView.setGravity(17);
        this.counterTextView.setBackgroundDrawable(Theme.createRoundRectDrawable(AndroidUtilities.dp(10.0f), Theme.getColor(i3)));
        this.counterTextView.setMinWidth(AndroidUtilities.dp(20.0f));
        this.counterTextView.setPadding(AndroidUtilities.dp(6.0f), 0, AndroidUtilities.dp(6.0f), AndroidUtilities.dp(1.0f));
        linearLayout.addView(this.counterTextView, LayoutHelper.createLinear(-2, 20, 16, 0, 0, 10, 0));
        TextView textView4 = new TextView(context);
        this.textView = textView4;
        textView4.setTextSize(1, 14.0f);
        this.textView.setTextColor(Theme.getColor(i3));
        this.textView.setGravity(17);
        this.textView.setCompoundDrawablePadding(AndroidUtilities.dp(8.0f));
        this.textView.setText(LocaleController.getString(i).toUpperCase());
        this.textView.setTypeface(AndroidUtilities.bold());
        linearLayout.addView(this.textView, LayoutHelper.createLinear(-2, -2, 16));
        updateHint();
        this.adapter.notifyDataSetChanged();
        return this.fragmentView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createView$0(View view, int i) {
        if (i == 0 && !this.searching) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String str = getContext().getString(R.string.InviteMessage) + " " + getContext().getString(R.string.InviteLinkUrl, DahlSettings.getProfile(getUserConfig().clientUserId).getUuid());
                intent.putExtra("android.intent.extra.TEXT", str);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, str), 500);
                return;
            } catch (Exception e) {
                FileLog.e(e);
                return;
            }
        }
        if (view instanceof UserCell) {
            UserCell userCell = (UserCell) view;
            TLRPC.User user = (TLRPC.User) userCell.getCurrentObject();
            if (user == null) {
                return;
            }
            boolean zContainsKey = this.selectedContacts.containsKey(String.valueOf(user.id));
            if (zContainsKey) {
                this.spansContainer.removeSpan(this.selectedContacts.get(String.valueOf(user.id)));
            } else {
                GroupCreateSpan groupCreateSpan = new GroupCreateSpan(this.editText.getContext(), user);
                this.spansContainer.addSpan(groupCreateSpan);
                groupCreateSpan.setOnClickListener(this);
            }
            updateHint();
            if (this.searching || this.searchWas) {
                AndroidUtilities.showKeyboard(this.editText);
            } else {
                userCell.setChecked(!zContainsKey, true);
            }
            if (this.editText.length() > 0) {
                this.editText.setText((CharSequence) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createView$1(Context context, View view) {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.allSpans.size(); i++) {
                TLRPC.User user = (TLRPC.User) this.allSpans.get(i).getObject();
                arrayList.add(Long.valueOf(user.id));
                AccountInstance.getInstance(this.currentAccount).getSendMessagesHelper().sendMessage(SendMessagesHelper.SendMessageParams.of(getContext().getString(R.string.InviteMessage) + " " + getContext().getString(R.string.InviteLinkUrl, DahlSettings.getProfile(getUserConfig().clientUserId).getUuid()), user.id));
            }
            BulletinFactory.of(this).createInviteSentBulletin(context, this, getLayoutContainer(), arrayList.size(), ((Long) arrayList.get(0)).longValue(), 1, Theme.getColor(Theme.key_undo_background), Theme.getColor(Theme.key_undo_infoColor), 1500).hideAfterBottomSheet(false).ignoreDetach().setOnHideListener(new Runnable() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onBackPressed$342();
                }
            }).show();
            HashMap map = new HashMap();
            map.put("source", Tracker.InviteAnalyticsConstants.SOURCE_CONTACTS_SCREEN);
            map.put("count", String.valueOf(arrayList.size()));
            map.put("action_type", Tracker.InviteAnalyticsConstants.ACTION_TYPE_SEND);
            Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_ACTION_SUCCESS, map);
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onResume() {
        super.onResume();
        EditTextBoldCursor editTextBoldCursor = this.editText;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.requestFocus();
        }
    }

    @Override // org.telegram.messenger.NotificationCenter.NotificationCenterDelegate
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        InviteAdapter inviteAdapter;
        if (i == NotificationCenter.contactsImported) {
            fetchContacts();
        } else {
            if (i != NotificationCenter.contactsDidLoad || (inviteAdapter = this.adapter) == null) {
                return;
            }
            inviteAdapter.notifyDataSetChanged();
        }
    }

    @Keep
    public void setContainerHeight(int i) {
        this.containerHeight = i;
        SpansContainer spansContainer = this.spansContainer;
        if (spansContainer != null) {
            spansContainer.requestLayout();
        }
    }

    @Keep
    public int getContainerHeight() {
        return this.containerHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkVisibleRows() {
        int childCount = this.listView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.listView.getChildAt(i);
            if (childAt instanceof UserCell) {
                UserCell userCell = (UserCell) childAt;
                TLRPC.User user = (TLRPC.User) userCell.getCurrentObject();
                if (user != null) {
                    userCell.setChecked(this.selectedContacts.containsKey(String.valueOf(user.id)), true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHint() {
        if (this.selectedContacts.isEmpty()) {
            this.infoTextView.setVisibility(0);
            this.counterView.setVisibility(4);
        } else {
            this.infoTextView.setVisibility(4);
            this.counterView.setVisibility(0);
            this.counterTextView.setText(String.format("%d", Integer.valueOf(this.selectedContacts.size())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeSearch() {
        this.searching = false;
        this.searchWas = false;
        this.adapter.setSearching(false);
        this.adapter.searchDialogs(null);
        this.listView.setFastScrollVisible(true);
        this.listView.setVerticalScrollBarEnabled(false);
        this.emptyView.showProgress(false);
        this.emptyView.setStickerType(0);
        this.emptyView.title.setText(LocaleController.getString(R.string.NoContacts));
        this.emptyView.subtitle.setText("");
    }

    private void fetchContacts() {
        this.phoneBookContacts = DahlUtils.mapTLContactToUser(ContactsController.getInstance(this.currentAccount).contacts, this.currentAccount);
        StickerEmptyView stickerEmptyView = this.emptyView;
        if (stickerEmptyView != null) {
            stickerEmptyView.showProgress(false);
        }
        InviteAdapter inviteAdapter = this.adapter;
        if (inviteAdapter != null) {
            inviteAdapter.notifyDataSetChanged();
        }
    }

    public class InviteAdapter extends RecyclerListView.SelectionAdapter {
        private final Context context;
        private ArrayList<TLRPC.User> searchResult = new ArrayList<>();
        private ArrayList<CharSequence> searchResultNames = new ArrayList<>();
        private Timer searchTimer;
        private boolean searching;

        @Override // org.telegram.ui.Components.RecyclerListView.SelectionAdapter
        public boolean isEnabled(RecyclerView.ViewHolder viewHolder) {
            return true;
        }

        protected void onSearchFinished() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        }

        public InviteAdapter(Context context) {
            this.context = context;
        }

        public void setSearching(boolean z) {
            if (this.searching == z) {
                return;
            }
            this.searching = z;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.searching) {
                return this.searchResult.size();
            }
            return TelegaInviteContactsFragment.this.phoneBookContacts.size() + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View userCell;
            if (i == 1) {
                InviteTextCell inviteTextCell = new InviteTextCell(this.context);
                inviteTextCell.setTextAndIcon(LocaleController.getString(R.string.ShareTelega), R.drawable.share);
                userCell = inviteTextCell;
            } else {
                userCell = new UserCell(this.context, 8, 1, false);
            }
            return new RecyclerListView.Holder(userCell);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            TLRPC.User user;
            if (viewHolder.getItemViewType() != 0) {
                return;
            }
            UserCell userCell = (UserCell) viewHolder.itemView;
            if (this.searching) {
                user = this.searchResult.get(i);
                this.searchResultNames.get(i);
            } else {
                user = (TLRPC.User) TelegaInviteContactsFragment.this.phoneBookContacts.get(i - 1);
            }
            userCell.setData(user, ContactsController.formatName(user), null, 0);
            userCell.setChecked(TelegaInviteContactsFragment.this.selectedContacts.containsKey(String.valueOf(user.id)), false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return (this.searching || i != 0) ? 0 : 1;
        }

        public void searchDialogs(String str) {
            try {
                Timer timer = this.searchTimer;
                if (timer != null) {
                    timer.cancel();
                }
            } catch (Exception e) {
                FileLog.e(e);
            }
            if (str == null) {
                this.searchResult.clear();
                this.searchResultNames.clear();
                notifyDataSetChanged();
            } else {
                Timer timer2 = new Timer();
                this.searchTimer = timer2;
                timer2.schedule(new AnonymousClass1(str), 200L, 300L);
            }
        }

        /* JADX INFO: renamed from: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment$InviteAdapter$1, reason: invalid class name */
        class AnonymousClass1 extends TimerTask {
            final /* synthetic */ String val$query;

            AnonymousClass1(String str) {
                this.val$query = str;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    InviteAdapter.this.searchTimer.cancel();
                    InviteAdapter.this.searchTimer = null;
                } catch (Exception e) {
                    FileLog.e(e);
                }
                final String str = this.val$query;
                AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment$InviteAdapter$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$run$1(str);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$run$1(final String str) {
                Utilities.searchQueue.postRunnable(new Runnable() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment$InviteAdapter$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$run$0(str);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00da A[LOOP:1: B:25:0x008a->B:38:0x00da, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00cb A[SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* synthetic */ void lambda$run$0(java.lang.String r17) {
                /*
                    Method dump skipped, instruction units count: 233
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment.InviteAdapter.AnonymousClass1.lambda$run$0(java.lang.String):void");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateSearchResults(final ArrayList<TLRPC.User> arrayList, final ArrayList<CharSequence> arrayList2) {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment$InviteAdapter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$updateSearchResults$0(arrayList, arrayList2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$updateSearchResults$0(ArrayList arrayList, ArrayList arrayList2) {
            if (this.searching) {
                this.searchResult = arrayList;
                this.searchResultNames = arrayList2;
                notifyDataSetChanged();
                onSearchFinished();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void notifyDataSetChanged() {
            super.notifyDataSetChanged();
            int itemCount = getItemCount();
            if (!this.searching) {
                TelegaInviteContactsFragment.this.emptyView.setVisibility(itemCount == 1 ? 0 : 4);
            }
            TelegaInviteContactsFragment.this.decoration.setSingle(itemCount == 1);
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public ArrayList<ThemeDescription> getThemeDescriptions() {
        ArrayList<ThemeDescription> arrayList = new ArrayList<>();
        ThemeDescription.ThemeDescriptionDelegate themeDescriptionDelegate = new ThemeDescription.ThemeDescriptionDelegate() { // from class: ru.dahl.messenger.ui.invite.TelegaInviteContactsFragment$$ExternalSyntheticLambda1
            @Override // org.telegram.ui.ActionBar.ThemeDescription.ThemeDescriptionDelegate
            public final void didSetColor() {
                this.f$0.lambda$getThemeDescriptions$2();
            }
        };
        View view = this.fragmentView;
        int i = ThemeDescription.FLAG_BACKGROUND;
        int i2 = Theme.key_windowBackgroundWhite;
        arrayList.add(new ThemeDescription(view, i, null, null, null, null, i2));
        ActionBar actionBar = this.actionBar;
        int i3 = ThemeDescription.FLAG_BACKGROUND;
        int i4 = Theme.key_actionBarDefault;
        arrayList.add(new ThemeDescription(actionBar, i3, null, null, null, null, i4));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_LISTGLOWCOLOR, null, null, null, null, i4));
        arrayList.add(new ThemeDescription(this.actionBar, ThemeDescription.FLAG_AB_ITEMSCOLOR, null, null, null, null, Theme.key_actionBarDefaultIcon));
        arrayList.add(new ThemeDescription(this.actionBar, ThemeDescription.FLAG_AB_TITLECOLOR, null, null, null, null, Theme.key_actionBarDefaultTitle));
        arrayList.add(new ThemeDescription(this.actionBar, ThemeDescription.FLAG_AB_SELECTORCOLOR, null, null, null, null, Theme.key_actionBarDefaultSelector));
        arrayList.add(new ThemeDescription(this.scrollView, ThemeDescription.FLAG_LISTGLOWCOLOR, null, null, null, null, i2));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_SELECTOR, null, null, null, null, Theme.key_listSelector));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_FASTSCROLL, null, null, null, null, Theme.key_fastScrollActive));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_FASTSCROLL, null, null, null, null, Theme.key_fastScrollInactive));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_FASTSCROLL, null, null, null, null, Theme.key_fastScrollText));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{View.class}, Theme.dividerPaint, null, null, Theme.key_divider));
        EditTextBoldCursor editTextBoldCursor = this.editText;
        int i5 = ThemeDescription.FLAG_TEXTCOLOR;
        int i6 = Theme.key_windowBackgroundWhiteBlackText;
        arrayList.add(new ThemeDescription(editTextBoldCursor, i5, null, null, null, null, i6));
        arrayList.add(new ThemeDescription(this.editText, ThemeDescription.FLAG_HINTTEXTCOLOR, null, null, null, null, Theme.key_groupcreate_hintText));
        arrayList.add(new ThemeDescription(this.editText, ThemeDescription.FLAG_CURSORCOLOR, null, null, null, null, Theme.key_groupcreate_cursor));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_CELLBACKGROUNDCOLOR, new Class[]{GroupCreateSectionCell.class}, null, null, null, Theme.key_graySection));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{GroupCreateSectionCell.class}, new String[]{"drawable"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_groupcreate_sectionShadow));
        int i7 = Theme.key_groupcreate_sectionText;
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_TEXTCOLOR, new Class[]{GroupCreateSectionCell.class}, new String[]{"textView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, i7));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_TEXTCOLOR, new Class[]{UserCell.class}, new String[]{"textView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, i7));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_TEXTCOLOR, new Class[]{UserCell.class}, new String[]{"nameTextView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, i6));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_TEXTCOLOR, new Class[]{UserCell.class}, new String[]{"checkBox"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_checkbox));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_TEXTCOLOR, new Class[]{UserCell.class}, new String[]{"checkBox"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_checkboxCheck));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_TEXTCOLOR | ThemeDescription.FLAG_CHECKTAG, new Class[]{UserCell.class}, new String[]{"statusTextView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_windowBackgroundWhiteBlueText));
        arrayList.add(new ThemeDescription(this.listView, ThemeDescription.FLAG_TEXTCOLOR | ThemeDescription.FLAG_CHECKTAG, new Class[]{UserCell.class}, new String[]{"statusTextView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_windowBackgroundWhiteGrayText));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{UserCell.class}, null, Theme.avatarDrawables, null, Theme.key_avatar_text));
        arrayList.add(new ThemeDescription(null, 0, null, null, null, themeDescriptionDelegate, Theme.key_avatar_backgroundRed));
        arrayList.add(new ThemeDescription(null, 0, null, null, null, themeDescriptionDelegate, Theme.key_avatar_backgroundOrange));
        arrayList.add(new ThemeDescription(null, 0, null, null, null, themeDescriptionDelegate, Theme.key_avatar_backgroundViolet));
        arrayList.add(new ThemeDescription(null, 0, null, null, null, themeDescriptionDelegate, Theme.key_avatar_backgroundGreen));
        arrayList.add(new ThemeDescription(null, 0, null, null, null, themeDescriptionDelegate, Theme.key_avatar_backgroundCyan));
        int i8 = Theme.key_avatar_backgroundBlue;
        arrayList.add(new ThemeDescription(null, 0, null, null, null, themeDescriptionDelegate, i8));
        arrayList.add(new ThemeDescription(null, 0, null, null, null, themeDescriptionDelegate, Theme.key_avatar_backgroundPink));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{InviteTextCell.class}, new String[]{"textView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, i6));
        arrayList.add(new ThemeDescription(this.listView, 0, new Class[]{InviteTextCell.class}, new String[]{"imageView"}, (Paint[]) null, (Drawable[]) null, (ThemeDescription.ThemeDescriptionDelegate) null, Theme.key_windowBackgroundWhiteGrayIcon));
        arrayList.add(new ThemeDescription(this.spansContainer, 0, new Class[]{GroupCreateSpan.class}, null, null, null, Theme.key_groupcreate_spanBackground));
        arrayList.add(new ThemeDescription(this.spansContainer, 0, new Class[]{GroupCreateSpan.class}, null, null, null, Theme.key_groupcreate_spanText));
        arrayList.add(new ThemeDescription(this.spansContainer, 0, new Class[]{GroupCreateSpan.class}, null, null, null, Theme.key_groupcreate_spanDelete));
        arrayList.add(new ThemeDescription(this.spansContainer, 0, new Class[]{GroupCreateSpan.class}, null, null, null, i8));
        TextView textView = this.infoTextView;
        int i9 = ThemeDescription.FLAG_TEXTCOLOR;
        int i10 = Theme.key_contacts_inviteText;
        arrayList.add(new ThemeDescription(textView, i9, null, null, null, null, i10));
        TextView textView2 = this.infoTextView;
        int i11 = ThemeDescription.FLAG_BACKGROUND;
        int i12 = Theme.key_contacts_inviteBackground;
        arrayList.add(new ThemeDescription(textView2, i11, null, null, null, null, i12));
        arrayList.add(new ThemeDescription(this.counterView, ThemeDescription.FLAG_BACKGROUND, null, null, null, null, i12));
        arrayList.add(new ThemeDescription(this.counterTextView, ThemeDescription.FLAG_TEXTCOLOR, null, null, null, null, i12));
        arrayList.add(new ThemeDescription(this.textView, ThemeDescription.FLAG_TEXTCOLOR, null, null, null, null, i10));
        arrayList.add(new ThemeDescription(this.counterTextView, ThemeDescription.FLAG_BACKGROUNDFILTER, null, null, null, null, i10));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getThemeDescriptions$2() {
        RecyclerListView recyclerListView = this.listView;
        if (recyclerListView != null) {
            int childCount = recyclerListView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.listView.getChildAt(i);
                if (childAt instanceof UserCell) {
                    ((UserCell) childAt).update(0);
                }
            }
        }
    }
}
