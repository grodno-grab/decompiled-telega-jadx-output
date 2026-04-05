package ru.ok.tracer.lite.crash.report.upload;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.io.IOException;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.tracer.base.apptoken.AppTokenUtils;
import ru.ok.tracer.base.commands.CommandsHandler;
import ru.ok.tracer.base.drop.DropManager;
import ru.ok.tracer.base.drop.DropRecordSerializer;
import ru.ok.tracer.base.http.HttpMultipartBodyBuilder;
import ru.ok.tracer.base.http.HttpRequest;
import ru.ok.tracer.base.http.HttpRequestBody;
import ru.ok.tracer.base.http.HttpResponse;
import ru.ok.tracer.base.http.HttpResponseBody;
import ru.ok.tracer.base.io.GZIPUtils;
import ru.ok.tracer.base.stacktrace.ThrowableUtils;
import ru.ok.tracer.lite.TracerLibraryInfo;
import ru.ok.tracer.lite.TracerLite;
import ru.ok.tracer.lite.limits.TracerLiteLimits;
import ru.ok.tracer.lite.upload.TracerDropHolder;
import ru.ok.tracer.lite.upload.TracerLiteHttpClientHolder;
import ru.ok.tracer.lite.upload.UploadBeanUtilsLite;

/* JADX INFO: compiled from: CrashUploaderLite.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CrashUploaderLite {
    private final CommandsHandler commandHandler;
    private final TracerLiteHttpClientHolder httpClientHolder;
    private final TracerLite tracer;

    public CrashUploaderLite(TracerLite tracer, TracerLiteLimits limits) {
        Intrinsics.checkNotNullParameter(tracer, "tracer");
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.tracer = tracer;
        this.httpClientHolder = TracerLiteHttpClientHolder.Companion.get(tracer);
        this.commandHandler = new CommandsHandler.Builder().setFeatureName("CRASH_REPORT").setLimitsHandler(limits).build();
    }

    private final DropManager getDropManager() {
        return TracerDropHolder.Companion.get(this.tracer);
    }

    public final void upload(String severity, Throwable e, String str, List logs, List list) {
        String str2;
        String string;
        byte[] bytes;
        JSONArray jsonArray;
        List tags = list;
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(logs, "logs");
        Intrinsics.checkNotNullParameter(tags, "tags");
        try {
            String libToken = this.tracer.getLibToken();
            if (libToken == null) {
                throw new IllegalStateException("No lib token");
            }
            String hostAppToken = AppTokenUtils.getHostAppToken(this.tracer.getContext());
            Context context = this.tracer.getContext();
            TracerLibraryInfo libraryInfo = this.tracer.getLibraryInfo();
            Date date = new Date();
            if (tags.isEmpty()) {
                str2 = str;
                tags = null;
            } else {
                str2 = str;
            }
            String string2 = UploadBeanUtilsLite.composeLibUploadBean(context, libraryInfo, date, str2, tags).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "uploadBean.toString()");
            StringBuilder sb = new StringBuilder();
            ThrowableUtils.appendStackTraceTo(e, sb);
            String string3 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "StringBuilder().apply(builderAction).toString()");
            byte[] gzippedByteArray = GZIPUtils.toGzippedByteArray(string3);
            if (logs.isEmpty()) {
                string = null;
            } else {
                StringBuilder sb2 = new StringBuilder();
                Iterator it = logs.iterator();
                if (!it.hasNext()) {
                    string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                } else {
                    WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
                    throw null;
                }
            }
            byte[] gzippedByteArray2 = string != null ? GZIPUtils.toGzippedByteArray(string) : null;
            Collection collectionTake = getDropManager().take();
            Collection collection = !collectionTake.isEmpty() ? collectionTake : null;
            String string4 = (collection == null || (jsonArray = DropRecordSerializer.INSTANCE.toJsonArray(collection)) == null) ? null : jsonArray.toString();
            Uri.Builder builderAppendQueryParameter = Uri.parse(this.tracer.getConfiguration().getApiUrl()).buildUpon().appendEncodedPath("api/crash/upload").appendQueryParameter("crashToken", libToken);
            if (hostAppToken != null) {
                builderAppendQueryParameter.appendQueryParameter("crashHostAppToken", hostAppToken);
            }
            String string5 = builderAppendQueryParameter.toString();
            Intrinsics.checkNotNullExpressionValue(string5, "tracer.configuration.api…}\n            .toString()");
            HttpMultipartBodyBuilder httpMultipartBodyBuilder = new HttpMultipartBodyBuilder();
            httpMultipartBodyBuilder.addString(Tracker.InviteAnalyticsConstants.PARAM_TYPE, "NON_FATAL");
            httpMultipartBodyBuilder.addString("format", "JVM_STACKTRACE");
            httpMultipartBodyBuilder.addString("severity", severity);
            HttpRequestBody.Companion companion = HttpRequestBody.Companion;
            httpMultipartBodyBuilder.add("stackTrace", "stack.gzip", companion.fromBytes("application/octet-stream", gzippedByteArray));
            HttpMultipartBodyBuilder.add$default(httpMultipartBodyBuilder, "uploadBean", null, HttpRequestBody.Companion.fromString$default(companion, "application/json; charset=utf-8", string2, null, 4, null), 2, null);
            if (gzippedByteArray2 != null) {
                httpMultipartBodyBuilder.add("logs", "logs.gzip", companion.fromBytes("application/octet-stream", gzippedByteArray2));
            }
            if (string4 != null) {
                httpMultipartBodyBuilder.add("drops", "drops.json", HttpRequestBody.Companion.fromString$default(companion, "application/json", string4, null, 4, null));
            }
            try {
                HttpResponse httpResponseExecute = this.httpClientHolder.getHttpClient().execute(new HttpRequest(string5, httpMultipartBodyBuilder.build()));
                try {
                    int statusCode = httpResponseExecute.getStatusCode();
                    String message = httpResponseExecute.getMessage();
                    HttpResponseBody body = httpResponseExecute.getBody();
                    String contentType = body != null ? body.getContentType() : null;
                    HttpResponseBody body2 = httpResponseExecute.getBody();
                    this.commandHandler.handleResponse(contentType, (body2 == null || (bytes = body2.getBytes()) == null) ? null : StringsKt.decodeToString(bytes));
                    if (statusCode != 200) {
                        throw new IOException("HTTP " + statusCode + ' ' + message);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(httpResponseExecute, null);
                } finally {
                }
            } catch (IOException e2) {
                Log.e("ru.ok.tracer", "Tracer crash report failed", e2);
                getDropManager().drop(collectionTake);
            }
        } catch (Exception unused) {
            Log.e("Tracer", "No lib token");
        }
    }
}
