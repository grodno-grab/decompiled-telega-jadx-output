package ru.dahl.messenger.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: InputHeightController.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class InputState {
    public /* synthetic */ InputState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: InputHeightController.kt */
    public static abstract class Adaptive extends InputState {
        public /* synthetic */ Adaptive(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: InputHeightController.kt */
        public static final class ExpandedAdaptive extends Adaptive {
            public static final ExpandedAdaptive INSTANCE = new ExpandedAdaptive();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof ExpandedAdaptive);
            }

            public int hashCode() {
                return 2081462554;
            }

            public String toString() {
                return "ExpandedAdaptive";
            }

            private ExpandedAdaptive() {
                super(null);
            }
        }

        private Adaptive() {
            super(null);
        }

        /* JADX INFO: compiled from: InputHeightController.kt */
        public static final class CollapsedAdaptive extends Adaptive {
            public static final CollapsedAdaptive INSTANCE = new CollapsedAdaptive();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof CollapsedAdaptive);
            }

            public int hashCode() {
                return -1298652030;
            }

            public String toString() {
                return "CollapsedAdaptive";
            }

            private CollapsedAdaptive() {
                super(null);
            }
        }
    }

    private InputState() {
    }

    /* JADX INFO: compiled from: InputHeightController.kt */
    public static final class ExpandedByUser extends InputState {
        public static final ExpandedByUser INSTANCE = new ExpandedByUser();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ExpandedByUser);
        }

        public int hashCode() {
            return -1756854648;
        }

        public String toString() {
            return "ExpandedByUser";
        }

        private ExpandedByUser() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: InputHeightController.kt */
    public static final class CollapsedByUser extends InputState {
        public static final CollapsedByUser INSTANCE = new CollapsedByUser();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof CollapsedByUser);
        }

        public int hashCode() {
            return 1509297132;
        }

        public String toString() {
            return "CollapsedByUser";
        }

        private CollapsedByUser() {
            super(null);
        }
    }
}
