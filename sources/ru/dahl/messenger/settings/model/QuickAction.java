package ru.dahl.messenger.settings.model;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.telegram.messenger.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: QuickAction.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class QuickAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ QuickAction[] $VALUES;
    public static final QuickAction NONE = new QuickAction("NONE", 0);
    public static final QuickAction REACTION = new QuickAction("REACTION", 1);
    public static final QuickAction FORWARD = new QuickAction("FORWARD", 2);
    public static final QuickAction FORWARD_TO_SAVED = new QuickAction("FORWARD_TO_SAVED", 3);
    public static final QuickAction EDIT = new QuickAction("EDIT", 4);

    /* JADX INFO: compiled from: QuickAction.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QuickAction.values().length];
            try {
                iArr[QuickAction.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuickAction.REACTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuickAction.FORWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QuickAction.FORWARD_TO_SAVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QuickAction.EDIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ QuickAction[] $values() {
        return new QuickAction[]{NONE, REACTION, FORWARD, FORWARD_TO_SAVED, EDIT};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private QuickAction(String str, int i) {
    }

    static {
        QuickAction[] quickActionArr$values = $values();
        $VALUES = quickActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(quickActionArr$values);
    }

    public final int getTitle() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return R.string.Disable;
        }
        if (i == 2) {
            return R.string.QuickReaction;
        }
        if (i == 3) {
            return R.string.Forward;
        }
        if (i == 4) {
            return R.string.ForwardToSaved;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.Edit;
    }

    public final int getIcon() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return R.drawable.msg_reactions;
        }
        if (i == 3) {
            return R.drawable.msg_forward;
        }
        if (i == 4) {
            return R.drawable.msg_saved;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return R.drawable.msg_edit;
    }

    public static QuickAction valueOf(String str) {
        return (QuickAction) Enum.valueOf(QuickAction.class, str);
    }

    public static QuickAction[] values() {
        return (QuickAction[]) $VALUES.clone();
    }
}
