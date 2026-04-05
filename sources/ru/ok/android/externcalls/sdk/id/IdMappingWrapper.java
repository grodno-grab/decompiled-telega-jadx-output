package ru.ok.android.externcalls.sdk.id;

import android.content.Context;
import android.text.TextUtils;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public class IdMappingWrapper {
    private static final long ANONYM_INVALIDATE_INTERVAL_MS = TimeUnit.HOURS.toMillis(4);
    private static volatile IdMappingWrapper DEFAULT = null;
    private final Context appContext;
    private final RTCLog log;
    private boolean changed = false;
    private boolean wasRead = false;
    private final LinkedHashMap externalToInternal = new LinkedHashMap();
    private final LinkedHashMap internalToExternal = new LinkedHashMap();
    private final LinkedHashMap externalAnonymToCacheSaveTimestamp = new LinkedHashMap();

    public static IdMappingWrapper get(Context context, RTCLog rTCLog) {
        if (DEFAULT == null) {
            synchronized (IdMappingWrapper.class) {
                try {
                    if (DEFAULT == null) {
                        DEFAULT = new IdMappingWrapper(context.getApplicationContext(), rTCLog);
                    }
                } finally {
                }
            }
        }
        return DEFAULT;
    }

    private IdMappingWrapper(Context context, RTCLog rTCLog) {
        this.log = rTCLog;
        this.appContext = context;
        scheduleReadCacheFromDisk();
    }

    public void scheduleReadCacheFromDisk() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: ru.ok.android.externcalls.sdk.id.IdMappingWrapper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.readCacheFromDisk();
            }
        });
    }

    public void scheduleWriteCacheToDisk() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: ru.ok.android.externcalls.sdk.id.IdMappingWrapper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.writeCacheToDisk();
            }
        });
    }

    public synchronized void readCacheFromDisk() {
        try {
            read();
        } catch (IOException e) {
            this.log.reportException("IdMappingWrapper", "read failed", e);
        }
        this.wasRead = true;
    }

    private synchronized void read() {
        boolean z = true;
        File file = getFile(true);
        if (file == null) {
            return;
        }
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (TextUtils.isEmpty(line)) {
                    break;
                }
                int iIndexOf = line.indexOf(9);
                if (iIndexOf != -1) {
                    String strSubstring = line.substring(0, iIndexOf);
                    String strSubstring2 = line.substring(iIndexOf + 1);
                    try {
                        ParticipantId participantIdFromStringValue = ParticipantId.fromStringValue(strSubstring);
                        CallParticipant.ParticipantId participantIdFromStringValue2 = CallParticipant.ParticipantId.fromStringValue(strSubstring2);
                        this.externalToInternal.put(participantIdFromStringValue, participantIdFromStringValue2);
                        this.internalToExternal.put(participantIdFromStringValue2, participantIdFromStringValue);
                        z = false;
                    } catch (NumberFormatException unused) {
                        this.log.log("IdMappingWrapper", "malformed internal id " + strSubstring + " : " + strSubstring2);
                    }
                }
            } finally {
            }
        }
        if (z) {
            this.log.log("IdMappingWrapper", "empty mapping");
        }
        bufferedReader.close();
    }

    private File getFile(boolean z) {
        File file = new File(this.appContext.getCacheDir(), "external_calls");
        file.mkdirs();
        File file2 = new File(file, "ids");
        if (file2.createNewFile()) {
            this.log.log("IdMappingWrapper", "getFile: empty file");
            if (!z) {
                return null;
            }
        }
        return file2;
    }

    private synchronized void write() {
        if (this.changed) {
            File file = getFile(false);
            if (file == null) {
                return;
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            try {
                for (ParticipantId participantId : getMappingKeysForWritingToDisk()) {
                    CallParticipant.ParticipantId participantId2 = (CallParticipant.ParticipantId) this.externalToInternal.get(participantId);
                    if (participantId2 != null) {
                        bufferedWriter.write(participantId.toStringValue());
                        bufferedWriter.write(9);
                        bufferedWriter.write(participantId2.toStringValue());
                        bufferedWriter.write(10);
                    }
                }
                bufferedWriter.close();
            } finally {
            }
        }
    }

    private synchronized List getMappingKeysForWritingToDisk() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(this.externalToInternal.keySet());
            ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
            while (listIterator.hasPrevious() && arrayList.size() < 2000) {
                ParticipantId participantId = (ParticipantId) listIterator.previous();
                if (!participantId.isAnon) {
                    arrayList.add(participantId);
                }
            }
            Collections.reverse(arrayList);
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized CallParticipant.ParticipantId getByExternal(ParticipantId participantId) {
        if (!this.wasRead) {
            return null;
        }
        ensureMappingNotOutdated(participantId);
        return (CallParticipant.ParticipantId) this.externalToInternal.get(participantId);
    }

    public synchronized ParticipantId getByInternal(CallParticipant.ParticipantId participantId) {
        if (!this.wasRead) {
            return null;
        }
        ensureMappingNotOutdated(participantId);
        return (ParticipantId) this.internalToExternal.get(participantId);
    }

    public synchronized void addMapping(ParticipantId participantId, CallParticipant.ParticipantId participantId2) {
        try {
            if (this.internalToExternal.get(participantId2) == null) {
                this.changed = true;
            }
            this.internalToExternal.put(participantId2, participantId);
            this.externalToInternal.put(participantId, participantId2);
            if (participantId != null && participantId.isAnon) {
                this.externalAnonymToCacheSaveTimestamp.put(participantId, Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void writeCacheToDisk() {
        if (this.changed) {
            try {
                write();
                this.changed = false;
            } catch (IOException e) {
                this.log.logException("IdMappingWrapper", "failed to commit", e);
            }
        }
    }

    public synchronized void clear() {
        this.externalToInternal.clear();
        this.externalAnonymToCacheSaveTimestamp.clear();
        this.internalToExternal.clear();
        this.changed = true;
        scheduleWriteCacheToDisk();
    }

    private synchronized void ensureMappingNotOutdated(CallParticipant.ParticipantId participantId) {
        ensureMappingNotOutdated((ParticipantId) this.internalToExternal.get(participantId));
    }

    private synchronized void ensureMappingNotOutdated(ParticipantId participantId) {
        if (participantId != null) {
            if (isParticipantIdOutdated(participantId)) {
                removeIdMapping(participantId);
            }
        }
    }

    private synchronized void removeIdMapping(ParticipantId participantId) {
        CallParticipant.ParticipantId participantId2 = (CallParticipant.ParticipantId) this.externalToInternal.get(participantId);
        this.externalToInternal.remove(participantId);
        this.externalAnonymToCacheSaveTimestamp.remove(participantId);
        this.internalToExternal.remove(participantId2);
    }

    private synchronized boolean isParticipantIdOutdated(ParticipantId participantId) {
        if (!participantId.isAnon) {
            return false;
        }
        Long l = (Long) this.externalAnonymToCacheSaveTimestamp.get(participantId);
        if (l == null) {
            return false;
        }
        return System.currentTimeMillis() - l.longValue() > ANONYM_INVALIDATE_INTERVAL_MS;
    }
}
