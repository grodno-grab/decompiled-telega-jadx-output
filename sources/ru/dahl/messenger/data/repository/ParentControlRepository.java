package ru.dahl.messenger.data.repository;

import io.github.aakira.napier.Napier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.bridge.ITelegramBridge;
import ru.dahl.messenger.data.entity.Config;
import ru.dahl.messenger.data.entity.ExtraInfo;
import ru.dahl.messenger.data.entity.ParentalControlList;
import ru.dahl.messenger.data.entity.ParentalControlListObject;
import ru.dahl.messenger.data.entity.ServiceResponse;
import ru.dahl.messenger.data.entity.ViewMode;
import ru.dahl.messenger.data.rest.ApiCallbackKt;
import ru.dahl.messenger.data.rest.ApiError;
import ru.dahl.messenger.data.rest.ApiResult;
import ru.dahl.messenger.data.rest.RestClient;
import ru.dahl.messenger.data.rest.RestService;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.Json;
import ru.dahl.messenger.utils.ResultCompat;
import ru.dahl.messenger.utils.Utils;

/* JADX INFO: compiled from: ParentControlRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ParentControlRepository {
    private Set<Long> bots;
    private final ITelegramBridge bridge;
    private Set<Long> channels;
    private Set<Long> chats;
    private boolean isChild;
    private final RestService restService;
    private final Runnable updateListRunnable;
    private final long userId;
    private Set<Long> users;
    public static final Companion Companion = new Companion(null);
    private static final ConcurrentHashMap<Long, ParentControlRepository> instances = new ConcurrentHashMap<>();
    public static final long CHILDREN_CONTROL_BOT_ID = 7719436508L;
    private static final Set<Long> dahlBots = SetsKt.setOf((Object[]) new Long[]{7723572448L, 8033555616L, Long.valueOf(CHILDREN_CONTROL_BOT_ID)});
    private static final Set<Long> dahlChannels = SetsKt.setOf((Object) (-2555089412L));
    private static final List<Listener> listeners = new ArrayList();

    /* JADX INFO: compiled from: ParentControlRepository.kt */
    public interface Listener {
        void onChanged(long j, boolean z);
    }

    public static final void addListener(Listener listener) {
        Companion.addListener(listener);
    }

    public static final ParentControlRepository currentInstance() {
        return Companion.currentInstance();
    }

    public static final ParentControlRepository getInstance(long j) {
        return Companion.getInstance(j);
    }

    public static final void removeListener(Listener listener) {
        Companion.removeListener(listener);
    }

    public ParentControlRepository(long j, ITelegramBridge bridge) {
        ParentalControlList list;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.userId = j;
        this.bridge = bridge;
        this.users = SetsKt.emptySet();
        this.chats = SetsKt.emptySet();
        this.bots = SetsKt.emptySet();
        this.channels = SetsKt.emptySet();
        this.restService = RestClient.INSTANCE.getRestService(j);
        boolean z = DahlSettings.getProfile(j).getViewMode() == ViewMode.CHILD && FeatureManager.Companion.getInstance(j).isParentalControlEnabled();
        this.isChild = z;
        if (z && (list = getList(j)) != null) {
            this.users = list.getUsers();
            this.chats = list.getChats();
            this.bots = SetsKt.plus((Set) list.getBots(), (Iterable) dahlBots);
            this.channels = SetsKt.plus((Set) list.getChannels(), (Iterable) dahlChannels);
        }
        this.updateListRunnable = new Runnable() { // from class: ru.dahl.messenger.data.repository.ParentControlRepository$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ParentControlRepository.updateListRunnable$lambda$4(this.f$0);
            }
        };
    }

    /* JADX INFO: compiled from: ParentControlRepository.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ParentControlRepository currentInstance() {
            return getInstance(DahlInitializer.INSTANCE.getBridge().getCurrentUserId());
        }

        public final ParentControlRepository getInstance(long j) {
            Object objPutIfAbsent;
            ConcurrentHashMap concurrentHashMap = ParentControlRepository.instances;
            Long lValueOf = Long.valueOf(j);
            Object parentControlRepository = concurrentHashMap.get(lValueOf);
            if (parentControlRepository == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (parentControlRepository = new ParentControlRepository(j, DahlInitializer.INSTANCE.getBridge())))) != null) {
                parentControlRepository = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(parentControlRepository, "getOrPut(...)");
            return (ParentControlRepository) parentControlRepository;
        }

        public final void addListener(Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            ParentControlRepository.listeners.add(listener);
        }

        public final void removeListener(Listener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            ParentControlRepository.listeners.remove(listener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void notifyViewModeChanged(long j) {
            Iterator it = ParentControlRepository.listeners.iterator();
            while (it.hasNext()) {
                ((Listener) it.next()).onChanged(j, true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void notifyListChanged(long j) {
            Iterator it = ParentControlRepository.listeners.iterator();
            while (it.hasNext()) {
                ((Listener) it.next()).onChanged(j, false);
            }
        }
    }

    public final boolean isChild() {
        return this.isChild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateListRunnable$lambda$4(final ParentControlRepository parentControlRepository) {
        boolean z = parentControlRepository.isChild;
        boolean z2 = DahlSettings.getProfile(parentControlRepository.userId).getViewMode() == ViewMode.CHILD && FeatureManager.Companion.getInstance(parentControlRepository.userId).isParentalControlEnabled();
        parentControlRepository.isChild = z2;
        if (z != z2) {
            Companion.notifyViewModeChanged(parentControlRepository.userId);
        }
        if (parentControlRepository.isChild) {
            ApiCallbackKt.enqueueWith(parentControlRepository.restService.getParentalControlList(), new Function1() { // from class: ru.dahl.messenger.data.repository.ParentControlRepository$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ParentControlRepository.updateListRunnable$lambda$4$lambda$2(this.f$0, (ServiceResponse) obj);
                }
            }, new Function1() { // from class: ru.dahl.messenger.data.repository.ParentControlRepository$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ParentControlRepository.updateListRunnable$lambda$4$lambda$3((ApiError) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateListRunnable$lambda$4$lambda$2(ParentControlRepository parentControlRepository, ServiceResponse response) {
        ParentalControlList parentalControlList;
        Intrinsics.checkNotNullParameter(response, "response");
        Config config = response.getConfig();
        if (config != null && (parentalControlList = config.getParentalControlList()) != null) {
            parentControlRepository.users = SetsKt.plus((Set) parentalControlList.getUsers(), (Iterable) dahlBots);
            parentControlRepository.chats = parentalControlList.getChats();
            parentControlRepository.bots = parentalControlList.getBots();
            parentControlRepository.channels = SetsKt.plus((Set) parentalControlList.getChannels(), (Iterable) dahlChannels);
            parentControlRepository.saveList(parentControlRepository.userId, parentalControlList);
            Companion.notifyListChanged(parentControlRepository.userId);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateListRunnable$lambda$4$lambda$3(ApiError t) {
        Intrinsics.checkNotNullParameter(t, "t");
        Napier.w$default(Napier.INSTANCE, "Error getting parental control list. " + t.getMessage(), null, null, 6, null);
        return Unit.INSTANCE;
    }

    public final void updateList() {
        Utils utils = Utils.INSTANCE;
        utils.cancelRunOnUiThread(this.updateListRunnable);
        utils.runOnUiThreadDelayed(this.updateListRunnable, 1000L);
    }

    public final boolean isApproved(long j) {
        if (!this.isChild || j == this.userId) {
            return true;
        }
        if (this.bridge.isUserDialog(j) && (this.bridge.isSupportUser(j) || this.users.contains(Long.valueOf(j)) || this.bots.contains(Long.valueOf(j)))) {
            return true;
        }
        return this.bridge.isChatDialog(j) && (this.chats.contains(Long.valueOf(j)) || this.channels.contains(Long.valueOf(j)));
    }

    public final boolean isUserApproved(long j) {
        return !this.isChild || j == this.userId || this.bridge.isSupportUser(j) || this.users.contains(Long.valueOf(j)) || this.bots.contains(Long.valueOf(j));
    }

    public final boolean isChatApproved(long j) {
        return !this.isChild || this.chats.contains(Long.valueOf(j)) || this.channels.contains(Long.valueOf(j));
    }

    public final void requestPermission(long j, String title, String str, String str2, String str3, String str4, final Function1 callback) {
        final String str5;
        ExtraInfo extraInfo;
        ExtraInfo extraInfo2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.bridge.isUserDialog(j)) {
            str5 = this.bridge.isBot(j) ? ParentalControlListObject.TYPE_BOT : ParentalControlListObject.TYPE_USER;
        } else if (this.bridge.isChannel(j) && !this.bridge.isGroup(j)) {
            str5 = ParentalControlListObject.TYPE_CHANNEL;
        } else if (this.bridge.isChatDialog(j)) {
            str5 = ParentalControlListObject.TYPE_CHAT;
        } else {
            callback.invoke(ResultCompat.Companion.failure(new Throwable("Unknown dialog type")));
            return;
        }
        if (str4 == null || StringsKt.isBlank(str4)) {
            extraInfo = null;
        } else {
            if (Intrinsics.areEqual(str5, ParentalControlListObject.TYPE_CHANNEL)) {
                extraInfo2 = new ExtraInfo(Long.valueOf(Long.parseLong(str4)), null, 2, null);
            } else {
                if (Intrinsics.areEqual(str5, ParentalControlListObject.TYPE_USER)) {
                    extraInfo2 = new ExtraInfo(null, str4, 1, null);
                }
                extraInfo = null;
            }
            extraInfo = extraInfo2;
        }
        ApiCallbackKt.enqueueWith(this.restService.requestPermission(new ParentalControlListObject(Long.valueOf(j), str5, title, str, str2, str3, extraInfo)), new Function1() { // from class: ru.dahl.messenger.data.repository.ParentControlRepository$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParentControlRepository.requestPermission$lambda$5(callback, str5, (ApiResult) obj);
            }
        }, new Function1() { // from class: ru.dahl.messenger.data.repository.ParentControlRepository$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParentControlRepository.requestPermission$lambda$6(callback, (ApiError) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPermission$lambda$5(Function1 function1, String str, ApiResult response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.getSuccess()) {
            function1.invoke(ResultCompat.Companion.success(str));
        } else {
            function1.invoke(ResultCompat.Companion.failure(new Throwable(response.getMessage())));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestPermission$lambda$6(Function1 function1, ApiError t) {
        Intrinsics.checkNotNullParameter(t, "t");
        function1.invoke(ResultCompat.Companion.failure(new Throwable(t.getMessage())));
        return Unit.INSTANCE;
    }

    private final ParentalControlList getList(long j) {
        try {
            return (ParentalControlList) Json.INSTANCE.getGson().fromJson(DahlSettings.INSTANCE.getString("parental_control_list_" + j, ""), ParentalControlList.class);
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "Error parsing parental control list", e, null, 4, null);
            return null;
        }
    }

    private final void saveList(long j, ParentalControlList parentalControlList) {
        try {
            String json = Json.INSTANCE.getGson().toJson(parentalControlList);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            DahlSettings.INSTANCE.putString("parental_control_list_" + j, json);
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "Error encoding parental control list", e, null, 4, null);
        }
    }
}
