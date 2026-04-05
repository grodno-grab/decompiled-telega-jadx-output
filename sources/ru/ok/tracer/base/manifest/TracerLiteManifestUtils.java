package ru.ok.tracer.base.manifest;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.manifest.TracerLiteManifest;

/* JADX INFO: compiled from: TracerLiteManifestUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class TracerLiteManifestUtils {
    private static volatile Set tracerLiteManifests;

    public static final Set findTracerLiteManifests() {
        Set set = tracerLiteManifests;
        if (set != null) {
            return set;
        }
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        Iterator it = ServiceLoader.load(TracerLiteManifest.class, TracerLiteManifest.class.getClassLoader()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "load(S::class.java, S::c…a.classLoader).iterator()");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "i.next()");
            setCreateSetBuilder.add(next);
        }
        tracerLiteManifests = setCreateSetBuilder;
        return SetsKt.build(setCreateSetBuilder);
    }

    public static final TracerLiteManifest requireTracerLiteManifest(String libraryPackageName) {
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        Set setFindTracerLiteManifests = findTracerLiteManifests();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setFindTracerLiteManifests) {
            if (Intrinsics.areEqual(((TracerLiteManifest) obj).namespace(), libraryPackageName)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() > 1) {
            throw new IllegalStateException(("More then one manifest found for " + libraryPackageName + ": " + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: ru.ok.tracer.base.manifest.TracerLiteManifestUtils$requireTracerLiteManifest$1$1
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(TracerLiteManifest it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    String name = it.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "it.javaClass.name");
                    return name;
                }
            }, 31, null)).toString());
        }
        if (arrayList.size() == 1) {
            return (TracerLiteManifest) arrayList.get(0);
        }
        try {
            String str = libraryPackageName + ".TracerLibraryManifest";
            Object objNewInstance = Class.forName(str).newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type ru.ok.tracer.manifest.TracerLiteManifest");
            TracerLiteManifest tracerLiteManifest = (TracerLiteManifest) objNewInstance;
            if (Intrinsics.areEqual(tracerLiteManifest.namespace(), libraryPackageName)) {
                return tracerLiteManifest;
            }
            throw new IllegalStateException(("Unexpected " + str + ".namespace()").toString());
        } catch (Throwable th) {
            NoSuchElementException noSuchElementException = new NoSuchElementException("No manifest found for " + libraryPackageName);
            noSuchElementException.initCause(th);
            throw noSuchElementException;
        }
    }
}
