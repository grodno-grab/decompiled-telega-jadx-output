package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.AvatarSpan;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.ButtonSpan;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.spoilers.SpoilersTextView;
import org.telegram.ui.Stars.StarsIntroActivity;

/* JADX INFO: loaded from: classes6.dex */
public class TableView extends android.widget.TableLayout {
    private final Paint backgroundPaint;
    private final Paint borderPaint;
    private final float hw;
    private final Path path;
    private final float[] radii;
    private final Theme.ResourcesProvider resourcesProvider;
    private final float w;

    public TableView(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        this.path = new Path();
        this.radii = new float[8];
        this.backgroundPaint = new Paint(1);
        this.borderPaint = new Paint(1);
        float fMax = Math.max(1, AndroidUtilities.dp(0.66f));
        this.w = fMax;
        this.hw = fMax / 2.0f;
        this.resourcesProvider = resourcesProvider;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public void clear() {
        removeAllViews();
    }

    public TableRow addRowUnpadded(CharSequence charSequence, View view) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new TableRowTitle(this, charSequence), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new TableRowContent(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public TableRow addRowMonospaced(CharSequence charSequence, final CharSequence charSequence2, int i, final Runnable runnable) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setPadding(AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f), AndroidUtilities.dp(10.66f), AndroidUtilities.dp(9.33f));
        TextView textView = new TextView(getContext());
        textView.setTypeface(AndroidUtilities.getTypeface(AndroidUtilities.TYPEFACE_ROBOTO_MONO));
        textView.setTextSize(1, i);
        textView.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, this.resourcesProvider));
        textView.setMaxLines(4);
        textView.setSingleLine(false);
        textView.setText(charSequence2);
        frameLayout.addView(textView, LayoutHelper.createFrame(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (runnable != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i2 = Theme.key_windowBackgroundWhiteBlueIcon;
            imageView.setColorFilter(new PorterDuffColorFilter(Theme.getColor(i2, this.resourcesProvider), PorterDuff.Mode.SRC_IN));
            imageView.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.Components.TableView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TableView.lambda$addRowMonospaced$0(charSequence2, runnable, view);
                }
            });
            ScaleStateListAnimator.apply(imageView);
            imageView.setBackground(Theme.createSelectorDrawable(Theme.multAlpha(Theme.getColor(i2, this.resourcesProvider), 0.1f), 7));
            frameLayout.addView(imageView, LayoutHelper.createFrame(30, 30, 21));
        }
        return addRowUnpadded(charSequence, frameLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addRowMonospaced$0(CharSequence charSequence, Runnable runnable, View view) {
        AndroidUtilities.addToClipboard(charSequence);
        runnable.run();
    }

    public TableRow addWalletAddressRow(CharSequence charSequence, final CharSequence charSequence2, final Runnable runnable) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        LinkSpanDrawable.LinksTextView linksTextView = new LinkSpanDrawable.LinksTextView(getContext());
        linksTextView.setTypeface(AndroidUtilities.getTypeface(AndroidUtilities.TYPEFACE_ROBOTO_MONO));
        linksTextView.setTextSize(1, 13.0f);
        linksTextView.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, this.resourcesProvider));
        linksTextView.setLinkTextColor(Theme.getColor(Theme.key_chat_messageLinkIn, this.resourcesProvider));
        linksTextView.setMaxLines(1);
        linksTextView.setSingleLine();
        linksTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2);
        if (runnable != null) {
            spannableStringBuilder.setSpan(new ClickableSpan(this) { // from class: org.telegram.ui.Components.TableView.1
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    AndroidUtilities.addToClipboard(charSequence2);
                    runnable.run();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setColor(textPaint.linkColor);
                }
            }, 0, spannableStringBuilder.length(), 33);
        }
        linksTextView.setText(spannableStringBuilder);
        linksTextView.setDisablePaddingsOffsetY(true);
        linksTextView.setPadding(AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f), AndroidUtilities.dp(10.66f), AndroidUtilities.dp(9.33f));
        frameLayout.addView(linksTextView, LayoutHelper.createFrame(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        return addRowUnpadded(charSequence, frameLayout);
    }

    public TableRow addRowUserWithEmojiStatus(CharSequence charSequence, final int i, final long j, final Runnable runnable) {
        String userName;
        String string;
        boolean z;
        final LinkSpanDrawable.LinksSimpleTextView linksSimpleTextView = new LinkSpanDrawable.LinksSimpleTextView(getContext(), this.resourcesProvider);
        linksSimpleTextView.setPadding(AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f), AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f));
        int i2 = Theme.key_chat_messageLinkIn;
        linksSimpleTextView.setTextColor(Theme.getColor(i2, this.resourcesProvider));
        linksSimpleTextView.setLinkTextColor(Theme.getColor(i2, this.resourcesProvider));
        linksSimpleTextView.setTextSize(14);
        AvatarSpan avatarSpan = new AvatarSpan(linksSimpleTextView, i, 24.0f);
        if (j == UserObject.ANONYMOUS) {
            string = LocaleController.getString(R.string.StarsTransactionHidden);
            CombinedDrawable platformDrawable = StarsIntroActivity.StarsTransactionView.getPlatformDrawable("anonymous");
            platformDrawable.setIconSize(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(16.0f));
            avatarSpan.setImageDrawable(platformDrawable);
            z = false;
        } else {
            if (UserObject.isService(j)) {
                string = LocaleController.getString(R.string.StarsTransactionUnknown);
                CombinedDrawable platformDrawable2 = StarsIntroActivity.StarsTransactionView.getPlatformDrawable("fragment");
                platformDrawable2.setIconSize(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(16.0f));
                avatarSpan.setImageDrawable(platformDrawable2);
            } else {
                if (j >= 0) {
                    TLRPC.User user = MessagesController.getInstance(i).getUser(Long.valueOf(j));
                    userName = UserObject.getUserName(user);
                    avatarSpan.setUser(user);
                } else {
                    TLRPC.Chat chat = MessagesController.getInstance(i).getChat(Long.valueOf(-j));
                    userName = chat == null ? "" : chat.title;
                    avatarSpan.setChat(chat);
                }
                string = userName;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) string));
        spannableStringBuilder.setSpan(avatarSpan, 0, 1, 33);
        if (z) {
            linksSimpleTextView.setClickable(true);
            spannableStringBuilder.setSpan(new ClickableSpan(this) { // from class: org.telegram.ui.Components.TableView.2
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setUnderlineText(false);
                }
            }, 3, spannableStringBuilder.length(), 33);
        }
        final int color = Theme.getColor(Theme.key_featuredStickers_addButton, this.resourcesProvider);
        final AnimatedEmojiDrawable.SwapAnimatedEmojiDrawable swapAnimatedEmojiDrawable = new AnimatedEmojiDrawable.SwapAnimatedEmojiDrawable(linksSimpleTextView, AndroidUtilities.dp(20.0f));
        swapAnimatedEmojiDrawable.setColor(Integer.valueOf(color));
        swapAnimatedEmojiDrawable.offset(AndroidUtilities.dp(12.0f), 0);
        linksSimpleTextView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(this) { // from class: org.telegram.ui.Components.TableView.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                swapAnimatedEmojiDrawable.attach();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                swapAnimatedEmojiDrawable.detach();
            }
        });
        final Drawable drawableMutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        drawableMutate.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        Utilities.Callback<Object[]> callback = new Utilities.Callback() { // from class: org.telegram.ui.Components.TableView$$ExternalSyntheticLambda1
            @Override // org.telegram.messenger.Utilities.Callback
            public final void run(Object obj) {
                TableView.lambda$addRowUserWithEmojiStatus$1(j, i, swapAnimatedEmojiDrawable, linksSimpleTextView, drawableMutate, color, (Object[]) obj);
            }
        };
        callback.run(null);
        linksSimpleTextView.setRightDrawable(swapAnimatedEmojiDrawable);
        NotificationCenter.getInstance(i).listen(linksSimpleTextView, NotificationCenter.updateInterfaces, callback);
        NotificationCenter.getInstance(i).listen(linksSimpleTextView, NotificationCenter.userEmojiStatusUpdated, callback);
        linksSimpleTextView.setText(spannableStringBuilder);
        return addRowUnpadded(charSequence, linksSimpleTextView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void lambda$addRowUserWithEmojiStatus$1(long r7, int r9, org.telegram.ui.Components.AnimatedEmojiDrawable.SwapAnimatedEmojiDrawable r10, org.telegram.ui.Components.LinkSpanDrawable.LinksSimpleTextView r11, android.graphics.drawable.Drawable r12, int r13, java.lang.Object[] r14) {
        /*
            r0 = 2666000(0x28ae10, double:1.317179E-317)
            int r14 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r14 == 0) goto L71
            boolean r14 = org.telegram.messenger.UserObject.isService(r7)
            if (r14 == 0) goto Le
            goto L71
        Le:
            r0 = 0
            int r14 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r2 = 0
            r3 = 0
            r4 = 1
            if (r14 <= 0) goto L31
            org.telegram.messenger.MessagesController r9 = org.telegram.messenger.MessagesController.getInstance(r9)
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            org.telegram.tgnet.TLRPC$User r7 = r9.getUser(r7)
            if (r7 == 0) goto L28
            org.telegram.tgnet.TLRPC$EmojiStatus r8 = r7.emoji_status
            goto L29
        L28:
            r8 = r3
        L29:
            if (r7 == 0) goto L44
            boolean r7 = r7.premium
            if (r7 == 0) goto L44
            r7 = r4
            goto L45
        L31:
            org.telegram.messenger.MessagesController r9 = org.telegram.messenger.MessagesController.getInstance(r9)
            long r7 = -r7
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            org.telegram.tgnet.TLRPC$Chat r7 = r9.getChat(r7)
            if (r7 == 0) goto L43
            org.telegram.tgnet.TLRPC$EmojiStatus r8 = r7.emoji_status
            goto L44
        L43:
            r8 = r3
        L44:
            r7 = r2
        L45:
            long r5 = org.telegram.messenger.DialogObject.getEmojiStatusDocumentId(r8)
            int r9 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r9 == 0) goto L5b
            r10.set(r5, r4)
            boolean r7 = org.telegram.messenger.DialogObject.isEmojiStatusCollectible(r8)
            r10.setParticles(r7, r4)
            r11.setRightDrawable(r10)
            goto L6a
        L5b:
            if (r7 == 0) goto L67
            r10.set(r12, r4)
            r10.setParticles(r2, r4)
            r11.setRightDrawable(r10)
            goto L6a
        L67:
            r11.setRightDrawable(r3)
        L6a:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r13)
            r10.setColor(r7)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.TableView.lambda$addRowUserWithEmojiStatus$1(long, int, org.telegram.ui.Components.AnimatedEmojiDrawable$SwapAnimatedEmojiDrawable, org.telegram.ui.Components.LinkSpanDrawable$LinksSimpleTextView, android.graphics.drawable.Drawable, int, java.lang.Object[]):void");
    }

    public TableRow addRowUser(CharSequence charSequence, int i, long j, Runnable runnable) {
        return addRowUser(charSequence, i, j, runnable, null, null);
    }

    public TableRow addRowUser(CharSequence charSequence, int i, long j, final Runnable runnable, CharSequence charSequence2, Runnable runnable2) {
        boolean z;
        String userName;
        String string;
        boolean z2;
        ButtonSpan.TextViewButtons textViewButtons = new ButtonSpan.TextViewButtons(getContext(), this.resourcesProvider);
        textViewButtons.setPadding(AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f), AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f));
        textViewButtons.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = Theme.key_chat_messageLinkIn;
        textViewButtons.setTextColor(Theme.getColor(i2, this.resourcesProvider));
        textViewButtons.setLinkTextColor(Theme.getColor(i2, this.resourcesProvider));
        textViewButtons.setTextSize(1, 14.0f);
        textViewButtons.setSingleLine(true);
        textViewButtons.setDisablePaddingsOffsetY(true);
        AvatarSpan avatarSpan = new AvatarSpan(textViewButtons, i, 24.0f);
        if (j == UserObject.ANONYMOUS) {
            string = LocaleController.getString(R.string.StarsTransactionHidden);
            CombinedDrawable platformDrawable = StarsIntroActivity.StarsTransactionView.getPlatformDrawable("anonymous");
            platformDrawable.setIconSize(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(16.0f));
            avatarSpan.setImageDrawable(platformDrawable);
            z = false;
            z2 = false;
        } else if (UserObject.isService(j)) {
            string = LocaleController.getString(R.string.StarsTransactionUnknown);
            CombinedDrawable platformDrawable2 = StarsIntroActivity.StarsTransactionView.getPlatformDrawable("fragment");
            platformDrawable2.setIconSize(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(16.0f));
            avatarSpan.setImageDrawable(platformDrawable2);
            z2 = true;
            z = false;
        } else {
            if (j >= 0) {
                TLRPC.User user = MessagesController.getInstance(i).getUser(Long.valueOf(j));
                z = user == null;
                userName = UserObject.getUserName(user);
                avatarSpan.setUser(user);
            } else {
                TLRPC.Chat chat = MessagesController.getInstance(i).getChat(Long.valueOf(-j));
                z = chat == null;
                userName = chat == null ? "" : chat.title;
                avatarSpan.setChat(chat);
            }
            string = userName;
            z2 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) string));
        spannableStringBuilder.setSpan(avatarSpan, 0, 1, 33);
        if (z2) {
            spannableStringBuilder.setSpan(new ClickableSpan(this) { // from class: org.telegram.ui.Components.TableView.4
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    Runnable runnable3 = runnable;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.setUnderlineText(false);
                }
            }, 3, spannableStringBuilder.length(), 33);
        }
        if (charSequence2 != null) {
            textViewButtons.addButton(new ButtonSpan(charSequence2, runnable2, this.resourcesProvider));
        }
        textViewButtons.setText(spannableStringBuilder);
        if (z) {
            return null;
        }
        return addRowUnpadded(charSequence, textViewButtons);
    }

    public TableRow addRowDateTime(CharSequence charSequence, int i) {
        long j = ((long) i) * 1000;
        return addRow(charSequence, LocaleController.formatString(R.string.formatDateAtTime, LocaleController.getInstance().getFormatterGiveawayCard().format(new Date(j)), LocaleController.getInstance().getFormatterDay().format(new Date(j))));
    }

    public TableRow addRowLink(CharSequence charSequence, CharSequence charSequence2, final Runnable runnable) {
        LinkSpanDrawable.LinksTextView linksTextView = new LinkSpanDrawable.LinksTextView(getContext(), this.resourcesProvider);
        linksTextView.setPadding(AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f), AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f));
        linksTextView.setEllipsize(TextUtils.TruncateAt.END);
        int i = Theme.key_chat_messageLinkIn;
        linksTextView.setTextColor(Theme.getColor(i, this.resourcesProvider));
        linksTextView.setLinkTextColor(Theme.getColor(i, this.resourcesProvider));
        linksTextView.setTextSize(1, 14.0f);
        linksTextView.setSingleLine(true);
        linksTextView.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2);
        spannableStringBuilder.setSpan(new ClickableSpan(this) { // from class: org.telegram.ui.Components.TableView.5
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                textPaint.setUnderlineText(false);
            }
        }, 0, spannableStringBuilder.length(), 33);
        linksTextView.setText(spannableStringBuilder);
        return addRowUnpadded(charSequence, linksTextView);
    }

    public TableRow addRow(CharSequence charSequence, CharSequence charSequence2) {
        return addRow(charSequence, charSequence2, null);
    }

    public TableRow addRow(CharSequence charSequence, CharSequence charSequence2, ButtonSpan.TextViewButtons[] textViewButtonsArr) {
        return addRow(charSequence, charSequence2, (TableRowTitle[]) null, textViewButtonsArr);
    }

    public TableRow addRow(CharSequence charSequence, CharSequence charSequence2, TableRowTitle[] tableRowTitleArr, ButtonSpan.TextViewButtons[] textViewButtonsArr) {
        ButtonSpan.TextViewButtons textViewButtons = new ButtonSpan.TextViewButtons(getContext());
        textViewButtons.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, this.resourcesProvider));
        textViewButtons.setTextSize(1, 14.0f);
        textViewButtons.setText(Emoji.replaceEmoji(charSequence2, textViewButtons.getPaint().getFontMetricsInt(), false));
        NotificationCenter.listenEmojiLoading(textViewButtons);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        TableRowTitle tableRowTitle = new TableRowTitle(this, charSequence);
        if (tableRowTitleArr != null) {
            tableRowTitleArr[0] = tableRowTitle;
        }
        tableRow.addView(tableRowTitle, layoutParams);
        tableRow.addView(new TableRowContent(this, textViewButtons), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (textViewButtonsArr != null) {
            textViewButtonsArr[0] = textViewButtons;
        }
        return tableRow;
    }

    public TableRow addRow(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Runnable runnable) {
        ButtonSpan.TextViewButtons textViewButtons = new ButtonSpan.TextViewButtons(getContext());
        textViewButtons.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, this.resourcesProvider));
        textViewButtons.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Emoji.replaceEmoji(charSequence2, textViewButtons.getPaint().getFontMetricsInt(), false));
        if (charSequence3 != null) {
            spannableStringBuilder.append((CharSequence) " ").append(ButtonSpan.make(charSequence3, runnable, this.resourcesProvider));
        }
        textViewButtons.setText(spannableStringBuilder);
        NotificationCenter.listenEmojiLoading(textViewButtons);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new TableRowTitle(this, charSequence), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new TableRowContent(this, textViewButtons), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public TableRowFullContent addFullRow(CharSequence charSequence) {
        SpoilersTextView spoilersTextView = new SpoilersTextView(getContext());
        spoilersTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, this.resourcesProvider));
        spoilersTextView.setLinkTextColor(Theme.getColor(Theme.key_chat_messageLinkIn, this.resourcesProvider));
        spoilersTextView.setTextSize(1, 14.0f);
        spoilersTextView.setText(Emoji.replaceEmoji(charSequence, spoilersTextView.getPaint().getFontMetricsInt(), false));
        NotificationCenter.listenEmojiLoading(spoilersTextView);
        spoilersTextView.setPadding(AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f), AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        TableRowFullContent tableRowFullContent = new TableRowFullContent(this, spoilersTextView, true);
        tableRow.addView(tableRowFullContent, layoutParams);
        addView(tableRow);
        return tableRowFullContent;
    }

    public void addFullRow(CharSequence charSequence, ArrayList arrayList) {
        AnimatedEmojiSpan.TextViewEmojis textViewEmojis = new AnimatedEmojiSpan.TextViewEmojis(getContext());
        textViewEmojis.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, this.resourcesProvider));
        textViewEmojis.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        MessageObject.addEntitiesToText(spannableStringBuilder, arrayList, false, false, false, false);
        textViewEmojis.setText(MessageObject.replaceAnimatedEmoji(Emoji.replaceEmoji(spannableStringBuilder, textViewEmojis.getPaint().getFontMetricsInt(), false), arrayList, textViewEmojis.getPaint().getFontMetricsInt()));
        NotificationCenter.listenEmojiLoading(textViewEmojis);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new TableRowFullContent(this, textViewEmojis), layoutParams);
        addView(tableRow);
    }

    public static class TableRowTitle extends TextView {
        private boolean first;
        private boolean last;
        private final Theme.ResourcesProvider resourcesProvider;
        private final TableView table;

        public TableRowTitle(TableView tableView, CharSequence charSequence) {
            super(tableView.getContext());
            this.table = tableView;
            Theme.ResourcesProvider resourcesProvider = tableView.resourcesProvider;
            this.resourcesProvider = resourcesProvider;
            setPadding(AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f), AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f));
            setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider));
            setTypeface(AndroidUtilities.bold());
            setTextSize(1, 14.0f);
            setText(charSequence);
        }

        public void setFirstLast(boolean z, boolean z2) {
            if (this.first == z && this.last == z2) {
                return;
            }
            this.first = z;
            this.last = z2;
            invalidate();
        }

        @Override // android.widget.TextView, android.view.View
        protected void onDraw(Canvas canvas) {
            if (this.first || this.last) {
                float fDp = AndroidUtilities.dp(4.0f);
                TableView tableView = this.table;
                float[] fArr = tableView.radii;
                float f = this.first ? fDp : 0.0f;
                fArr[1] = f;
                fArr[0] = f;
                fArr[3] = 0.0f;
                fArr[2] = 0.0f;
                fArr[5] = 0.0f;
                fArr[4] = 0.0f;
                if (!this.last) {
                    fDp = 0.0f;
                }
                fArr[7] = fDp;
                fArr[6] = fDp;
                tableView.path.rewind();
                RectF rectF = AndroidUtilities.rectTmp;
                float f2 = this.table.hw;
                rectF.set(f2, f2, getWidth() + this.table.hw, getHeight() + (this.table.hw * AndroidUtilities.dp(this.last ? -1.0f : 1.0f)));
                TableView tableView2 = this.table;
                tableView2.path.addRoundRect(rectF, tableView2.radii, Path.Direction.CW);
                TableView tableView3 = this.table;
                canvas.drawPath(tableView3.path, tableView3.backgroundPaint);
                TableView tableView4 = this.table;
                canvas.drawPath(tableView4.path, tableView4.borderPaint);
            } else {
                float f3 = this.table.hw;
                float width = getWidth() + this.table.hw;
                float height = getHeight();
                TableView tableView5 = this.table;
                canvas.drawRect(f3, f3, width, height + tableView5.hw, tableView5.backgroundPaint);
                float f4 = this.table.hw;
                float width2 = getWidth() + this.table.hw;
                float height2 = getHeight();
                TableView tableView6 = this.table;
                canvas.drawRect(f4, f4, width2, height2 + tableView6.hw, tableView6.borderPaint);
            }
            super.onDraw(canvas);
        }
    }

    public static class TableRowFullContent extends FrameLayout {
        private boolean filled;
        private boolean first;
        private boolean last;
        private final Theme.ResourcesProvider resourcesProvider;
        private final TableView table;

        public TableRowFullContent(TableView tableView, View view) {
            this(tableView, view, false);
        }

        public TableRowFullContent(TableView tableView, View view, boolean z) {
            super(tableView.getContext());
            this.table = tableView;
            this.resourcesProvider = tableView.resourcesProvider;
            setWillNotDraw(false);
            if (!z) {
                setPadding(AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f), AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f));
            }
            addView(view, LayoutHelper.createFrame(-1, -1.0f));
        }

        public void setFirstLast(boolean z, boolean z2) {
            if (this.first == z && this.last == z2) {
                return;
            }
            this.first = z;
            this.last = z2;
            invalidate();
        }

        public void setFilled(boolean z) {
            this.filled = z;
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            if (this.first || this.last) {
                float fDp = AndroidUtilities.dp(4.0f);
                TableView tableView = this.table;
                float[] fArr = tableView.radii;
                boolean z = this.first;
                float f = z ? fDp : 0.0f;
                fArr[1] = f;
                fArr[0] = f;
                float f2 = z ? fDp : 0.0f;
                fArr[3] = f2;
                fArr[2] = f2;
                boolean z2 = this.last;
                float f3 = z2 ? fDp : 0.0f;
                fArr[5] = f3;
                fArr[4] = f3;
                if (!z2) {
                    fDp = 0.0f;
                }
                fArr[7] = fDp;
                fArr[6] = fDp;
                tableView.path.rewind();
                RectF rectF = AndroidUtilities.rectTmp;
                float f4 = this.table.hw;
                rectF.set(f4, f4, getWidth() - this.table.hw, getHeight() + (this.table.hw * AndroidUtilities.dp(this.last ? -1.0f : 1.0f)));
                TableView tableView2 = this.table;
                tableView2.path.addRoundRect(rectF, tableView2.radii, Path.Direction.CW);
                if (this.filled) {
                    TableView tableView3 = this.table;
                    canvas.drawPath(tableView3.path, tableView3.backgroundPaint);
                }
                TableView tableView4 = this.table;
                canvas.drawPath(tableView4.path, tableView4.borderPaint);
            } else {
                if (this.filled) {
                    float f5 = this.table.hw;
                    float width = getWidth() + this.table.hw;
                    float height = getHeight();
                    TableView tableView5 = this.table;
                    canvas.drawRect(f5, f5, width, height + tableView5.hw, tableView5.backgroundPaint);
                }
                float f6 = this.table.hw;
                float width2 = getWidth() - this.table.hw;
                float height2 = getHeight();
                TableView tableView6 = this.table;
                canvas.drawRect(f6, f6, width2, height2 + tableView6.hw, tableView6.borderPaint);
            }
            super.onDraw(canvas);
        }
    }

    public static class TableRowContent extends FrameLayout {
        private boolean first;
        private boolean last;
        private final Theme.ResourcesProvider resourcesProvider;
        private final TableView table;

        public TableRowContent(TableView tableView, View view) {
            this(tableView, view, false);
        }

        public TableRowContent(TableView tableView, View view, boolean z) {
            super(tableView.getContext());
            this.table = tableView;
            this.resourcesProvider = tableView.resourcesProvider;
            setWillNotDraw(false);
            if (!z) {
                setPadding(AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f), AndroidUtilities.dp(12.66f), AndroidUtilities.dp(9.33f));
            }
            addView(view, LayoutHelper.createFrame(-1, -1.0f));
        }

        public void setFirstLast(boolean z, boolean z2) {
            if (this.first == z && this.last == z2) {
                return;
            }
            this.first = z;
            this.last = z2;
            invalidate();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            if (this.first || this.last) {
                float fDp = AndroidUtilities.dp(4.0f);
                TableView tableView = this.table;
                float[] fArr = tableView.radii;
                fArr[1] = 0.0f;
                fArr[0] = 0.0f;
                float f = this.first ? fDp : 0.0f;
                fArr[3] = f;
                fArr[2] = f;
                if (!this.last) {
                    fDp = 0.0f;
                }
                fArr[5] = fDp;
                fArr[4] = fDp;
                fArr[7] = 0.0f;
                fArr[6] = 0.0f;
                tableView.path.rewind();
                RectF rectF = AndroidUtilities.rectTmp;
                float f2 = this.table.hw;
                rectF.set(f2, f2, getWidth() - this.table.hw, getHeight() + (this.table.hw * AndroidUtilities.dp(this.last ? -1.0f : 1.0f)));
                TableView tableView2 = this.table;
                tableView2.path.addRoundRect(rectF, tableView2.radii, Path.Direction.CW);
                TableView tableView3 = this.table;
                canvas.drawPath(tableView3.path, tableView3.borderPaint);
            } else {
                float f3 = this.table.hw;
                float width = getWidth() - this.table.hw;
                float height = getHeight();
                TableView tableView4 = this.table;
                canvas.drawRect(f3, f3, width, height + tableView4.hw, tableView4.borderPaint);
            }
            super.onDraw(canvas);
        }
    }

    @Override // android.widget.TableLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.borderPaint.setStyle(Paint.Style.STROKE);
        this.borderPaint.setStrokeWidth(this.w);
        this.borderPaint.setColor(Theme.getColor(Theme.key_table_border, this.resourcesProvider));
        this.backgroundPaint.setStyle(Paint.Style.FILL);
        this.backgroundPaint.setColor(Theme.getColor(Theme.key_table_background, this.resourcesProvider));
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            if (getChildAt(i5) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i5);
                int childCount2 = tableRow.getChildCount();
                for (int i6 = 0; i6 < childCount2; i6++) {
                    View childAt = tableRow.getChildAt(i6);
                    if (childAt instanceof TableRowTitle) {
                        ((TableRowTitle) childAt).setFirstLast(i5 == 0, i5 == childCount + (-1));
                    } else if (childAt instanceof TableRowContent) {
                        ((TableRowContent) childAt).setFirstLast(i5 == 0, i5 == childCount + (-1));
                    } else if (childAt instanceof TableRowFullContent) {
                        ((TableRowFullContent) childAt).setFirstLast(i5 == 0, i5 == childCount + (-1));
                    }
                }
            }
            i5++;
        }
    }
}
