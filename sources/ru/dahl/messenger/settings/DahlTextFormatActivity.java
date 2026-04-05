package ru.dahl.messenger.settings;

import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

/* JADX INFO: compiled from: DahlTextFormatActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlTextFormatActivity extends UniversalFragment {
    public static final Companion Companion = new Companion(null);
    public static final int SWITCH_SHORT_ACTIONS = 1;

    @Override // org.telegram.ui.Components.UniversalFragment
    protected boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    /* JADX INFO: compiled from: DahlTextFormatActivity.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected CharSequence getTitle() {
        return getContext().getString(R.string.TextFormat);
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void fillItems(ArrayList<UItem> arrayList, UniversalAdapter universalAdapter) {
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(1, LocaleController.getString(R.string.ShortActions)).setChecked(DahlChatsSettings.getShortActionsEnabled()));
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void onClick(UItem uItem, View view, int i, float f, float f2) {
        Integer numValueOf = uItem != null ? Integer.valueOf(uItem.id) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            DahlChatsSettings.setShortActionsEnabled(!DahlChatsSettings.getShortActionsEnabled());
        }
        this.listView.adapter.update(true);
    }
}
