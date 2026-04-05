package org.telegram.messenger;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Pair;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.wallpaper.WallpaperBitmapHolder;
import org.telegram.messenger.wallpaper.WallpaperGiftPatternPosition;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account$ChatThemes;
import org.telegram.tgnet.tl.TL_account$TL_chatThemesNotModified;
import org.telegram.tgnet.tl.TL_account$TL_themes;
import org.telegram.tgnet.tl.TL_account$TL_themesNotModified;
import org.telegram.tgnet.tl.TL_account$Themes;
import org.telegram.tgnet.tl.TL_account$Tl_chatThemes;
import org.telegram.tgnet.tl.TL_account$Tl_getUniqueGiftChatThemes;
import org.telegram.tgnet.tl.TL_account$getChatThemes;
import org.telegram.ui.ActionBar.EmojiThemes;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.theme.ThemeKey;
import org.telegram.ui.ChatBackgroundDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class ChatThemeController extends BaseController {
    public static final int THEME_LIST_WITH_DEFAULT = 1;
    public static final int THEME_LIST_WITH_EMOJI = 2;
    public static final int THEME_LIST_WITH_GIFTS = 4;
    public static volatile DispatchQueue chatThemeQueue = new DispatchQueue("chatThemeQueue");
    private static final ChatThemeController[] instances = new ChatThemeController[4];
    private final Map<String, EmojiThemes> allChatGiftThemes;
    private List<EmojiThemes> allChatThemes;
    private final LongSparseArray<ThemeKey> dialogEmoticonsMap;
    private final ThemeList giftsThemeList;
    private volatile long lastReloadTimeMs;
    private final long reloadTimeoutMs;
    private final HashMap<Long, Bitmap> themeIdWallpaperThumbMap;
    private volatile long themesHash;
    private final Map<String, Long> usedGiftThemesBySlug;
    private final Map<Long, String> usedGiftThemesByUsers;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clearWallpaper$15(TLObject tLObject, TLRPC.TL_error tL_error) {
    }

    public void clearWallpaperImages() {
    }

    private static class ThemeList {
        private boolean completed;
        private long hash;
        private long lastReloadTimeMs;
        private String offset;
        private List<EmojiThemes> themes;

        private ThemeList() {
        }
    }

    private ChatThemeController(int i) {
        super(i);
        this.reloadTimeoutMs = 7200000L;
        this.themeIdWallpaperThumbMap = new HashMap<>();
        this.allChatGiftThemes = new HashMap();
        this.giftsThemeList = new ThemeList();
        this.dialogEmoticonsMap = new LongSparseArray<>();
        this.usedGiftThemesByUsers = new HashMap();
        this.usedGiftThemesBySlug = new HashMap();
        init();
    }

    private void init() {
        SharedPreferences sharedPreferences = getSharedPreferences();
        this.themesHash = 0L;
        this.lastReloadTimeMs = 0L;
        try {
            this.themesHash = sharedPreferences.getLong("hash", 0L);
            this.lastReloadTimeMs = sharedPreferences.getLong("lastReload", 0L);
        } catch (Exception e) {
            FileLog.e(e);
        }
        this.allChatThemes = getAllChatThemesFromPrefs();
        getMessagesStorage().loadGiftChatTheme(new Utilities.Callback() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda15
            @Override // org.telegram.messenger.Utilities.Callback
            public final void run(Object obj) {
                this.f$0.lambda$init$0((List) obj);
            }
        });
        preloadSticker("❌");
        if (this.allChatThemes.isEmpty()) {
            return;
        }
        Iterator<EmojiThemes> it = this.allChatThemes.iterator();
        while (it.hasNext()) {
            preloadSticker(it.next().getEmoticon());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) it.next();
                this.allChatGiftThemes.put(tL_chatThemeUniqueGift.gift.slug, new EmojiThemes(this.currentAccount, tL_chatThemeUniqueGift));
            }
        }
    }

    public void putThemeIfNeeded(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
            if (this.allChatGiftThemes.containsKey(tL_chatThemeUniqueGift.gift.slug)) {
                return;
            }
            EmojiThemes emojiThemes = new EmojiThemes(this.currentAccount, tL_chatThemeUniqueGift);
            emojiThemes.initColors();
            this.allChatGiftThemes.put(tL_chatThemeUniqueGift.gift.slug, emojiThemes);
            getMessagesStorage().putGiftChatTheme(chatTheme);
        }
    }

    private void preloadSticker(String str) {
        new ImageReceiver().setImage(ImageLocation.getForDocument(MediaDataController.getInstance(UserConfig.selectedAccount).getEmojiAnimatedSticker(str)), "50_50", null, null, null, 0);
        Emoji.preloadEmoji(str);
    }

    public void requestAllChatThemes(final ResultCallback resultCallback, final boolean z) {
        if (this.themesHash == 0 || this.lastReloadTimeMs == 0) {
            init();
        }
        boolean z2 = System.currentTimeMillis() - this.lastReloadTimeMs > 7200000;
        List<EmojiThemes> list = this.allChatThemes;
        if (list == null || list.isEmpty() || z2) {
            TL_account$getChatThemes tL_account$getChatThemes = new TL_account$getChatThemes();
            tL_account$getChatThemes.hash = this.themesHash;
            ConnectionsManager connectionsManager = getConnectionsManager();
            DispatchQueue dispatchQueue = chatThemeQueue;
            Objects.requireNonNull(dispatchQueue);
            connectionsManager.sendRequestTyped(tL_account$getChatThemes, new ChatThemeController$$ExternalSyntheticLambda10(dispatchQueue), new Utilities.Callback2() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda21
                @Override // org.telegram.messenger.Utilities.Callback2
                public final void run(Object obj, Object obj2) {
                    this.f$0.lambda$requestAllChatThemes$3(resultCallback, z, (TL_account$Themes) obj, (TLRPC.TL_error) obj2);
                }
            });
        }
        List<EmojiThemes> list2 = this.allChatThemes;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        resultCallback.onComplete(getEmojiThemes((z ? 1 : 0) | 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestAllChatThemes$3(final ResultCallback resultCallback, final boolean z, TL_account$Themes tL_account$Themes, final TLRPC.TL_error tL_error) {
        final List<EmojiThemes> allChatThemesFromPrefs;
        boolean z2 = false;
        if (tL_account$Themes instanceof TL_account$TL_themes) {
            TL_account$TL_themes tL_account$TL_themes = (TL_account$TL_themes) tL_account$Themes;
            this.themesHash = tL_account$TL_themes.hash;
            this.lastReloadTimeMs = System.currentTimeMillis();
            SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
            editorEdit.clear();
            editorEdit.putLong("hash", this.themesHash);
            editorEdit.putLong("lastReload", this.lastReloadTimeMs);
            editorEdit.putInt("count", tL_account$TL_themes.themes.size());
            allChatThemesFromPrefs = new ArrayList<>(tL_account$TL_themes.themes.size());
            for (int i = 0; i < tL_account$TL_themes.themes.size(); i++) {
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tL_account$TL_themes.themes.get(i);
                Emoji.preloadEmoji(tL_theme.emoticon);
                SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                tL_theme.serializeToStream(serializedData);
                editorEdit.putString("theme_" + i, Utilities.bytesToHex(serializedData.toByteArray()));
                EmojiThemes emojiThemes = new EmojiThemes(this.currentAccount, tL_theme, false);
                emojiThemes.preloadWallpaper();
                allChatThemesFromPrefs.add(emojiThemes);
            }
            editorEdit.apply();
        } else if (tL_account$Themes instanceof TL_account$TL_themesNotModified) {
            allChatThemesFromPrefs = getAllChatThemesFromPrefs();
        } else {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    resultCallback.onError(tL_error);
                }
            });
            z2 = true;
            allChatThemesFromPrefs = null;
        }
        if (z2) {
            return;
        }
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$requestAllChatThemes$2(allChatThemesFromPrefs, resultCallback, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestAllChatThemes$2(List list, ResultCallback resultCallback, boolean z) {
        this.allChatThemes = new ArrayList(list);
        resultCallback.onComplete(getEmojiThemes((z ? 1 : 0) | 2));
    }

    public void loadNextChatThemes(ResultCallback resultCallback) {
        requestNextChatThemes(resultCallback);
    }

    private SharedPreferences getSharedPreferences() {
        return ApplicationLoader.applicationContext.getSharedPreferences("chatthemeconfig_" + this.currentAccount, 0);
    }

    private SharedPreferences getEmojiSharedPreferences() {
        return ApplicationLoader.applicationContext.getSharedPreferences("chatthemeconfig_emoji", 0);
    }

    private List<EmojiThemes> getAllChatThemesFromPrefs() {
        SharedPreferences sharedPreferences = getSharedPreferences();
        int i = sharedPreferences.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            SerializedData serializedData = new SerializedData(Utilities.hexToBytes(sharedPreferences.getString("theme_" + i2, "")));
            try {
                TLRPC.TL_theme tL_themeTLdeserialize = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                if (tL_themeTLdeserialize != null) {
                    arrayList.add(new EmojiThemes(this.currentAccount, tL_themeTLdeserialize, false));
                }
            } catch (Throwable th) {
                FileLog.e(th);
            }
        }
        return arrayList;
    }

    public void requestChatTheme(final ThemeKey themeKey, final ResultCallback resultCallback) {
        if (themeKey == null || themeKey.isEmpty()) {
            resultCallback.onComplete(null);
            return;
        }
        if (!TextUtils.isEmpty(themeKey.giftSlug)) {
            EmojiThemes emojiThemes = this.allChatGiftThemes.get(themeKey.giftSlug);
            if (emojiThemes != null) {
                emojiThemes.initColors();
                resultCallback.onComplete(emojiThemes);
                return;
            } else {
                resultCallback.onComplete(null);
                return;
            }
        }
        requestAllChatThemes(new ResultCallback(this) { // from class: org.telegram.messenger.ChatThemeController.1
            @Override // org.telegram.tgnet.ResultCallback
            public /* bridge */ /* synthetic */ void onError(Throwable th) {
                super.onError(th);
            }

            @Override // org.telegram.tgnet.ResultCallback
            public void onComplete(List<EmojiThemes> list) {
                for (EmojiThemes emojiThemes2 : list) {
                    if (themeKey.equals(emojiThemes2.getThemeKey())) {
                        emojiThemes2.initColors();
                        resultCallback.onComplete(emojiThemes2);
                        return;
                    }
                }
                resultCallback.onComplete(null);
            }

            @Override // org.telegram.tgnet.ResultCallback
            public void onError(TLRPC.TL_error tL_error) {
                resultCallback.onComplete(null);
            }
        }, false);
    }

    public static ChatThemeController getInstance(int i) {
        ChatThemeController[] chatThemeControllerArr = instances;
        ChatThemeController chatThemeController = chatThemeControllerArr[i];
        if (chatThemeController == null) {
            synchronized (ChatThemeController.class) {
                try {
                    chatThemeController = chatThemeControllerArr[i];
                    if (chatThemeController == null) {
                        chatThemeController = new ChatThemeController(i);
                        chatThemeControllerArr[i] = chatThemeController;
                    }
                } finally {
                }
            }
        }
        return chatThemeController;
    }

    public static boolean equals(TLRPC.WallPaper wallPaper, TLRPC.WallPaper wallPaper2) {
        if (wallPaper == null && wallPaper2 == null) {
            return true;
        }
        if (wallPaper == null || wallPaper2 == null) {
            return false;
        }
        String str = wallPaper.uploadingImage;
        if (str != null) {
            return TextUtils.equals(wallPaper2.uploadingImage, str);
        }
        return wallPaper.id == wallPaper2.id && TextUtils.equals(ChatBackgroundDrawable.hash(wallPaper.settings), ChatBackgroundDrawable.hash(wallPaper2.settings)) && TextUtils.equals(getWallpaperEmoticon(wallPaper), getWallpaperEmoticon(wallPaper2));
    }

    public void setDialogTheme(long j, TLRPC.ChatTheme chatTheme, boolean z) {
        setDialogTheme(j, ThemeKey.of(chatTheme), chatTheme, z);
    }

    public void setDialogTheme(long j, ThemeKey themeKey) {
        setDialogTheme(j, themeKey, null, true);
    }

    private void setDialogTheme(long j, ThemeKey themeKey, TLRPC.ChatTheme chatTheme, boolean z) {
        if (ThemeKey.equals(this.dialogEmoticonsMap.get(j), themeKey)) {
            return;
        }
        if (themeKey == null) {
            this.dialogEmoticonsMap.delete(j);
        } else {
            this.dialogEmoticonsMap.put(j, themeKey);
        }
        setGiftThemeUser(themeKey != null ? themeKey.giftSlug : null, j);
        if (j >= 0) {
            TLRPC.UserFull userFull = getMessagesController().getUserFull(j);
            if (userFull != null && (themeKey == null || themeKey.isEmpty() || chatTheme != null)) {
                userFull.theme = chatTheme;
                getMessagesStorage().updateUserInfo(userFull, true);
            }
        } else {
            TLRPC.ChatFull chatFull = getMessagesController().getChatFull(-j);
            if (chatFull != null) {
                chatFull.theme_emoticon = themeKey != null ? themeKey.emoticon : null;
                getMessagesStorage().updateChatInfo(chatFull, true);
            }
        }
        getEmojiSharedPreferences().edit().putString("chatTheme_" + this.currentAccount + "_" + j, themeKey != null ? themeKey.toSavedString() : null).apply();
        if (z) {
            TLRPC.TL_messages_setChatTheme tL_messages_setChatTheme = new TLRPC.TL_messages_setChatTheme();
            tL_messages_setChatTheme.theme = ThemeKey.toInputTheme(themeKey);
            tL_messages_setChatTheme.peer = getMessagesController().getInputPeer(j);
            getConnectionsManager().sendRequestTyped(tL_messages_setChatTheme, null, new Utilities.Callback2() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda14
                @Override // org.telegram.messenger.Utilities.Callback2
                public final void run(Object obj, Object obj2) {
                    this.f$0.lambda$setDialogTheme$4((TLRPC.Updates) obj, (TLRPC.TL_error) obj2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDialogTheme$4(TLRPC.Updates updates, TLRPC.TL_error tL_error) {
        if (updates != null) {
            getMessagesController().processUpdates(updates, false);
        }
    }

    public EmojiThemes getDialogTheme(long j) {
        ThemeKey themeKeyFromSavedString = this.dialogEmoticonsMap.get(j);
        if (themeKeyFromSavedString == null) {
            themeKeyFromSavedString = ThemeKey.fromSavedString(getEmojiSharedPreferences().getString("chatTheme_" + this.currentAccount + "_" + j, null));
            this.dialogEmoticonsMap.put(j, themeKeyFromSavedString);
        }
        return getTheme(themeKeyFromSavedString);
    }

    public EmojiThemes getTheme(ThemeKey themeKey) {
        if (themeKey == null) {
            return null;
        }
        if (!TextUtils.isEmpty(themeKey.giftSlug)) {
            return this.allChatGiftThemes.get(themeKey.giftSlug);
        }
        for (EmojiThemes emojiThemes : this.allChatThemes) {
            if (themeKey.equals(emojiThemes.getThemeKey())) {
                return emojiThemes;
            }
        }
        return null;
    }

    public void saveChatWallpaper(long j, TLRPC.WallPaper wallPaper) {
        if (wallPaper != null) {
            if (wallPaper.document == null) {
                return;
            }
            SerializedData serializedData = new SerializedData(wallPaper.getObjectSize());
            wallPaper.serializeToStream(serializedData);
            String strBytesToHex = Utilities.bytesToHex(serializedData.toByteArray());
            getEmojiSharedPreferences().edit().putString("chatWallpaper_" + this.currentAccount + "_" + j, strBytesToHex).apply();
            return;
        }
        getEmojiSharedPreferences().edit().remove("chatWallpaper_" + this.currentAccount + "_" + j).apply();
    }

    public TLRPC.WallPaper getDialogWallpaper(long j) {
        if (j >= 0) {
            TLRPC.UserFull userFull = getMessagesController().getUserFull(j);
            if (userFull != null) {
                return userFull.wallpaper;
            }
        } else {
            TLRPC.ChatFull chatFull = getMessagesController().getChatFull(-j);
            if (chatFull != null) {
                return chatFull.wallpaper;
            }
        }
        String string = getEmojiSharedPreferences().getString("chatWallpaper_" + this.currentAccount + "_" + j, null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.hexToBytes(string));
            try {
                return TLRPC.WallPaper.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                FileLog.e(th);
            }
        }
        return null;
    }

    public void preloadAllWallpaperImages(boolean z) {
        for (EmojiThemes emojiThemes : this.allChatThemes) {
            long themeId = emojiThemes.getThemeId(z ? 1 : 0);
            if (themeId != 0 && !getPatternFile(themeId).exists()) {
                emojiThemes.loadWallpaper(z ? 1 : 0, null);
            }
        }
    }

    public void preloadAllWallpaperThumbs(boolean z) {
        for (EmojiThemes emojiThemes : this.allChatThemes) {
            long themeId = emojiThemes.getThemeId(z ? 1 : 0);
            if (themeId != 0 && !this.themeIdWallpaperThumbMap.containsKey(Long.valueOf(themeId))) {
                emojiThemes.loadWallpaperThumb(z ? 1 : 0, new ResultCallback() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda22
                    @Override // org.telegram.tgnet.ResultCallback
                    public final void onComplete(Object obj) {
                        this.f$0.lambda$preloadAllWallpaperThumbs$5((Pair) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$preloadAllWallpaperThumbs$5(Pair pair) {
        if (pair != null) {
            this.themeIdWallpaperThumbMap.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    public void clearWallpaperThumbImages() {
        this.themeIdWallpaperThumbMap.clear();
    }

    private void getWallpaperBitmap(long j, final ResultCallback resultCallback) {
        if (this.themesHash == 0) {
            resultCallback.onComplete(null);
        } else {
            final File patternFile = getPatternFile(j);
            chatThemeQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    ChatThemeController.lambda$getWallpaperBitmap$7(patternFile, resultCallback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getWallpaperBitmap$7(File file, final ResultCallback resultCallback) {
        try {
        } catch (Exception e) {
            FileLog.e(e);
        }
        final Bitmap bitmapDecodeFile = file.exists() ? BitmapFactory.decodeFile(file.getAbsolutePath()) : null;
        if (resultCallback != null) {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    resultCallback.onComplete(bitmapDecodeFile);
                }
            });
        }
    }

    private File getPatternFile(long j) {
        return new File(ApplicationLoader.getFilesDirFixed(), String.format(Locale.US, "%d_%d.jpg", Long.valueOf(j), Long.valueOf(this.themesHash)));
    }

    private void saveWallpaperBitmap(final Bitmap bitmap, long j) {
        final File patternFile = getPatternFile(j);
        chatThemeQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                ChatThemeController.lambda$saveWallpaperBitmap$8(patternFile, bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$saveWallpaperBitmap$8(File file, Bitmap bitmap) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 87, fileOutputStream);
            fileOutputStream.close();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    public void saveWallpaperBitmap(WallpaperBitmapHolder wallpaperBitmapHolder, long j) {
        Bitmap bitmap = wallpaperBitmapHolder.bitmap;
        int i = wallpaperBitmapHolder.mode;
        if (i == 0) {
            saveWallpaperBitmap(bitmap, j);
        } else if (i == 1) {
            saveWallpaperPatternBitmap(bitmap, wallpaperBitmapHolder.giftPatternPositions, j);
        }
    }

    public void loadWallpaperBitmap(long j, int i, final Utilities.Callback<WallpaperBitmapHolder> callback) {
        if (i == 0) {
            getWallpaperBitmap(j, new ResultCallback() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda17
                @Override // org.telegram.tgnet.ResultCallback
                public final void onComplete(Object obj) {
                    ChatThemeController.lambda$loadWallpaperBitmap$9(callback, (Bitmap) obj);
                }
            });
        } else if (i == 1) {
            loadWallpaperPatternBitmap(j, callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadWallpaperBitmap$9(Utilities.Callback callback, Bitmap bitmap) {
        if (bitmap != null) {
            callback.run(new WallpaperBitmapHolder(bitmap, 0));
        } else {
            callback.run(null);
        }
    }

    private void loadWallpaperPatternBitmap(long j, final Utilities.Callback<WallpaperBitmapHolder> callback) {
        final File file = new File(ApplicationLoader.getFilesDirFixed("rasterized/wallpaper"), String.format(Locale.US, "pattern_%d.pgm.gz", Long.valueOf(j)));
        chatThemeQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                ChatThemeController.lambda$loadWallpaperPatternBitmap$11(file, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void lambda$loadWallpaperPatternBitmap$11(java.io.File r10, final org.telegram.messenger.Utilities.Callback r11) throws java.lang.Throwable {
        /*
            r0 = 1
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L86
            r2.<init>(r10)     // Catch: java.lang.Exception -> L86
            java.util.zip.GZIPInputStream r10 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L7a
            r10.<init>(r2)     // Catch: java.lang.Throwable -> L7a
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6a
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L6a
            android.graphics.Bitmap r4 = org.telegram.messenger.wallpaper.pgm.PGMImage.read(r10, r3)     // Catch: java.lang.Throwable -> L6a
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L67
            r5 = r1
        L1a:
            boolean r6 = r3.hasNext()     // Catch: java.lang.Throwable -> L5a
            if (r6 == 0) goto L5c
            java.lang.Object r6 = r3.next()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L5a
            java.lang.String r7 = "patterns = "
            boolean r7 = r6.startsWith(r7)     // Catch: java.lang.Throwable -> L5a
            if (r7 == 0) goto L1a
            r7 = 11
            java.lang.String r6 = r6.substring(r7)     // Catch: java.lang.Throwable -> L5a
            byte[] r6 = org.telegram.messenger.Utilities.hexToBytes(r6)     // Catch: java.lang.Throwable -> L5a
            int r7 = r6.length     // Catch: java.lang.Throwable -> L5a
            int r7 = r7 / 52
            org.telegram.tgnet.SerializedData r8 = new org.telegram.tgnet.SerializedData     // Catch: java.lang.Throwable -> L5a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L5a
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L5a
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L5a
            r5 = 0
        L47:
            if (r5 >= r7) goto L55
            org.telegram.messenger.wallpaper.WallpaperGiftPatternPosition r9 = org.telegram.messenger.wallpaper.WallpaperGiftPatternPosition.deserialize(r8)     // Catch: java.lang.Throwable -> L53
            r6.add(r9)     // Catch: java.lang.Throwable -> L53
            int r5 = r5 + 1
            goto L47
        L53:
            r3 = move-exception
            goto L6e
        L55:
            r8.cleanup()     // Catch: java.lang.Throwable -> L53
            r5 = r6
            goto L1a
        L5a:
            r3 = move-exception
            goto L6d
        L5c:
            r10.close()     // Catch: java.lang.Throwable -> L65
            r2.close()     // Catch: java.lang.Exception -> L63
            goto L8c
        L63:
            r10 = move-exception
            goto L89
        L65:
            r10 = move-exception
            goto L7d
        L67:
            r3 = move-exception
            r5 = r1
            goto L6d
        L6a:
            r3 = move-exception
            r4 = r1
            r5 = r4
        L6d:
            r6 = r5
        L6e:
            r10.close()     // Catch: java.lang.Throwable -> L72
            goto L76
        L72:
            r10 = move-exception
            r3.addSuppressed(r10)     // Catch: java.lang.Throwable -> L77
        L76:
            throw r3     // Catch: java.lang.Throwable -> L77
        L77:
            r10 = move-exception
            r5 = r6
            goto L7d
        L7a:
            r10 = move-exception
            r4 = r1
            r5 = r4
        L7d:
            r2.close()     // Catch: java.lang.Throwable -> L81
            goto L85
        L81:
            r2 = move-exception
            r10.addSuppressed(r2)     // Catch: java.lang.Exception -> L63
        L85:
            throw r10     // Catch: java.lang.Exception -> L63
        L86:
            r10 = move-exception
            r4 = r1
            r5 = r4
        L89:
            org.telegram.messenger.FileLog.e(r10)
        L8c:
            if (r4 == 0) goto L93
            org.telegram.messenger.wallpaper.WallpaperBitmapHolder r1 = new org.telegram.messenger.wallpaper.WallpaperBitmapHolder
            r1.<init>(r4, r0, r5)
        L93:
            org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda19 r10 = new org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda19
            r10.<init>()
            org.telegram.messenger.AndroidUtilities.runOnUIThread(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ChatThemeController.lambda$loadWallpaperPatternBitmap$11(java.io.File, org.telegram.messenger.Utilities$Callback):void");
    }

    private void saveWallpaperPatternBitmap(final Bitmap bitmap, final List<WallpaperGiftPatternPosition> list, long j) {
        final File file = new File(ApplicationLoader.getFilesDirFixed("rasterized/wallpaper"), String.format(Locale.US, "pattern_%d.pgm.gz", Long.valueOf(j)));
        chatThemeQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                ChatThemeController.lambda$saveWallpaperPatternBitmap$12(file, list, bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void lambda$saveWallpaperPatternBitmap$12(java.io.File r3, java.util.List r4, android.graphics.Bitmap r5) {
        /*
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L73
            r0.<init>(r3)     // Catch: java.lang.Exception -> L73
            java.util.zip.GZIPOutputStream r3 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L75
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L75
            if (r4 == 0) goto L55
            boolean r1 = r4.isEmpty()     // Catch: java.lang.Throwable -> L31
            if (r1 != 0) goto L55
            org.telegram.tgnet.SerializedData r1 = new org.telegram.tgnet.SerializedData     // Catch: java.lang.Throwable -> L31
            int r2 = r4.size()     // Catch: java.lang.Throwable -> L31
            int r2 = r2 * 52
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L31
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L31
        L21:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L33
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L31
            org.telegram.messenger.wallpaper.WallpaperGiftPatternPosition r2 = (org.telegram.messenger.wallpaper.WallpaperGiftPatternPosition) r2     // Catch: java.lang.Throwable -> L31
            r2.serialize(r1)     // Catch: java.lang.Throwable -> L31
            goto L21
        L31:
            r4 = move-exception
            goto L77
        L33:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            r4.<init>()     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = "patterns = "
            r4.append(r2)     // Catch: java.lang.Throwable -> L31
            byte[] r2 = r1.toByteArray()     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = org.telegram.messenger.Utilities.bytesToHex(r2)     // Catch: java.lang.Throwable -> L31
            r4.append(r2)     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L31
            java.util.List r4 = java.util.Collections.singletonList(r4)     // Catch: java.lang.Throwable -> L31
            r1.cleanup()     // Catch: java.lang.Throwable -> L31
            goto L56
        L55:
            r4 = 0
        L56:
            android.graphics.Bitmap$Config r1 = r5.getConfig()     // Catch: java.lang.Throwable -> L31
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ALPHA_8     // Catch: java.lang.Throwable -> L31
            if (r1 != r2) goto L62
            org.telegram.messenger.wallpaper.pgm.PGMImage.write(r5, r3, r4)     // Catch: java.lang.Throwable -> L31
            goto L6c
        L62:
            android.graphics.Bitmap r5 = r5.extractAlpha()     // Catch: java.lang.Throwable -> L31
            org.telegram.messenger.wallpaper.pgm.PGMImage.write(r5, r3, r4)     // Catch: java.lang.Throwable -> L31
            r5.recycle()     // Catch: java.lang.Throwable -> L31
        L6c:
            r3.close()     // Catch: java.lang.Throwable -> L75
            r0.close()     // Catch: java.lang.Exception -> L73
            goto L8c
        L73:
            r3 = move-exception
            goto L89
        L75:
            r3 = move-exception
            goto L80
        L77:
            r3.close()     // Catch: java.lang.Throwable -> L7b
            goto L7f
        L7b:
            r3 = move-exception
            r4.addSuppressed(r3)     // Catch: java.lang.Throwable -> L75
        L7f:
            throw r4     // Catch: java.lang.Throwable -> L75
        L80:
            r0.close()     // Catch: java.lang.Throwable -> L84
            goto L88
        L84:
            r4 = move-exception
            r3.addSuppressed(r4)     // Catch: java.lang.Exception -> L73
        L88:
            throw r3     // Catch: java.lang.Exception -> L73
        L89:
            org.telegram.messenger.FileLog.e(r3)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.ChatThemeController.lambda$saveWallpaperPatternBitmap$12(java.io.File, java.util.List, android.graphics.Bitmap):void");
    }

    public Bitmap getWallpaperThumbBitmap(long j) {
        return this.themeIdWallpaperThumbMap.get(Long.valueOf(j));
    }

    public void clearCache() {
        this.themesHash = 0L;
        this.lastReloadTimeMs = 0L;
        getSharedPreferences().edit().clear().apply();
    }

    public void processUpdate(TLRPC.TL_updatePeerWallpaper tL_updatePeerWallpaper) {
        if (tL_updatePeerWallpaper.peer instanceof TLRPC.TL_peerUser) {
            final TLRPC.UserFull userFull = getMessagesController().getUserFull(tL_updatePeerWallpaper.peer.user_id);
            if (userFull == null || wallpaperEquals(userFull.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
                return;
            }
            final long j = userFull.id;
            if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                userFull.wallpaper_overridden = tL_updatePeerWallpaper.wallpaper_overridden;
                userFull.wallpaper = tL_updatePeerWallpaper.wallpaper;
                userFull.flags |= 16777216;
            } else {
                userFull.wallpaper_overridden = false;
                userFull.wallpaper = null;
                userFull.flags &= -16777217;
            }
            getMessagesStorage().updateUserInfo(userFull, false);
            saveChatWallpaper(j, userFull.wallpaper);
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$processUpdate$13(j, userFull);
                }
            });
            return;
        }
        final TLRPC.ChatFull chatFull = getMessagesController().getChatFull(-DialogObject.getPeerDialogId(tL_updatePeerWallpaper.peer));
        if (chatFull == null || wallpaperEquals(chatFull.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
            return;
        }
        long j2 = -chatFull.id;
        if ((tL_updatePeerWallpaper.flags & 1) != 0) {
            chatFull.wallpaper = tL_updatePeerWallpaper.wallpaper;
            chatFull.flags2 |= 128;
        } else {
            chatFull.wallpaper = null;
            chatFull.flags2 &= -129;
        }
        getMessagesStorage().updateChatInfo(chatFull, false);
        saveChatWallpaper(j2, chatFull.wallpaper);
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$processUpdate$14(chatFull);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processUpdate$13(long j, TLRPC.UserFull userFull) {
        NotificationCenter.getInstance(this.currentAccount).lambda$postNotificationNameOnUIThread$1(NotificationCenter.userInfoDidLoad, Long.valueOf(j), userFull);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processUpdate$14(TLRPC.ChatFull chatFull) {
        NotificationCenter notificationCenter = NotificationCenter.getInstance(this.currentAccount);
        int i = NotificationCenter.chatInfoDidLoad;
        Boolean bool = Boolean.FALSE;
        notificationCenter.lambda$postNotificationNameOnUIThread$1(i, chatFull, 0, bool, bool);
    }

    public static boolean wallpaperEquals(TLRPC.WallPaper wallPaper, TLRPC.WallPaper wallPaper2) {
        if (wallPaper == null && wallPaper2 == null) {
            return true;
        }
        if ((wallPaper instanceof TLRPC.TL_wallPaper) && (wallPaper2 instanceof TLRPC.TL_wallPaper)) {
            return wallPaper.id == wallPaper2.id;
        }
        if (!(wallPaper instanceof TLRPC.TL_wallPaperNoFile) || !(wallPaper2 instanceof TLRPC.TL_wallPaperNoFile)) {
            return false;
        }
        if (wallPaper.settings == null || wallPaper2.settings == null) {
            return wallPaper.id == wallPaper2.id;
        }
        return TextUtils.equals(getWallpaperEmoticon(wallPaper), getWallpaperEmoticon(wallPaper2));
    }

    public static String getWallpaperEmoticon(TLRPC.WallPaper wallPaper) {
        if (wallPaper == null) {
            return null;
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        if (wallPaperSettings != null && !TextUtils.isEmpty(wallPaperSettings.emoticon)) {
            return wallPaper.settings.emoticon;
        }
        return "";
    }

    public static boolean isNotEmoticonWallpaper(TLRPC.WallPaper wallPaper) {
        String wallpaperEmoticon = getWallpaperEmoticon(wallPaper);
        return wallpaperEmoticon != null && wallpaperEmoticon.length() == 0;
    }

    public void clearWallpaper(long j, boolean z) {
        clearWallpaper(j, z, false);
    }

    public void clearWallpaper(long j, boolean z, boolean z2) {
        TLRPC.TL_messages_setChatWallPaper tL_messages_setChatWallPaper = new TLRPC.TL_messages_setChatWallPaper();
        if (j >= 0) {
            tL_messages_setChatWallPaper.peer = MessagesController.getInputPeer(MessagesController.getInstance(this.currentAccount).getUser(Long.valueOf(j)));
            tL_messages_setChatWallPaper.revert = z2;
            if (!z2) {
                TLRPC.UserFull userFull = getMessagesController().getUserFull(j);
                if (userFull != null) {
                    userFull.wallpaper = null;
                    userFull.flags &= -16777217;
                    getMessagesStorage().updateUserInfo(userFull, false);
                }
                saveChatWallpaper(j, null);
                if (z) {
                    NotificationCenter.getInstance(this.currentAccount).lambda$postNotificationNameOnUIThread$1(NotificationCenter.userInfoDidLoad, Long.valueOf(j), userFull);
                }
            }
        } else {
            long j2 = -j;
            tL_messages_setChatWallPaper.peer = MessagesController.getInputPeer(MessagesController.getInstance(this.currentAccount).getChat(Long.valueOf(j2)));
            TLRPC.ChatFull chatFull = getMessagesController().getChatFull(j2);
            if (chatFull != null) {
                chatFull.wallpaper = null;
                chatFull.flags2 &= -129;
                getMessagesStorage().updateChatInfo(chatFull, false);
            }
            saveChatWallpaper(j, null);
            if (z) {
                NotificationCenter notificationCenter = NotificationCenter.getInstance(this.currentAccount);
                int i = NotificationCenter.chatInfoDidLoad;
                Boolean bool = Boolean.FALSE;
                notificationCenter.lambda$postNotificationNameOnUIThread$1(i, chatFull, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(tL_messages_setChatWallPaper, new RequestDelegate() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda4
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                ChatThemeController.lambda$clearWallpaper$15(tLObject, tL_error);
            }
        });
    }

    public int setWallpaperToPeer(final long j, final String str, Theme.OverrideWallpaperInfo overrideWallpaperInfo, MessageObject messageObject, final Runnable runnable) {
        final boolean z;
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull userFull;
        String str2;
        TLRPC.TL_messages_setChatWallPaper tL_messages_setChatWallPaper = new TLRPC.TL_messages_setChatWallPaper();
        if (j >= 0) {
            tL_messages_setChatWallPaper.peer = MessagesController.getInputPeer(MessagesController.getInstance(this.currentAccount).getUser(Long.valueOf(j)));
        } else {
            tL_messages_setChatWallPaper.peer = MessagesController.getInputPeer(MessagesController.getInstance(this.currentAccount).getChat(Long.valueOf(-j)));
        }
        tL_messages_setChatWallPaper.for_both = overrideWallpaperInfo.forBoth;
        if (messageObject != null && (messageObject.messageOwner.action instanceof TLRPC.TL_messageActionSetChatWallPaper)) {
            tL_messages_setChatWallPaper.flags |= 2;
            tL_messages_setChatWallPaper.id = messageObject.getId();
            TLRPC.WallPaper wallPaper = null;
            if (j >= 0) {
                userFull = MessagesController.getInstance(this.currentAccount).getUserFull(j);
                chatFull = null;
            } else {
                chatFull = MessagesController.getInstance(this.currentAccount).getChatFull(-j);
                userFull = null;
            }
            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) messageObject.messageOwner.action;
            TLRPC.TL_wallPaper tL_wallPaper = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper.id = wallPaper2.id;
            tL_wallPaper.document = wallPaper2.document;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.intensity = (int) (overrideWallpaperInfo.intensity * 100.0f);
            tL_wallPaperSettings.motion = overrideWallpaperInfo.isMotion;
            tL_wallPaperSettings.blur = overrideWallpaperInfo.isBlurred;
            tL_wallPaperSettings.background_color = overrideWallpaperInfo.color;
            tL_wallPaperSettings.second_background_color = overrideWallpaperInfo.gradientColor1;
            tL_wallPaperSettings.third_background_color = overrideWallpaperInfo.gradientColor2;
            tL_wallPaperSettings.fourth_background_color = overrideWallpaperInfo.gradientColor3;
            tL_wallPaperSettings.rotation = overrideWallpaperInfo.rotation;
            tL_wallPaper.uploadingImage = str;
            if (userFull != null) {
                wallPaper = userFull.wallpaper;
            } else if (chatFull != null) {
                wallPaper = chatFull.wallpaper;
            }
            if (wallPaper != null && (str2 = wallPaper.uploadingImage) != null && str2.equals(str)) {
                tL_wallPaper.stripedThumb = wallPaper.stripedThumb;
            }
            tL_wallPaper.settings.flags |= 121;
            TLRPC.TL_wallPaper tL_wallPaper2 = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper2.pattern = wallPaper3.pattern;
            tL_wallPaper2.id = wallPaper3.id;
            tL_wallPaper2.document = wallPaper3.document;
            int i = wallPaper3.flags;
            tL_wallPaper2.creator = wallPaper3.creator;
            tL_wallPaper2.dark = wallPaper3.dark;
            tL_wallPaper2.isDefault = wallPaper3.isDefault;
            tL_wallPaper2.slug = wallPaper3.slug;
            tL_wallPaper2.access_hash = wallPaper3.access_hash;
            tL_wallPaper2.stripedThumb = wallPaper3.stripedThumb;
            tL_wallPaper2.settings = tL_wallPaper.settings;
            tL_wallPaper2.flags = i | 4;
            if (userFull != null) {
                userFull.wallpaper = tL_wallPaper2;
                userFull.flags |= 16777216;
                getMessagesStorage().updateUserInfo(userFull, false);
                NotificationCenter.getInstance(this.currentAccount).lambda$postNotificationNameOnUIThread$1(NotificationCenter.userInfoDidLoad, Long.valueOf(j), userFull);
            } else if (chatFull != null) {
                chatFull.wallpaper = tL_wallPaper2;
                chatFull.flags2 |= 128;
                getMessagesStorage().updateChatInfo(chatFull, false);
                NotificationCenter notificationCenter = NotificationCenter.getInstance(this.currentAccount);
                int i2 = NotificationCenter.chatInfoDidLoad;
                Boolean bool = Boolean.FALSE;
                notificationCenter.lambda$postNotificationNameOnUIThread$1(i2, chatFull, 0, bool, bool);
            }
            if (runnable != null) {
                runnable.run();
            }
            z = false;
        } else {
            tL_messages_setChatWallPaper.flags |= 1;
            tL_messages_setChatWallPaper.wallpaper = MessagesController.getInputWallpaper(overrideWallpaperInfo);
            z = true;
        }
        tL_messages_setChatWallPaper.flags |= 4;
        tL_messages_setChatWallPaper.settings = MessagesController.getWallpaperSetting(overrideWallpaperInfo);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_setChatWallPaper, new RequestDelegate() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda16
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                this.f$0.lambda$setWallpaperToPeer$17(j, z, str, runnable, tLObject, tL_error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setWallpaperToPeer$17(final long j, final boolean z, final String str, final Runnable runnable, final TLObject tLObject, TLRPC.TL_error tL_error) {
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setWallpaperToPeer$16(tLObject, j, z, str, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setWallpaperToPeer$16(TLObject tLObject, long j, boolean z, String str, Runnable runnable) {
        TLRPC.ChatFull chatFull;
        TLRPC.UserFull userFull;
        String str2;
        if (tLObject instanceof TLRPC.Updates) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            TLRPC.WallPaper wallPaper = null;
            if (j >= 0) {
                userFull = MessagesController.getInstance(this.currentAccount).getUserFull(j);
                chatFull = null;
            } else {
                chatFull = MessagesController.getInstance(this.currentAccount).getChatFull(-j);
                userFull = null;
            }
            if (userFull != null) {
                wallPaper = userFull.wallpaper;
            } else if (chatFull != null) {
                wallPaper = chatFull.wallpaper;
            }
            int i = 0;
            while (true) {
                if (i >= updates.updates.size()) {
                    break;
                }
                if (updates.updates.get(i) instanceof TLRPC.TL_updateNewMessage) {
                    TLRPC.MessageAction messageAction = ((TLRPC.TL_updateNewMessage) updates.updates.get(i)).message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                        if (z) {
                            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) messageAction;
                            tL_messageActionSetChatWallPaper.wallpaper.uploadingImage = str;
                            if (wallPaper != null && (str2 = wallPaper.uploadingImage) != null && str2.equals(str)) {
                                tL_messageActionSetChatWallPaper.wallpaper.stripedThumb = wallPaper.stripedThumb;
                            }
                            if (userFull != null) {
                                TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
                                userFull.wallpaper = wallPaper2;
                                userFull.flags |= 16777216;
                                saveChatWallpaper(j, wallPaper2);
                                getMessagesStorage().updateUserInfo(userFull, false);
                                NotificationCenter.getInstance(this.currentAccount).lambda$postNotificationNameOnUIThread$1(NotificationCenter.userInfoDidLoad, Long.valueOf(j), userFull);
                            } else if (chatFull != null) {
                                TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                chatFull.wallpaper = wallPaper3;
                                chatFull.flags2 |= 128;
                                saveChatWallpaper(j, wallPaper3);
                                getMessagesStorage().updateChatInfo(chatFull, false);
                                NotificationCenter notificationCenter = NotificationCenter.getInstance(this.currentAccount);
                                int i2 = NotificationCenter.chatInfoDidLoad;
                                Boolean bool = Boolean.FALSE;
                                notificationCenter.lambda$postNotificationNameOnUIThread$1(i2, chatFull, 0, bool, bool);
                            }
                        }
                    }
                }
                i++;
            }
            MessagesController.getInstance(this.currentAccount).processUpdateArray(updates.updates, updates.users, updates.chats, false, updates.date);
            if (runnable != null) {
                runnable.run();
            }
            NotificationCenter.getInstance(this.currentAccount).lambda$postNotificationNameOnUIThread$1(NotificationCenter.wallpaperSettedToUser, new Object[0]);
        }
    }

    private void setGiftThemeUser(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            String strRemove = this.usedGiftThemesByUsers.remove(Long.valueOf(j));
            if (strRemove != null) {
                this.usedGiftThemesBySlug.remove(strRemove);
                return;
            }
            return;
        }
        if (j == 0) {
            Long lRemove = this.usedGiftThemesBySlug.remove(str);
            if (lRemove != null) {
                this.usedGiftThemesByUsers.remove(lRemove);
                return;
            }
            return;
        }
        String strPut = this.usedGiftThemesByUsers.put(Long.valueOf(j), str);
        Long lPut = this.usedGiftThemesBySlug.put(str, Long.valueOf(j));
        if (strPut != null && !TextUtils.equals(str, strPut)) {
            this.usedGiftThemesBySlug.remove(strPut);
        }
        if (lPut == null || lPut.longValue() == j) {
            return;
        }
        this.usedGiftThemesByUsers.remove(lPut);
    }

    public long getGiftThemeUser(String str) {
        Long l = this.usedGiftThemesBySlug.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public List<EmojiThemes> getEmojiThemes(int i) {
        List<EmojiThemes> list;
        List list2;
        boolean zHasFlag = TLObject.hasFlag(i, 1);
        boolean zHasFlag2 = TLObject.hasFlag(i, 2);
        boolean zHasFlag3 = TLObject.hasFlag(i, 4);
        ArrayList arrayList = new ArrayList();
        if (zHasFlag3 && (list2 = this.giftsThemeList.themes) != null) {
            arrayList.addAll(list2);
        }
        if (zHasFlag2 && (list = this.allChatThemes) != null) {
            arrayList.addAll(list);
        }
        if (zHasFlag && (arrayList.isEmpty() || !((EmojiThemes) arrayList.get(0)).showAsDefaultStub)) {
            arrayList.add(0, EmojiThemes.createChatThemesDefault(this.currentAccount));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((EmojiThemes) it.next()).initColors();
        }
        return arrayList;
    }

    public boolean isAllThemesFullyLoaded() {
        List<EmojiThemes> list;
        return (!isGiftThemesFullyLoaded() || (list = this.allChatThemes) == null || list.isEmpty()) ? false : true;
    }

    public boolean isGiftThemesFullyLoaded() {
        return this.giftsThemeList.completed;
    }

    private void requestNextChatThemes(final ResultCallback resultCallback) {
        ThemeList themeList = this.giftsThemeList;
        if (themeList.hash != 0) {
            long unused = themeList.lastReloadTimeMs;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ThemeList themeList2 = this.giftsThemeList;
        boolean z = jCurrentTimeMillis - themeList2.lastReloadTimeMs > 7200000;
        if (themeList2.themes == null || !themeList2.completed || z) {
            TL_account$Tl_getUniqueGiftChatThemes tL_account$Tl_getUniqueGiftChatThemes = new TL_account$Tl_getUniqueGiftChatThemes();
            ThemeList themeList3 = this.giftsThemeList;
            tL_account$Tl_getUniqueGiftChatThemes.offset = themeList3.offset;
            tL_account$Tl_getUniqueGiftChatThemes.hash = themeList3.hash;
            tL_account$Tl_getUniqueGiftChatThemes.limit = 50;
            ConnectionsManager connectionsManager = getConnectionsManager();
            DispatchQueue dispatchQueue = chatThemeQueue;
            Objects.requireNonNull(dispatchQueue);
            connectionsManager.sendRequestTyped(tL_account$Tl_getUniqueGiftChatThemes, new ChatThemeController$$ExternalSyntheticLambda10(dispatchQueue), new Utilities.Callback2() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda11
                @Override // org.telegram.messenger.Utilities.Callback2
                public final void run(Object obj, Object obj2) {
                    this.f$0.lambda$requestNextChatThemes$21(resultCallback, (TL_account$ChatThemes) obj, (TLRPC.TL_error) obj2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestNextChatThemes$21(final ResultCallback resultCallback, TL_account$ChatThemes tL_account$ChatThemes, final TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    resultCallback.onError(tL_error);
                }
            });
            return;
        }
        final ArrayList arrayList = new ArrayList();
        if (tL_account$ChatThemes instanceof TL_account$Tl_chatThemes) {
            final TL_account$Tl_chatThemes tL_account$Tl_chatThemes = (TL_account$Tl_chatThemes) tL_account$ChatThemes;
            getMessagesStorage().putGiftChatThemes(tL_account$Tl_chatThemes.themes);
            getMessagesStorage().putUsersAndChats(tL_account$Tl_chatThemes.users, tL_account$Tl_chatThemes.chats, true, true);
            getMessagesController().putUsers(tL_account$Tl_chatThemes.users, false);
            getMessagesController().putChats(tL_account$Tl_chatThemes.chats, false);
            for (TLRPC.ChatTheme chatTheme : tL_account$Tl_chatThemes.themes) {
                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                    arrayList.add((TLRPC.TL_chatThemeUniqueGift) chatTheme);
                }
            }
            final ArrayList arrayList2 = new ArrayList(arrayList.size());
            for (int i = 0; i < arrayList.size(); i++) {
                EmojiThemes emojiThemes = new EmojiThemes(this.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList.get(i));
                emojiThemes.preloadWallpaper();
                arrayList2.add(emojiThemes);
            }
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$requestNextChatThemes$19(tL_account$Tl_chatThemes, arrayList2, arrayList, resultCallback);
                }
            });
            return;
        }
        if (tL_account$ChatThemes instanceof TL_account$TL_chatThemesNotModified) {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.ChatThemeController$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$requestNextChatThemes$20(resultCallback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestNextChatThemes$19(TL_account$Tl_chatThemes tL_account$Tl_chatThemes, List list, List list2, ResultCallback resultCallback) {
        ThemeList themeList = this.giftsThemeList;
        themeList.offset = tL_account$Tl_chatThemes.next_offset;
        themeList.hash = tL_account$Tl_chatThemes.hash;
        themeList.lastReloadTimeMs = System.currentTimeMillis();
        ThemeList themeList2 = this.giftsThemeList;
        List list3 = themeList2.themes;
        if (list3 == null) {
            themeList2.themes = new ArrayList(list);
        } else {
            list3.addAll(list);
        }
        if (TextUtils.isEmpty(tL_account$Tl_chatThemes.next_offset)) {
            this.giftsThemeList.completed = true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EmojiThemes emojiThemes = (EmojiThemes) it.next();
            this.allChatGiftThemes.put(emojiThemes.getEmoticonOrSlug(), emojiThemes);
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) it2.next();
            setGiftThemeUser(tL_chatThemeUniqueGift.gift.slug, DialogObject.getPeerDialogId(tL_chatThemeUniqueGift.gift.theme_peer));
        }
        resultCallback.onComplete(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestNextChatThemes$20(ResultCallback resultCallback) {
        this.giftsThemeList.lastReloadTimeMs = System.currentTimeMillis();
        this.giftsThemeList.completed = true;
        resultCallback.onComplete(null);
    }
}
