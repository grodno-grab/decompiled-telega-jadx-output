package ru.dahl.messenger.ui.components;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;

/* JADX INFO: compiled from: ParentLockView.kt */
/* JADX INFO: loaded from: classes5.dex */
public class ParentLockView extends LinearLayoutCompat {
    public final View btnRequestPermission;
    public final ImageView icon;
    public final TextView info;
    public final TextView title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ParentLockView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ParentLockView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParentLockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.view_parent_lock, this);
        viewInflate.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.icon);
        this.icon = imageView;
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        this.title = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.info);
        this.info = textView2;
        View viewFindViewById = viewInflate.findViewById(R.id.btn_request_permission);
        this.btnRequestPermission = viewFindViewById;
        int color = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText);
        imageView.setImageTintList(ColorStateList.valueOf(color));
        textView.setTextColor(color);
        textView2.setTextColor(color);
        viewFindViewById.setBackground(Theme.createSimpleSelectorRoundRectDrawable(AndroidUtilities.dp(6.0f), -8681789, Theme.getColor(Theme.key_chats_actionPressedBackground)));
    }

    public final void setTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title.setText(title);
    }

    public final void setInfo(CharSequence info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.info.setText(info);
    }

    public final void setClickListener(final Function0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.btnRequestPermission.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.components.ParentLockView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.invoke();
            }
        });
    }
}
