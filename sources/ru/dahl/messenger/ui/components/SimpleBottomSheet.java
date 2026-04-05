package ru.dahl.messenger.ui.components;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;

/* JADX INFO: compiled from: SimpleBottomSheet.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SimpleBottomSheet {
    public static final SimpleBottomSheet INSTANCE = new SimpleBottomSheet();

    private SimpleBottomSheet() {
    }

    public static final BottomSheet show(Context context, Theme.ResourcesProvider resourcesProvider, Integer num, float f, boolean z, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, final Function0 function0, CharSequence charSequence4, final Function0 function02, final Function0 function03) {
        Intrinsics.checkNotNullParameter(context, "context");
        BottomSheetView bottomSheetView = new BottomSheetView(context, resourcesProvider);
        final BottomSheet bottomSheetCreate = new BottomSheet.Builder(context, false, resourcesProvider).setCustomView(bottomSheetView).create();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        bottomSheetView.setDismiss(new SimpleBottomSheet$show$1$1(bottomSheetCreate));
        if (num != null) {
            bottomSheetView.setIcon(num.intValue(), z, f);
        }
        if (charSequence != null) {
            bottomSheetView.setTitle(charSequence);
        }
        if (charSequence2 != null) {
            bottomSheetView.setSubTitle(charSequence2);
        }
        if (charSequence3 != null) {
            if (function0 == null) {
                throw new IllegalArgumentException("Primary button action must not be null!");
            }
            bottomSheetView.configurePrimaryButton(charSequence3, new View.OnClickListener() { // from class: ru.dahl.messenger.ui.components.SimpleBottomSheet$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SimpleBottomSheet.show$lambda$9$lambda$5$lambda$4(ref$BooleanRef, function0, bottomSheetCreate, view);
                }
            });
        }
        if (charSequence4 != null) {
            if (function02 == null) {
                throw new IllegalArgumentException("Secondary button action must not be null!");
            }
            bottomSheetView.configureSecondaryButton(charSequence4, new View.OnClickListener() { // from class: ru.dahl.messenger.ui.components.SimpleBottomSheet$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SimpleBottomSheet.show$lambda$9$lambda$8$lambda$7(ref$BooleanRef, function02, bottomSheetCreate, view);
                }
            });
        }
        bottomSheetCreate.fixNavigationBar();
        bottomSheetCreate.setCanceledOnTouchOutside(false);
        bottomSheetCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ru.dahl.messenger.ui.components.SimpleBottomSheet$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SimpleBottomSheet.show$lambda$10(ref$BooleanRef, function03, dialogInterface);
            }
        });
        bottomSheetCreate.show();
        Intrinsics.checkNotNull(bottomSheetCreate);
        return bottomSheetCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$9$lambda$5$lambda$4(Ref$BooleanRef ref$BooleanRef, Function0 function0, BottomSheet bottomSheet, View view) {
        ref$BooleanRef.element = true;
        function0.invoke();
        bottomSheet.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$9$lambda$8$lambda$7(Ref$BooleanRef ref$BooleanRef, Function0 function0, BottomSheet bottomSheet, View view) {
        ref$BooleanRef.element = true;
        function0.invoke();
        bottomSheet.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$10(Ref$BooleanRef ref$BooleanRef, Function0 function0, DialogInterface dialogInterface) {
        if (ref$BooleanRef.element || function0 == null) {
            return;
        }
        function0.invoke();
    }
}
