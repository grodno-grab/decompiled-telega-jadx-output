package ru.dahl.messenger.data.auth;

import android.util.Base64;
import j$.time.Clock;
import j$.time.Instant;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.Aead;
import ru.dahl.messenger.utils.Utils;

/* JADX INFO: compiled from: TokenHolder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TokenHolder {
    public static final TokenHolder INSTANCE = new TokenHolder();
    private static final String KEY_ACCESS_TOKEN = "access_token";
    private static final String KEY_ACCESS_TOKEN_EXPIRATION = "access_token_expiration";
    private static final String KEY_REFRESH_TOKEN = "refresh_token";
    private static DahlSessionListener sessionListener;

    private TokenHolder() {
    }

    public final String getAccessToken(long j) {
        return DahlSettings.INSTANCE.getString("access_token_" + j, "");
    }

    public final void setAccessToken(long j, String token, Instant instant) {
        Intrinsics.checkNotNullParameter(token, "token");
        DahlSettings dahlSettings = DahlSettings.INSTANCE;
        dahlSettings.putString("access_token_" + j, token);
        if (instant != null) {
            dahlSettings.putLong("access_token_expiration_" + j, instant.toEpochMilli());
            return;
        }
        dahlSettings.remove("access_token_expiration_" + j);
    }

    public final String getRefreshToken(long j) {
        String string = DahlSettings.INSTANCE.getString("refresh_token_" + j, "");
        if (StringsKt.isBlank(string)) {
            return "";
        }
        Aead aead = Aead.INSTANCE;
        byte[] bArrDecode = Base64.decode(string, 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return new String(aead.decrypt(bArrDecode), Charsets.UTF_8);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void putToken(long r5, ru.dahl.messenger.data.entity.AuthToken r7) {
        /*
            r4 = this;
            java.lang.String r0 = "token"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = r7.getAccessToken()
            if (r0 != 0) goto Ld
            java.lang.String r0 = ""
        Ld:
            j$.time.Instant r1 = r7.getExpiresAt()
            r4.setAccessToken(r5, r0, r1)
            ru.dahl.messenger.utils.Aead r0 = ru.dahl.messenger.utils.Aead.INSTANCE
            java.lang.String r7 = r7.getRefreshToken()
            r1 = 0
            if (r7 == 0) goto L2a
            java.nio.charset.Charset r2 = kotlin.text.Charsets.UTF_8
            byte[] r7 = r7.getBytes(r2)
            java.lang.String r2 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r2)
            if (r7 != 0) goto L2c
        L2a:
            byte[] r7 = new byte[r1]
        L2c:
            byte[] r7 = r0.encrypt(r7)
            ru.dahl.messenger.settings.DahlSettings r0 = ru.dahl.messenger.settings.DahlSettings.INSTANCE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "refresh_token_"
            r2.append(r3)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            java.lang.String r6 = android.util.Base64.encodeToString(r7, r1)
            java.lang.String r7 = "encodeToString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            r0.putString(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.data.auth.TokenHolder.putToken(long, ru.dahl.messenger.data.entity.AuthToken):void");
    }

    public final void clear(long j) {
        DahlSettings dahlSettings = DahlSettings.INSTANCE;
        dahlSettings.remove("access_token_" + j);
        dahlSettings.remove("access_token_expiration_" + j);
    }

    public final void refresh(final long j) {
        clear(j);
        DahlSettings.INSTANCE.remove("refresh_token_" + j);
        Utils.INSTANCE.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.data.auth.TokenHolder$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TokenHolder.refresh$lambda$0(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refresh$lambda$0(long j) {
        DahlSessionListener dahlSessionListener = sessionListener;
        if (dahlSessionListener != null) {
            dahlSessionListener.sessionExpired(j);
        }
    }

    public final void setSessionListener(DahlSessionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        sessionListener = listener;
    }

    public final void removeSessionListener() {
        sessionListener = null;
    }

    public final boolean isTokenExpired(long j) {
        DahlSettings dahlSettings = DahlSettings.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("access_token_expiration_");
        sb.append(j);
        return dahlSettings.getLong(sb.toString(), 0L) < Clock.systemUTC().millis();
    }
}
