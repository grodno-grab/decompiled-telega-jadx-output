package ru.dahl.messenger.ui.components;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.BaseCell;
import org.telegram.ui.Components.AvatarDrawable;
import org.telegram.ui.Components.ButtonBounce;

/* JADX INFO: compiled from: RecentChatsPanel.kt */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class RecentChatCell extends BaseCell {
    public static final Companion Companion = new Companion(null);
    private static final Paint counterPaintOutline;
    private static final TextPaint counterTextPaint;
    private final AvatarDrawable avatarDrawable;
    private final ImageReceiver avatarImage;
    private ButtonBounce buttonBounce;
    private StaticLayout countLayout;
    private float countLeft;
    private float countTop;
    private final RectF counterRect;
    private final int currentAccount;
    private final Delegate delegate;
    private TLRPC.Dialog dialog;
    private boolean isMuted;
    private Runnable longPressRunnable;
    private boolean pressed;
    private float startX;
    private float startY;

    /* JADX INFO: compiled from: RecentChatsPanel.kt */
    public interface Delegate {
        void openChat(long j);

        void showContextMenu(long j);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentChatCell(Context context, int i, Delegate delegate) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.currentAccount = i;
        this.delegate = delegate;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.avatarImage = imageReceiver;
        this.avatarDrawable = new AvatarDrawable();
        this.counterRect = new RectF();
        this.isMuted = true;
        imageReceiver.setAllowLoadingOnAttachedOnly(true);
        int iDp = AndroidUtilities.dp(32.0f);
        imageReceiver.setImageCoords(new RectF(AndroidUtilities.dp(12.0f), AndroidUtilities.dp(8.0f), r7 + iDp, r0 + iDp));
    }

    /* JADX INFO: compiled from: RecentChatsPanel.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(AndroidUtilities.dpf2(12.0f));
        textPaint.setTypeface(AndroidUtilities.bold());
        counterTextPaint = textPaint;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(AndroidUtilities.dp(1.5f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        counterPaintOutline = paint;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.avatarImage.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.avatarImage.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(AndroidUtilities.dp(56.0f), AndroidUtilities.dp(48.0f));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.avatarImage.setRoundRadius(AndroidUtilities.dp(16.0f));
        this.avatarImage.draw(canvas);
        StaticLayout staticLayout = this.countLayout;
        if (staticLayout != null) {
            Paint paint = this.isMuted ? Theme.dialogs_countGrayPaint : Theme.dialogs_countPaint;
            float fDpf2 = AndroidUtilities.dpf2(10.0f);
            canvas.drawRoundRect(this.counterRect, fDpf2, fDpf2, paint);
            int color = Theme.getColor(Theme.isCurrentThemeDark() ? Theme.key_actionBarDefault : Theme.key_windowBackgroundGray);
            Paint paint2 = counterPaintOutline;
            paint2.setColor(color);
            canvas.drawRoundRect(this.counterRect, fDpf2, fDpf2, paint2);
            counterTextPaint.setColor(Theme.getColor(Theme.key_chats_unreadCounterText));
            canvas.save();
            canvas.translate(this.countLeft, this.countTop);
            staticLayout.draw(canvas);
            canvas.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            org.telegram.tgnet.TLRPC$Dialog r0 = r6.dialog
            r1 = 0
            if (r0 == 0) goto Lb2
            long r2 = r0.id
            int r0 = r7.getAction()
            r4 = 1
            if (r0 == 0) goto L74
            if (r0 == r4) goto L54
            r5 = 2
            if (r0 == r5) goto L1d
            r5 = 3
            if (r0 == r5) goto L54
            goto Laf
        L1d:
            float r0 = r6.startX
            float r2 = r7.getX()
            float r0 = r0 - r2
            double r2 = (double) r0
            double r2 = java.lang.Math.abs(r2)
            float r0 = org.telegram.messenger.AndroidUtilities.touchSlop
            double r4 = (double) r0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L43
            float r0 = r6.startY
            float r7 = r7.getY()
            float r0 = r0 - r7
            double r2 = (double) r0
            double r2 = java.lang.Math.abs(r2)
            float r7 = org.telegram.messenger.AndroidUtilities.touchSlop
            double r4 = (double) r7
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto Laf
        L43:
            org.telegram.ui.Components.ButtonBounce r7 = r6.buttonBounce
            if (r7 == 0) goto L4a
            r7.setPressed(r1)
        L4a:
            java.lang.Runnable r7 = r6.longPressRunnable
            if (r7 == 0) goto L51
            org.telegram.messenger.AndroidUtilities.cancelRunOnUIThread(r7)
        L51:
            r6.pressed = r1
            goto Laf
        L54:
            org.telegram.ui.Components.ButtonBounce r0 = r6.buttonBounce
            if (r0 == 0) goto L5b
            r0.setPressed(r1)
        L5b:
            boolean r0 = r6.pressed
            if (r0 == 0) goto L6a
            int r7 = r7.getAction()
            if (r7 != r4) goto L6a
            ru.dahl.messenger.ui.components.RecentChatCell$Delegate r7 = r6.delegate
            r7.openChat(r2)
        L6a:
            r6.pressed = r1
            java.lang.Runnable r7 = r6.longPressRunnable
            if (r7 == 0) goto Laf
            org.telegram.messenger.AndroidUtilities.cancelRunOnUIThread(r7)
            goto Laf
        L74:
            org.telegram.ui.Components.ButtonBounce r0 = r6.buttonBounce
            if (r0 != 0) goto L83
            org.telegram.ui.Components.ButtonBounce r0 = new org.telegram.ui.Components.ButtonBounce
            r1 = 1069547520(0x3fc00000, float:1.5)
            r5 = 1084227584(0x40a00000, float:5.0)
            r0.<init>(r6, r1, r5)
            r6.buttonBounce = r0
        L83:
            org.telegram.ui.Components.ButtonBounce r0 = r6.buttonBounce
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.setPressed(r4)
            r6.pressed = r4
            float r0 = r7.getX()
            r6.startX = r0
            float r7 = r7.getY()
            r6.startY = r7
            java.lang.Runnable r7 = r6.longPressRunnable
            if (r7 == 0) goto La0
            org.telegram.messenger.AndroidUtilities.cancelRunOnUIThread(r7)
        La0:
            ru.dahl.messenger.ui.components.RecentChatCell$$ExternalSyntheticLambda0 r7 = new ru.dahl.messenger.ui.components.RecentChatCell$$ExternalSyntheticLambda0
            r7.<init>()
            r6.longPressRunnable = r7
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()
            long r0 = (long) r0
            org.telegram.messenger.AndroidUtilities.runOnUIThread(r7, r0)
        Laf:
            boolean r7 = r6.pressed
            return r7
        Lb2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.ui.components.RecentChatCell.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTouchEvent$lambda$1(RecentChatCell recentChatCell, long j) {
        try {
            recentChatCell.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ButtonBounce buttonBounce = recentChatCell.buttonBounce;
        if (buttonBounce != null) {
            buttonBounce.setPressed(false);
        }
        recentChatCell.pressed = false;
        recentChatCell.delegate.showContextMenu(j);
    }

    public final void bind(TLRPC.Dialog dialog) {
        TLRPC.Chat chat;
        TLRPC.User user;
        float fDpf2;
        TLRPC.User user2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        MessagesController messagesController = MessagesController.getInstance(this.currentAccount);
        this.dialog = dialog;
        long j = dialog.id;
        if (j == 0) {
            chat = null;
            user = null;
        } else {
            if (DialogObject.isEncryptedDialog(j)) {
                TLRPC.EncryptedChat encryptedChat = messagesController.getEncryptedChat(Integer.valueOf(DialogObject.getEncryptedChatId(dialog.id)));
                if (encryptedChat != null) {
                    user2 = messagesController.getUser(Long.valueOf(encryptedChat.user_id));
                }
                chat = null;
                user = null;
            } else if (DialogObject.isUserDialog(dialog.id)) {
                user2 = messagesController.getUser(Long.valueOf(dialog.id));
            } else {
                chat = messagesController.getChat(Long.valueOf(-dialog.id));
                user = null;
            }
            user = user2;
            chat = null;
        }
        if (user != null) {
            this.avatarDrawable.setInfo(this.currentAccount, user);
            this.avatarImage.setForUserOrChat(user, this.avatarDrawable, null, true, 1, false);
        } else if (chat != null) {
            this.avatarDrawable.setInfo(this.currentAccount, chat);
            this.avatarImage.setForUserOrChat(chat, this.avatarDrawable);
        }
        int dialogUnreadCount = messagesController.getDialogUnreadCount(dialog);
        String strValueOf = dialogUnreadCount > 0 ? String.valueOf(dialogUnreadCount) : null;
        if (strValueOf != null) {
            float fDpf22 = AndroidUtilities.dpf2(12.0f);
            TextPaint textPaint = counterTextPaint;
            float fMax = Math.max(fDpf22, (float) Math.ceil(textPaint.measureText(strValueOf)));
            this.countLayout = new StaticLayout(strValueOf, textPaint, (int) fMax, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            if (!LocaleController.isRTL) {
                fDpf2 = (getMeasuredWidth() - fMax) - AndroidUtilities.dp(9.0f);
            } else {
                fDpf2 = AndroidUtilities.dpf2(9.0f);
            }
            this.countLeft = fDpf2;
            float fDpf23 = fDpf2 - AndroidUtilities.dpf2(4.0f);
            float fDpf24 = AndroidUtilities.dpf2(26.0f);
            this.counterRect.set(fDpf23, fDpf24, fMax + fDpf23 + AndroidUtilities.dp(8.0f), AndroidUtilities.dp(20.0f) + fDpf24);
            this.countTop = fDpf24 + AndroidUtilities.dp(3.0f);
        } else {
            this.countLayout = null;
        }
        this.isMuted = messagesController.isDialogMuted(dialog.id, 0L);
        invalidate();
    }
}
