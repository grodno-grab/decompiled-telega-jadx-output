package ru.dahl.messenger.ui.mvvm;

import androidx.lifecycle.ViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: BaseViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseViewModel<VS> extends ViewModel {
    private final StateFlow state;
    private final MutableStateFlow viewState;

    public BaseViewModel(VS vs) {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(vs);
        this.viewState = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    protected final MutableStateFlow getViewState() {
        return this.viewState;
    }

    public final StateFlow getState() {
        return this.state;
    }

    protected final void updateState(Function1 block) {
        Object value;
        Intrinsics.checkNotNullParameter(block, "block");
        MutableStateFlow mutableStateFlow = this.viewState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, block.invoke(value)));
    }
}
