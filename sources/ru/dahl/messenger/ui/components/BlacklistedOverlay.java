package ru.dahl.messenger.ui.components;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import ru.dahl.messenger.data.entity.TargetType;

/* JADX INFO: compiled from: BlacklistedLockView.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BlacklistedOverlay extends LinearLayout {
    public final ImageView icon;
    public final TextView info;
    public final TextView title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BlacklistedOverlay(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BlacklistedOverlay(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlacklistedOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.view_moderation_lock, this);
        viewInflate.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.icon);
        this.icon = imageView;
        TextView textView = (TextView) viewInflate.findViewById(R.id.title);
        this.title = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.info);
        this.info = textView2;
        int color = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText);
        imageView.setImageTintList(ColorStateList.valueOf(color));
        textView.setTextColor(color);
        textView2.setTextColor(color);
    }

    public final void setType(TargetType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String string = getContext().getString(type.getStringKey());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.info.setText(getContext().getString(R.string.ContentUnavailableInfo, string));
    }
}
