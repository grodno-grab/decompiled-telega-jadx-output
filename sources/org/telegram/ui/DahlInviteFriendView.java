package org.telegram.ui;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.arch.core.util.Function;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.TextHelper;
import org.telegram.ui.Stories.recorder.HintView2;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: DahlInviteFriendView.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DahlInviteFriendView extends FrameLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DahlInviteFriendView(Context context, final long j, final Runnable sendMessage, final Runnable close, Theme.ResourcesProvider resourcesProvider, final String inviteLink, final boolean z, final FragmentActivity fragmentActivity) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sendMessage, "sendMessage");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(inviteLink, "inviteLink");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(AndroidUtilities.dp(14.0f), 0, AndroidUtilities.dp(14.0f), AndroidUtilities.dp(8.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.logo_round);
        linearLayout.addView(imageView, LayoutHelper.createLinear(80, 80, 1, 2, 21, 2, 13));
        int i = Theme.key_windowBackgroundWhiteBlackText;
        LinkSpanDrawable.LinksTextView linksTextViewMakeLinkTextView = TextHelper.makeLinkTextView(context, 20.0f, i, true, resourcesProvider);
        linksTextViewMakeLinkTextView.setText(LocaleController.getString(R.string.InviteFriendsToTelega));
        linksTextViewMakeLinkTextView.setGravity(17);
        linearLayout.addView(linksTextViewMakeLinkTextView, LayoutHelper.createLinear(-1, -2, 1, 2, 0, 2, 4));
        LinkSpanDrawable.LinksTextView linksTextViewMakeLinkTextView2 = TextHelper.makeLinkTextView(context, 14.0f, i, false, resourcesProvider);
        linksTextViewMakeLinkTextView2.setText(AndroidUtilities.replaceTags(LocaleController.getString(R.string.InviteFriendsDahlDescription)));
        linksTextViewMakeLinkTextView2.setGravity(17);
        linksTextViewMakeLinkTextView2.setMaxWidth(HintView2.cutInFancyHalf(linksTextViewMakeLinkTextView2.getText(), linksTextViewMakeLinkTextView2.getPaint()));
        linearLayout.addView(linksTextViewMakeLinkTextView2, LayoutHelper.createLinear(-1, -2, 1, 2, 0, 2, 23));
        Button button = new Button(context);
        button.setText(LocaleController.getString(R.string.InviteToDahl));
        button.setPadding(AndroidUtilities.dp(34.0f), 0, AndroidUtilities.dp(34.0f), 0);
        button.setGravity(17);
        button.setTextSize(1, 16.0f);
        button.setTypeface(AndroidUtilities.bold());
        button.setAllCaps(false);
        button.setTextColor(Theme.getColor(Theme.key_featuredStickers_buttonText));
        int iDp = AndroidUtilities.dp(6.0f);
        int i2 = Theme.key_dialogButton;
        button.setBackgroundDrawable(Theme.createSimpleSelectorRoundRectDrawable(iDp, Theme.getColor(i2), Theme.getColor(Theme.key_featuredStickers_addButtonPressed)));
        linearLayout.addView(button, LayoutHelper.createLinear(-1, 48, 2.0f, 16.0f, 2.0f, 0.0f));
        button.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.DahlInviteFriendView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DahlInviteFriendView._init_$lambda$0(z, j, sendMessage, close, view);
            }
        });
        TextView textView = new TextView(context);
        textView.setText(LocaleController.getString(z ? R.string.CopyInviteLink : R.string.DoNotShowInThisChat));
        textView.setPadding(AndroidUtilities.dp(34.0f), AndroidUtilities.dp(12.0f), AndroidUtilities.dp(34.0f), 0);
        textView.setGravity(17);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(AndroidUtilities.bold());
        textView.setTextColor(Theme.getColor(i2));
        linearLayout.addView(textView, LayoutHelper.createLinear(-1, 48, 2.0f, 10.0f, 2.0f, 0.0f));
        textView.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.DahlInviteFriendView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DahlInviteFriendView._init_$lambda$2(z, inviteLink, fragmentActivity, j, close, view);
            }
        });
        ImageButton imageButton = new ImageButton(context);
        imageButton.setBackground(null);
        if (Theme.isCurrentThemeDark()) {
            imageButton.setImageResource(R.drawable.close_fill_24_grey);
        } else {
            imageButton.setImageResource(R.drawable.close_fill_24_bright);
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.DahlInviteFriendView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DahlInviteFriendView._init_$lambda$3(z, close, view);
            }
        });
        addView(linearLayout, LayoutHelper.createFrame(-1, -2.0f, 0, 0.0f, 12.0f, 0.0f, 22.0f));
        addView(imageButton, LayoutHelper.createFrame(24, 24.0f, 8388661, 0.0f, 12.0f, 12.0f, 22.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(boolean z, long j, Runnable runnable, Runnable runnable2, View view) {
        HashMap map = new HashMap();
        map.put("count", "1");
        map.put("action_type", Tracker.InviteAnalyticsConstants.ACTION_TYPE_SEND);
        map.put("source", z ? Tracker.InviteAnalyticsConstants.SOURCE_IN_CHAT_ICON : Tracker.InviteAnalyticsConstants.SOURCE_CHAT_MODAL);
        DahlSettings.doNotShowInviteSheet(j);
        Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_ACTION_SUCCESS, map);
        runnable.run();
        runnable2.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(boolean z, String str, FragmentActivity fragmentActivity, long j, Runnable runnable, View view) {
        if (z) {
            Object systemService = ApplicationLoader.applicationContext.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("label", str));
            HashMap map = new HashMap();
            map.put("count", "1");
            map.put("action_type", Tracker.InviteAnalyticsConstants.ACTION_TYPE_COPY_LINK);
            map.put("source", Tracker.InviteAnalyticsConstants.SOURCE_IN_CHAT_ICON);
            Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_ACTION_SUCCESS, map);
            LaunchActivity launchActivity = fragmentActivity instanceof LaunchActivity ? (LaunchActivity) fragmentActivity : null;
            if (launchActivity != null) {
                launchActivity.showBulletin(new Function() { // from class: org.telegram.ui.DahlInviteFriendView$$ExternalSyntheticLambda3
                    @Override // androidx.arch.core.util.Function
                    public final Object apply(Object obj) {
                        return DahlInviteFriendView.lambda$2$lambda$1((BulletinFactory) obj);
                    }
                });
            }
        } else {
            HashMap map2 = new HashMap();
            map2.put("source", Tracker.InviteAnalyticsConstants.SOURCE_CHAT_MODAL);
            Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_MODAL_SUPPRESSED_PERMANENTLY, map2);
            DahlSettings.doNotShowInviteSheet(j);
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bulletin lambda$2$lambda$1(BulletinFactory bulletinFactory) {
        return bulletinFactory.createCopyLinkBulletin(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$3(boolean z, Runnable runnable, View view) {
        HashMap map = new HashMap();
        map.put("source", z ? Tracker.InviteAnalyticsConstants.SOURCE_IN_CHAT_ICON : Tracker.InviteAnalyticsConstants.SOURCE_CHAT_MODAL);
        Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_FLOW_CANCELLED, map);
        runnable.run();
    }
}
