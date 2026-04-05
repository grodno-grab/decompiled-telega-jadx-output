package com.google.android.gms.identitycredentials;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-identity-credentials@@16.0.0-alpha08 */
/* JADX INFO: loaded from: classes.dex */
public interface IdentityCredentialClient {
    Task createCredential(CreateCredentialRequest createCredentialRequest);

    Task getCredential(GetCredentialRequest getCredentialRequest);

    Task signalCredentialState(SignalCredentialStateRequest signalCredentialStateRequest);
}
