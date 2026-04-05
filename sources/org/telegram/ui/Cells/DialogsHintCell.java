package org.telegram.ui.Cells;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.AvatarsImageView;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.BlurredFrameLayout;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.LinkSpanDrawable;

/* JADX INFO: loaded from: classes6.dex */
public class DialogsHintCell extends BlurredFrameLayout {
    private final AvatarsImageView avatarsImageView;
    public final ImageView chevronView;
    public final ImageView closeView;
    public LinearLayout contentView;
    private int height;
    public final ImageView iconView;
    public final BackupImageView imageView;
    public final LinkSpanDrawable.LinksTextView messageView;
    public LinearLayout parentView;
    private final boolean requireDivider;
    public boolean titleIsError;
    public final AnimatedEmojiSpan.TextViewEmojis titleView;

    public DialogsHintCell(Context context, ViewGroup viewGroup, boolean z) {
        super(context, viewGroup);
        this.requireDivider = z;
        setWillNotDraw(false);
        setPadding(AndroidUtilities.dp(9.0f), AndroidUtilities.dp(8.0f), AndroidUtilities.dp(9.0f), AndroidUtilities.dp(8.0f));
        AvatarsImageView avatarsImageView = new AvatarsImageView(context, false);
        this.avatarsImageView = avatarsImageView;
        avatarsImageView.setStepFactor(0.56790125f);
        avatarsImageView.setVisibility(8);
        avatarsImageView.setCount(0);
        BackupImageView backupImageView = new BackupImageView(context);
        this.imageView = backupImageView;
        backupImageView.setVisibility(8);
        ImageView imageView = new ImageView(context);
        this.iconView = imageView;
        imageView.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.contentView = linearLayout;
        linearLayout.setOrientation(1);
        this.contentView.setPadding(LocaleController.isRTL ? AndroidUtilities.dp(24.0f) : 0, 0, LocaleController.isRTL ? 0 : AndroidUtilities.dp(24.0f), 0);
        AnimatedEmojiSpan.TextViewEmojis textViewEmojis = new AnimatedEmojiSpan.TextViewEmojis(context);
        this.titleView = textViewEmojis;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textViewEmojis.setEllipsize(truncateAt);
        textViewEmojis.setTextSize(1, 16.0f);
        textViewEmojis.setTypeface(AndroidUtilities.bold());
        textViewEmojis.setSingleLine();
        this.contentView.addView(textViewEmojis, LayoutHelper.createLinear(-2, -2, 0.0f, (LocaleController.isRTL ? 5 : 3) | 48));
        LinkSpanDrawable.LinksTextView linksTextView = new LinkSpanDrawable.LinksTextView(context);
        this.messageView = linksTextView;
        linksTextView.setTextSize(1, 14.0f);
        linksTextView.setEllipsize(truncateAt);
        this.contentView.addView(linksTextView, LayoutHelper.createLinear(-1, -2, 0.0f, 48, AndroidUtilities.dp(0.0f), AndroidUtilities.dp(0.0f), AndroidUtilities.dp(4.0f), AndroidUtilities.dp(0.0f)));
        NotificationCenter.getGlobalInstance().listenGlobal(this, NotificationCenter.emojiLoaded, new Utilities.Callback() { // from class: org.telegram.ui.Cells.DialogsHintCell$$ExternalSyntheticLambda1
            @Override // org.telegram.messenger.Utilities.Callback
            public final void run(Object obj) {
                this.f$0.lambda$new$0((Object[]) obj);
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.parentView = linearLayout2;
        linearLayout2.setOrientation(0);
        if (LocaleController.isRTL) {
            this.parentView.addView(this.contentView, LayoutHelper.createFrame(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            this.parentView.addView(avatarsImageView, LayoutHelper.createFrame(0, -1.0f, 16, 2.0f, 0.0f, 8.0f, 0.0f));
            this.parentView.addView(backupImageView, LayoutHelper.createFrame(36, 36.0f, 21, 2.0f, 1.0f, 0.0f, 0.0f));
            this.parentView.addView(imageView, LayoutHelper.createFrame(48, 48.0f, 21, 0.0f, 1.0f, 0.0f, 0.0f));
        } else {
            this.parentView.addView(imageView, LayoutHelper.createFrame(48, 48.0f, 21, 0.0f, 1.0f, 0.0f, 0.0f));
            this.parentView.addView(backupImageView, LayoutHelper.createFrame(36, 36.0f, 19, 0.0f, 1.0f, 2.0f, 0.0f));
            this.parentView.addView(avatarsImageView, LayoutHelper.createFrame(0, -1.0f, 16, 0.0f, 0.0f, 2.0f, 0.0f));
            this.parentView.addView(this.contentView, LayoutHelper.createFrame(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(this.parentView, LayoutHelper.createFrame(-1, -1.0f));
        ImageView imageView2 = new ImageView(context);
        this.chevronView = imageView2;
        imageView2.setImageResource(R.drawable.arrow_newchat);
        addView(imageView2, LayoutHelper.createFrame(16, 16, (LocaleController.isRTL ? 3 : 5) | 16));
        ImageView imageView3 = new ImageView(context);
        this.closeView = imageView3;
        imageView3.setImageResource(R.drawable.msg_close);
        imageView3.setPadding(AndroidUtilities.dp(6.0f), AndroidUtilities.dp(6.0f), AndroidUtilities.dp(6.0f), AndroidUtilities.dp(6.0f));
        boolean z2 = LocaleController.isRTL;
        addView(imageView3, LayoutHelper.createFrame(-2, -2.0f, (z2 ? 3 : 5) | 16, z2 ? -8.0f : 0.0f, 0.0f, z2 ? 0.0f : -8.0f, 0.0f));
        imageView3.setVisibility(8);
        setClipToPadding(false);
        updateColors();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Object[] objArr) {
        AnimatedEmojiSpan.TextViewEmojis textViewEmojis = this.titleView;
        if (textViewEmojis != null) {
            textViewEmojis.invalidate();
        }
        LinkSpanDrawable.LinksTextView linksTextView = this.messageView;
        if (linksTextView != null) {
            linksTextView.invalidate();
        }
    }

    public void setCompact(boolean z, boolean z2) {
        if (!z2) {
            setPadding(AndroidUtilities.dp(12.0f), AndroidUtilities.dp(z ? 4.0f : 12.0f), AndroidUtilities.dp(12.0f), AndroidUtilities.dp(z ? 4.0f : 12.0f));
            requestLayout();
        } else {
            setPadding(AndroidUtilities.dp(0.0f), AndroidUtilities.dp(0.0f), AndroidUtilities.dp(0.0f), AndroidUtilities.dp(0.0f));
        }
    }

    public void updateColors() {
        this.titleView.setTextColor(Theme.getColor(this.titleIsError ? Theme.key_text_RedBold : Theme.key_windowBackgroundWhiteBlackText));
        LinkSpanDrawable.LinksTextView linksTextView = this.messageView;
        int i = Theme.key_windowBackgroundWhiteGrayText;
        linksTextView.setTextColor(Theme.getColor(i));
        this.messageView.setLinkTextColor(Theme.getColor(Theme.key_chat_messageLinkIn));
        ImageView imageView = this.chevronView;
        int color = Theme.getColor(i);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(color, mode);
        this.closeView.setColorFilter(Theme.getColor(i), mode);
        this.closeView.setBackground(Theme.AdaptiveRipple.filledCircle());
        setBackground(Theme.AdaptiveRipple.filledRect());
    }

    public void setAvatars(int i, ArrayList<TLRPC.User> arrayList) {
        int iMin = Math.min(3, arrayList == null ? 0 : arrayList.size());
        AvatarsImageView avatarsImageView = this.avatarsImageView;
        boolean z = iMin != avatarsImageView.avatarsDrawable.count;
        if (iMin <= 1) {
            avatarsImageView.setAvatarsTextSize(AndroidUtilities.dp(20.0f));
            this.avatarsImageView.setSize(AndroidUtilities.dp(32.0f));
        } else {
            avatarsImageView.setAvatarsTextSize(AndroidUtilities.dp(18.0f));
            this.avatarsImageView.setSize(AndroidUtilities.dp(27.0f));
        }
        this.avatarsImageView.setCount(iMin);
        this.avatarsImageView.setVisibility(iMin <= 0 ? 8 : 0);
        this.avatarsImageView.getLayoutParams().width = iMin <= 1 ? AndroidUtilities.dp(32.0f) : AndroidUtilities.dp(((iMin - 1) * 16) + 27);
        if (z) {
            this.parentView.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                this.avatarsImageView.setObject(i2, i, i2 >= arrayList.size() ? null : arrayList.get(i2));
                i2++;
            }
        }
        this.avatarsImageView.commitTransition(false);
    }

    public void clear() {
        setAvatars(UserConfig.selectedAccount, null);
        this.imageView.setVisibility(8);
        this.imageView.clearImage();
    }

    public void showImage() {
        this.imageView.setVisibility(0);
    }

    public void setText(CharSequence charSequence, CharSequence charSequence2) {
        setText(charSequence, charSequence2, true, false);
    }

    public void setText(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.titleIsError = z2;
        this.titleView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        this.titleView.setText(charSequence);
        this.titleView.setCompoundDrawables(null, null, null, null);
        this.messageView.setText(charSequence2);
        this.chevronView.setVisibility(z ? 0 : 8);
        this.closeView.setVisibility(8);
        int iDp = z ? AndroidUtilities.dp(24.0f) : 0;
        LinearLayout linearLayout = this.contentView;
        boolean z3 = LocaleController.isRTL;
        int i = z3 ? iDp : 0;
        if (z3) {
            iDp = 0;
        }
        linearLayout.setPadding(i, 0, iDp, 0);
        updateColors();
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.chevronView.setVisibility(4);
        this.closeView.setVisibility(0);
        this.closeView.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnClickListener(final View.OnClickListener onClickListener) {
        super.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.Cells.DialogsHintCell$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$setOnClickListener$1(onClickListener, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnClickListener$1(View.OnClickListener onClickListener, View view) {
        if (getAlpha() <= 0.5f || onClickListener == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.BlurredFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.requireDivider) {
            canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), Theme.dividerPaint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = AndroidUtilities.displaySize.x;
        }
        this.contentView.measure(View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.displaySize.y, Integer.MIN_VALUE));
        int measuredHeight = this.contentView.getMeasuredHeight() + getPaddingTop() + getPaddingBottom() + 1;
        this.height = measuredHeight;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
    }

    public int height() {
        if (getVisibility() != 0) {
            return 0;
        }
        if (this.height <= 0) {
            this.height = AndroidUtilities.dp(72.0f) + 1;
        }
        return this.height;
    }

    public void addToContentView(View view, ViewGroup.LayoutParams layoutParams) {
        this.contentView.addView(view, layoutParams);
    }
}
