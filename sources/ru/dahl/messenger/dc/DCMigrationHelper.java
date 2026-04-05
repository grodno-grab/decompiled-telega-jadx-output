package ru.dahl.messenger.dc;

import android.app.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;
import ru.dahl.messenger.dc.DcEvent;
import ru.dahl.messenger.ui.components.SimpleBottomSheet;

/* JADX INFO: compiled from: DCMigrationHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DCMigrationHelper {
    public static final DCMigrationHelper INSTANCE = new DCMigrationHelper();

    private DCMigrationHelper() {
    }

    public static final void showReenterBottomSheet(BaseFragment baseFragment, final Function0 onCompleteAction) {
        Activity parentActivity;
        Intrinsics.checkNotNullParameter(onCompleteAction, "onCompleteAction");
        if (baseFragment == null || (parentActivity = baseFragment.getParentActivity()) == null) {
            return;
        }
        if (baseFragment.isTelegaMode()) {
            BulletinFactory.of(baseFragment).createSimpleBulletin(org.telegram.messenger.R.raw.chats_infotip, LocaleController.getString(org.telegram.messenger.R.string.DedicatedChannelAlreadyActive)).show();
        } else {
            SimpleBottomSheet.show(parentActivity, baseFragment.getResourceProvider(), (3608 & 4) != 0 ? null : Integer.valueOf(org.telegram.messenger.R.drawable.speed), (3608 & 8) != 0 ? 40.0f : 80.0f, (3608 & 16) != 0 ? false : false, (3608 & 32) != 0 ? null : LocaleController.getString(org.telegram.messenger.R.string.LogBackInSpeedUp), (3608 & 64) != 0 ? null : LocaleController.getString(org.telegram.messenger.R.string.LogBackInSpeedUpInfo), (3608 & 128) != 0 ? null : LocaleController.getString(org.telegram.messenger.R.string.LogBackIn), (3608 & 256) != 0 ? null : new Function0() { // from class: ru.dahl.messenger.dc.DCMigrationHelper$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DCMigrationHelper.showReenterBottomSheet$lambda$0(onCompleteAction);
                }
            }, (3608 & 512) != 0 ? null : LocaleController.getString(org.telegram.messenger.R.string.TelegaNotNow), (3608 & 1024) != 0 ? null : new Function0() { // from class: ru.dahl.messenger.dc.DCMigrationHelper$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, (3608 & 2048) == 0 ? null : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showReenterBottomSheet$lambda$0(Function0 function0) {
        function0.invoke();
        DcEventHandler.INSTANCE.handleEvent(new DcEvent.UpdateVersion(2, true));
        return Unit.INSTANCE;
    }
}
