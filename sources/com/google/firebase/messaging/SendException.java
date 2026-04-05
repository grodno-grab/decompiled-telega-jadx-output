package com.google.firebase.messaging;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@22.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class SendException extends Exception {
    private final int errorCode;

    SendException(String str) {
        super(str);
        this.errorCode = parseErrorCode(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int parseErrorCode(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            java.util.Locale r1 = java.util.Locale.US
            java.lang.String r7 = r7.toLowerCase(r1)
            int r1 = r7.hashCode()
            r2 = 3
            r3 = 4
            r4 = 2
            r5 = 1
            switch(r1) {
                case -1743242157: goto L42;
                case -1290953729: goto L37;
                case -920906446: goto L2c;
                case -617027085: goto L21;
                case -95047692: goto L16;
                default: goto L15;
            }
        L15:
            goto L4d
        L16:
            java.lang.String r1 = "missing_to"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L4d
            r7 = r5
            goto L4e
        L21:
            java.lang.String r1 = "messagetoobig"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L4d
            r7 = r4
            goto L4e
        L2c:
            java.lang.String r1 = "invalid_parameters"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L4d
            r7 = r0
            goto L4e
        L37:
            java.lang.String r1 = "toomanymessages"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L4d
            r7 = r3
            goto L4e
        L42:
            java.lang.String r1 = "service_not_available"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L4d
            r7 = r2
            goto L4e
        L4d:
            r7 = -1
        L4e:
            if (r7 == 0) goto L5c
            if (r7 == r5) goto L5c
            if (r7 == r4) goto L5b
            if (r7 == r2) goto L5a
            if (r7 == r3) goto L59
            return r0
        L59:
            return r3
        L5a:
            return r2
        L5b:
            return r4
        L5c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.SendException.parseErrorCode(java.lang.String):int");
    }
}
