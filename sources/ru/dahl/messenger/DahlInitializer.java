package ru.dahl.messenger;

import android.app.Application;
import com.google.firebase.Firebase;
import com.google.firebase.crashlytics.FirebaseCrashlyticsKt;
import com.google.firebase.crashlytics.KeyValueBuilder;
import io.github.aakira.napier.Antilog;
import io.github.aakira.napier.LogLevel;
import io.github.aakira.napier.Napier;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.bridge.ITelegramBridge;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.Aead;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: DahlInitializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlInitializer {
    private static ITelegramBridge bridge;
    public static final DahlInitializer INSTANCE = new DahlInitializer();
    private static final AtomicBoolean isInitialized = new AtomicBoolean();

    private DahlInitializer() {
    }

    public final ITelegramBridge getBridge() {
        ITelegramBridge iTelegramBridge = bridge;
        if (iTelegramBridge != null) {
            return iTelegramBridge;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bridge");
        return null;
    }

    public static final synchronized void init(Application application, String trackerKey, ITelegramBridge bridge2) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(trackerKey, "trackerKey");
        Intrinsics.checkNotNullParameter(bridge2, "bridge");
        if (isInitialized.getAndSet(true)) {
            return;
        }
        bridge = bridge2;
        Napier.INSTANCE.base(new CrashlyticsAntilog(bridge2));
        Aead.INSTANCE.init(application);
        DahlSettings.INSTANCE.init(application);
        INSTANCE.getBridge().getFeatureManager().initialize();
        Tracker.init(trackerKey, application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DahlInitializer.kt */
    static final class CrashlyticsAntilog extends Antilog {
        private final ITelegramBridge bridge;

        /* JADX INFO: compiled from: DahlInitializer.kt */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LogLevel.values().length];
                try {
                    iArr[LogLevel.ERROR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LogLevel.WARNING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LogLevel.DEBUG.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public CrashlyticsAntilog(ITelegramBridge bridge) {
            Intrinsics.checkNotNullParameter(bridge, "bridge");
            this.bridge = bridge;
        }

        @Override // io.github.aakira.napier.Antilog
        public boolean isEnable(LogLevel priority, String str) {
            Intrinsics.checkNotNullParameter(priority, "priority");
            return priority == LogLevel.ERROR;
        }

        @Override // io.github.aakira.napier.Antilog
        protected void performLog(LogLevel priority, String str, Throwable th, final String str2) {
            Intrinsics.checkNotNullParameter(priority, "priority");
            int i = WhenMappings.$EnumSwitchMapping$0[priority.ordinal()];
            if (i == 1) {
                if (th != null) {
                    FirebaseCrashlyticsKt.recordException(FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE), th, new Function1() { // from class: ru.dahl.messenger.DahlInitializer$CrashlyticsAntilog$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DahlInitializer.CrashlyticsAntilog.performLog$lambda$0(str2, (KeyValueBuilder) obj);
                        }
                    });
                } else if (str2 != null && !StringsKt.isBlank(str2)) {
                    FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).log(str2);
                }
                if (str2 != null) {
                    this.bridge.logError(str2, th);
                    return;
                }
                return;
            }
            if (i == 2) {
                if (str2 != null) {
                    this.bridge.logWarn(str2);
                }
            } else if (i == 3 && str2 != null) {
                this.bridge.logDebug(str2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit performLog$lambda$0(String str, KeyValueBuilder recordException) {
            Intrinsics.checkNotNullParameter(recordException, "$this$recordException");
            if (str != null && !StringsKt.isBlank(str)) {
                recordException.key("message", str);
            }
            return Unit.INSTANCE;
        }
    }
}
