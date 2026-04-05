package ru.dahl.messenger.ui.components;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextCaption;
import ru.dahl.messenger.ui.components.InputPanelAction;
import ru.dahl.messenger.utils.DahlUtils;

/* JADX INFO: compiled from: ShortInputActionsPanel.kt */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class ShortInputActionsPanel extends RelativeLayout {
    private final Lazy adapter$delegate;
    private final EditTextCaption editTextCaption;
    private final Lazy keyboardActionIcon$delegate;

    public final EditTextCaption getEditTextCaption() {
        return this.editTextCaption;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortInputActionsPanel(final Context context, final ChatActivityEnterView chatActivityEnterView, EditTextCaption editTextCaption, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatActivityEnterView, "chatActivityEnterView");
        Intrinsics.checkNotNullParameter(editTextCaption, "editTextCaption");
        this.editTextCaption = editTextCaption;
        this.adapter$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.ui.components.ShortInputActionsPanel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShortInputActionsPanel.adapter_delegate$lambda$0(context, chatActivityEnterView, this);
            }
        });
        this.keyboardActionIcon$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.ui.components.ShortInputActionsPanel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShortInputActionsPanel.keyboardActionIcon_delegate$lambda$1(this.f$0);
            }
        });
        View.inflate(context, R.layout.short_actions_layout, this);
        setPadding(16, 0, 8, 0);
        ImageView imageView = (ImageView) findViewById(R.id.keyboard);
        imageView.setColorFilter(Theme.getColor(Theme.key_glass_defaultIcon, resourcesProvider));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.components.ShortInputActionsPanel$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortInputActionsPanel.lambda$4$lambda$3(chatActivityEnterView, view);
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.actions);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setAdapter(getAdapter());
    }

    private final ToolbarAdapter getAdapter() {
        return (ToolbarAdapter) this.adapter$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolbarAdapter adapter_delegate$lambda$0(Context context, ChatActivityEnterView chatActivityEnterView, ShortInputActionsPanel shortInputActionsPanel) {
        return new ToolbarAdapter(context, CollectionsKt.listOf((Object[]) new InputPanelAction[]{InputPanelAction.AtSymbol.INSTANCE, InputPanelAction.Undo.INSTANCE, InputPanelAction.Redo.INSTANCE, InputPanelAction.Copy.INSTANCE, InputPanelAction.Paste.INSTANCE, InputPanelAction.Cut.INSTANCE, InputPanelAction.SelectAll.INSTANCE, InputPanelAction.Link.INSTANCE, InputPanelAction.Bold.INSTANCE, InputPanelAction.Italic.INSTANCE, InputPanelAction.Spoiler.INSTANCE, InputPanelAction.Quote.INSTANCE, InputPanelAction.Monospace.INSTANCE, InputPanelAction.Strikethrough.INSTANCE, InputPanelAction.Underline.INSTANCE, InputPanelAction.Regular.INSTANCE}), chatActivityEnterView, shortInputActionsPanel.editTextCaption);
    }

    private final ImageView getKeyboardActionIcon() {
        return (ImageView) this.keyboardActionIcon$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView keyboardActionIcon_delegate$lambda$1(ShortInputActionsPanel shortInputActionsPanel) {
        return (ImageView) shortInputActionsPanel.findViewById(R.id.keyboard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lambda$4$lambda$3(ChatActivityEnterView chatActivityEnterView, View view) {
        if (chatActivityEnterView.isKeyboardVisible()) {
            chatActivityEnterView.closeKeyboard();
        } else {
            chatActivityEnterView.openKeyboard();
        }
    }

    public final void onTextChanged() {
        getAdapter().notifyDataSetChanged();
    }

    public final void onSelectionChanged() {
        getAdapter().notifyDataSetChanged();
    }

    public final void onKeyboardStateChanged(boolean z) {
        if (z) {
            DahlUtils dahlUtils = DahlUtils.INSTANCE;
            ImageView keyboardActionIcon = getKeyboardActionIcon();
            Intrinsics.checkNotNullExpressionValue(keyboardActionIcon, "<get-keyboardActionIcon>(...)");
            dahlUtils.setDrawableIfNeed(keyboardActionIcon, R.drawable.keyboard_arrow_right_down_outline);
            return;
        }
        DahlUtils dahlUtils2 = DahlUtils.INSTANCE;
        ImageView keyboardActionIcon2 = getKeyboardActionIcon();
        Intrinsics.checkNotNullExpressionValue(keyboardActionIcon2, "<get-keyboardActionIcon>(...)");
        dahlUtils2.setDrawableIfNeed(keyboardActionIcon2, R.drawable.keyboard_arrow_left_up_outline);
    }
}
