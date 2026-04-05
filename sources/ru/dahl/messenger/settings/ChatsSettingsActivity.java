package ru.dahl.messenger.settings;

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.RadioColorCell;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import ru.dahl.messenger.settings.model.CameraType;

/* JADX INFO: compiled from: ChatsSettingsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ChatsSettingsActivity extends UniversalFragment {
    public static final int BUTTON_TEXT_FORMAT = 12;
    public static final Companion Companion = new Companion(null);
    public static final int SELECTOR_QUICK_ACTION = 11;
    public static final int SELECTOR_VIDEO_CAMERA = 7;
    public static final int SWITCH_CONFIRM_AUDIO_MESSAGE = 6;
    public static final int SWITCH_CONFIRM_CALL = 5;
    public static final int SWITCH_FULLSCREEN_INPUT = 10;
    public static final int SWITCH_KEYBOARD_HIDING = 9;
    public static final int SWITCH_RECENT_CHATS = 8;

    @Override // org.telegram.ui.Components.UniversalFragment
    protected boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    /* JADX INFO: compiled from: ChatsSettingsActivity.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // org.telegram.ui.ActionBar.BaseFragment
    public void onResume() {
        super.onResume();
        this.listView.adapter.update(true);
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected CharSequence getTitle() {
        String string = LocaleController.getString(R.string.ChatsSettings);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void fillItems(ArrayList<UItem> arrayList, UniversalAdapter universalAdapter) {
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.NeedConfirm)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(5, LocaleController.getString(R.string.ConfirmCalling)).setChecked(DahlChatsSettings.isConfirmCall()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(6, LocaleController.getString(R.string.ConfirmAudioMessage)).setChecked(DahlChatsSettings.isConfirmAudioMessage()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asButton(7, LocaleController.getString(R.string.ConfirmVideoMessageCamera), LocaleController.getString(DahlChatsSettings.getVideoMessageCamera().getTitleShort())));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(-3, null));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.RecentChats)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(8, LocaleController.getString(R.string.EnablePanel)).setChecked(DahlChatsSettings.isRecentChatsEnabled()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(LocaleController.getString(R.string.RecentChatsInfo)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(-3, null));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.Message)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asButton(11, LocaleController.getString(R.string.DoubleTap), LocaleController.getString(DahlChatsSettings.getQuickAction().getTitle())));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asShadow(-3, null));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asHeader(LocaleController.getString(R.string.Keyboard)));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asCheck(9, LocaleController.getString(R.string.HideOnScroll), LocaleController.getString(R.string.HideOnScrollInfo)).setChecked(DahlChatsSettings.isKeyboardHidingEnabled()));
        }
        if (arrayList != null) {
            arrayList.add(UItem.asButton(12, LocaleController.getString(R.string.TextFormat)));
        }
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    protected void onClick(UItem uItem, View view, int i, float f, float f2) {
        Integer numValueOf = uItem != null ? Integer.valueOf(uItem.id) : null;
        if (numValueOf != null && numValueOf.intValue() == 5) {
            DahlChatsSettings.setConfirmCall(!DahlChatsSettings.isConfirmCall());
        } else if (numValueOf != null && numValueOf.intValue() == 6) {
            DahlChatsSettings.setConfirmAudioMessage(!DahlChatsSettings.isConfirmAudioMessage());
        } else if (numValueOf != null && numValueOf.intValue() == 7) {
            showCameraSelector();
        } else if (numValueOf != null && numValueOf.intValue() == 8) {
            DahlChatsSettings.setRecentChatsEnabled(!DahlChatsSettings.isRecentChatsEnabled());
        } else if (numValueOf != null && numValueOf.intValue() == 10) {
            DahlChatsSettings.setFullscreenInputEnabled(!DahlChatsSettings.getFullscreenInputEnabled());
        } else if (numValueOf != null && numValueOf.intValue() == 9) {
            DahlChatsSettings.setKeyboardHidingEnabled(!DahlChatsSettings.isKeyboardHidingEnabled());
        } else if (numValueOf != null && numValueOf.intValue() == 11) {
            presentFragment(new DoubleTapActionsActivity());
        } else if (numValueOf != null && numValueOf.intValue() == 12) {
            presentFragment(new DahlTextFormatActivity());
        }
        this.listView.adapter.update(true);
    }

    private final void showCameraSelector() {
        int iOrdinal = DahlChatsSettings.getVideoMessageCamera().ordinal();
        EnumEntries<CameraType> entries = CameraType.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (CameraType cameraType : entries) {
            arrayList.add(LocaleController.getString(cameraType == CameraType.ALWAYS_ASK ? cameraType.getTitleLong() : cameraType.getTitleShort()));
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        linearLayout.setOrientation(1);
        final AlertDialog.Builder negativeButton = new AlertDialog.Builder(getParentActivity()).setTitle(LocaleController.getString(R.string.ConfirmVideoMessageCamera)).setView(linearLayout).setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        int length = strArr.length;
        int i = 0;
        while (i < length) {
            RadioColorCell radioColorCell = new RadioColorCell(getParentActivity());
            radioColorCell.setPadding(AndroidUtilities.dp(4.0f), 0, AndroidUtilities.dp(4.0f), 0);
            radioColorCell.setTag(Integer.valueOf(i));
            radioColorCell.setCheckColor(Theme.getColor(Theme.key_radioBackground), Theme.getColor(Theme.key_dialogRadioBackgroundChecked));
            radioColorCell.setTextAndValue(strArr[i], iOrdinal == i);
            linearLayout.addView(radioColorCell);
            radioColorCell.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.settings.ChatsSettingsActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatsSettingsActivity.showCameraSelector$lambda$1(negativeButton, this, view);
                }
            });
            i++;
        }
        showDialog(negativeButton.create());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCameraSelector$lambda$1(AlertDialog.Builder builder, ChatsSettingsActivity chatsSettingsActivity, View view) {
        builder.getDismissRunnable().run();
        Object tag = view.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
        DahlChatsSettings.setVideoMessageCamera(((CameraType[]) CameraType.getEntries().toArray(new CameraType[0]))[((Integer) tag).intValue()]);
        chatsSettingsActivity.listView.adapter.update(true);
    }
}
