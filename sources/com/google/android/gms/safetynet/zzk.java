package com.google.android.gms.safetynet;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.internal.safetynet.zzaf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-safetynet@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class zzk extends Api.AbstractClientBuilder {
    zzk() {
    }

    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final /* bridge */ /* synthetic */ Api.Client buildClient(Context context, Looper looper, ClientSettings clientSettings, Object obj, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        return new zzaf(context, looper, clientSettings, connectionCallbacks, onConnectionFailedListener);
    }
}
