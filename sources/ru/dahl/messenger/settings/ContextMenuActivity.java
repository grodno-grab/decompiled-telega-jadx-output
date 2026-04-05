package ru.dahl.messenger.settings;

import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

/* JADX INFO: compiled from: ContextMenuActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ContextMenuActivity extends UniversalFragment {
    public static final Companion Companion = new Companion(null);
    public static final int MESSAGES_MENU = 1;

    @Override // org.telegram.ui.Components.UniversalFragment
    protected boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    /* JADX INFO: compiled from: ContextMenuActivity.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected CharSequence getTitle() {
        String string = LocaleController.getString(R.string.ContextMenu);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void fillItems(ArrayList<UItem> arrayList, UniversalAdapter universalAdapter) {
        if (arrayList != null) {
            arrayList.add(UItem.asButton(1, LocaleController.getString(R.string.MessagesMenu)));
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void onClick(UItem uItem, View view, int i, float f, float f2) {
        Integer numValueOf = uItem != null ? Integer.valueOf(uItem.id) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            presentFragment(new MessagesMenuActivity());
        }
    }
}
