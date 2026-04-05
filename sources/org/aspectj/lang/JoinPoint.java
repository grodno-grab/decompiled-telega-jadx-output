package org.aspectj.lang;

/* JADX INFO: loaded from: classes4.dex */
public interface JoinPoint {

    public interface StaticPart {
        String toString();
    }

    Object getTarget();
}
