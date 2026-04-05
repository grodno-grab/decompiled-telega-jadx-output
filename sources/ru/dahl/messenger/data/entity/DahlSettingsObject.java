package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.tgnet.TLObject;
import ru.dahl.messenger.wall.data.repository.WallRepository;

/* JADX INFO: compiled from: DahlSettingsObject.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlSettingsObject {

    @SerializedName("message_menu_save_sound")
    private final boolean allowDownload;

    @SerializedName("message_menu_forward")
    private final boolean allowForward;

    @SerializedName("message_menu_reply")
    private final boolean allowReply;

    @SerializedName("message_menu_report")
    private final boolean allowReport;

    @SerializedName("android_nav_calls")
    private final boolean androidNavCalls;

    @SerializedName("android_nav_contacts")
    private final boolean androidNavContacts;

    @SerializedName("android_nav_new_group")
    private final boolean androidNavNewGroup;

    @SerializedName("android_nav_profile")
    private final boolean androidNavProfile;

    @SerializedName("android_nav_proxy")
    private final boolean androidNavProxy;

    @SerializedName("android_nav_saved_msgs")
    private final boolean androidNavSavedMsgs;

    @SerializedName("android_nav_status")
    private final boolean androidNavStatus;

    @SerializedName("android_nav_tg_features")
    private final boolean androidNavTgFeatures;

    @SerializedName("android_nav_wall")
    private final boolean androidNavWall;

    @SerializedName("android_nav_wallet")
    private final boolean androidNavWallet;

    @SerializedName("call_confirmation")
    private final boolean callConfirmation;

    @SerializedName("chat_fullscreen_input")
    private final boolean chatFullscreenInput;

    @SerializedName("chats_formatting_panel_enabled")
    private final boolean chatsFormattingPanelEnabled;

    @SerializedName("chats_message_double_tap_action_type")
    private final int chatsMessageDoubleTapActionType;

    @SerializedName("message_menu_saved")
    private final boolean forwardToSaved;

    @SerializedName("message_menu_forward_without_name")
    private final boolean forwardWithoutName;

    @SerializedName("android_premium_hide_help_block")
    private final boolean hideHelpBlock;

    @SerializedName("android_premium_hide_block")
    private final boolean hidePremiumBlock;

    @SerializedName("android_keyboard_hiding_enabled")
    private final boolean keyboardHidingEnabled;

    @SerializedName("premium_show_animated_avatar")
    private final boolean premiumShowAnimatedAvatar;

    @SerializedName("premium_show_animated_reactions")
    private final boolean premiumShowAnimatedReactions;

    @SerializedName("premium_show_animated_sticker")
    private final boolean premiumShowAnimatedSticker;

    @SerializedName("premium_show_status_icon")
    private final boolean premiumShowStatusIcon;

    @SerializedName("message_menu_reply_privately")
    private final boolean replyPersonally;

    @SerializedName("send_audio_confirmation")
    private final boolean sendAudioConfirmation;

    @SerializedName("show_recent_chats")
    private final boolean showRecentChats;

    @SerializedName("android_stories_hide_in_archive")
    private final boolean storiesHideInArchive;

    @SerializedName("stories_hide_publish_button")
    private final boolean storiesHidePublishButton;

    @SerializedName("stories_hide_stories")
    private final boolean storiesHideStories;

    @SerializedName("stories_hide_viewed_stories")
    private final boolean storiesHideViewedStories;

    @SerializedName("video_message_camera_type")
    private final int videoMessageCamera;

    @SerializedName(WallRepository.KEY_EXCLUDED_CHANNELS)
    private final List<Long> wallExcludedChannels;

    @SerializedName("wall_mark_as_read")
    private final boolean wallMarkAsRead;

    @SerializedName(WallRepository.KEY_ARCHIVED_CHANNELS)
    private final boolean wallShowArchivedChannels;

    @SerializedName("android_wall_show_in_chats")
    private final boolean wallShowInChats;

    public DahlSettingsObject() {
        this(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, false, false, 0, false, false, false, -1, 127, null);
    }

    public final boolean component1() {
        return this.androidNavProxy;
    }

    public final boolean component10() {
        return this.androidNavWall;
    }

    public final boolean component11() {
        return this.hideHelpBlock;
    }

    public final boolean component12() {
        return this.hidePremiumBlock;
    }

    public final boolean component13() {
        return this.premiumShowStatusIcon;
    }

    public final boolean component14() {
        return this.premiumShowAnimatedAvatar;
    }

    public final boolean component15() {
        return this.premiumShowAnimatedReactions;
    }

    public final boolean component16() {
        return this.premiumShowAnimatedSticker;
    }

    public final boolean component17() {
        return this.wallMarkAsRead;
    }

    public final boolean component18() {
        return this.wallShowArchivedChannels;
    }

    public final List<Long> component19() {
        return this.wallExcludedChannels;
    }

    public final boolean component2() {
        return this.androidNavProfile;
    }

    public final boolean component20() {
        return this.wallShowInChats;
    }

    public final boolean component21() {
        return this.allowDownload;
    }

    public final boolean component22() {
        return this.allowReply;
    }

    public final boolean component23() {
        return this.allowReport;
    }

    public final boolean component24() {
        return this.allowForward;
    }

    public final boolean component25() {
        return this.forwardWithoutName;
    }

    public final boolean component26() {
        return this.forwardToSaved;
    }

    public final boolean component27() {
        return this.replyPersonally;
    }

    public final boolean component28() {
        return this.storiesHidePublishButton;
    }

    public final boolean component29() {
        return this.storiesHideStories;
    }

    public final boolean component3() {
        return this.androidNavStatus;
    }

    public final boolean component30() {
        return this.storiesHideViewedStories;
    }

    public final boolean component31() {
        return this.storiesHideInArchive;
    }

    public final boolean component32() {
        return this.chatsFormattingPanelEnabled;
    }

    public final int component33() {
        return this.chatsMessageDoubleTapActionType;
    }

    public final boolean component34() {
        return this.sendAudioConfirmation;
    }

    public final boolean component35() {
        return this.callConfirmation;
    }

    public final int component36() {
        return this.videoMessageCamera;
    }

    public final boolean component37() {
        return this.showRecentChats;
    }

    public final boolean component38() {
        return this.chatFullscreenInput;
    }

    public final boolean component39() {
        return this.keyboardHidingEnabled;
    }

    public final boolean component4() {
        return this.androidNavWallet;
    }

    public final boolean component5() {
        return this.androidNavNewGroup;
    }

    public final boolean component6() {
        return this.androidNavContacts;
    }

    public final boolean component7() {
        return this.androidNavCalls;
    }

    public final boolean component8() {
        return this.androidNavSavedMsgs;
    }

    public final boolean component9() {
        return this.androidNavTgFeatures;
    }

    public final DahlSettingsObject copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, List<Long> wallExcludedChannels, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, boolean z30, boolean z31, int i, boolean z32, boolean z33, int i2, boolean z34, boolean z35, boolean z36) {
        Intrinsics.checkNotNullParameter(wallExcludedChannels, "wallExcludedChannels");
        return new DahlSettingsObject(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, wallExcludedChannels, z19, z20, z21, z22, z23, z24, z25, z26, z27, z28, z29, z30, z31, i, z32, z33, i2, z34, z35, z36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DahlSettingsObject)) {
            return false;
        }
        DahlSettingsObject dahlSettingsObject = (DahlSettingsObject) obj;
        return this.androidNavProxy == dahlSettingsObject.androidNavProxy && this.androidNavProfile == dahlSettingsObject.androidNavProfile && this.androidNavStatus == dahlSettingsObject.androidNavStatus && this.androidNavWallet == dahlSettingsObject.androidNavWallet && this.androidNavNewGroup == dahlSettingsObject.androidNavNewGroup && this.androidNavContacts == dahlSettingsObject.androidNavContacts && this.androidNavCalls == dahlSettingsObject.androidNavCalls && this.androidNavSavedMsgs == dahlSettingsObject.androidNavSavedMsgs && this.androidNavTgFeatures == dahlSettingsObject.androidNavTgFeatures && this.androidNavWall == dahlSettingsObject.androidNavWall && this.hideHelpBlock == dahlSettingsObject.hideHelpBlock && this.hidePremiumBlock == dahlSettingsObject.hidePremiumBlock && this.premiumShowStatusIcon == dahlSettingsObject.premiumShowStatusIcon && this.premiumShowAnimatedAvatar == dahlSettingsObject.premiumShowAnimatedAvatar && this.premiumShowAnimatedReactions == dahlSettingsObject.premiumShowAnimatedReactions && this.premiumShowAnimatedSticker == dahlSettingsObject.premiumShowAnimatedSticker && this.wallMarkAsRead == dahlSettingsObject.wallMarkAsRead && this.wallShowArchivedChannels == dahlSettingsObject.wallShowArchivedChannels && Intrinsics.areEqual(this.wallExcludedChannels, dahlSettingsObject.wallExcludedChannels) && this.wallShowInChats == dahlSettingsObject.wallShowInChats && this.allowDownload == dahlSettingsObject.allowDownload && this.allowReply == dahlSettingsObject.allowReply && this.allowReport == dahlSettingsObject.allowReport && this.allowForward == dahlSettingsObject.allowForward && this.forwardWithoutName == dahlSettingsObject.forwardWithoutName && this.forwardToSaved == dahlSettingsObject.forwardToSaved && this.replyPersonally == dahlSettingsObject.replyPersonally && this.storiesHidePublishButton == dahlSettingsObject.storiesHidePublishButton && this.storiesHideStories == dahlSettingsObject.storiesHideStories && this.storiesHideViewedStories == dahlSettingsObject.storiesHideViewedStories && this.storiesHideInArchive == dahlSettingsObject.storiesHideInArchive && this.chatsFormattingPanelEnabled == dahlSettingsObject.chatsFormattingPanelEnabled && this.chatsMessageDoubleTapActionType == dahlSettingsObject.chatsMessageDoubleTapActionType && this.sendAudioConfirmation == dahlSettingsObject.sendAudioConfirmation && this.callConfirmation == dahlSettingsObject.callConfirmation && this.videoMessageCamera == dahlSettingsObject.videoMessageCamera && this.showRecentChats == dahlSettingsObject.showRecentChats && this.chatFullscreenInput == dahlSettingsObject.chatFullscreenInput && this.keyboardHidingEnabled == dahlSettingsObject.keyboardHidingEnabled;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Boolean.hashCode(this.androidNavProxy) * 31) + Boolean.hashCode(this.androidNavProfile)) * 31) + Boolean.hashCode(this.androidNavStatus)) * 31) + Boolean.hashCode(this.androidNavWallet)) * 31) + Boolean.hashCode(this.androidNavNewGroup)) * 31) + Boolean.hashCode(this.androidNavContacts)) * 31) + Boolean.hashCode(this.androidNavCalls)) * 31) + Boolean.hashCode(this.androidNavSavedMsgs)) * 31) + Boolean.hashCode(this.androidNavTgFeatures)) * 31) + Boolean.hashCode(this.androidNavWall)) * 31) + Boolean.hashCode(this.hideHelpBlock)) * 31) + Boolean.hashCode(this.hidePremiumBlock)) * 31) + Boolean.hashCode(this.premiumShowStatusIcon)) * 31) + Boolean.hashCode(this.premiumShowAnimatedAvatar)) * 31) + Boolean.hashCode(this.premiumShowAnimatedReactions)) * 31) + Boolean.hashCode(this.premiumShowAnimatedSticker)) * 31) + Boolean.hashCode(this.wallMarkAsRead)) * 31) + Boolean.hashCode(this.wallShowArchivedChannels)) * 31) + this.wallExcludedChannels.hashCode()) * 31) + Boolean.hashCode(this.wallShowInChats)) * 31) + Boolean.hashCode(this.allowDownload)) * 31) + Boolean.hashCode(this.allowReply)) * 31) + Boolean.hashCode(this.allowReport)) * 31) + Boolean.hashCode(this.allowForward)) * 31) + Boolean.hashCode(this.forwardWithoutName)) * 31) + Boolean.hashCode(this.forwardToSaved)) * 31) + Boolean.hashCode(this.replyPersonally)) * 31) + Boolean.hashCode(this.storiesHidePublishButton)) * 31) + Boolean.hashCode(this.storiesHideStories)) * 31) + Boolean.hashCode(this.storiesHideViewedStories)) * 31) + Boolean.hashCode(this.storiesHideInArchive)) * 31) + Boolean.hashCode(this.chatsFormattingPanelEnabled)) * 31) + Integer.hashCode(this.chatsMessageDoubleTapActionType)) * 31) + Boolean.hashCode(this.sendAudioConfirmation)) * 31) + Boolean.hashCode(this.callConfirmation)) * 31) + Integer.hashCode(this.videoMessageCamera)) * 31) + Boolean.hashCode(this.showRecentChats)) * 31) + Boolean.hashCode(this.chatFullscreenInput)) * 31) + Boolean.hashCode(this.keyboardHidingEnabled);
    }

    public String toString() {
        return "DahlSettingsObject(androidNavProxy=" + this.androidNavProxy + ", androidNavProfile=" + this.androidNavProfile + ", androidNavStatus=" + this.androidNavStatus + ", androidNavWallet=" + this.androidNavWallet + ", androidNavNewGroup=" + this.androidNavNewGroup + ", androidNavContacts=" + this.androidNavContacts + ", androidNavCalls=" + this.androidNavCalls + ", androidNavSavedMsgs=" + this.androidNavSavedMsgs + ", androidNavTgFeatures=" + this.androidNavTgFeatures + ", androidNavWall=" + this.androidNavWall + ", hideHelpBlock=" + this.hideHelpBlock + ", hidePremiumBlock=" + this.hidePremiumBlock + ", premiumShowStatusIcon=" + this.premiumShowStatusIcon + ", premiumShowAnimatedAvatar=" + this.premiumShowAnimatedAvatar + ", premiumShowAnimatedReactions=" + this.premiumShowAnimatedReactions + ", premiumShowAnimatedSticker=" + this.premiumShowAnimatedSticker + ", wallMarkAsRead=" + this.wallMarkAsRead + ", wallShowArchivedChannels=" + this.wallShowArchivedChannels + ", wallExcludedChannels=" + this.wallExcludedChannels + ", wallShowInChats=" + this.wallShowInChats + ", allowDownload=" + this.allowDownload + ", allowReply=" + this.allowReply + ", allowReport=" + this.allowReport + ", allowForward=" + this.allowForward + ", forwardWithoutName=" + this.forwardWithoutName + ", forwardToSaved=" + this.forwardToSaved + ", replyPersonally=" + this.replyPersonally + ", storiesHidePublishButton=" + this.storiesHidePublishButton + ", storiesHideStories=" + this.storiesHideStories + ", storiesHideViewedStories=" + this.storiesHideViewedStories + ", storiesHideInArchive=" + this.storiesHideInArchive + ", chatsFormattingPanelEnabled=" + this.chatsFormattingPanelEnabled + ", chatsMessageDoubleTapActionType=" + this.chatsMessageDoubleTapActionType + ", sendAudioConfirmation=" + this.sendAudioConfirmation + ", callConfirmation=" + this.callConfirmation + ", videoMessageCamera=" + this.videoMessageCamera + ", showRecentChats=" + this.showRecentChats + ", chatFullscreenInput=" + this.chatFullscreenInput + ", keyboardHidingEnabled=" + this.keyboardHidingEnabled + ")";
    }

    public DahlSettingsObject(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, List<Long> wallExcludedChannels, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, boolean z30, boolean z31, int i, boolean z32, boolean z33, int i2, boolean z34, boolean z35, boolean z36) {
        Intrinsics.checkNotNullParameter(wallExcludedChannels, "wallExcludedChannels");
        this.androidNavProxy = z;
        this.androidNavProfile = z2;
        this.androidNavStatus = z3;
        this.androidNavWallet = z4;
        this.androidNavNewGroup = z5;
        this.androidNavContacts = z6;
        this.androidNavCalls = z7;
        this.androidNavSavedMsgs = z8;
        this.androidNavTgFeatures = z9;
        this.androidNavWall = z10;
        this.hideHelpBlock = z11;
        this.hidePremiumBlock = z12;
        this.premiumShowStatusIcon = z13;
        this.premiumShowAnimatedAvatar = z14;
        this.premiumShowAnimatedReactions = z15;
        this.premiumShowAnimatedSticker = z16;
        this.wallMarkAsRead = z17;
        this.wallShowArchivedChannels = z18;
        this.wallExcludedChannels = wallExcludedChannels;
        this.wallShowInChats = z19;
        this.allowDownload = z20;
        this.allowReply = z21;
        this.allowReport = z22;
        this.allowForward = z23;
        this.forwardWithoutName = z24;
        this.forwardToSaved = z25;
        this.replyPersonally = z26;
        this.storiesHidePublishButton = z27;
        this.storiesHideStories = z28;
        this.storiesHideViewedStories = z29;
        this.storiesHideInArchive = z30;
        this.chatsFormattingPanelEnabled = z31;
        this.chatsMessageDoubleTapActionType = i;
        this.sendAudioConfirmation = z32;
        this.callConfirmation = z33;
        this.videoMessageCamera = i2;
        this.showRecentChats = z34;
        this.chatFullscreenInput = z35;
        this.keyboardHidingEnabled = z36;
    }

    public final boolean getAndroidNavProxy() {
        return this.androidNavProxy;
    }

    public final boolean getAndroidNavProfile() {
        return this.androidNavProfile;
    }

    public final boolean getAndroidNavStatus() {
        return this.androidNavStatus;
    }

    public final boolean getAndroidNavWallet() {
        return this.androidNavWallet;
    }

    public final boolean getAndroidNavNewGroup() {
        return this.androidNavNewGroup;
    }

    public final boolean getAndroidNavContacts() {
        return this.androidNavContacts;
    }

    public final boolean getAndroidNavCalls() {
        return this.androidNavCalls;
    }

    public final boolean getAndroidNavSavedMsgs() {
        return this.androidNavSavedMsgs;
    }

    public final boolean getAndroidNavTgFeatures() {
        return this.androidNavTgFeatures;
    }

    public final boolean getAndroidNavWall() {
        return this.androidNavWall;
    }

    public final boolean getHideHelpBlock() {
        return this.hideHelpBlock;
    }

    public final boolean getHidePremiumBlock() {
        return this.hidePremiumBlock;
    }

    public final boolean getPremiumShowStatusIcon() {
        return this.premiumShowStatusIcon;
    }

    public final boolean getPremiumShowAnimatedAvatar() {
        return this.premiumShowAnimatedAvatar;
    }

    public final boolean getPremiumShowAnimatedReactions() {
        return this.premiumShowAnimatedReactions;
    }

    public final boolean getPremiumShowAnimatedSticker() {
        return this.premiumShowAnimatedSticker;
    }

    public final boolean getWallMarkAsRead() {
        return this.wallMarkAsRead;
    }

    public final boolean getWallShowArchivedChannels() {
        return this.wallShowArchivedChannels;
    }

    public /* synthetic */ DahlSettingsObject(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, List list, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, boolean z30, boolean z31, int i, boolean z32, boolean z33, int i2, boolean z34, boolean z35, boolean z36, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? false : z2, (i3 & 4) != 0 ? false : z3, (i3 & 8) != 0 ? false : z4, (i3 & 16) != 0 ? false : z5, (i3 & 32) != 0 ? false : z6, (i3 & 64) != 0 ? false : z7, (i3 & 128) != 0 ? false : z8, (i3 & 256) != 0 ? false : z9, (i3 & 512) != 0 ? false : z10, (i3 & 1024) != 0 ? false : z11, (i3 & 2048) != 0 ? false : z12, (i3 & 4096) != 0 ? false : z13, (i3 & 8192) != 0 ? false : z14, (i3 & 16384) != 0 ? false : z15, (i3 & 32768) != 0 ? false : z16, (i3 & 65536) != 0 ? true : z17, (i3 & 131072) != 0 ? false : z18, (i3 & 262144) != 0 ? CollectionsKt.emptyList() : list, (i3 & TLObject.FLAG_19) != 0 ? true : z19, (i3 & 1048576) != 0 ? true : z20, (i3 & TLObject.FLAG_21) != 0 ? true : z21, (i3 & TLObject.FLAG_22) != 0 ? true : z22, (i3 & TLObject.FLAG_23) != 0 ? false : z23, (i3 & 16777216) != 0 ? false : z24, (i3 & 33554432) != 0 ? false : z25, (i3 & 67108864) != 0 ? false : z26, (i3 & TLObject.FLAG_27) != 0 ? false : z27, (i3 & TLObject.FLAG_28) != 0 ? false : z28, (i3 & TLObject.FLAG_29) != 0 ? false : z29, (i3 & TLObject.FLAG_30) != 0 ? false : z30, (i3 & Integer.MIN_VALUE) != 0 ? false : z31, (i4 & 1) == 0 ? i : 1, (i4 & 2) != 0 ? false : z32, (i4 & 4) != 0 ? false : z33, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? false : z34, (i4 & 32) != 0 ? false : z35, (i4 & 64) != 0 ? false : z36);
    }

    public final List<Long> getWallExcludedChannels() {
        return this.wallExcludedChannels;
    }

    public final boolean getWallShowInChats() {
        return this.wallShowInChats;
    }

    public final boolean getAllowDownload() {
        return this.allowDownload;
    }

    public final boolean getAllowReply() {
        return this.allowReply;
    }

    public final boolean getAllowReport() {
        return this.allowReport;
    }

    public final boolean getAllowForward() {
        return this.allowForward;
    }

    public final boolean getForwardWithoutName() {
        return this.forwardWithoutName;
    }

    public final boolean getForwardToSaved() {
        return this.forwardToSaved;
    }

    public final boolean getReplyPersonally() {
        return this.replyPersonally;
    }

    public final boolean getStoriesHidePublishButton() {
        return this.storiesHidePublishButton;
    }

    public final boolean getStoriesHideStories() {
        return this.storiesHideStories;
    }

    public final boolean getStoriesHideViewedStories() {
        return this.storiesHideViewedStories;
    }

    public final boolean getStoriesHideInArchive() {
        return this.storiesHideInArchive;
    }

    public final boolean getChatsFormattingPanelEnabled() {
        return this.chatsFormattingPanelEnabled;
    }

    public final int getChatsMessageDoubleTapActionType() {
        return this.chatsMessageDoubleTapActionType;
    }

    public final boolean getSendAudioConfirmation() {
        return this.sendAudioConfirmation;
    }

    public final boolean getCallConfirmation() {
        return this.callConfirmation;
    }

    public final int getVideoMessageCamera() {
        return this.videoMessageCamera;
    }

    public final boolean getShowRecentChats() {
        return this.showRecentChats;
    }

    public final boolean getChatFullscreenInput() {
        return this.chatFullscreenInput;
    }

    public final boolean getKeyboardHidingEnabled() {
        return this.keyboardHidingEnabled;
    }
}
