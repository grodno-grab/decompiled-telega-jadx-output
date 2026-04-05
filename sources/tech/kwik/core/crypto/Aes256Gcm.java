package tech.kwik.core.crypto;

import at.favre.lib.hkdf.HKDF;
import at.favre.lib.hkdf.HkdfMacFactory;
import tech.kwik.core.impl.Role;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class Aes256Gcm extends Aes128Gcm {
    @Override // tech.kwik.core.crypto.Aes128Gcm, tech.kwik.core.crypto.BaseAeadImpl
    protected short getHashLength() {
        return (short) 48;
    }

    @Override // tech.kwik.core.crypto.Aes128Gcm, tech.kwik.core.crypto.BaseAeadImpl
    protected short getKeyLength() {
        return (short) 32;
    }

    public Aes256Gcm(Version version, Role role, Logger logger) {
        super(version, role, logger);
    }

    @Override // tech.kwik.core.crypto.Aes128Gcm, tech.kwik.core.crypto.BaseAeadImpl
    protected HKDF getHKDF() {
        return HKDF.from(new HkdfMacFactory.Default("HmacSHA384", null));
    }
}
