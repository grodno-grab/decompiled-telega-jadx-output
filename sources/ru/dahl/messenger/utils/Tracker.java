package ru.dahl.messenger.utils;

import android.app.Application;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tracker.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Tracker {
    public static final String AD_TYPE_TEXT = "message_text";
    public static final String AD_TYPE_TEXT_MEDIA = "message_media";
    public static final String AD_TYPE_VIDEO = "video";
    public static final String EVENT_AD_CLICK = "tg_ads_click";
    public static final String EVENT_AD_IMPRESSION = "tg_ads_impression";
    public static final String EVENT_ALL_READ_WALL = "allreadWall";
    public static final String EVENT_AUTH_CALL_LOG_PERMISSION_GRANT = "auth_call_log_permission_grant";
    public static final String EVENT_AUTH_CALL_PERMISSION_GRANT = "auth_call_permission_grant";
    public static final String EVENT_AUTH_CLOUD_PASSWORD_SUCCESS = "auth_cloud_password_success";
    public static final String EVENT_AUTH_CODE_SUCCESS = "auth_code_success";
    public static final String EVENT_AUTH_ERROR = "auth_error";
    public static final String EVENT_AUTH_PHONE_SUBMIT = "auth_phone_submit";
    public static final String EVENT_AUTH_START = "auth_start";
    public static final String EVENT_AUTH_SUCCESS = "auth_success";
    public static final String EVENT_DISABLE_CHATS_WALL = "disableChatsWall";
    public static final String EVENT_DISABLE_MENU_WALL = "disableMenuWall";
    public static final String EVENT_ENABLE_CHATS_WALL = "enableChatsWall";
    public static final String EVENT_ENABLE_MENU_WALL = "enableMenuWall";
    public static final String EVENT_ONBOARDING_FINISH = "onboarding_finish";
    public static final String EVENT_ONBOARDING_SKIP = "onboarding_skip";
    public static final String EVENT_ONBOARDING_START = "onboarding_start";
    public static final String EVENT_OPEN_CHAT_WALL = "openChatWall";
    public static final String EVENT_OPEN_MENU_WALL = "openMenuWall";
    public static final String EVENT_OPEN_WALL = "openWall";
    public static final String EVENT_PROXY_POST_AUTH_AUTO_FAIL = "proxy_post_auth_auto_fail";
    public static final String EVENT_PROXY_POST_AUTH_AUTO_START = "proxy_post_auth_auto_start";
    public static final String EVENT_PROXY_PRE_AUTH_AUTO_FAIL = "proxy_pre_auth_auto_fail";
    public static final String EVENT_PROXY_PRE_AUTH_AUTO_START = "proxy_pre_auth_auto_start";
    public static final String EVENT_PROXY_PRE_AUTH_AUTO_SUCCESS = "proxy_pre_auth_auto_success";
    public static final String EVENT_PROXY_PRE_AUTH_MANUAL_FAIL = "proxy_pre_auth_manual_fail";
    public static final String EVENT_PROXY_PRE_AUTH_MANUAL_START = "proxy_pre_auth_manual_start";
    public static final String EVENT_PROXY_PRE_AUTH_MANUAL_SUCCESS = "proxy_pre_auth_manual_success";
    public static final String METHOD_CLOUD_PASSWORD = "cloud_password";
    public static final String METHOD_EMAIL = "email";
    public static final String METHOD_PASSWORD_RECOVER = "password_recover";
    public static final String METHOD_PHONE = "phone";
    public static final String METHOD_PHRASE = "phrase";
    public static final String METHOD_SIGNUP = "signup";
    public static final String METHOD_SMS = "sms";
    public static final String PARAM_AD_ID = "ad_id";
    public static final String PARAM_AD_TYPE = "ad_type";
    public static final String PARAM_AUTH_METHOD = "auth_method";
    public static final String PARAM_COUNTRY_CODE = "country_code";
    public static final String PARAM_ERROR_MESSAGE = "error_message";
    public static final String PARAM_ERROR_TYPE = "error_type";
    public static final String PARAM_ONBOARDING_STEP_NUMBER = "step_number";
    public static final String PARAM_VPN_ENABLED = "vpn_enabled";
    public static final String REF_DEEPLINK = "deeplink";
    public static final String REF_QUERY_PARAM = "ref";
    public static final Tracker INSTANCE = new Tracker();
    private static final TrackerInterface trackerProvider = new AMTrackerImpl();

    private Tracker() {
    }

    public static final void init(String sdkKey, Application application) {
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        Intrinsics.checkNotNullParameter(application, "application");
        trackerProvider.initTracker(sdkKey, application);
    }

    public static final void trackLogin(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        trackerProvider.trackLoginEvent(id);
    }

    public static final void setUserId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        trackerProvider.setUserId(id);
    }

    public static final void trackEvent(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        trackerProvider.trackEvent(name);
    }

    public static final void trackEvent(String name, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        trackerProvider.trackEvent(name, map);
    }

    public static final void trackMessageEvent(String name, int i, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        trackerProvider.trackMessageEvent(name, i, map);
    }

    /* JADX INFO: compiled from: Tracker.kt */
    public static final class InviteAnalyticsConstants {
        public static final String ACTION_TYPE_COPY_LINK = "copy_link";
        public static final String ACTION_TYPE_REFERRAL_SUCCESS = "referral_success";
        public static final String ACTION_TYPE_SEND = "send";
        public static final String CHAT_TYPE_GROUP = "group";
        public static final String CHAT_TYPE_PRIVATE = "private";
        public static final String EVENT_INVITE_ACTION_SUCCESS = "invite_action_success";
        public static final String EVENT_INVITE_BANNER_DISMISSED = "invite_banner_dismissed";
        public static final String EVENT_INVITE_ENTRY_POINT_SHOWN = "invite_entry_point_shown";
        public static final String EVENT_INVITE_ENTRY_POINT_TAPPED = "invite_entry_point_tapped";
        public static final String EVENT_INVITE_FLOW_CANCELLED = "invite_flow_cancelled";
        public static final String EVENT_INVITE_MODAL_SUPPRESSED_PERMANENTLY = "invite_modal_suppressed_permanently";
        public static final String EVENT_PUSH_RECEIVED = "invite_push_received";
        public static final InviteAnalyticsConstants INSTANCE = new InviteAnalyticsConstants();
        public static final String PARAM_ACTION_TYPE = "action_type";
        public static final String PARAM_CHAT_TYPE = "chat_type";
        public static final String PARAM_COUNT = "count";
        public static final String PARAM_SOURCE = "source";
        public static final String PARAM_TYPE = "type";
        public static final String SOURCE_CHAT_LIST_ICON = "chat_list_icon";
        public static final String SOURCE_CHAT_LIST_SELECTED_ICON = "chat_list_selected_icon";
        public static final String SOURCE_CHAT_MODAL = "chat_modal";
        public static final String SOURCE_CHAT_STICKY_BANNER = "chat_sticky_banner";
        public static final String SOURCE_CONTACTS_SCREEN = "contacts_screen_button";
        public static final String SOURCE_GROUP_CALL_UNAVAILABLE_MODAL = "group_call_unavailable_modal";
        public static final String SOURCE_IN_CHAT_ICON = "in_chat_icon";
        public static final String SOURCE_PROFILE_BUTTON = "profile_button";
        public static final String SOURCE_PROMO_BANNER = "promo_banner";
        public static final String SOURCE_SETTINGS_SCREEN = "settings_screen";
        public static final String SOURCE_SIDE_MENU = "side_menu";

        private InviteAnalyticsConstants() {
        }
    }

    /* JADX INFO: compiled from: Tracker.kt */
    public static final class CallsAnalyticsConstants {
        public static final String ACTION_TYPE_ASK_UPDATE = "ask_update";
        public static final String ACTION_TYPE_CALL_TELEGRAM = "call_telegram";
        public static final String ACTION_TYPE_INVITE_TELEGA = "invite_telega";
        public static final String DIALOG_TYPE_INVITE = "invite";
        public static final String DIALOG_TYPE_UPDATE = "update";
        public static final String EVENT_CALL_DIALOG_SHOWN = "call_dialog_shown";
        public static final String EVENT_CALL_FLOW_INITIATED = "call_flow_initiated";
        public static final String EVENT_DIALOG_ACTION_TAPPED = "call_dialog_action_tapped";
        public static final String EVENT_DIALOG_CLOSED = "call_dialog_closed";
        public static final String EVENT_GROUP_CALL_FLOW_INITIATED = "group_call_flow_initiated";
        public static final String EVENT_GROUP_CALL_JOIN_CONFIRMED = "group_call_join_confirmed";
        public static final String EVENT_GROUP_CALL_JOIN_TAPPED = "group_call_join_tapped";
        public static final String EVENT_GROUP_CALL_USER_JOINED = "group_call_user_joined";
        public static final String EVENT_UPDATE_PROMPT_SHOWN = "update_prompt_shown";
        public static final String EVENT_UPDATE_PROMPT_TAPPED = "update_prompt_tapped";
        public static final CallsAnalyticsConstants INSTANCE = new CallsAnalyticsConstants();
        public static final String PARAM_ACTION_TYPE = "action_type";
        public static final String PARAM_CALL_STATUS = "call_status";
        public static final String PARAM_DIALOG_TYPE = "dialog_type";
        public static final String PARAM_SOURCE = "source";
        public static final String SOURCE_ATTACHMENT_MENU = "attachment_menu";
        public static final String SOURCE_CALL_LOG = "call_log";
        public static final String SOURCE_DEEP_LINK = "call_deeplink";
        public static final String SOURCE_GROUP_PROFILE = "group_profile";
        public static final String STATUS_COMPATIBLE = "compatible";
        public static final String STATUS_ERROR_FALLBACK = "error_fallback";
        public static final String STATUS_NEEDS_UPDATE = "needs_update";
        public static final String STATUS_SUCCESS = "success";
        public static final String STATUS_TELEGRAM_ONLY = "telegram_only";

        private CallsAnalyticsConstants() {
        }
    }

    /* JADX INFO: compiled from: Tracker.kt */
    public static final class WaitlistConstants {
        public static final String EVENT_WAITLIST_INVITE_RECEIVED = "waitlist_invite_received";
        public static final String EVENT_WAITLIST_PASSED_FLOW = "waitlist_passed_flow";
        public static final String EVENT_WAITLIST_SCREEN_SHOWN = "waitlist_screen_shown";
        public static final String EVENT_WAITLIST_STATUS_CHECK = "waitlist_status_check";
        public static final String EVENT_WAITLIST_TOKEN_SENT = "waitlist_token_sent";
        public static final WaitlistConstants INSTANCE = new WaitlistConstants();
        public static final String PARAM_BACKEND = "backend";
        public static final String PARAM_FIREBASE = "firebase";

        private WaitlistConstants() {
        }
    }
}
