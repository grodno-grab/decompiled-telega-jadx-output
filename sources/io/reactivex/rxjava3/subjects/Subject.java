package io.reactivex.rxjava3.subjects;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Observer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Subject extends Observable implements Observer {
    public final Subject toSerialized() {
        return this instanceof SerializedSubject ? this : new SerializedSubject(this);
    }
}
