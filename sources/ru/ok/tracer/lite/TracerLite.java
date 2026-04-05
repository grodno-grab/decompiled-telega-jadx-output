package ru.ok.tracer.lite;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.base.inject.ProviderUtils;
import ru.ok.tracer.base.manifest.TracerLiteManifestUtils;
import ru.ok.tracer.lite.limits.TracerLiteLimits;
import ru.ok.tracer.lite.upload.TracerDropHolder;
import ru.ok.tracer.lite.upload.TracerLiteHttpClientHolder;
import ru.ok.tracer.lite.utils.TracerExecutorsHolder;
import ru.ok.tracer.manifest.TracerLiteManifest;

/* JADX INFO: compiled from: TracerLite.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TracerLite {
    private final Configuration configuration;
    private final Context context;
    private final TracerDropHolder dropHolder;
    private final TracerExecutorsHolder executorHolder;
    private final TracerLiteHttpClientHolder httpClientHolder;
    private volatile boolean isExplicitlyDisabled;
    private final Lazy libraryInfo$delegate;
    private final String libraryPackageName;
    private final TracerLiteLimits limits;
    private final Lazy manifest$delegate;
    private final TagsStorageLite tagsStorage;

    public TracerLite(Context context, String libraryPackageName, Configuration configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.libraryPackageName = libraryPackageName;
        this.configuration = configuration;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.context = applicationContext;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.manifest$delegate = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ru.ok.tracer.lite.TracerLite$manifest$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final TracerLiteManifest invoke() {
                try {
                    return TracerLiteManifestUtils.requireTracerLiteManifest(this.this$0.getLibraryPackageName());
                } catch (Exception unused) {
                    Log.e("Tracer", "Could not find manifest for library " + this.this$0.getLibraryPackageName());
                    return null;
                }
            }
        });
        this.libraryInfo$delegate = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ru.ok.tracer.lite.TracerLite$libraryInfo$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final TracerLibraryInfo invoke() {
                String strVersionName;
                String libraryPackageName2 = this.this$0.getLibraryPackageName();
                TracerLiteManifest manifest = this.this$0.getManifest();
                if (manifest == null || (strVersionName = manifest.versionName()) == null) {
                    strVersionName = "NA";
                }
                TracerLiteManifest manifest2 = this.this$0.getManifest();
                String strBuildUuid = manifest2 != null ? manifest2.buildUuid() : null;
                TracerLiteManifest manifest3 = this.this$0.getManifest();
                return new TracerLibraryInfo(libraryPackageName2, strVersionName, strBuildUuid, manifest3 != null ? manifest3.environment() : null);
            }
        });
        this.tagsStorage = new TagsStorageLite(configuration.getMaxKeysCount$tracer_lite_commons_release());
        this.dropHolder = new TracerDropHolder(context, libraryPackageName);
        this.httpClientHolder = new TracerLiteHttpClientHolder(context, libraryPackageName, configuration.getTrafficStatsTag$tracer_lite_commons_release());
        this.executorHolder = new TracerExecutorsHolder(configuration.getIoExecutor$tracer_lite_commons_release(), libraryPackageName);
        this.limits = new TracerLiteLimits(context, libraryPackageName);
    }

    public final String getLibraryPackageName() {
        return this.libraryPackageName;
    }

    public final Configuration getConfiguration() {
        return this.configuration;
    }

    public final boolean isDisabled() {
        if (this.isExplicitlyDisabled) {
            return true;
        }
        TracerLiteManifest manifest = getManifest();
        if (manifest != null && !manifest.isDisabled()) {
            return false;
        }
        this.isExplicitlyDisabled = true;
        return true;
    }

    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TracerLiteManifest getManifest() {
        return (TracerLiteManifest) this.manifest$delegate.getValue();
    }

    public final String getLibToken() {
        String str = (String) this.configuration.getOverrideLibToken$tracer_lite_commons_release().get();
        if (str != null) {
            return str;
        }
        TracerLiteManifest manifest = getManifest();
        if (manifest != null) {
            if (manifest.isDisabled()) {
                manifest = null;
            }
            if (manifest != null) {
                return manifest.appToken();
            }
        }
        return null;
    }

    public final TracerLibraryInfo getLibraryInfo() {
        return (TracerLibraryInfo) this.libraryInfo$delegate.getValue();
    }

    public final TagsStorageLite getTagsStorage$tracer_lite_commons_release() {
        return this.tagsStorage;
    }

    public final TracerDropHolder getDropHolder$tracer_lite_commons_release() {
        return this.dropHolder;
    }

    public final TracerLiteHttpClientHolder getHttpClientHolder$tracer_lite_commons_release() {
        return this.httpClientHolder;
    }

    public final TracerExecutorsHolder getExecutorHolder$tracer_lite_commons_release() {
        return this.executorHolder;
    }

    public final TracerLiteLimits getLimits$tracer_lite_commons_release() {
        return this.limits;
    }

    public final void setKey(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.isExplicitlyDisabled) {
            Log.d("Tracer", "Tracer is disabled");
        } else {
            this.tagsStorage.setKey(key, str);
        }
    }

    /* JADX INFO: compiled from: TracerLite.kt */
    public static final class Configuration {
        public static final Companion Companion = new Companion(null);
        private final Provider apiUrlProvider;
        private final Executor ioExecutor;
        private final int maxKeysCount;
        private final Provider overrideLibToken;
        private final int trafficStatsTag;

        public /* synthetic */ Configuration(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Configuration(Builder builder) {
            this.apiUrlProvider = builder.getApiUrlProvider();
            this.trafficStatsTag = builder.getTrafficStatsTag();
            this.overrideLibToken = builder.getOverrideLibTokenProvider();
            this.maxKeysCount = builder.getExperimentalMaxKeysCount();
            this.ioExecutor = builder.getIoExecutor();
        }

        public final String getApiUrl() {
            Object obj = this.apiUrlProvider.get();
            Intrinsics.checkNotNullExpressionValue(obj, "apiUrlProvider.get()");
            return (String) obj;
        }

        public final int getTrafficStatsTag$tracer_lite_commons_release() {
            return this.trafficStatsTag;
        }

        public final Provider getOverrideLibToken$tracer_lite_commons_release() {
            return this.overrideLibToken;
        }

        public final int getMaxKeysCount$tracer_lite_commons_release() {
            return this.maxKeysCount;
        }

        public final Executor getIoExecutor$tracer_lite_commons_release() {
            return this.ioExecutor;
        }

        /* JADX INFO: compiled from: TracerLite.kt */
        public static final class Builder {
            private Executor ioExecutor;
            private Provider apiUrlProvider = ProviderUtils.providerOf("https://sdk-api.apptracer.ru");
            private Provider overrideLibTokenProvider = ProviderUtils.providerOf(null);
            private int trafficStatsTag = -1;
            private final int experimentalMaxKeysCount = 30;

            public final Provider getApiUrlProvider() {
                return this.apiUrlProvider;
            }

            public final void setOverrideLibToken(String str) {
                this.overrideLibTokenProvider = ProviderUtils.providerOf(str);
            }

            public final Provider getOverrideLibTokenProvider() {
                return this.overrideLibTokenProvider;
            }

            public final int getTrafficStatsTag() {
                return this.trafficStatsTag;
            }

            public final int getExperimentalMaxKeysCount() {
                return this.experimentalMaxKeysCount;
            }

            public final Executor getIoExecutor() {
                return this.ioExecutor;
            }

            public final Configuration build() {
                return new Configuration(this, null);
            }
        }

        /* JADX INFO: compiled from: TracerLite.kt */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Configuration build(Function1 block) {
                Intrinsics.checkNotNullParameter(block, "block");
                Builder builder = new Builder();
                block.invoke(builder);
                return builder.build();
            }
        }
    }
}
