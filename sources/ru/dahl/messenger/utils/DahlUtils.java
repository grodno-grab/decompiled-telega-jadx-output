package ru.dahl.messenger.utils;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.collection.LongSparseArray;
import j$.time.Instant;
import j$.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account$authorizations;
import org.telegram.tgnet.tl.TL_account$changeAuthorizationSettings;
import org.telegram.tgnet.tl.TL_account$getAuthorizations;
import org.telegram.tgnet.tl.TL_account$privacyRules;
import org.telegram.tgnet.tl.TL_account$setPrivacy;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.TextStyleSpan;
import org.telegram.ui.DahlInviteFriendView;
import org.telegram.ui.LaunchActivity;
import ru.dahl.messenger.bridge.TelegramBridge;
import ru.dahl.messenger.calls.DahlCallRepositoryKt;
import ru.dahl.messenger.data.entity.TargetType;
import ru.dahl.messenger.data.repository.ParentControlRepository;
import ru.dahl.messenger.proxy.TURNCreds;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.DahlProxySettings;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.settings.SettingsRepository;
import ru.dahl.messenger.ui.cells.InviteShareAlert;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: DahlUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlUtils {
    public static final DahlUtils INSTANCE = new DahlUtils();
    private static int expandedInputOffsetHeight;

    public static /* synthetic */ void getExpandedInputOffsetHeight$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateSession$lambda$23(TLObject tLObject, TLRPC.TL_error tL_error) {
    }

    private DahlUtils() {
    }

    public static final int getExpandedInputOffsetHeight() {
        return expandedInputOffsetHeight;
    }

    public static final void setExpandedInputOffsetHeight(int i) {
        expandedInputOffsetHeight = i;
    }

    public final int getActualHeight(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        Rect rect = new Rect();
        editText.getLineBounds(0, rect);
        Rect rect2 = new Rect();
        editText.getLineBounds(editText.getLineCount() - 1, rect2);
        return editText.getPaddingTop() + editText.getPaddingBottom() + (rect2.bottom - rect.top);
    }

    public static final int getTextHeight(CharSequence text, float f, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(TypedValue.applyDimension(2, f, AndroidUtilities.displayMetrics));
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(text, 0, text.length(), textPaint, i).build();
        Intrinsics.checkNotNull(staticLayoutBuild);
        return staticLayoutBuild.getHeight();
    }

    public static final Resources getLocalizedResources(Context context, Locale desiredLocale) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(desiredLocale, "desiredLocale");
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(desiredLocale);
        Resources resources = context.createConfigurationContext(configuration).getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    public static final CharSequence removeLinksUnderline(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SpannableString spannableString = new SpannableString(text);
        Iterator it = ArrayIteratorKt.iterator((URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class));
        while (it.hasNext()) {
            URLSpan uRLSpan = (URLSpan) it.next();
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            final String url = uRLSpan.getURL();
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new URLSpan(url) { // from class: ru.dahl.messenger.utils.DahlUtils$removeLinksUnderline$noUnderlineSpan$1
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setUnderlineText(false);
                }
            }, spanStart, spanEnd, 33);
        }
        return spannableString;
    }

    public static /* synthetic */ ClickableSpan createClickableSpan$default(Context context, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return createClickableSpan(context, str, z);
    }

    public static final ClickableSpan createClickableSpan(final Context context, final String link, final boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link, "link");
        return new ClickableSpan() { // from class: ru.dahl.messenger.utils.DahlUtils.createClickableSpan.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Browser.openUrl(context, link);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                if (z) {
                    ds.setTypeface(Typeface.create(ds.getTypeface(), 1));
                }
                ds.setUnderlineText(false);
                ds.setColor(Theme.isCurrentThemeDark() ? -8681789 : Theme.getColor(Theme.key_windowBackgroundWhiteBlueText));
            }
        };
    }

    public static final CharSequence spoil(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        SpannableString spannableString = new SpannableString(text);
        TextStyleSpan.TextStyleRun textStyleRun = new TextStyleSpan.TextStyleRun();
        textStyleRun.start = 0;
        textStyleRun.end = text.length();
        textStyleRun.flags = 256;
        spannableString.setSpan(new TextStyleSpan(textStyleRun), textStyleRun.start, textStyleRun.end, 33);
        return spannableString;
    }

    public final void setDrawableIfNeed(ImageView imageView, int i) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (Intrinsics.areEqual(imageView.getDrawable(), AppCompatResources.getDrawable(imageView.getContext(), i))) {
            return;
        }
        imageView.setImageResource(i);
    }

    public static final boolean isInWhitelist(long j) {
        return isInWhitelist(j, UserConfig.selectedAccount);
    }

    public static final boolean isInWhitelist(long j, int i) {
        if (!UserConfig.getInstance(i).isClientActivated()) {
            return false;
        }
        long clientUserId = UserConfig.getInstance(i).getClientUserId();
        if (clientUserId == j) {
            return true;
        }
        ParentControlRepository companion = ParentControlRepository.Companion.getInstance(clientUserId);
        if (!companion.isChild()) {
            return true;
        }
        if (DialogObject.isEncryptedDialog(j)) {
            TLRPC.EncryptedChat encryptedChat = MessagesController.getInstance(i).getEncryptedChat(Integer.valueOf(DialogObject.getEncryptedChatId(j)));
            if (encryptedChat == null) {
                return false;
            }
            return companion.isUserApproved(encryptedChat.user_id);
        }
        return companion.isApproved(j);
    }

    public static final boolean isInWhitelist(TLRPC.Message message) {
        return isInWhitelist(message, UserConfig.selectedAccount);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0040 A[PHI: r0
      0x0040: PHI (r0v3 long) = (r0v2 long), (r0v4 long) binds: [B:18:0x0037, B:21:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isInWhitelist(org.telegram.tgnet.TLRPC.Message r7, int r8) {
        /*
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            org.telegram.messenger.UserConfig r1 = org.telegram.messenger.UserConfig.getInstance(r8)
            boolean r1 = r1.isClientActivated()
            if (r1 != 0) goto Lf
            return r0
        Lf:
            org.telegram.messenger.UserConfig r8 = org.telegram.messenger.UserConfig.getInstance(r8)
            long r1 = r8.getClientUserId()
            ru.dahl.messenger.data.repository.ParentControlRepository$Companion r8 = ru.dahl.messenger.data.repository.ParentControlRepository.Companion
            ru.dahl.messenger.data.repository.ParentControlRepository r8 = r8.getInstance(r1)
            boolean r3 = r8.isChild()
            r4 = 1
            if (r3 != 0) goto L25
            return r4
        L25:
            org.telegram.tgnet.TLRPC$Peer r7 = r7.peer_id
            if (r7 != 0) goto L2a
            return r0
        L2a:
            long r5 = r7.user_id
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L31
            return r4
        L31:
            long r0 = r7.channel_id
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L3a
            goto L40
        L3a:
            long r0 = r7.chat_id
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 == 0) goto L41
        L40:
            long r5 = -r0
        L41:
            boolean r7 = r8.isApproved(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.utils.DahlUtils.isInWhitelist(org.telegram.tgnet.TLRPC$Message, int):boolean");
    }

    public static final boolean isInWhitelist(MessageObject messageObject) {
        if (messageObject == null) {
            return false;
        }
        return messageObject.isSponsored() || isInWhitelist(messageObject.messageOwner, messageObject.currentAccount);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void showMediaNotInWhitelistAlert(final org.telegram.messenger.MessageObject r8, android.view.View r9) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.utils.DahlUtils.showMediaNotInWhitelistAlert(org.telegram.messenger.MessageObject, android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMediaNotInWhitelistAlert$lambda$2(MessageObject messageObject, String str, AlertDialog alertDialog, int i) {
        LaunchActivity.instance.requestParentPermission(messageObject.getDialogId(), str);
    }

    public static final Bitmap createBitmapFromView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getMeasuredWidth() == 0 || view.getMeasuredHeight() == 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static final TargetType getChatType(long j) {
        TelegramBridge telegramBridge = TelegramBridge.INSTANCE;
        if (telegramBridge.isUserDialog(j)) {
            return telegramBridge.isBot(j) ? TargetType.BOT : TargetType.USER;
        }
        if (telegramBridge.isChannel(j) && !telegramBridge.isGroup(j)) {
            return TargetType.CHANNEL;
        }
        if (telegramBridge.isChatDialog(j)) {
            return TargetType.CHAT;
        }
        return TargetType.USER;
    }

    public static final TLRPC.PhoneConnection getConnection(TURNCreds creds, long j) {
        Intrinsics.checkNotNullParameter(creds, "creds");
        TLRPC.TL_phoneConnectionWebrtc tL_phoneConnectionWebrtc = new TLRPC.TL_phoneConnectionWebrtc();
        tL_phoneConnectionWebrtc.id = j;
        tL_phoneConnectionWebrtc.ip = creds.getServer();
        tL_phoneConnectionWebrtc.ipv6 = creds.getIpv6();
        tL_phoneConnectionWebrtc.port = creds.getPort();
        tL_phoneConnectionWebrtc.username = creds.getUsername();
        tL_phoneConnectionWebrtc.password = creds.getPassword();
        tL_phoneConnectionWebrtc.stun = creds.getStun();
        tL_phoneConnectionWebrtc.turn = creds.getTurn();
        tL_phoneConnectionWebrtc.tcp = creds.getTcp();
        return tL_phoneConnectionWebrtc;
    }

    public static final boolean isTelegaCallLink(TLRPC.Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!TextUtils.isEmpty(message.message)) {
            String message2 = message.message;
            Intrinsics.checkNotNullExpressionValue(message2, "message");
            if (DahlCallRepositoryKt.getTelegaCallLinkRegex().matches(message2)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void showInviteToTelegaShareAlert$default(Context context, BaseFragment baseFragment, String str, boolean z, TLRPC.ChatFull chatFull, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        showInviteToTelegaShareAlert(context, baseFragment, str, z, (i & 16) != 0 ? null : chatFull, (i & 32) != 0 ? null : function0);
    }

    public static final void showInviteToTelegaShareAlert(final Context context, final BaseFragment parentFragment, final String source, boolean z, TLRPC.ChatFull chatFull, final Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentFragment, "parentFragment");
        Intrinsics.checkNotNullParameter(source, "source");
        String string = ApplicationLoader.applicationContext.getString(R.string.InviteLinkUrl, DahlSettings.getProfile(UserConfig.getInstance(UserConfig.selectedAccount).clientUserId).getUuid());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final InviteShareAlert inviteShareAlert = new InviteShareAlert(context, null, LocaleController.getString(R.string.InviteMessage) + " " + string, LocaleController.getString(R.string.InviteHeader), false, string, false, z, chatFull);
        final String str = chatFull != null ? Tracker.InviteAnalyticsConstants.CHAT_TYPE_GROUP : Tracker.InviteAnalyticsConstants.CHAT_TYPE_PRIVATE;
        inviteShareAlert.setDelegate(new InviteShareAlert.ShareAlertDelegate() { // from class: ru.dahl.messenger.utils.DahlUtils.showInviteToTelegaShareAlert.1
            @Override // ru.dahl.messenger.ui.cells.InviteShareAlert.ShareAlertDelegate
            public /* bridge */ /* synthetic */ void didShare(Long l) {
                didShare(l.longValue());
            }

            public void didShare(long j) {
                super.didShare(Long.valueOf(j));
                HashMap map = new HashMap();
                map.put("count", "1");
                map.put(Tracker.InviteAnalyticsConstants.PARAM_CHAT_TYPE, str);
                map.put("action_type", Tracker.InviteAnalyticsConstants.ACTION_TYPE_SEND);
                map.put("source", source);
                Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_ACTION_SUCCESS, map);
                BulletinFactory bulletinFactoryOf = BulletinFactory.of(parentFragment);
                Context context2 = context;
                BaseFragment baseFragment = parentFragment;
                bulletinFactoryOf.createInviteSentBulletin(context2, baseFragment, baseFragment.getLayoutContainer(), 1, j, 1, Theme.getColor(Theme.key_undo_background), Theme.getColor(Theme.key_undo_infoColor), 1500).show();
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                DahlSettings.doNotShowInChatInviteButton(j);
            }

            @Override // ru.dahl.messenger.ui.cells.InviteShareAlert.ShareAlertDelegate
            public void didShare(LongSparseArray dialogs) {
                Intrinsics.checkNotNullParameter(dialogs, "dialogs");
                super.didShare(dialogs);
                HashMap map = new HashMap();
                map.put("count", String.valueOf(dialogs.size()));
                map.put(Tracker.InviteAnalyticsConstants.PARAM_CHAT_TYPE, str);
                map.put("action_type", Tracker.InviteAnalyticsConstants.ACTION_TYPE_SEND);
                map.put("source", source);
                Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_ACTION_SUCCESS, map);
                int size = dialogs.size();
                for (int i = 0; i < size; i++) {
                    DahlSettings.doNotShowInChatInviteButton(((TLRPC.Dialog) dialogs.valueAt(i)).id);
                }
                inviteShareAlert.dismiss();
                BulletinFactory bulletinFactoryOf = BulletinFactory.of(parentFragment);
                Context context2 = context;
                BaseFragment baseFragment = parentFragment;
                bulletinFactoryOf.createInviteSentBulletin(context2, baseFragment, baseFragment.getLayoutContainer(), dialogs.size(), ((TLRPC.Dialog) dialogs.valueAt(0)).id, 1, Theme.getColor(Theme.key_undo_background), Theme.getColor(Theme.key_undo_infoColor), 1500).show();
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // ru.dahl.messenger.ui.cells.InviteShareAlert.ShareAlertDelegate
            public boolean didCopy() {
                HashMap map = new HashMap();
                map.put("count", "1");
                map.put("action_type", Tracker.InviteAnalyticsConstants.ACTION_TYPE_COPY_LINK);
                map.put(Tracker.InviteAnalyticsConstants.PARAM_CHAT_TYPE, str);
                map.put("source", source);
                Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_ACTION_SUCCESS, map);
                inviteShareAlert.dismiss();
                return super.didCopy();
            }
        });
        parentFragment.showDialog(inviteShareAlert);
        inviteShareAlert.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ru.dahl.messenger.utils.DahlUtils$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                DahlUtils.showInviteToTelegaShareAlert$lambda$4(source, str, dialogInterface);
            }
        });
        HashMap map = new HashMap();
        map.put("source", source);
        map.put(Tracker.InviteAnalyticsConstants.PARAM_CHAT_TYPE, str);
        Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_ENTRY_POINT_TAPPED, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showInviteToTelegaShareAlert$lambda$4(String str, String str2, DialogInterface dialogInterface) {
        HashMap map = new HashMap();
        map.put("source", str);
        map.put(Tracker.InviteAnalyticsConstants.PARAM_CHAT_TYPE, str2);
        Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_FLOW_CANCELLED, map);
    }

    public static final void showInviteSheetForUser(final Context context, final BaseFragment baseFragment, final int i, final long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseFragment, "baseFragment");
        BottomSheet.Builder builder = new BottomSheet.Builder(context);
        String string = ApplicationLoader.applicationContext.getString(R.string.InviteLinkUrl, DahlSettings.getProfile(UserConfig.getInstance(i).clientUserId).getUuid());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final String str = context.getString(R.string.InviteMessage) + " " + string;
        final HashMap map = new HashMap();
        map.put("source", Tracker.InviteAnalyticsConstants.SOURCE_PROFILE_BUTTON);
        Runnable runnable = new Runnable() { // from class: ru.dahl.messenger.utils.DahlUtils$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DahlUtils.showInviteSheetForUser$lambda$6(i, str, j, baseFragment, context);
            }
        };
        Runnable dismissRunnable = builder.getDismissRunnable();
        Intrinsics.checkNotNullExpressionValue(dismissRunnable, "getDismissRunnable(...)");
        builder.setCustomView(new DahlInviteFriendView(context, j, runnable, dismissRunnable, null, string, true, LaunchActivity.instance));
        builder.show().setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ru.dahl.messenger.utils.DahlUtils$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_FLOW_CANCELLED, map);
            }
        });
        Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_ENTRY_POINT_SHOWN, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showInviteSheetForUser$lambda$6(int i, String str, long j, BaseFragment baseFragment, Context context) {
        AccountInstance.getInstance(i).getSendMessagesHelper().sendMessage(SendMessagesHelper.SendMessageParams.of(str, j));
        BulletinFactory.of(baseFragment).createInviteSentBulletin(context, baseFragment, null, 1, j, 1, Theme.getColor(Theme.key_undo_background), Theme.getColor(Theme.key_undo_infoColor), 1500).show();
        DahlSettings.doNotShowInChatInviteButton(j);
    }

    public static /* synthetic */ void checkOtherSessions$default(int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        checkOtherSessions(i, z);
    }

    public static final void checkOtherSessions(final int i, final boolean z) {
        if (FeatureManager.Companion.getInstance(UserConfig.getInstance(i).clientUserId).isStableCallsEnabled()) {
            DahlUtils dahlUtils = INSTANCE;
            if (dahlUtils.loginCooldownPeriodIsOver(i) && DahlProxySettings.isRedirectCallsEnabled()) {
                dahlUtils.getMobileSessions(i, new Function1() { // from class: ru.dahl.messenger.utils.DahlUtils$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DahlUtils.checkOtherSessions$lambda$13(z, i, (List) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkOtherSessions$lambda$13(boolean z, int i, List mobileSessions) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(mobileSessions, "mobileSessions");
        Iterator it = mobileSessions.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if ((((TLRPC.TL_authorization) next).flags & 1) != 0) {
                break;
            }
        }
        TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) next;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : mobileSessions) {
            if (!Intrinsics.areEqual((TLRPC.TL_authorization) obj2, tL_authorization)) {
                arrayList.add(obj2);
            }
        }
        if (tL_authorization != null && tL_authorization.call_requests_disabled) {
            Iterator it2 = mobileSessions.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (!((TLRPC.TL_authorization) next2).call_requests_disabled) {
                    obj = next2;
                    break;
                }
            }
            if (obj != null) {
                DahlUtils dahlUtils = INSTANCE;
                if (dahlUtils.shouldRedirectCallsOnLaunch() || z) {
                    dahlUtils.updateSessions(i, tL_authorization, arrayList);
                    SettingsRepository.Companion.currentInstance().putBoolean("redirect_calls_on_launch", false);
                } else {
                    DahlProxySettings.setRedirectCallsEnabled(false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final void showRedirectCallsAlertIfNeed(final Context context, final int i, final Place place) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(place, "place");
        if (FeatureManager.Companion.getInstance(UserConfig.getInstance(i).clientUserId).isStableCallsEnabled()) {
            DahlUtils dahlUtils = INSTANCE;
            if (dahlUtils.loginCooldownPeriodIsOver(i) && dahlUtils.callsAlertNotShowed(place.getValue())) {
                dahlUtils.getMobileSessions(i, new Function1() { // from class: ru.dahl.messenger.utils.DahlUtils$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DahlUtils.showRedirectCallsAlertIfNeed$lambda$17(context, i, place, (List) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showRedirectCallsAlertIfNeed$lambda$17(Context context, int i, Place place, List mobileSessions) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(mobileSessions, "mobileSessions");
        Iterator it = mobileSessions.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if ((((TLRPC.TL_authorization) next).flags & 1) != 0) {
                break;
            }
        }
        TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) next;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : mobileSessions) {
            if (!Intrinsics.areEqual((TLRPC.TL_authorization) obj2, tL_authorization)) {
                arrayList.add(obj2);
            }
        }
        Iterator it2 = mobileSessions.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (!((TLRPC.TL_authorization) next2).call_requests_disabled) {
                obj = next2;
                break;
            }
        }
        if (obj != null && tL_authorization != null) {
            INSTANCE.showRedirectCallsAlertIfNeed(context, i, tL_authorization, arrayList, place.getValue());
        }
        return Unit.INSTANCE;
    }

    public final void getMobileSessions(int i, final Function1 onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        final ArrayList arrayList = new ArrayList();
        ConnectionsManager.getInstance(i).sendRequest(new TL_account$getAuthorizations(), new RequestDelegate() { // from class: ru.dahl.messenger.utils.DahlUtils$$ExternalSyntheticLambda6
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                DahlUtils.getMobileSessions$lambda$20(arrayList, onSuccess, tLObject, tL_error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMobileSessions$lambda$20(final ArrayList arrayList, final Function1 function1, final TLObject tLObject, final TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.utils.DahlUtils$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                DahlUtils.getMobileSessions$lambda$20$lambda$19(tL_error, arrayList, tLObject, function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMobileSessions$lambda$20$lambda$19(TLRPC.TL_error tL_error, ArrayList arrayList, TLObject tLObject, Function1 function1) {
        if (tL_error == null) {
            arrayList.clear();
            Intrinsics.checkNotNull(tLObject, "null cannot be cast to non-null type org.telegram.tgnet.tl.TL_account.authorizations");
            ArrayList authorizations = ((TL_account$authorizations) tLObject).authorizations;
            Intrinsics.checkNotNullExpressionValue(authorizations, "authorizations");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : authorizations) {
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                if (StringsKt.equals(tL_authorization.platform, "Android", true) || StringsKt.equals(tL_authorization.platform, "iOS", true)) {
                    arrayList2.add(obj);
                }
            }
            function1.invoke(arrayList2);
        }
    }

    public static final void recordLastTelegaCallId(long j) {
        SettingsRepository.Companion.currentInstance().putLong("lastCallId", j);
    }

    public static final long getLastTelegaCallId() {
        return SettingsRepository.Companion.currentInstance().getLong("lastCallId", 0L);
    }

    private final boolean callsAlertNotShowed(String str) {
        SettingsRepository settingsRepositoryCurrentInstance = SettingsRepository.Companion.currentInstance();
        return !settingsRepositoryCurrentInstance.getBoolean("callsAlertShowed_" + str, false);
    }

    private final boolean shouldRedirectCallsOnLaunch() {
        return SettingsRepository.Companion.currentInstance().getBoolean("redirect_calls_on_launch", true);
    }

    private final boolean loginCooldownPeriodIsOver(int i) {
        return Instant.ofEpochSecond(UserConfig.getInstance(i).loginTime).isBefore(Instant.now().f(24L, ChronoUnit.HOURS).f(5L, ChronoUnit.MINUTES));
    }

    private final void showRedirectCallsAlertIfNeed(Context context, final int i, final TLRPC.TL_authorization tL_authorization, final List<? extends TLRPC.TL_authorization> list, String str) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setTitle(LocaleController.getString(R.string.RedirectCallsTitle)).setMessage(LocaleController.getString(R.string.RedirectCallsMessage)).setPositiveButton(LocaleController.getString(R.string.Enable), new AlertDialog.OnButtonClickListener() { // from class: ru.dahl.messenger.utils.DahlUtils$$ExternalSyntheticLambda7
            @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
            public final void onClick(AlertDialog alertDialog, int i2) {
                DahlUtils.showRedirectCallsAlertIfNeed$lambda$21(i, tL_authorization, list, alertDialog, i2);
            }
        }).setNegativeButton(LocaleController.getString(R.string.ContactsPermissionAlertNotNow), null).create();
        BaseFragment safeLastFragment = LaunchActivity.getSafeLastFragment();
        if (safeLastFragment != null) {
            safeLastFragment.showDialog(alertDialogCreate);
        }
        if (Intrinsics.areEqual(str, Place.OnReturn.getValue())) {
            Place place = Place.AfterLogin;
            if (callsAlertNotShowed(place.getValue())) {
                SettingsRepository.Companion.currentInstance().putBoolean("callsAlertShowed_" + place.getValue(), true);
            }
        }
        SettingsRepository.Companion.currentInstance().putBoolean("callsAlertShowed_" + str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRedirectCallsAlertIfNeed$lambda$21(int i, TLRPC.TL_authorization tL_authorization, List list, AlertDialog alertDialog, int i2) {
        INSTANCE.updateSessions(i, tL_authorization, list);
    }

    private final void updateSession(int i, TLRPC.TL_authorization tL_authorization) {
        TL_account$changeAuthorizationSettings tL_account$changeAuthorizationSettings = new TL_account$changeAuthorizationSettings();
        tL_account$changeAuthorizationSettings.encrypted_requests_disabled = tL_authorization.encrypted_requests_disabled;
        tL_account$changeAuthorizationSettings.call_requests_disabled = tL_authorization.call_requests_disabled;
        tL_account$changeAuthorizationSettings.flags = 3;
        tL_account$changeAuthorizationSettings.hash = tL_authorization.hash;
        ConnectionsManager.getInstance(i).sendRequest(tL_account$changeAuthorizationSettings, new RequestDelegate() { // from class: ru.dahl.messenger.utils.DahlUtils$$ExternalSyntheticLambda10
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                DahlUtils.updateSession$lambda$23(tLObject, tL_error);
            }
        });
    }

    public static final void enableP2PCalls(int i) {
        if (ContactsController.getInstance(i).getLoadingPrivacyInfo(3) || (AccountInstance.getInstance(i).getContactsController().getPrivacyRules(3).get(0) instanceof TLRPC.TL_privacyValueDisallowAll)) {
            TL_account$setPrivacy tL_account$setPrivacy = new TL_account$setPrivacy();
            tL_account$setPrivacy.key = new TLRPC.TL_inputPrivacyKeyPhoneP2P();
            tL_account$setPrivacy.rules.add(new TLRPC.TL_inputPrivacyValueAllowAll());
            ConnectionsManager.getInstance(UserConfig.selectedAccount).sendRequest(tL_account$setPrivacy, new RequestDelegate() { // from class: ru.dahl.messenger.utils.DahlUtils$$ExternalSyntheticLambda11
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    DahlUtils.enableP2PCalls$lambda$25(tLObject, tL_error);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableP2PCalls$lambda$25(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.utils.DahlUtils$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                DahlUtils.enableP2PCalls$lambda$25$lambda$24(tL_error, tLObject);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableP2PCalls$lambda$25$lambda$24(TLRPC.TL_error tL_error, TLObject tLObject) {
        if (tL_error == null) {
            TL_account$privacyRules tL_account$privacyRules = tLObject instanceof TL_account$privacyRules ? (TL_account$privacyRules) tLObject : null;
            if (tL_account$privacyRules == null) {
                return;
            }
            MessagesController.getInstance(UserConfig.selectedAccount).putUsers(tL_account$privacyRules.users, false);
            MessagesController.getInstance(UserConfig.selectedAccount).putChats(tL_account$privacyRules.chats, false);
            ContactsController.getInstance(UserConfig.selectedAccount).setPrivacyRules(tL_account$privacyRules.rules, 3);
            return;
        }
        FileLog.e("Telega P2P calls enabling error!", new Exception(tL_error.code + " " + tL_error.text));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList<TLRPC.User> mapTLContactToUser(ArrayList<TLRPC.TL_contact> contactsContacts, int i) {
        Intrinsics.checkNotNullParameter(contactsContacts, "contactsContacts");
        long j = UserConfig.getInstance(i).clientUserId;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(contactsContacts, 10));
        Iterator<T> it = contactsContacts.iterator();
        while (it.hasNext()) {
            arrayList.add(MessagesController.getInstance(i).getUser(Long.valueOf(((TLRPC.TL_contact) it.next()).user_id)));
        }
        ArrayList<TLRPC.User> arrayList2 = new ArrayList<>();
        for (Object obj : arrayList) {
            if (((TLRPC.User) obj).id != j) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static final String getParticipantName(int i, TLRPC.GroupCallParticipant participant) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        String shortName = DialogObject.getShortName(i, DialogObject.getPeerDialogId(participant.peer));
        Intrinsics.checkNotNullExpressionValue(shortName, "getShortName(...)");
        if (!TextUtils.isEmpty(shortName)) {
            return shortName;
        }
        String str = participant.displayName;
        if (str != null) {
            return str;
        }
        String string = LocaleController.getString(R.string.UnknownContact);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.telegram.tgnet.TLRPC.TL_user createUser(org.telegram.tgnet.TLRPC.GroupCallParticipant r6) {
        /*
            java.lang.String r0 = "participant"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r6.displayName
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L10
            java.lang.String r0 = r6.displayName
            goto L16
        L10:
            int r0 = org.telegram.messenger.R.string.UnknownContact
            java.lang.String r0 = org.telegram.messenger.LocaleController.getString(r0)
        L16:
            org.telegram.tgnet.TLRPC$TL_user r1 = new org.telegram.tgnet.TLRPC$TL_user
            r1.<init>()
            org.telegram.tgnet.TLRPC$Peer r6 = r6.peer
            long r2 = org.telegram.messenger.MessageObject.getPeerId(r6)
            r1.id = r2
            r6 = 1
            r2 = 0
            if (r0 == 0) goto L6e
            kotlin.text.Regex r3 = new kotlin.text.Regex
            java.lang.String r4 = " "
            r3.<init>(r4)
            java.util.List r3 = r3.split(r0, r2)
            if (r3 == 0) goto L6e
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L5f
            int r4 = r3.size()
            java.util.ListIterator r4 = r3.listIterator(r4)
        L42:
            boolean r5 = r4.hasPrevious()
            if (r5 == 0) goto L5f
            java.lang.Object r5 = r4.previous()
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 != 0) goto L55
            goto L42
        L55:
            int r4 = r4.nextIndex()
            int r4 = r4 + r6
            java.util.List r3 = kotlin.collections.CollectionsKt.take(r3, r4)
            goto L63
        L5f:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L63:
            if (r3 == 0) goto L6e
            java.lang.String[] r4 = new java.lang.String[r2]
            java.lang.Object[] r3 = r3.toArray(r4)
            java.lang.String[] r3 = (java.lang.String[]) r3
            goto L6f
        L6e:
            r3 = 0
        L6f:
            if (r3 == 0) goto L7e
            int r4 = r3.length
            r5 = 2
            if (r4 != r5) goto L7e
            r0 = r3[r2]
            r1.first_name = r0
            r6 = r3[r6]
            r1.last_name = r6
            goto L80
        L7e:
            r1.first_name = r0
        L80:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.utils.DahlUtils.createUser(org.telegram.tgnet.TLRPC$GroupCallParticipant):org.telegram.tgnet.TLRPC$TL_user");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList<TLRPC.Dialog> filterChatParticipants(List<? extends TLRPC.Dialog> dialogs, List<? extends TLRPC.ChatParticipant> chatParticipants, long j) {
        Intrinsics.checkNotNullParameter(dialogs, "dialogs");
        Intrinsics.checkNotNullParameter(chatParticipants, "chatParticipants");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(chatParticipants, 10));
        Iterator<T> it = chatParticipants.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((TLRPC.ChatParticipant) it.next()).user_id));
        }
        Set set = CollectionsKt.toSet(arrayList);
        ArrayList<TLRPC.Dialog> arrayList2 = new ArrayList<>();
        for (Object obj : dialogs) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (set.contains(Long.valueOf(dialog.id)) && dialog.id != j) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final void updateSessions(int i, TLRPC.TL_authorization tL_authorization, List<? extends TLRPC.TL_authorization> list) {
        for (TLRPC.TL_authorization tL_authorization2 : list) {
            tL_authorization2.call_requests_disabled = true;
            INSTANCE.updateSession(i, tL_authorization2);
        }
        tL_authorization.call_requests_disabled = false;
        updateSession(i, tL_authorization);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList<TLRPC.Dialog> mapParticipantsToDialogs(ArrayList<TLRPC.ChatParticipant> participants, long j, int i) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(participants, 10));
        for (TLRPC.ChatParticipant chatParticipant : participants) {
            arrayList.add(chatParticipant.user_id == j ? null : (TLRPC.Dialog) MessagesController.getInstance(i).dialogs_dict.get(chatParticipant.user_id));
        }
        ArrayList<TLRPC.Dialog> arrayList2 = new ArrayList<>();
        for (Object obj : arrayList) {
            if (((TLRPC.Dialog) obj) != null) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
