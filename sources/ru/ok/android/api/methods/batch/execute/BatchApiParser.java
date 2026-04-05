package ru.ok.android.api.methods.batch.execute;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;

/* JADX INFO: compiled from: BatchApiParser.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BatchApiParser implements JsonParser {
    public static final Companion Companion = new Companion(null);
    private final ApiRequestRecord[] requestRecords;

    public BatchApiParser(ApiRequestRecord[] requestRecords) {
        Intrinsics.checkNotNullParameter(requestRecords, "requestRecords");
        this.requestRecords = requestRecords;
    }

    @Override // ru.ok.android.api.json.JsonParser
    public BatchApiResult parse(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        return new BatchApiResult(Companion.parseRecords$odnoklassniki_android_api_release(reader, this.requestRecords));
    }

    /* JADX INFO: compiled from: BatchApiParser.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ApiResultRecord[] parseRecords$odnoklassniki_android_api_release(JsonReader reader, ApiRequestRecord[] requestRecords) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(requestRecords, "requestRecords");
            ApiResultRecord[] apiResultRecordArr = new ApiResultRecord[requestRecords.length];
            reader.beginArray();
            int length = requestRecords.length;
            for (int i = 0; i < length; i++) {
                apiResultRecordArr[i] = parseRecord(reader, requestRecords[i]);
            }
            reader.endArray();
            return apiResultRecordArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final ru.ok.android.api.methods.batch.execute.ApiResultRecord parseRecord(ru.ok.android.api.json.JsonReader r4, ru.ok.android.api.methods.batch.execute.ApiRequestRecord r5) {
            /*
                r3 = this;
                r4.beginObject()
                java.lang.String r0 = r4.name()
                int r1 = r0.hashCode()
                r2 = 3548(0xddc, float:4.972E-42)
                if (r1 == r2) goto L36
                r2 = 3135262(0x2fd71e, float:4.393438E-39)
                if (r1 == r2) goto L15
                goto L58
            L15:
                java.lang.String r1 = "fail"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L1e
                goto L58
            L1e:
                ru.ok.android.api.core.ApiExecutableRequest r0 = r5.request
                ru.ok.android.api.json.JsonParser r0 = r0.getFailParser()
                java.lang.Object r0 = r0.parse(r4)
                ru.ok.android.api.core.ApiInvocationException r0 = (ru.ok.android.api.core.ApiInvocationException) r0
                ru.ok.android.api.methods.batch.execute.ApiResultRecord$Companion r1 = ru.ok.android.api.methods.batch.execute.ApiResultRecord.Companion
                java.lang.String r2 = "err"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                ru.ok.android.api.methods.batch.execute.ApiResultRecord r5 = r1.fail(r5, r0)
                goto L62
            L36:
                java.lang.String r1 = "ok"
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L58
                ru.ok.android.api.json.JsonReader r0 = r4.createChildReader()
                java.lang.String r1 = "reader.createChildReader()"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                ru.ok.android.api.core.ApiExecutableRequest r1 = r5.request
                ru.ok.android.api.json.JsonParser r1 = r1.getOkParser()
                java.lang.Object r0 = r1.parse(r0)
                ru.ok.android.api.methods.batch.execute.ApiResultRecord$Companion r1 = ru.ok.android.api.methods.batch.execute.ApiResultRecord.Companion
                ru.ok.android.api.methods.batch.execute.ApiResultRecord r5 = r1.ok(r5, r0)
                goto L62
            L58:
                r4.skipValue()
                ru.ok.android.api.methods.batch.execute.ApiResultRecord$Companion r0 = ru.ok.android.api.methods.batch.execute.ApiResultRecord.Companion
                r1 = 0
                ru.ok.android.api.methods.batch.execute.ApiResultRecord r5 = r0.ok(r5, r1)
            L62:
                r4.endObject()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.api.methods.batch.execute.BatchApiParser.Companion.parseRecord(ru.ok.android.api.json.JsonReader, ru.ok.android.api.methods.batch.execute.ApiRequestRecord):ru.ok.android.api.methods.batch.execute.ApiResultRecord");
        }
    }
}
