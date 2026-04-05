package com.google.crypto.tink.internal;

import com.google.crypto.tink.Parameters;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class MutableParametersRegistry {
    private static final MutableParametersRegistry globalInstance = new MutableParametersRegistry();
    private final Map parametersMap = new HashMap();

    MutableParametersRegistry() {
    }

    public static MutableParametersRegistry globalInstance() {
        return globalInstance;
    }

    public synchronized void put(String str, Parameters parameters) {
        try {
            if (this.parametersMap.containsKey(str)) {
                if (((Parameters) this.parametersMap.get(str)).equals(parameters)) {
                    return;
                }
                throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + this.parametersMap.get(str) + "), cannot insert " + parameters);
            }
            this.parametersMap.put(str, parameters);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Parameters get(String str) {
        if (this.parametersMap.containsKey(str)) {
        } else {
            throw new GeneralSecurityException("Name " + str + " does not exist");
        }
        return (Parameters) this.parametersMap.get(str);
    }

    public synchronized void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put((String) entry.getKey(), (Parameters) entry.getValue());
        }
    }
}
