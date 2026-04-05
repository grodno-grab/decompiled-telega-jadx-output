package tech.kwik.core.crypto;

import tech.kwik.core.common.EncryptionLevel;

/* JADX INFO: loaded from: classes5.dex */
public class MissingKeysException extends Exception {
    private final Cause cause;
    private final EncryptionLevel encryptionLevel;

    public enum Cause {
        MissingKeys,
        DiscardedKeys
    }

    public MissingKeysException(EncryptionLevel encryptionLevel, boolean z) {
        super("Missing keys for encryption level " + encryptionLevel + (z ? " (keys discarded)" : " (keys not installed)"));
        this.encryptionLevel = encryptionLevel;
        this.cause = z ? Cause.DiscardedKeys : Cause.MissingKeys;
    }

    public Cause getMissingKeysCause() {
        return this.cause;
    }
}
