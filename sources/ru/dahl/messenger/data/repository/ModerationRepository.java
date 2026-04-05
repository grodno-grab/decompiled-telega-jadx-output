package ru.dahl.messenger.data.repository;

import android.content.SharedPreferences;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.data.entity.BlacklistRequestObject;
import ru.dahl.messenger.data.entity.BlacklistResponseObject;
import ru.dahl.messenger.data.entity.Target;
import ru.dahl.messenger.data.entity.TargetType;
import ru.dahl.messenger.data.rest.ApiCallbackKt;
import ru.dahl.messenger.data.rest.RestClient;
import ru.dahl.messenger.utils.ResultCompat;

/* JADX INFO: compiled from: ModerationRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ModerationRepository {
    public static final ModerationRepository INSTANCE = new ModerationRepository();
    private static final SharedPreferences moderationSp = DahlInitializer.INSTANCE.getBridge().getApplicationContext().getSharedPreferences("moderation_list", 0);

    private ModerationRepository() {
    }

    public final void checkIsInBlacklist(long j, final TargetType type, final long j2, final Function1 callback) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (j == j2) {
            callback.invoke(Boolean.FALSE);
        } else if (checkIsInLocalBlacklist(type, j2)) {
            callback.invoke(Boolean.TRUE);
        } else {
            checkRemoteBlacklist(j, type, j2, new Function1() { // from class: ru.dahl.messenger.data.repository.ModerationRepository$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ModerationRepository.checkIsInBlacklist$lambda$2(callback, type, j2, (ResultCompat) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkIsInBlacklist$lambda$2(Function1 function1, TargetType targetType, long j, ResultCompat result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Object objM18302getResultd1pmJ48 = result.m18302getResultd1pmJ48();
        if (Result.m834isSuccessimpl(objM18302getResultd1pmJ48)) {
            boolean z = !((BlacklistResponseObject) objM18302getResultd1pmJ48).getBlacklisted().isEmpty();
            function1.invoke(Boolean.valueOf(z));
            INSTANCE.saveResult(targetType, j, z);
        }
        if (Result.m831exceptionOrNullimpl(result.m18302getResultd1pmJ48()) != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    private final boolean checkIsInLocalBlacklist(TargetType targetType, long j) {
        SharedPreferences sharedPreferences = moderationSp;
        String value = targetType.getValue();
        StringBuilder sb = new StringBuilder();
        sb.append(value);
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append(j);
        return sharedPreferences.getInt(sb.toString(), 0) == 1;
    }

    private final void checkRemoteBlacklist(long j, TargetType targetType, long j2, Function1 function1) {
        ApiCallbackKt.enqueueWith(RestClient.INSTANCE.getModerationService(j).isBlacklisted(new BlacklistRequestObject(CollectionsKt.listOf(new Target(targetType, j2)))), function1);
    }

    private final void saveResult(TargetType targetType, long j, boolean z) {
        SharedPreferences moderationSp2 = moderationSp;
        Intrinsics.checkNotNullExpressionValue(moderationSp2, "moderationSp");
        SharedPreferences.Editor editorEdit = moderationSp2.edit();
        editorEdit.putInt(targetType.getValue() + StringUtils.PROCESS_POSTFIX_DELIMITER + j, z ? 1 : 0);
        editorEdit.apply();
    }
}
