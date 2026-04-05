package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
public interface Predicate<T> {
    boolean test(T t);

    default Predicate<T> or(final Predicate<? super T> predicate) {
        return new Predicate<T>() { // from class: org.webrtc.tg.Predicate.1
            @Override // org.webrtc.tg.Predicate
            public boolean test(T t) {
                return Predicate.this.test(t) || predicate.test(t);
            }
        };
    }

    default Predicate<T> and(final Predicate<? super T> predicate) {
        return new Predicate<T>() { // from class: org.webrtc.tg.Predicate.2
            @Override // org.webrtc.tg.Predicate
            public boolean test(T t) {
                return Predicate.this.test(t) && predicate.test(t);
            }
        };
    }

    default Predicate<T> negate() {
        return new Predicate<T>() { // from class: org.webrtc.tg.Predicate.3
            @Override // org.webrtc.tg.Predicate
            public boolean test(T t) {
                return !Predicate.this.test(t);
            }
        };
    }
}
