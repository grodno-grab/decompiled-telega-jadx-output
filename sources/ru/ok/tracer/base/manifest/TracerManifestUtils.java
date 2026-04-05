package ru.ok.tracer.base.manifest;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.manifest.TracerManifest;

/* JADX INFO: compiled from: TracerManifestUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class TracerManifestUtils {
    private static volatile List tracerManifests;

    private static final List findTracerManifests() {
        List list = tracerManifests;
        if (list != null) {
            return list;
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        Iterator it = ServiceLoader.load(TracerManifest.class, TracerManifest.class.getClassLoader()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "load(S::class.java, S::c…a.classLoader).iterator()");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "i.next()");
            listCreateListBuilder.add(next);
        }
        tracerManifests = listCreateListBuilder;
        return CollectionsKt.build(listCreateListBuilder);
    }

    public static final TracerManifest findTracerManifest(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        List listFindTracerManifests = findTracerManifests();
        if (listFindTracerManifests.size() > 1) {
            throw new IllegalStateException(("More then one manifest found: " + CollectionsKt.joinToString$default(listFindTracerManifests, null, null, null, 0, null, new Function1() { // from class: ru.ok.tracer.base.manifest.TracerManifestUtils$findTracerManifest$1$1
                public final CharSequence invoke(TracerManifest it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    String name = it.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "it.javaClass.name");
                    return name;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(obj);
                    return invoke((TracerManifest) null);
                }
            }, 31, null)).toString());
        }
        if (listFindTracerManifests.size() != 1) {
            return null;
        }
        WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(listFindTracerManifests.get(0));
        throw null;
    }
}
