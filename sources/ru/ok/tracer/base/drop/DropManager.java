package ru.ok.tracer.base.drop;

import android.util.Log;
import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.PlatformRandomKt;
import org.json.JSONArray;
import org.json.JSONException;
import ru.ok.tracer.base.io.FileUtils;

/* JADX INFO: compiled from: DropManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DropManager {
    public static final Companion Companion = new Companion(null);
    private final File dir;
    private final File file;
    private final Object lock;
    private volatile State state;
    private final File takenFile;
    private final File tmpFile;

    public DropManager(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            throw new IllegalStateException(("File " + file + " not in directory").toString());
        }
        this.dir = parentFile;
        this.tmpFile = FilesKt.resolve(parentFile, file.getName() + ".tmp");
        this.takenFile = FilesKt.resolve(parentFile, file.getName() + ".taken");
        this.state = State.None.INSTANCE;
        this.lock = new Object();
    }

    public final void drop(String event, String reason, int i) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(reason, "reason");
        drop(CollectionsKt.listOf(new DropRecord(event, reason, i)));
    }

    public final void drop(Collection records) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(records, "records");
        if (records.isEmpty()) {
            return;
        }
        synchronized (this.lock) {
            State state = this.state;
            if ((state instanceof State.Taken) && records == ((State.Taken) state).getRecords()) {
                this.dir.mkdirs();
                this.takenFile.renameTo(this.file);
                this.state = new State.Loaded((List) records);
                return;
            }
            State state2 = this.state;
            if (state2 instanceof State.None) {
                listEmptyList = load();
            } else if (state2 instanceof State.Loaded) {
                listEmptyList = ((State.Loaded) state2).getRecords();
            } else {
                if (!(state2 instanceof State.Taken)) {
                    throw new NoWhenBranchMatchedException();
                }
                listEmptyList = CollectionsKt.emptyList();
            }
            List listMerge$tracer_base_release$default = Companion.merge$tracer_base_release$default(Companion, listEmptyList, records, 0, 4, null);
            save(listMerge$tracer_base_release$default);
            this.state = new State.Loaded(listMerge$tracer_base_release$default);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Collection take() {
        List records;
        State state = this.state;
        if ((state instanceof State.Loaded) && ((State.Loaded) state).getRecords().isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (state instanceof State.Taken) {
            return CollectionsKt.emptyList();
        }
        synchronized (this.lock) {
            try {
                State state2 = this.state;
                if (state2 instanceof State.None) {
                    records = load();
                } else {
                    if (!(state2 instanceof State.Loaded)) {
                        if (!(state2 instanceof State.Taken)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return CollectionsKt.emptyList();
                    }
                    records = ((State.Loaded) state2).getRecords();
                }
                if (!records.isEmpty()) {
                    this.file.renameTo(this.takenFile);
                    this.state = new State.Taken(records);
                } else {
                    this.state = new State.Loaded(CollectionsKt.emptyList());
                }
                return records;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final List load() {
        if (!this.file.exists()) {
            return CollectionsKt.emptyList();
        }
        try {
            return DropRecordSerializer.INSTANCE.fromJsonArray$tracer_base_release(new JSONArray(FilesKt.readText$default(this.file, null, 1, null)));
        } catch (IOException e) {
            Log.e("Tracer", "Couldn't read " + this.file, e);
            return CollectionsKt.emptyList();
        } catch (JSONException e2) {
            Log.e("Tracer", "Couldn't read " + this.file, e2);
            try {
                FileUtils.deleteChecked(this.file);
            } catch (IOException unused) {
                Log.e("Tracer", "Couldn't delete " + this.file);
            }
            return CollectionsKt.emptyList();
        }
    }

    private final void save(List list) {
        String string = DropRecordSerializer.INSTANCE.toJsonArray(list).toString();
        Intrinsics.checkNotNullExpressionValue(string, "json.toString()");
        try {
            FileUtils.mkdirsChecked(this.dir);
            FilesKt.writeText$default(this.tmpFile, string, null, 2, null);
            FileUtils.renameToChecked(this.tmpFile, this.file);
        } catch (IOException e) {
            Log.e("Tracer", "Couldn't write " + this.file, e);
            try {
                FileUtils.deleteChecked(this.file);
            } catch (IOException unused) {
                Log.e("Tracer", "Couldn't delete " + this.file);
            }
        }
    }

    /* JADX INFO: compiled from: DropManager.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ List merge$tracer_base_release$default(Companion companion, List list, Collection collection, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = 15;
            }
            return companion.merge$tracer_base_release(list, collection, i);
        }

        public final List merge$tracer_base_release(List sortedRecords, Collection withRecords, int i) {
            Intrinsics.checkNotNullParameter(sortedRecords, "sortedRecords");
            Intrinsics.checkNotNullParameter(withRecords, "withRecords");
            if (i <= 0) {
                throw new IllegalStateException("maxRecordsCount <= 0");
            }
            if (sortedRecords.isEmpty()) {
                return CollectionsKt.sortedWith(withRecords, DropRecordComparator.INSTANCE);
            }
            if (withRecords.isEmpty()) {
                return sortedRecords;
            }
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            listCreateListBuilder.addAll(sortedRecords);
            Iterator it = withRecords.iterator();
            while (it.hasNext()) {
                DropManager.Companion.mergeInto(listCreateListBuilder, (DropRecord) it.next());
            }
            if (listCreateListBuilder.size() > i) {
                Random randomAsJavaRandom = PlatformRandomKt.asJavaRandom(kotlin.random.Random.Default);
                int count$tracer_base_release = 0;
                while (listCreateListBuilder.size() > i - 1) {
                    count$tracer_base_release += ((DropRecord) listCreateListBuilder.remove(randomAsJavaRandom.nextInt(listCreateListBuilder.size()))).getCount$tracer_base_release();
                }
                DropManager.Companion.mergeInto(listCreateListBuilder, new DropRecord(CellularNetworkTypeExtractor.UNKNOWN_NETWORK_TYPE_VALUE, "max_size_exceeded", count$tracer_base_release));
            }
            return CollectionsKt.build(listCreateListBuilder);
        }

        private final void mergeInto(List list, DropRecord dropRecord) {
            int iBinarySearch$default = CollectionsKt.binarySearch$default(list, dropRecord, DropRecordComparator.INSTANCE, 0, 0, 12, null);
            if (iBinarySearch$default >= 0) {
                list.set(iBinarySearch$default, ((DropRecord) list.get(iBinarySearch$default)).copyIncrementCount$tracer_base_release(dropRecord.getCount$tracer_base_release()));
            } else {
                list.add((-iBinarySearch$default) - 1, dropRecord);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int compareRecord(DropRecord dropRecord, String str, String str2) {
            int iCompareTo = dropRecord.getEvent$tracer_base_release().compareTo(str);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = dropRecord.getReason$tracer_base_release().compareTo(str2);
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: DropManager.kt */
    private static final class DropRecordComparator implements Comparator {
        public static final DropRecordComparator INSTANCE = new DropRecordComparator();

        private DropRecordComparator() {
        }

        @Override // java.util.Comparator
        public int compare(DropRecord record, DropRecord withRecord) {
            Intrinsics.checkNotNullParameter(record, "record");
            Intrinsics.checkNotNullParameter(withRecord, "withRecord");
            return DropManager.Companion.compareRecord(record, withRecord.getEvent$tracer_base_release(), withRecord.getReason$tracer_base_release());
        }
    }

    /* JADX INFO: compiled from: DropManager.kt */
    private static abstract class State {
        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: DropManager.kt */
        public static final class None extends State {
            public static final None INSTANCE = new None();

            private None() {
                super(null);
            }
        }

        private State() {
        }

        /* JADX INFO: compiled from: DropManager.kt */
        public static final class Loaded extends State {
            private final List records;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loaded(List records) {
                super(null);
                Intrinsics.checkNotNullParameter(records, "records");
                this.records = records;
            }

            public final List getRecords() {
                return this.records;
            }
        }

        /* JADX INFO: compiled from: DropManager.kt */
        public static final class Taken extends State {
            private final WeakReference weakRecords;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Taken(List records) {
                super(null);
                Intrinsics.checkNotNullParameter(records, "records");
                this.weakRecords = new WeakReference(records);
            }

            public final List getRecords() {
                return (List) this.weakRecords.get();
            }
        }
    }
}
