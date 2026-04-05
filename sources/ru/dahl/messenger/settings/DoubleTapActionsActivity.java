package ru.dahl.messenger.settings;

import android.view.View;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import ru.dahl.messenger.settings.model.QuickAction;
import ru.dahl.messenger.ui.components.IconTextCheckCell;

/* JADX INFO: compiled from: DoubleTapActionsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DoubleTapActionsActivity extends UniversalFragment {
    @Override // org.telegram.ui.Components.UniversalFragment
    protected boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected CharSequence getTitle() {
        String string = LocaleController.getString(R.string.DoubleTap);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void fillItems(ArrayList<UItem> arrayList, UniversalAdapter universalAdapter) {
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.DoubleTapAction)));
        }
        for (QuickAction quickAction : QuickAction.getEntries()) {
            if (arrayList != null) {
                int iOrdinal = quickAction.ordinal();
                IconTextCheckCell iconTextCheckCell = new IconTextCheckCell(getParentActivity());
                iconTextCheckCell.setIconTextAndCheck(quickAction.getIcon(), LocaleController.getString(quickAction.getTitle()), quickAction == DahlChatsSettings.getQuickAction(), quickAction.ordinal() < QuickAction.getEntries().size() - 1);
                iconTextCheckCell.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
                Unit unit = Unit.INSTANCE;
                arrayList.add(UItem.asCustom(iOrdinal, iconTextCheckCell));
            }
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(LocaleController.getString(R.string.QuickReactionInfo)));
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2;
        if (uItem != null && (i2 = uItem.id) >= 0 && i2 < QuickAction.getEntries().size()) {
            DahlChatsSettings.setQuickAction((QuickAction) QuickAction.getEntries().get(i2));
        }
        this.listView.adapter.update(true);
    }
}
