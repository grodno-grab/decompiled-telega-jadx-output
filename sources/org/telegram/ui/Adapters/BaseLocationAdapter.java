package org.telegram.ui.Adapters;

import android.location.Location;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ListView.AdapterWithDiffUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseLocationAdapter extends AdapterWithDiffUtils {
    public final boolean biz;
    private int currentRequestNum;
    private BaseLocationAdapterDelegate delegate;
    private long dialogId;
    private String lastFoundQuery;
    private Location lastSearchLocation;
    private String lastSearchQuery;
    protected boolean searchInProgress;
    private Runnable searchRunnable;
    protected boolean searching;
    protected boolean searchingLocations;
    private boolean searchingUser;
    public final boolean stories;
    protected boolean searched = false;
    protected ArrayList locations = new ArrayList();
    protected ArrayList places = new ArrayList();
    private int currentAccount = UserConfig.selectedAccount;

    public interface BaseLocationAdapterDelegate {
        void didLoadSearchResult(ArrayList arrayList);
    }

    public BaseLocationAdapter(boolean z, boolean z2) {
        this.stories = z;
        this.biz = z2;
    }

    public void destroy() {
        if (this.currentRequestNum != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.currentRequestNum, true);
            this.currentRequestNum = 0;
        }
    }

    public void setDelegate(long j, BaseLocationAdapterDelegate baseLocationAdapterDelegate) {
        this.dialogId = j;
        this.delegate = baseLocationAdapterDelegate;
    }

    public void searchDelayed(final String str, final Location location) {
        if (str == null || str.length() == 0) {
            this.places.clear();
            this.locations.clear();
            this.searchInProgress = false;
            update(true);
            return;
        }
        if (this.searchRunnable != null) {
            Utilities.searchQueue.cancelRunnable(this.searchRunnable);
            this.searchRunnable = null;
        }
        this.searchInProgress = true;
        DispatchQueue dispatchQueue = Utilities.searchQueue;
        Runnable runnable = new Runnable() { // from class: org.telegram.ui.Adapters.BaseLocationAdapter$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$searchDelayed$1(str, location);
            }
        };
        this.searchRunnable = runnable;
        dispatchQueue.postRunnable(runnable, 400L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$searchDelayed$1(final String str, final Location location) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.Adapters.BaseLocationAdapter$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$searchDelayed$0(str, location);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$searchDelayed$0(String str, Location location) {
        this.searchRunnable = null;
        this.lastSearchLocation = null;
        searchPlacesWithQuery(str, location, true);
    }

    private void searchBotUser() {
        String str;
        if (this.searchingUser) {
            return;
        }
        this.searchingUser = true;
        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
        if (this.stories) {
            str = MessagesController.getInstance(this.currentAccount).storyVenueSearchBot;
        } else {
            str = MessagesController.getInstance(this.currentAccount).venueSearchBot;
        }
        tL_contacts_resolveUsername.username = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new RequestDelegate() { // from class: org.telegram.ui.Adapters.BaseLocationAdapter$$ExternalSyntheticLambda2
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                this.f$0.lambda$searchBotUser$3(tLObject, tL_error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$searchBotUser$3(final TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.Adapters.BaseLocationAdapter$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$searchBotUser$2(tLObject);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$searchBotUser$2(TLObject tLObject) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        MessagesController.getInstance(this.currentAccount).putUsers(tL_contacts_resolvedPeer.users, false);
        MessagesController.getInstance(this.currentAccount).putChats(tL_contacts_resolvedPeer.chats, false);
        MessagesStorage.getInstance(this.currentAccount).putUsersAndChats(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        Location location = this.lastSearchLocation;
        this.lastSearchLocation = null;
        searchPlacesWithQuery(this.lastSearchQuery, location, false);
    }

    public boolean isSearching() {
        return this.searchInProgress;
    }

    public String getLastSearchString() {
        return this.lastFoundQuery;
    }

    public void searchPlacesWithQuery(String str, Location location, boolean z) {
        searchPlacesWithQuery(str, location, z, false);
    }

    public void searchPlacesWithQuery(final String str, final Location location, boolean z, boolean z2) {
        String str2;
        final Locale locale;
        if (location != null || this.stories) {
            Location location2 = this.lastSearchLocation;
            if (location2 == null || location == null || location.distanceTo(location2) >= 200.0f) {
                Locale locale2 = null;
                this.lastSearchLocation = location == null ? null : new Location(location);
                this.lastSearchQuery = str;
                if (this.searching) {
                    this.searching = false;
                    if (this.currentRequestNum != 0) {
                        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.currentRequestNum, true);
                        this.currentRequestNum = 0;
                    }
                }
                getItemCount();
                this.searching = true;
                this.searched = true;
                MessagesController messagesController = MessagesController.getInstance(this.currentAccount);
                if (this.stories) {
                    str2 = MessagesController.getInstance(this.currentAccount).storyVenueSearchBot;
                } else {
                    str2 = MessagesController.getInstance(this.currentAccount).venueSearchBot;
                }
                TLObject userOrChat = messagesController.getUserOrChat(str2);
                if (!(userOrChat instanceof TLRPC.User)) {
                    if (z) {
                        searchBotUser();
                        return;
                    }
                    return;
                }
                TLRPC.User user = (TLRPC.User) userOrChat;
                TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                tL_messages_getInlineBotResults.query = str == null ? "" : str;
                tL_messages_getInlineBotResults.bot = MessagesController.getInstance(this.currentAccount).getInputUser(user);
                tL_messages_getInlineBotResults.offset = "";
                if (location != null) {
                    TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                    tL_messages_getInlineBotResults.geo_point = tL_inputGeoPoint;
                    tL_inputGeoPoint.lat = AndroidUtilities.fixLocationCoord(location.getLatitude());
                    tL_messages_getInlineBotResults.geo_point._long = AndroidUtilities.fixLocationCoord(location.getLongitude());
                    tL_messages_getInlineBotResults.flags |= 1;
                }
                if (DialogObject.isEncryptedDialog(this.dialogId)) {
                    tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
                } else {
                    tL_messages_getInlineBotResults.peer = MessagesController.getInstance(this.currentAccount).getInputPeer(this.dialogId);
                }
                if (!TextUtils.isEmpty(str) && (this.stories || this.biz)) {
                    this.searchingLocations = true;
                    final Locale currentLocale = LocaleController.getInstance().getCurrentLocale();
                    if (!this.stories) {
                        locale = locale2;
                        Utilities.globalQueue.postRunnable(new Runnable() { // from class: org.telegram.ui.Adapters.BaseLocationAdapter$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.lambda$searchPlacesWithQuery$5(currentLocale, str, locale, location, str);
                            }
                        });
                    } else if (currentLocale.getLanguage().contains("en")) {
                        locale = currentLocale;
                        Utilities.globalQueue.postRunnable(new Runnable() { // from class: org.telegram.ui.Adapters.BaseLocationAdapter$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.lambda$searchPlacesWithQuery$5(currentLocale, str, locale, location, str);
                            }
                        });
                    } else {
                        locale2 = Locale.US;
                        locale = locale2;
                        Utilities.globalQueue.postRunnable(new Runnable() { // from class: org.telegram.ui.Adapters.BaseLocationAdapter$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.lambda$searchPlacesWithQuery$5(currentLocale, str, locale, location, str);
                            }
                        });
                    }
                } else {
                    this.searchingLocations = false;
                }
                if (location == null) {
                    return;
                }
                this.currentRequestNum = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new RequestDelegate() { // from class: org.telegram.ui.Adapters.BaseLocationAdapter$$ExternalSyntheticLambda1
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        this.f$0.lambda$searchPlacesWithQuery$7(str, tLObject, tL_error);
                    }
                });
                update(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e2 A[Catch: Exception -> 0x04ac, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x04ac, blocks: (B:3:0x0009, B:7:0x0012, B:9:0x0023, B:11:0x0032, B:12:0x003d, B:14:0x0043, B:16:0x004b, B:18:0x0051, B:20:0x0059, B:22:0x005f, B:26:0x0070, B:28:0x0095, B:31:0x009d, B:33:0x00a7, B:34:0x00aa, B:38:0x00be, B:40:0x00c8, B:42:0x00ce, B:43:0x00d1, B:61:0x010f, B:63:0x0115, B:65:0x011b, B:66:0x011e, B:68:0x0123, B:70:0x0129, B:71:0x012c, B:74:0x0134, B:76:0x013e, B:78:0x014e, B:80:0x015a, B:82:0x0166, B:93:0x01b8, B:95:0x01be, B:96:0x01c1, B:98:0x01ca, B:99:0x01cd, B:101:0x01d9, B:104:0x01e2, B:109:0x01f5, B:111:0x01fb, B:115:0x022b, B:117:0x0231, B:119:0x024d, B:121:0x0252, B:123:0x025a, B:125:0x026e, B:127:0x0274, B:129:0x027a, B:130:0x027e, B:132:0x0284, B:133:0x0288, B:135:0x0297, B:136:0x02a1, B:138:0x02a7, B:140:0x02b3, B:142:0x02ba, B:144:0x02c6, B:146:0x02d4, B:149:0x02dc, B:151:0x02e2, B:153:0x02ec, B:155:0x02fa, B:156:0x02fe, B:158:0x0304, B:160:0x030e, B:162:0x031c, B:163:0x0320, B:165:0x0326, B:167:0x032c, B:169:0x0336, B:171:0x033c, B:172:0x033f, B:174:0x0344, B:177:0x034b, B:179:0x0350, B:184:0x0363, B:186:0x0369, B:189:0x037b, B:194:0x038c, B:196:0x0398, B:198:0x03cf, B:200:0x03e3, B:202:0x03e9, B:204:0x03ef, B:205:0x03f3, B:207:0x03f9, B:208:0x03fd, B:210:0x0407, B:211:0x0411, B:213:0x0417, B:215:0x0423, B:220:0x0433, B:222:0x0439, B:224:0x0445, B:226:0x0478, B:228:0x047d, B:230:0x0485, B:231:0x0492, B:227:0x047b, B:182:0x035f, B:120:0x0250, B:86:0x0179, B:88:0x018d, B:90:0x0197, B:92:0x01b1, B:45:0x00d7, B:47:0x00e1, B:49:0x00e7, B:50:0x00ea, B:51:0x00ee, B:53:0x00f8, B:55:0x00fe, B:57:0x0104, B:58:0x0107), top: B:240:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0369 A[Catch: Exception -> 0x04ac, TryCatch #0 {Exception -> 0x04ac, blocks: (B:3:0x0009, B:7:0x0012, B:9:0x0023, B:11:0x0032, B:12:0x003d, B:14:0x0043, B:16:0x004b, B:18:0x0051, B:20:0x0059, B:22:0x005f, B:26:0x0070, B:28:0x0095, B:31:0x009d, B:33:0x00a7, B:34:0x00aa, B:38:0x00be, B:40:0x00c8, B:42:0x00ce, B:43:0x00d1, B:61:0x010f, B:63:0x0115, B:65:0x011b, B:66:0x011e, B:68:0x0123, B:70:0x0129, B:71:0x012c, B:74:0x0134, B:76:0x013e, B:78:0x014e, B:80:0x015a, B:82:0x0166, B:93:0x01b8, B:95:0x01be, B:96:0x01c1, B:98:0x01ca, B:99:0x01cd, B:101:0x01d9, B:104:0x01e2, B:109:0x01f5, B:111:0x01fb, B:115:0x022b, B:117:0x0231, B:119:0x024d, B:121:0x0252, B:123:0x025a, B:125:0x026e, B:127:0x0274, B:129:0x027a, B:130:0x027e, B:132:0x0284, B:133:0x0288, B:135:0x0297, B:136:0x02a1, B:138:0x02a7, B:140:0x02b3, B:142:0x02ba, B:144:0x02c6, B:146:0x02d4, B:149:0x02dc, B:151:0x02e2, B:153:0x02ec, B:155:0x02fa, B:156:0x02fe, B:158:0x0304, B:160:0x030e, B:162:0x031c, B:163:0x0320, B:165:0x0326, B:167:0x032c, B:169:0x0336, B:171:0x033c, B:172:0x033f, B:174:0x0344, B:177:0x034b, B:179:0x0350, B:184:0x0363, B:186:0x0369, B:189:0x037b, B:194:0x038c, B:196:0x0398, B:198:0x03cf, B:200:0x03e3, B:202:0x03e9, B:204:0x03ef, B:205:0x03f3, B:207:0x03f9, B:208:0x03fd, B:210:0x0407, B:211:0x0411, B:213:0x0417, B:215:0x0423, B:220:0x0433, B:222:0x0439, B:224:0x0445, B:226:0x0478, B:228:0x047d, B:230:0x0485, B:231:0x0492, B:227:0x047b, B:182:0x035f, B:120:0x0250, B:86:0x0179, B:88:0x018d, B:90:0x0197, B:92:0x01b1, B:45:0x00d7, B:47:0x00e1, B:49:0x00e7, B:50:0x00ea, B:51:0x00ee, B:53:0x00f8, B:55:0x00fe, B:57:0x0104, B:58:0x0107), top: B:240:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x037b A[Catch: Exception -> 0x04ac, TryCatch #0 {Exception -> 0x04ac, blocks: (B:3:0x0009, B:7:0x0012, B:9:0x0023, B:11:0x0032, B:12:0x003d, B:14:0x0043, B:16:0x004b, B:18:0x0051, B:20:0x0059, B:22:0x005f, B:26:0x0070, B:28:0x0095, B:31:0x009d, B:33:0x00a7, B:34:0x00aa, B:38:0x00be, B:40:0x00c8, B:42:0x00ce, B:43:0x00d1, B:61:0x010f, B:63:0x0115, B:65:0x011b, B:66:0x011e, B:68:0x0123, B:70:0x0129, B:71:0x012c, B:74:0x0134, B:76:0x013e, B:78:0x014e, B:80:0x015a, B:82:0x0166, B:93:0x01b8, B:95:0x01be, B:96:0x01c1, B:98:0x01ca, B:99:0x01cd, B:101:0x01d9, B:104:0x01e2, B:109:0x01f5, B:111:0x01fb, B:115:0x022b, B:117:0x0231, B:119:0x024d, B:121:0x0252, B:123:0x025a, B:125:0x026e, B:127:0x0274, B:129:0x027a, B:130:0x027e, B:132:0x0284, B:133:0x0288, B:135:0x0297, B:136:0x02a1, B:138:0x02a7, B:140:0x02b3, B:142:0x02ba, B:144:0x02c6, B:146:0x02d4, B:149:0x02dc, B:151:0x02e2, B:153:0x02ec, B:155:0x02fa, B:156:0x02fe, B:158:0x0304, B:160:0x030e, B:162:0x031c, B:163:0x0320, B:165:0x0326, B:167:0x032c, B:169:0x0336, B:171:0x033c, B:172:0x033f, B:174:0x0344, B:177:0x034b, B:179:0x0350, B:184:0x0363, B:186:0x0369, B:189:0x037b, B:194:0x038c, B:196:0x0398, B:198:0x03cf, B:200:0x03e3, B:202:0x03e9, B:204:0x03ef, B:205:0x03f3, B:207:0x03f9, B:208:0x03fd, B:210:0x0407, B:211:0x0411, B:213:0x0417, B:215:0x0423, B:220:0x0433, B:222:0x0439, B:224:0x0445, B:226:0x0478, B:228:0x047d, B:230:0x0485, B:231:0x0492, B:227:0x047b, B:182:0x035f, B:120:0x0250, B:86:0x0179, B:88:0x018d, B:90:0x0197, B:92:0x01b1, B:45:0x00d7, B:47:0x00e1, B:49:0x00e7, B:50:0x00ea, B:51:0x00ee, B:53:0x00f8, B:55:0x00fe, B:57:0x0104, B:58:0x0107), top: B:240:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x038c A[Catch: Exception -> 0x04ac, TryCatch #0 {Exception -> 0x04ac, blocks: (B:3:0x0009, B:7:0x0012, B:9:0x0023, B:11:0x0032, B:12:0x003d, B:14:0x0043, B:16:0x004b, B:18:0x0051, B:20:0x0059, B:22:0x005f, B:26:0x0070, B:28:0x0095, B:31:0x009d, B:33:0x00a7, B:34:0x00aa, B:38:0x00be, B:40:0x00c8, B:42:0x00ce, B:43:0x00d1, B:61:0x010f, B:63:0x0115, B:65:0x011b, B:66:0x011e, B:68:0x0123, B:70:0x0129, B:71:0x012c, B:74:0x0134, B:76:0x013e, B:78:0x014e, B:80:0x015a, B:82:0x0166, B:93:0x01b8, B:95:0x01be, B:96:0x01c1, B:98:0x01ca, B:99:0x01cd, B:101:0x01d9, B:104:0x01e2, B:109:0x01f5, B:111:0x01fb, B:115:0x022b, B:117:0x0231, B:119:0x024d, B:121:0x0252, B:123:0x025a, B:125:0x026e, B:127:0x0274, B:129:0x027a, B:130:0x027e, B:132:0x0284, B:133:0x0288, B:135:0x0297, B:136:0x02a1, B:138:0x02a7, B:140:0x02b3, B:142:0x02ba, B:144:0x02c6, B:146:0x02d4, B:149:0x02dc, B:151:0x02e2, B:153:0x02ec, B:155:0x02fa, B:156:0x02fe, B:158:0x0304, B:160:0x030e, B:162:0x031c, B:163:0x0320, B:165:0x0326, B:167:0x032c, B:169:0x0336, B:171:0x033c, B:172:0x033f, B:174:0x0344, B:177:0x034b, B:179:0x0350, B:184:0x0363, B:186:0x0369, B:189:0x037b, B:194:0x038c, B:196:0x0398, B:198:0x03cf, B:200:0x03e3, B:202:0x03e9, B:204:0x03ef, B:205:0x03f3, B:207:0x03f9, B:208:0x03fd, B:210:0x0407, B:211:0x0411, B:213:0x0417, B:215:0x0423, B:220:0x0433, B:222:0x0439, B:224:0x0445, B:226:0x0478, B:228:0x047d, B:230:0x0485, B:231:0x0492, B:227:0x047b, B:182:0x035f, B:120:0x0250, B:86:0x0179, B:88:0x018d, B:90:0x0197, B:92:0x01b1, B:45:0x00d7, B:47:0x00e1, B:49:0x00e7, B:50:0x00ea, B:51:0x00ee, B:53:0x00f8, B:55:0x00fe, B:57:0x0104, B:58:0x0107), top: B:240:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0439 A[Catch: Exception -> 0x04ac, TryCatch #0 {Exception -> 0x04ac, blocks: (B:3:0x0009, B:7:0x0012, B:9:0x0023, B:11:0x0032, B:12:0x003d, B:14:0x0043, B:16:0x004b, B:18:0x0051, B:20:0x0059, B:22:0x005f, B:26:0x0070, B:28:0x0095, B:31:0x009d, B:33:0x00a7, B:34:0x00aa, B:38:0x00be, B:40:0x00c8, B:42:0x00ce, B:43:0x00d1, B:61:0x010f, B:63:0x0115, B:65:0x011b, B:66:0x011e, B:68:0x0123, B:70:0x0129, B:71:0x012c, B:74:0x0134, B:76:0x013e, B:78:0x014e, B:80:0x015a, B:82:0x0166, B:93:0x01b8, B:95:0x01be, B:96:0x01c1, B:98:0x01ca, B:99:0x01cd, B:101:0x01d9, B:104:0x01e2, B:109:0x01f5, B:111:0x01fb, B:115:0x022b, B:117:0x0231, B:119:0x024d, B:121:0x0252, B:123:0x025a, B:125:0x026e, B:127:0x0274, B:129:0x027a, B:130:0x027e, B:132:0x0284, B:133:0x0288, B:135:0x0297, B:136:0x02a1, B:138:0x02a7, B:140:0x02b3, B:142:0x02ba, B:144:0x02c6, B:146:0x02d4, B:149:0x02dc, B:151:0x02e2, B:153:0x02ec, B:155:0x02fa, B:156:0x02fe, B:158:0x0304, B:160:0x030e, B:162:0x031c, B:163:0x0320, B:165:0x0326, B:167:0x032c, B:169:0x0336, B:171:0x033c, B:172:0x033f, B:174:0x0344, B:177:0x034b, B:179:0x0350, B:184:0x0363, B:186:0x0369, B:189:0x037b, B:194:0x038c, B:196:0x0398, B:198:0x03cf, B:200:0x03e3, B:202:0x03e9, B:204:0x03ef, B:205:0x03f3, B:207:0x03f9, B:208:0x03fd, B:210:0x0407, B:211:0x0411, B:213:0x0417, B:215:0x0423, B:220:0x0433, B:222:0x0439, B:224:0x0445, B:226:0x0478, B:228:0x047d, B:230:0x0485, B:231:0x0492, B:227:0x047b, B:182:0x035f, B:120:0x0250, B:86:0x0179, B:88:0x018d, B:90:0x0197, B:92:0x01b1, B:45:0x00d7, B:47:0x00e1, B:49:0x00e7, B:50:0x00ea, B:51:0x00ee, B:53:0x00f8, B:55:0x00fe, B:57:0x0104, B:58:0x0107), top: B:240:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0115 A[Catch: Exception -> 0x04ac, TryCatch #0 {Exception -> 0x04ac, blocks: (B:3:0x0009, B:7:0x0012, B:9:0x0023, B:11:0x0032, B:12:0x003d, B:14:0x0043, B:16:0x004b, B:18:0x0051, B:20:0x0059, B:22:0x005f, B:26:0x0070, B:28:0x0095, B:31:0x009d, B:33:0x00a7, B:34:0x00aa, B:38:0x00be, B:40:0x00c8, B:42:0x00ce, B:43:0x00d1, B:61:0x010f, B:63:0x0115, B:65:0x011b, B:66:0x011e, B:68:0x0123, B:70:0x0129, B:71:0x012c, B:74:0x0134, B:76:0x013e, B:78:0x014e, B:80:0x015a, B:82:0x0166, B:93:0x01b8, B:95:0x01be, B:96:0x01c1, B:98:0x01ca, B:99:0x01cd, B:101:0x01d9, B:104:0x01e2, B:109:0x01f5, B:111:0x01fb, B:115:0x022b, B:117:0x0231, B:119:0x024d, B:121:0x0252, B:123:0x025a, B:125:0x026e, B:127:0x0274, B:129:0x027a, B:130:0x027e, B:132:0x0284, B:133:0x0288, B:135:0x0297, B:136:0x02a1, B:138:0x02a7, B:140:0x02b3, B:142:0x02ba, B:144:0x02c6, B:146:0x02d4, B:149:0x02dc, B:151:0x02e2, B:153:0x02ec, B:155:0x02fa, B:156:0x02fe, B:158:0x0304, B:160:0x030e, B:162:0x031c, B:163:0x0320, B:165:0x0326, B:167:0x032c, B:169:0x0336, B:171:0x033c, B:172:0x033f, B:174:0x0344, B:177:0x034b, B:179:0x0350, B:184:0x0363, B:186:0x0369, B:189:0x037b, B:194:0x038c, B:196:0x0398, B:198:0x03cf, B:200:0x03e3, B:202:0x03e9, B:204:0x03ef, B:205:0x03f3, B:207:0x03f9, B:208:0x03fd, B:210:0x0407, B:211:0x0411, B:213:0x0417, B:215:0x0423, B:220:0x0433, B:222:0x0439, B:224:0x0445, B:226:0x0478, B:228:0x047d, B:230:0x0485, B:231:0x0492, B:227:0x047b, B:182:0x035f, B:120:0x0250, B:86:0x0179, B:88:0x018d, B:90:0x0197, B:92:0x01b1, B:45:0x00d7, B:47:0x00e1, B:49:0x00e7, B:50:0x00ea, B:51:0x00ee, B:53:0x00f8, B:55:0x00fe, B:57:0x0104, B:58:0x0107), top: B:240:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013e A[Catch: Exception -> 0x04ac, TryCatch #0 {Exception -> 0x04ac, blocks: (B:3:0x0009, B:7:0x0012, B:9:0x0023, B:11:0x0032, B:12:0x003d, B:14:0x0043, B:16:0x004b, B:18:0x0051, B:20:0x0059, B:22:0x005f, B:26:0x0070, B:28:0x0095, B:31:0x009d, B:33:0x00a7, B:34:0x00aa, B:38:0x00be, B:40:0x00c8, B:42:0x00ce, B:43:0x00d1, B:61:0x010f, B:63:0x0115, B:65:0x011b, B:66:0x011e, B:68:0x0123, B:70:0x0129, B:71:0x012c, B:74:0x0134, B:76:0x013e, B:78:0x014e, B:80:0x015a, B:82:0x0166, B:93:0x01b8, B:95:0x01be, B:96:0x01c1, B:98:0x01ca, B:99:0x01cd, B:101:0x01d9, B:104:0x01e2, B:109:0x01f5, B:111:0x01fb, B:115:0x022b, B:117:0x0231, B:119:0x024d, B:121:0x0252, B:123:0x025a, B:125:0x026e, B:127:0x0274, B:129:0x027a, B:130:0x027e, B:132:0x0284, B:133:0x0288, B:135:0x0297, B:136:0x02a1, B:138:0x02a7, B:140:0x02b3, B:142:0x02ba, B:144:0x02c6, B:146:0x02d4, B:149:0x02dc, B:151:0x02e2, B:153:0x02ec, B:155:0x02fa, B:156:0x02fe, B:158:0x0304, B:160:0x030e, B:162:0x031c, B:163:0x0320, B:165:0x0326, B:167:0x032c, B:169:0x0336, B:171:0x033c, B:172:0x033f, B:174:0x0344, B:177:0x034b, B:179:0x0350, B:184:0x0363, B:186:0x0369, B:189:0x037b, B:194:0x038c, B:196:0x0398, B:198:0x03cf, B:200:0x03e3, B:202:0x03e9, B:204:0x03ef, B:205:0x03f3, B:207:0x03f9, B:208:0x03fd, B:210:0x0407, B:211:0x0411, B:213:0x0417, B:215:0x0423, B:220:0x0433, B:222:0x0439, B:224:0x0445, B:226:0x0478, B:228:0x047d, B:230:0x0485, B:231:0x0492, B:227:0x047b, B:182:0x035f, B:120:0x0250, B:86:0x0179, B:88:0x018d, B:90:0x0197, B:92:0x01b1, B:45:0x00d7, B:47:0x00e1, B:49:0x00e7, B:50:0x00ea, B:51:0x00ee, B:53:0x00f8, B:55:0x00fe, B:57:0x0104, B:58:0x0107), top: B:240:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void lambda$searchPlacesWithQuery$5(java.util.Locale r30, java.lang.String r31, java.util.Locale r32, final android.location.Location r33, final java.lang.String r34) {
        /*
            Method dump skipped, instruction units count: 1211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Adapters.BaseLocationAdapter.lambda$searchPlacesWithQuery$5(java.util.Locale, java.lang.String, java.util.Locale, android.location.Location, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$searchPlacesWithQuery$4(Location location, String str, ArrayList arrayList) {
        this.searchingLocations = false;
        if (location == null) {
            this.currentRequestNum = 0;
            this.searching = false;
            this.places.clear();
            this.searchInProgress = false;
            this.lastFoundQuery = str;
        }
        this.locations.clear();
        this.locations.addAll(arrayList);
        update(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$searchPlacesWithQuery$7(final String str, final TLObject tLObject, final TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.Adapters.BaseLocationAdapter$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$searchPlacesWithQuery$6(tL_error, str, tLObject);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$searchPlacesWithQuery$6(TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        if (tL_error == null) {
            this.currentRequestNum = 0;
            this.searching = false;
            this.places.clear();
            this.searchInProgress = false;
            this.lastFoundQuery = str;
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            int size = messages_botresults.results.size();
            for (int i = 0; i < size; i++) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) messages_botresults.results.get(i);
                if ("venue".equals(botInlineResult.type)) {
                    TLRPC.BotInlineMessage botInlineMessage = botInlineResult.send_message;
                    if (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaVenue) {
                        TLRPC.TL_botInlineMessageMediaVenue tL_botInlineMessageMediaVenue = (TLRPC.TL_botInlineMessageMediaVenue) botInlineMessage;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                        tL_messageMediaVenue.geo = tL_botInlineMessageMediaVenue.geo;
                        tL_messageMediaVenue.address = tL_botInlineMessageMediaVenue.address;
                        tL_messageMediaVenue.title = tL_botInlineMessageMediaVenue.title;
                        tL_messageMediaVenue.icon = "https://ss3.4sqi.net/img/categories_v2/" + tL_botInlineMessageMediaVenue.venue_type + "_64.png";
                        tL_messageMediaVenue.venue_type = tL_botInlineMessageMediaVenue.venue_type;
                        tL_messageMediaVenue.venue_id = tL_botInlineMessageMediaVenue.venue_id;
                        tL_messageMediaVenue.provider = tL_botInlineMessageMediaVenue.provider;
                        tL_messageMediaVenue.query_id = messages_botresults.query_id;
                        tL_messageMediaVenue.result_id = botInlineResult.id;
                        this.places.add(tL_messageMediaVenue);
                    }
                }
            }
        }
        BaseLocationAdapterDelegate baseLocationAdapterDelegate = this.delegate;
        if (baseLocationAdapterDelegate != null) {
            baseLocationAdapterDelegate.didLoadSearchResult(this.places);
        }
        update(true);
    }

    protected void update(boolean z) {
        notifyDataSetChanged();
    }
}
