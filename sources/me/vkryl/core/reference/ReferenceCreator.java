package me.vkryl.core.reference;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public interface ReferenceCreator {
    default Reference newReference(Object obj) {
        return new WeakReference(obj);
    }
}
