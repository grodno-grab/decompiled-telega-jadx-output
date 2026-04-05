package ru.dahl.messenger.ui.components;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextCaption;
import ru.dahl.messenger.ui.components.InputPanelAction;
import ru.dahl.messenger.utils.DahlUtils;
import ru.dahl.messenger.utils.UndoRedoHelper;

/* JADX INFO: compiled from: ShortInputActionsPanel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ToolbarAdapter extends RecyclerView.Adapter {
    private final List<InputPanelAction> actions;
    private final ChatActivityEnterView chatActivityEnterView;
    private final ClipboardManager clipboard;
    private final Context context;
    private final EditTextCaption editTextCaption;
    private final Drawable selectedBackground;
    private final UndoRedoHelper undoRedoHelper;

    /* JADX WARN: Multi-variable type inference failed */
    public ToolbarAdapter(Context context, List<? extends InputPanelAction> actions, ChatActivityEnterView chatActivityEnterView, EditTextCaption editTextCaption) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(chatActivityEnterView, "chatActivityEnterView");
        Intrinsics.checkNotNullParameter(editTextCaption, "editTextCaption");
        this.context = context;
        this.actions = actions;
        this.chatActivityEnterView = chatActivityEnterView;
        this.editTextCaption = editTextCaption;
        this.undoRedoHelper = new UndoRedoHelper(editTextCaption);
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.clipboard = (ClipboardManager) systemService;
        this.selectedBackground = Theme.AdaptiveRipple.filledRect(Theme.multAlpha(Theme.getColor(Theme.key_chat_emojiPanelIcon), 0.18f), 16.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.input_panel_action_holder, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.actions.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.actions.size();
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ ToolbarAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ToolbarAdapter toolbarAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = toolbarAdapter;
        }

        public final void bind(final InputPanelAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            ImageView imageView = (ImageView) this.itemView.findViewById(R.id.icon);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.components.ToolbarAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onClick(action);
                }
            });
            boolean zHasQuote = false;
            if (action instanceof InputPanelAction.AtSymbol) {
                imageView.setClickable(true);
                DahlUtils dahlUtils = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils.setDrawableIfNeed(imageView, R.drawable.mention_outline);
            } else if (action instanceof InputPanelAction.Undo) {
                Intrinsics.checkNotNullExpressionValue(this.this$0.editTextCaption.getText(), "getText(...)");
                imageView.setClickable(!StringsKt.isBlank(r1));
                DahlUtils dahlUtils2 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils2.setDrawableIfNeed(imageView, R.drawable.arrow_uturn_left_outline);
            } else if (action instanceof InputPanelAction.Redo) {
                imageView.setClickable(this.this$0.undoRedoHelper.getCanRedo());
                DahlUtils dahlUtils3 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils3.setDrawableIfNeed(imageView, R.drawable.arrow_uturn_right_outline);
            } else if (action instanceof InputPanelAction.Copy) {
                imageView.setClickable(this.this$0.editTextCaption.hasSelection());
                DahlUtils dahlUtils4 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils4.setDrawableIfNeed(imageView, R.drawable.copy_outline);
            } else if (action instanceof InputPanelAction.Paste) {
                ClipData primaryClip = this.this$0.clipboard.getPrimaryClip();
                imageView.setClickable(primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("text/html"));
                DahlUtils dahlUtils5 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils5.setDrawableIfNeed(imageView, R.drawable.paste_outline);
            } else if (action instanceof InputPanelAction.Cut) {
                imageView.setClickable(this.this$0.editTextCaption.hasSelection());
                DahlUtils dahlUtils6 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils6.setDrawableIfNeed(imageView, R.drawable.scissors_outline);
            } else if (action instanceof InputPanelAction.SelectAll) {
                Intrinsics.checkNotNullExpressionValue(this.this$0.editTextCaption.getText(), "getText(...)");
                imageView.setClickable(!StringsKt.isBlank(r1));
                DahlUtils dahlUtils7 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils7.setDrawableIfNeed(imageView, R.drawable.article_box_outline);
            } else if (action instanceof InputPanelAction.Link) {
                imageView.setClickable(this.this$0.editTextCaption.hasSelection());
                DahlUtils dahlUtils8 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils8.setDrawableIfNeed(imageView, R.drawable.link_down_outline);
            } else if (action instanceof InputPanelAction.Bold) {
                imageView.setClickable(this.this$0.editTextCaption.hasSelection());
                DahlUtils dahlUtils9 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils9.setDrawableIfNeed(imageView, R.drawable.text_bold_outline);
            } else if (action instanceof InputPanelAction.Italic) {
                imageView.setClickable(this.this$0.editTextCaption.hasSelection());
                DahlUtils dahlUtils10 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils10.setDrawableIfNeed(imageView, R.drawable.text_itallic_outline);
            } else if (action instanceof InputPanelAction.Spoiler) {
                imageView.setClickable(this.this$0.editTextCaption.hasSelection());
                DahlUtils dahlUtils11 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils11.setDrawableIfNeed(imageView, R.drawable.hide_outline);
            } else if (action instanceof InputPanelAction.Quote) {
                imageView.setClickable(this.this$0.editTextCaption.hasSelection());
                DahlUtils dahlUtils12 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils12.setDrawableIfNeed(imageView, R.drawable.quote_closing_outline);
            } else if (action instanceof InputPanelAction.Monospace) {
                imageView.setClickable(this.this$0.editTextCaption.hasSelection());
                DahlUtils dahlUtils13 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils13.setDrawableIfNeed(imageView, R.drawable.text_mono_outline);
            } else if (action instanceof InputPanelAction.Strikethrough) {
                imageView.setClickable(this.this$0.editTextCaption.hasSelection());
                DahlUtils dahlUtils14 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils14.setDrawableIfNeed(imageView, R.drawable.text_strikethrough_outline);
            } else if (action instanceof InputPanelAction.Underline) {
                imageView.setClickable(this.this$0.editTextCaption.hasSelection());
                DahlUtils dahlUtils15 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils15.setDrawableIfNeed(imageView, R.drawable.text_underline_outline);
            } else if (action instanceof InputPanelAction.Regular) {
                imageView.setClickable(this.this$0.editTextCaption.hasSelection());
                DahlUtils dahlUtils16 = DahlUtils.INSTANCE;
                Intrinsics.checkNotNull(imageView);
                dahlUtils16.setDrawableIfNeed(imageView, R.drawable.clear_outline);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            if (Intrinsics.areEqual(action, InputPanelAction.Quote.INSTANCE)) {
                zHasQuote = this.this$0.editTextCaption.hasQuote();
            } else if (action.getSpanFlag() > 0 && this.this$0.editTextCaption.hasSpan(action.getSpanFlag())) {
                zHasQuote = true;
            }
            imageView.setColorFilter(Theme.getColor(zHasQuote ? Theme.key_windowBackgroundWhiteGrayText2 : Theme.key_glass_defaultIcon));
            imageView.setAlpha(imageView.isClickable() ? 1.0f : 0.2f);
            this.itemView.setBackground(zHasQuote ? this.this$0.selectedBackground : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onClick(InputPanelAction inputPanelAction) {
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.AtSymbol.INSTANCE)) {
                CharSequence fieldText = this.this$0.chatActivityEnterView.getFieldText();
                if (fieldText == null) {
                    fieldText = "";
                }
                int cursorPosition = this.this$0.chatActivityEnterView.getCursorPosition();
                StringBuilder sb = new StringBuilder(fieldText);
                sb.insert(cursorPosition, '@');
                this.this$0.chatActivityEnterView.setFieldText(sb.toString(), false);
                this.this$0.editTextCaption.setSelection(Math.min(cursorPosition + 1, this.this$0.chatActivityEnterView.getFieldText().length()));
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Undo.INSTANCE)) {
                this.this$0.undoRedoHelper.undo();
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Redo.INSTANCE)) {
                this.this$0.undoRedoHelper.redo();
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Copy.INSTANCE)) {
                this.this$0.editTextCaption.onTextContextMenuItem(android.R.id.copy);
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Paste.INSTANCE)) {
                this.this$0.editTextCaption.onTextContextMenuItem(android.R.id.paste);
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Cut.INSTANCE)) {
                this.this$0.editTextCaption.onTextContextMenuItem(android.R.id.cut);
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.SelectAll.INSTANCE)) {
                this.this$0.editTextCaption.selectAll();
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Link.INSTANCE)) {
                this.this$0.editTextCaption.makeSelectedUrl();
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Bold.INSTANCE)) {
                this.this$0.editTextCaption.toggleSpan(1);
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Italic.INSTANCE)) {
                this.this$0.editTextCaption.toggleSpan(2);
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Spoiler.INSTANCE)) {
                this.this$0.editTextCaption.toggleSpan(256);
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Quote.INSTANCE)) {
                this.this$0.editTextCaption.toggleQuote();
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Monospace.INSTANCE)) {
                this.this$0.editTextCaption.toggleSpan(4);
                return;
            }
            if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Strikethrough.INSTANCE)) {
                this.this$0.editTextCaption.toggleSpan(8);
            } else if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Underline.INSTANCE)) {
                this.this$0.editTextCaption.toggleSpan(16);
            } else {
                if (Intrinsics.areEqual(inputPanelAction, InputPanelAction.Regular.INSTANCE)) {
                    this.this$0.editTextCaption.makeSelectedRegular();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}
