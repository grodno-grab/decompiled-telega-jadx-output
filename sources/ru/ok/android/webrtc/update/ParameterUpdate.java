package ru.ok.android.webrtc.update;

/* JADX INFO: loaded from: classes5.dex */
public interface ParameterUpdate {
    public static final Companion Companion = Companion.a;

    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        public final NewValue newValue(Object obj) {
            return new NewValue(obj);
        }

        public final NoUpdates noUpdates() {
            return new NoUpdates();
        }
    }

    public static final class NewValue implements ParameterUpdate {
        public final Object a;

        public NewValue(Object obj) {
            this.a = obj;
        }

        @Override // ru.ok.android.webrtc.update.ParameterUpdate
        public Object getValueOrNull() {
            return this.a;
        }

        @Override // ru.ok.android.webrtc.update.ParameterUpdate
        public boolean hasUpdate() {
            return true;
        }

        @Override // ru.ok.android.webrtc.update.ParameterUpdate
        public Object requireValue() {
            return this.a;
        }
    }

    public static final class NoUpdates implements ParameterUpdate {
        @Override // ru.ok.android.webrtc.update.ParameterUpdate
        public Object getValueOrNull() {
            return null;
        }

        @Override // ru.ok.android.webrtc.update.ParameterUpdate
        public boolean hasUpdate() {
            return false;
        }

        @Override // ru.ok.android.webrtc.update.ParameterUpdate
        public Object requireValue() {
            throw new RuntimeException("No update");
        }
    }

    Object getValueOrNull();

    boolean hasUpdate();

    Object requireValue();
}
