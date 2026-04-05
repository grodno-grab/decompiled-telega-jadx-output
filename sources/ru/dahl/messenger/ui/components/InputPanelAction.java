package ru.dahl.messenger.ui.components;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ShortInputActionsPanel.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class InputPanelAction {
    private final int spanFlag;

    public /* synthetic */ InputPanelAction(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class AtSymbol extends InputPanelAction {
        public static final AtSymbol INSTANCE = new AtSymbol();

        private AtSymbol() {
            super(0, 1, null);
        }
    }

    private InputPanelAction(int i) {
        this.spanFlag = i;
    }

    public /* synthetic */ InputPanelAction(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, null);
    }

    public final int getSpanFlag() {
        return this.spanFlag;
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Undo extends InputPanelAction {
        public static final Undo INSTANCE = new Undo();

        private Undo() {
            super(0, 1, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Redo extends InputPanelAction {
        public static final Redo INSTANCE = new Redo();

        private Redo() {
            super(0, 1, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Copy extends InputPanelAction {
        public static final Copy INSTANCE = new Copy();

        private Copy() {
            super(0, 1, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Cut extends InputPanelAction {
        public static final Cut INSTANCE = new Cut();

        private Cut() {
            super(0, 1, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Paste extends InputPanelAction {
        public static final Paste INSTANCE = new Paste();

        private Paste() {
            super(0, 1, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Bold extends InputPanelAction {
        public static final Bold INSTANCE = new Bold();

        private Bold() {
            super(1, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Italic extends InputPanelAction {
        public static final Italic INSTANCE = new Italic();

        private Italic() {
            super(2, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Underline extends InputPanelAction {
        public static final Underline INSTANCE = new Underline();

        private Underline() {
            super(16, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Link extends InputPanelAction {
        public static final Link INSTANCE = new Link();

        private Link() {
            super(0, 1, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Strikethrough extends InputPanelAction {
        public static final Strikethrough INSTANCE = new Strikethrough();

        private Strikethrough() {
            super(8, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Spoiler extends InputPanelAction {
        public static final Spoiler INSTANCE = new Spoiler();

        private Spoiler() {
            super(256, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Quote extends InputPanelAction {
        public static final Quote INSTANCE = new Quote();

        private Quote() {
            super(0, 1, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Monospace extends InputPanelAction {
        public static final Monospace INSTANCE = new Monospace();

        private Monospace() {
            super(4, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class SelectAll extends InputPanelAction {
        public static final SelectAll INSTANCE = new SelectAll();

        private SelectAll() {
            super(0, 1, null);
        }
    }

    /* JADX INFO: compiled from: ShortInputActionsPanel.kt */
    public static final class Regular extends InputPanelAction {
        public static final Regular INSTANCE = new Regular();

        private Regular() {
            super(0, 1, null);
        }
    }
}
