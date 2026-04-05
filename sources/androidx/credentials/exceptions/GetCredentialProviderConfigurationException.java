package androidx.credentials.exceptions;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GetCredentialProviderConfigurationException.kt */
/* JADX INFO: loaded from: classes.dex */
public final class GetCredentialProviderConfigurationException extends GetCredentialException {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: GetCredentialProviderConfigurationException.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public GetCredentialProviderConfigurationException(CharSequence charSequence) {
        super("androidx.credentials.TYPE_GET_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", charSequence);
    }
}
