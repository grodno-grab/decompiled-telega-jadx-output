package at.favre.lib.hkdf;

import at.favre.lib.hkdf.HkdfMacFactory;
import java.nio.ByteBuffer;
import javax.crypto.Mac;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes.dex */
public final class HKDF {
    private static HKDF hkdfHmacSha256;
    private final HkdfMacFactory macFactory;

    private HKDF(HkdfMacFactory hkdfMacFactory) {
        this.macFactory = hkdfMacFactory;
    }

    public static HKDF fromHmacSha256() {
        if (hkdfHmacSha256 == null) {
            hkdfHmacSha256 = from(HkdfMacFactory.Default.hmacSha256());
        }
        return hkdfHmacSha256;
    }

    public static HKDF from(HkdfMacFactory hkdfMacFactory) {
        return new HKDF(hkdfMacFactory);
    }

    public byte[] extract(byte[] bArr, byte[] bArr2) {
        return extract(this.macFactory.createSecretKey(bArr), bArr2);
    }

    public byte[] extract(SecretKey secretKey, byte[] bArr) {
        return new Extractor(this.macFactory).execute(secretKey, bArr);
    }

    public byte[] expand(byte[] bArr, byte[] bArr2, int i) {
        return expand(this.macFactory.createSecretKey(bArr), bArr2, i);
    }

    public byte[] expand(SecretKey secretKey, byte[] bArr, int i) {
        return new Expander(this.macFactory).execute(secretKey, bArr, i);
    }

    static final class Extractor {
        private final HkdfMacFactory macFactory;

        Extractor(HkdfMacFactory hkdfMacFactory) {
            this.macFactory = hkdfMacFactory;
        }

        byte[] execute(SecretKey secretKey, byte[] bArr) {
            if (secretKey == null) {
                HkdfMacFactory hkdfMacFactory = this.macFactory;
                secretKey = hkdfMacFactory.createSecretKey(new byte[hkdfMacFactory.getMacLengthBytes()]);
            }
            if (bArr == null || bArr.length <= 0) {
                throw new IllegalArgumentException("provided inputKeyingMaterial must be at least of size 1 and not null");
            }
            return this.macFactory.createInstance(secretKey).doFinal(bArr);
        }
    }

    static final class Expander {
        private final HkdfMacFactory macFactory;

        Expander(HkdfMacFactory hkdfMacFactory) {
            this.macFactory = hkdfMacFactory;
        }

        byte[] execute(SecretKey secretKey, byte[] bArr, int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("out length bytes must be at least 1");
            }
            if (secretKey == null) {
                throw new IllegalArgumentException("provided pseudoRandomKey must not be null");
            }
            Mac macCreateInstance = this.macFactory.createInstance(secretKey);
            if (bArr == null) {
                bArr = new byte[0];
            }
            byte[] bArrDoFinal = new byte[0];
            int iCeil = (int) Math.ceil(((double) i) / ((double) macCreateInstance.getMacLength()));
            if (iCeil > 255) {
                throw new IllegalArgumentException("out length must be maximal 255 * hash-length; requested: " + i + " bytes");
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
            int i2 = 0;
            while (i2 < iCeil) {
                macCreateInstance.update(bArrDoFinal);
                macCreateInstance.update(bArr);
                i2++;
                macCreateInstance.update((byte) i2);
                bArrDoFinal = macCreateInstance.doFinal();
                int iMin = Math.min(i, bArrDoFinal.length);
                byteBufferAllocate.put(bArrDoFinal, 0, iMin);
                i -= iMin;
            }
            return byteBufferAllocate.array();
        }
    }
}
