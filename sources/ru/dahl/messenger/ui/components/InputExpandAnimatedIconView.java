package ru.dahl.messenger.ui.components;

import android.content.Context;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.Components.RLottieDrawable;
import org.telegram.ui.Components.RLottieImageView;
import ru.dahl.messenger.ui.components.InputExpandAnimatedIconView;

/* JADX INFO: compiled from: InputExpandAnimatedIconView.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class InputExpandAnimatedIconView extends RLottieImageView {
    private TransitState animatingState;
    private State currentState;
    private final Map<TransitState, RLottieDrawable> stateMap;

    public InputExpandAnimatedIconView(Context context) {
        super(context);
        this.stateMap = new HashMap<TransitState, RLottieDrawable>() { // from class: ru.dahl.messenger.ui.components.InputExpandAnimatedIconView$stateMap$1
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof InputExpandAnimatedIconView.TransitState) {
                    return containsKey((InputExpandAnimatedIconView.TransitState) obj);
                }
                return false;
            }

            public /* bridge */ boolean containsKey(InputExpandAnimatedIconView.TransitState transitState) {
                return super.containsKey((Object) transitState);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof RLottieDrawable) {
                    return containsValue((RLottieDrawable) obj);
                }
                return false;
            }

            public /* bridge */ boolean containsValue(RLottieDrawable rLottieDrawable) {
                return super.containsValue((Object) rLottieDrawable);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<InputExpandAnimatedIconView.TransitState, RLottieDrawable>> entrySet() {
                return getEntries();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (obj instanceof InputExpandAnimatedIconView.TransitState) {
                    return get((InputExpandAnimatedIconView.TransitState) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ RLottieDrawable get(Object obj) {
                if (obj instanceof InputExpandAnimatedIconView.TransitState) {
                    return get((InputExpandAnimatedIconView.TransitState) obj);
                }
                return null;
            }

            public /* bridge */ Set<Map.Entry<InputExpandAnimatedIconView.TransitState, RLottieDrawable>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<InputExpandAnimatedIconView.TransitState> getKeys() {
                return super.keySet();
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                return !(obj instanceof InputExpandAnimatedIconView.TransitState) ? obj2 : getOrDefault((InputExpandAnimatedIconView.TransitState) obj, (RLottieDrawable) obj2);
            }

            public final /* bridge */ RLottieDrawable getOrDefault(Object obj, RLottieDrawable rLottieDrawable) {
                return !(obj instanceof InputExpandAnimatedIconView.TransitState) ? rLottieDrawable : getOrDefault((InputExpandAnimatedIconView.TransitState) obj, rLottieDrawable);
            }

            public /* bridge */ RLottieDrawable getOrDefault(InputExpandAnimatedIconView.TransitState transitState, RLottieDrawable rLottieDrawable) {
                return (RLottieDrawable) super.getOrDefault((Object) transitState, rLottieDrawable);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<RLottieDrawable> getValues() {
                return super.values();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<InputExpandAnimatedIconView.TransitState> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (obj instanceof InputExpandAnimatedIconView.TransitState) {
                    return remove((InputExpandAnimatedIconView.TransitState) obj);
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ RLottieDrawable remove(Object obj) {
                if (obj instanceof InputExpandAnimatedIconView.TransitState) {
                    return remove((InputExpandAnimatedIconView.TransitState) obj);
                }
                return null;
            }

            public /* bridge */ RLottieDrawable remove(InputExpandAnimatedIconView.TransitState transitState) {
                return (RLottieDrawable) super.remove((Object) transitState);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof InputExpandAnimatedIconView.TransitState) && (obj2 instanceof RLottieDrawable)) {
                    return remove((InputExpandAnimatedIconView.TransitState) obj, (RLottieDrawable) obj2);
                }
                return false;
            }

            public /* bridge */ boolean remove(InputExpandAnimatedIconView.TransitState transitState, RLottieDrawable rLottieDrawable) {
                return super.remove((Object) transitState, (Object) rLottieDrawable);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<RLottieDrawable> values() {
                return getValues();
            }

            public RLottieDrawable get(InputExpandAnimatedIconView.TransitState key) {
                Intrinsics.checkNotNullParameter(key, "key");
                RLottieDrawable rLottieDrawable = (RLottieDrawable) super.get((Object) key);
                if (rLottieDrawable != null) {
                    return rLottieDrawable;
                }
                int resource = key.getResource();
                return new RLottieDrawable(resource, String.valueOf(resource), AndroidUtilities.dp(48.0f), AndroidUtilities.dp(48.0f));
            }
        };
    }

    public final void setState(State state, boolean z) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (z && state == this.currentState) {
            return;
        }
        State state2 = this.currentState;
        this.currentState = state;
        if (!z || state2 == null || getState(state2, state) == null) {
            RLottieDrawable rLottieDrawable = this.stateMap.get(getAnyState(this.currentState));
            Intrinsics.checkNotNull(rLottieDrawable);
            rLottieDrawable.stop();
            rLottieDrawable.setProgress(0.0f, false);
            setAnimation(rLottieDrawable);
            return;
        }
        TransitState state3 = getState(state2, this.currentState);
        if (state3 == this.animatingState) {
            return;
        }
        this.animatingState = state3;
        final RLottieDrawable rLottieDrawable2 = this.stateMap.get(state3);
        if (rLottieDrawable2 != null) {
            rLottieDrawable2.stop();
        }
        if (rLottieDrawable2 != null) {
            rLottieDrawable2.setProgress(0.0f, false);
        }
        if (rLottieDrawable2 != null) {
            rLottieDrawable2.setAutoRepeat(0);
        }
        if (rLottieDrawable2 != null) {
            rLottieDrawable2.setOnAnimationEndListener(new Runnable() { // from class: ru.dahl.messenger.ui.components.InputExpandAnimatedIconView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.animatingState = null;
                }
            });
        }
        setAnimation(rLottieDrawable2);
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: ru.dahl.messenger.ui.components.InputExpandAnimatedIconView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                InputExpandAnimatedIconView.setState$lambda$1(rLottieDrawable2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setState$lambda$1(RLottieDrawable rLottieDrawable) {
        if (rLottieDrawable != null) {
            rLottieDrawable.start();
        }
    }

    private final TransitState getAnyState(State state) {
        for (TransitState transitState : TransitState.getEntries()) {
            if (transitState.getFirstState() == state) {
                return transitState;
            }
        }
        return null;
    }

    private final TransitState getState(State state, State state2) {
        for (TransitState transitState : TransitState.getEntries()) {
            if (transitState.getFirstState() == state && transitState.getSecondState() == state2) {
                return transitState;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: InputExpandAnimatedIconView.kt */
    static final class TransitState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TransitState[] $VALUES;
        public static final TransitState COLLAPSE_TO_EXPAND;
        public static final TransitState EXPAND_TO_COLLAPSE;
        private final State firstState;
        private final int resource;
        private final State secondState;

        private static final /* synthetic */ TransitState[] $values() {
            return new TransitState[]{EXPAND_TO_COLLAPSE, COLLAPSE_TO_EXPAND};
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        private TransitState(String str, int i, State state, State state2, int i2) {
            this.firstState = state;
            this.secondState = state2;
            this.resource = i2;
        }

        public final State getFirstState() {
            return this.firstState;
        }

        public final State getSecondState() {
            return this.secondState;
        }

        public final int getResource() {
            return this.resource;
        }

        static {
            State state = State.EXPANDED;
            State state2 = State.COLLAPSED;
            EXPAND_TO_COLLAPSE = new TransitState("EXPAND_TO_COLLAPSE", 0, state, state2, R.raw.arrow_down_to_up);
            COLLAPSE_TO_EXPAND = new TransitState("COLLAPSE_TO_EXPAND", 1, state2, state, R.raw.arrow_up_to_down);
            TransitState[] transitStateArr$values = $values();
            $VALUES = transitStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(transitStateArr$values);
        }

        public static TransitState valueOf(String str) {
            return (TransitState) Enum.valueOf(TransitState.class, str);
        }

        public static TransitState[] values() {
            return (TransitState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: InputExpandAnimatedIconView.kt */
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State EXPANDED = new State("EXPANDED", 0);
        public static final State COLLAPSED = new State("COLLAPSED", 1);

        private static final /* synthetic */ State[] $values() {
            return new State[]{EXPANDED, COLLAPSED};
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        private State(String str, int i) {
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }
}
