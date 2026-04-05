package com.google.android.gms.identitycredentials;

import android.content.Context;
import com.google.android.gms.identitycredentials.internal.InternalIdentityCredentialClient;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-identity-credentials@@16.0.0-alpha08 */
/* JADX INFO: loaded from: classes.dex */
public abstract class IdentityCredentialManager {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: com.google.android.gms:play-services-identity-credentials@@16.0.0-alpha08 */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final IdentityCredentialClient getClient(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new InternalIdentityCredentialClient(context);
        }
    }
}
