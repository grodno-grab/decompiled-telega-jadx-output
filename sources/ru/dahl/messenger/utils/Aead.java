package ru.dahl.messenger.utils;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.crypto.tink.KeyTemplates;
import com.google.crypto.tink.RegistryConfiguration;
import com.google.crypto.tink.aead.AeadConfig;
import com.google.crypto.tink.integration.android.AndroidKeysetManager;
import io.github.aakira.napier.Napier;
import java.security.KeyStore;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Aead.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Aead {
    public static final Aead INSTANCE = new Aead();
    private static final String KEYSET_NAME = "master_keyset";
    private static final String KEYSTORE_PROVIDER = "AndroidKeyStore";
    private static final String MASTER_KEY_URI = "android-keystore://master_key";
    private static final String PREFERENCE_FILE = "master_key_preference";
    private static com.google.crypto.tink.Aead aead;

    private Aead() {
    }

    public final void init(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        try {
            createPrefs(application);
        } catch (Exception e) {
            Napier napier = Napier.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Napier.e$default(napier, message, e, null, 4, null);
            deleteSharedPreferences(application);
            deleteMasterKey();
            createPrefs(application);
        }
    }

    private final void createPrefs(Application application) {
        AeadConfig.register();
        aead = (com.google.crypto.tink.Aead) new AndroidKeysetManager.Builder().withSharedPref(application, KEYSET_NAME, PREFERENCE_FILE).withKeyTemplate(KeyTemplates.get("AES256_GCM")).withMasterKeyUri(MASTER_KEY_URI).build().getKeysetHandle().getPrimitive(RegistryConfiguration.get(), com.google.crypto.tink.Aead.class);
    }

    public final byte[] encrypt(byte[] plainText) {
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        try {
            com.google.crypto.tink.Aead aead2 = aead;
            if (aead2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aead");
                aead2 = null;
            }
            byte[] bArrEncrypt = aead2.encrypt(plainText, null);
            Intrinsics.checkNotNullExpressionValue(bArrEncrypt, "encrypt(...)");
            return bArrEncrypt;
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "Encryption error!", e, null, 4, null);
            return new byte[0];
        }
    }

    public final byte[] decrypt(byte[] ciphertext) {
        Intrinsics.checkNotNullParameter(ciphertext, "ciphertext");
        try {
            com.google.crypto.tink.Aead aead2 = aead;
            if (aead2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aead");
                aead2 = null;
            }
            byte[] bArrDecrypt = aead2.decrypt(ciphertext, null);
            Intrinsics.checkNotNullExpressionValue(bArrDecrypt, "decrypt(...)");
            return bArrDecrypt;
        } catch (Exception e) {
            Napier.e$default(Napier.INSTANCE, "Decryption error!", e, null, 4, null);
            return new byte[0];
        }
    }

    private final void deleteSharedPreferences(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(PREFERENCE_FILE, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.apply();
            context.deleteSharedPreferences(PREFERENCE_FILE);
        } catch (Exception e) {
            Napier napier = Napier.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Napier.e$default(napier, message, e, null, 4, null);
        }
    }

    private final void deleteMasterKey() {
        try {
            KeyStore keyStore = KeyStore.getInstance(KEYSTORE_PROVIDER);
            keyStore.load(null);
            keyStore.deleteEntry(KEYSET_NAME);
        } catch (Exception e) {
            Napier napier = Napier.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Napier.e$default(napier, message, e, null, 4, null);
        }
    }
}
