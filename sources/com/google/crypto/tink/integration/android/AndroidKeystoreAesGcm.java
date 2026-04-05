package com.google.crypto.tink.integration.android;

import android.util.Log;
import com.google.crypto.tink.Aead;
import java.security.GeneralSecurityException;
import java.security.ProviderException;
import javax.crypto.BadPaddingException;

/* JADX INFO: loaded from: classes4.dex */
public final class AndroidKeystoreAesGcm implements Aead {
    private static final String TAG = "AndroidKeystoreAesGcm";
    private final Aead keystoreAead;

    public AndroidKeystoreAesGcm(String str) {
        this.keystoreAead = AndroidKeystore.getAead(str);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] encrypt(byte[] bArr, byte[] bArr2) {
        try {
            return this.keystoreAead.encrypt(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException e) {
            Log.w(TAG, "encountered a potentially transient KeyStore error, will wait and retry", e);
            sleepRandomAmount();
            return this.keystoreAead.encrypt(bArr, bArr2);
        }
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] decrypt(byte[] bArr, byte[] bArr2) throws BadPaddingException {
        try {
            return this.keystoreAead.decrypt(bArr, bArr2);
        } catch (GeneralSecurityException e) {
            e = e;
            Log.w(TAG, "encountered a potentially transient KeyStore error, will wait and retry", e);
            sleepRandomAmount();
            return this.keystoreAead.decrypt(bArr, bArr2);
        } catch (ProviderException e2) {
            e = e2;
            Log.w(TAG, "encountered a potentially transient KeyStore error, will wait and retry", e);
            sleepRandomAmount();
            return this.keystoreAead.decrypt(bArr, bArr2);
        } catch (BadPaddingException e3) {
            throw e3;
        }
    }

    private static void sleepRandomAmount() {
        try {
            Thread.sleep((int) (Math.random() * 100.0d));
        } catch (InterruptedException unused) {
        }
    }
}
