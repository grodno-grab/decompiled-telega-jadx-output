package ru.dahl.messenger.calls;

import kotlin.text.Regex;

/* JADX INFO: compiled from: DahlCallRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlCallRepositoryKt {
    private static final String ERROR_CALLEE_APP_VERSION_TOO_OLD = "callee_app_version_too_old";
    private static final String ERROR_CALLEE_UNREACHABLE = "callee_unreachable";
    private static final String ERROR_RECIPIENT_NOT_FOUND = "recipient_not_found";
    public static final String QUERY_CONVERSATION_ID = "cid";
    public static final String QUERY_IS_VIDEO = "video";
    public static final String QUERY_JOIN_LINK = "link";
    public static final String TELEGA_CALL_LINK_PREFIX = "https://call.telega.me/";
    public static final String TELEGA_CALL_LINK_REGEX = "^https://call\\.telega\\.me/.*$";
    private static final Regex TelegaCallLinkRegex = new Regex(TELEGA_CALL_LINK_REGEX);

    public static final Regex getTelegaCallLinkRegex() {
        return TelegaCallLinkRegex;
    }
}
