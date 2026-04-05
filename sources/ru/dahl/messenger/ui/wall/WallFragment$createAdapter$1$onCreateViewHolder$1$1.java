package ru.dahl.messenger.ui.wall;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.BotInlineKeyboard;
import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.AvatarPreviewer;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ProfileActivity;

/* JADX INFO: compiled from: WallFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WallFragment$createAdapter$1$onCreateViewHolder$1$1 extends ChatActivity.ChatMessageCellDelegate {
    final /* synthetic */ WallFragment this$0;

    /* JADX INFO: compiled from: WallFragment.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AvatarPreviewer.MenuItem.values().length];
            try {
                iArr[AvatarPreviewer.MenuItem.OPEN_PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AvatarPreviewer.MenuItem.OPEN_CHANNEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AvatarPreviewer.MenuItem.EXCLUDE_CHANNEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AvatarPreviewer.MenuItem.LEAVE_CHANNEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // org.telegram.ui.Cells.ChatMessageCell.ChatMessageCellDelegate
    public /* bridge */ /* synthetic */ void didLongPressCustomBotButton(ChatMessageCell chatMessageCell, BotInlineKeyboard.ButtonCustom buttonCustom) {
        super.didLongPressCustomBotButton(chatMessageCell, buttonCustom);
    }

    @Override // org.telegram.ui.Cells.ChatMessageCell.ChatMessageCellDelegate
    public /* bridge */ /* synthetic */ void didPressEmojiStatus() {
        super.didPressEmojiStatus();
    }

    @Override // org.telegram.ui.Cells.ChatMessageCell.ChatMessageCellDelegate
    public /* bridge */ /* synthetic */ boolean drawingVideoPlayerContainer() {
        return super.drawingVideoPlayerContainer();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WallFragment$createAdapter$1$onCreateViewHolder$1$1(WallFragment wallFragment) {
        super();
        this.this$0 = wallFragment;
    }

    @Override // org.telegram.ui.ChatActivity.ChatMessageCellDelegate, org.telegram.ui.Cells.ChatMessageCell.ChatMessageCellDelegate
    public void didPressCommentButton(ChatMessageCell cell) {
        MessageObject messageObject;
        ArrayList<MessageObject> arrayList;
        Intrinsics.checkNotNullParameter(cell, "cell");
        MessageObject.GroupedMessages currentMessagesGroup = cell.getCurrentMessagesGroup();
        if (currentMessagesGroup == null || (arrayList = currentMessagesGroup.messages) == null || (messageObject = (MessageObject) CollectionsKt.getOrNull(arrayList, 0)) == null) {
            messageObject = cell.getMessageObject();
        }
        MessageObject messageObject2 = messageObject;
        TLRPC.MessageReplies messageReplies = messageObject2.messageOwner.replies;
        this.this$0.openDiscussionMessageChat(cell.getCurrentChat().id, messageObject2, messageObject2.getId(), messageReplies != null ? messageReplies.channel_id : 0L, messageReplies != null ? messageReplies.read_max_id : -1, 0, null);
    }

    @Override // org.telegram.ui.Cells.ChatMessageCell.ChatMessageCellDelegate
    public void didPressDahlChannelButton(ChatMessageCell cell) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        TLRPC.Chat chat = this.this$0.getMessagesController().getChat(Long.valueOf(-cell.getMessageObject().getDialogId()));
        if (chat != null) {
            openChat(cell, chat, cell.getMessageObject().messageOwner.id, false);
        }
    }

    @Override // org.telegram.ui.ChatActivity.ChatMessageCellDelegate, org.telegram.ui.Cells.ChatMessageCell.ChatMessageCellDelegate
    public boolean didLongPressChannelAvatar(final ChatMessageCell chatMessageCell, final TLRPC.Chat chat, int i, float f, float f2) {
        AvatarPreviewer.Data dataOf;
        if (chat == null) {
            return false;
        }
        AvatarPreviewer.MenuItem[] menuItemArr = {AvatarPreviewer.MenuItem.OPEN_PROFILE, AvatarPreviewer.MenuItem.OPEN_CHANNEL, AvatarPreviewer.MenuItem.EXCLUDE_CHANNEL, AvatarPreviewer.MenuItem.LEAVE_CHANNEL};
        TLRPC.ChatFull chatFull = this.this$0.getMessagesController().getChatFull(chat.id);
        if (chatFull == null) {
            dataOf = AvatarPreviewer.Data.of(chat, ((BaseFragment) this.this$0).classGuid, (AvatarPreviewer.MenuItem[]) Arrays.copyOf(menuItemArr, 4));
        } else {
            dataOf = AvatarPreviewer.Data.of(chat, chatFull, (AvatarPreviewer.MenuItem[]) Arrays.copyOf(menuItemArr, 4));
        }
        if (!AvatarPreviewer.canPreview(dataOf)) {
            return false;
        }
        AvatarPreviewer avatarPreviewer = AvatarPreviewer.getInstance();
        View view = this.this$0.fragmentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        final WallFragment wallFragment = this.this$0;
        avatarPreviewer.show((ViewGroup) view, wallFragment.themeDelegate, dataOf, new AvatarPreviewer.Callback() { // from class: ru.dahl.messenger.ui.wall.WallFragment$createAdapter$1$onCreateViewHolder$1$1$$ExternalSyntheticLambda0
            @Override // org.telegram.ui.AvatarPreviewer.Callback
            public final void onMenuClick(AvatarPreviewer.MenuItem menuItem) {
                WallFragment$createAdapter$1$onCreateViewHolder$1$1.didLongPressChannelAvatar$lambda$1(chat, wallFragment, this, chatMessageCell, menuItem);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void didLongPressChannelAvatar$lambda$1(TLRPC.Chat chat, WallFragment wallFragment, WallFragment$createAdapter$1$onCreateViewHolder$1$1 wallFragment$createAdapter$1$onCreateViewHolder$1$1, ChatMessageCell chatMessageCell, AvatarPreviewer.MenuItem menuItem) {
        int i = menuItem == null ? -1 : WhenMappings.$EnumSwitchMapping$0[menuItem.ordinal()];
        if (i == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            wallFragment.presentFragment(new ProfileActivity(bundle));
        } else if (i == 2) {
            wallFragment$createAdapter$1$onCreateViewHolder$1$1.openChat(chatMessageCell, chat, 0, false);
        } else if (i == 3) {
            wallFragment.excludeChannel(chat);
        } else {
            if (i != 4) {
                return;
            }
            wallFragment.leaveChannelPressed(chat);
        }
    }
}
