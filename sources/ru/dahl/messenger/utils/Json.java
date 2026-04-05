package ru.dahl.messenger.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import j$.time.Instant;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.data.entity.BodyAction;
import ru.dahl.messenger.data.entity.Event;
import ru.dahl.messenger.data.entity.Image;
import ru.dahl.messenger.data.entity.Position;
import ru.dahl.messenger.data.entity.PromoButton;
import ru.dahl.messenger.data.entity.TargetType;
import ru.dahl.messenger.data.entity.ViewMode;

/* JADX INFO: compiled from: Json.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Json {
    public static final Json INSTANCE = new Json();
    private static final Lazy gson$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.utils.Json$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Json.gson_delegate$lambda$0();
        }
    });

    private Json() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson gson_delegate$lambda$0() {
        return new GsonBuilder().registerTypeAdapter(Instant.class, new InstantTypeAdapter()).registerTypeAdapter(ViewMode.class, new ViewModeTypeAdapter()).registerTypeAdapter(Event.Type.class, new EventTypeAdapter()).registerTypeAdapter(TargetType.class, new TargetTypeAdapter()).registerTypeAdapter(PromoButton.Type.class, new ButtonTypeAdapter()).registerTypeAdapter(BodyAction.Type.class, new BodyTypeAdapter()).registerTypeAdapter(Image.Type.class, new ImageTypeAdapter()).registerTypeAdapter(Position.Type.class, new PositionTypeAdapter()).create();
    }

    public final Gson getGson() {
        Object value = gson$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Gson) value;
    }

    public final /* synthetic */ <T> T fromJson(String json) throws Exception {
        Intrinsics.checkNotNullParameter(json, "json");
        Gson gson = getGson();
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) gson.fromJson(json, Object.class);
    }

    public final /* synthetic */ <T> String toJson(T t) throws Exception {
        String json = getGson().toJson(t);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final /* synthetic */ <T> List<T> listFromJson(String json) throws Exception {
        Intrinsics.checkNotNullParameter(json, "json");
        Gson gson = getGson();
        Intrinsics.needClassReification();
        Object objFromJson = gson.fromJson(json, new TypeToken<List<? extends T>>() { // from class: ru.dahl.messenger.utils.Json.listFromJson.1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (List) objFromJson;
    }

    public final /* synthetic */ <K, V> Map<K, V> mapFromJson(String json) throws Exception {
        Intrinsics.checkNotNullParameter(json, "json");
        Gson gson = getGson();
        Intrinsics.needClassReification();
        Object objFromJson = gson.fromJson(json, new TypeToken<Map<K, ? extends V>>() { // from class: ru.dahl.messenger.utils.Json.mapFromJson.1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (Map) objFromJson;
    }
}
