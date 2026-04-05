package org.telegram.messenger.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.viewbinding.ViewBindings;
import org.telegram.messenger.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentWaitlistBinding {
    public final TextView btnRequestPermission;
    public final TextView description;
    public final FrameLayout imageContainer;
    public final ImageView imageWaitlist;
    private final ScrollView rootView;
    public final Space spacer;
    public final TextView title;

    private FragmentWaitlistBinding(ScrollView scrollView, TextView textView, TextView textView2, FrameLayout frameLayout, ImageView imageView, Space space, TextView textView3) {
        this.rootView = scrollView;
        this.btnRequestPermission = textView;
        this.description = textView2;
        this.imageContainer = frameLayout;
        this.imageWaitlist = imageView;
        this.spacer = space;
        this.title = textView3;
    }

    public ScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentWaitlistBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentWaitlistBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_waitlist, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentWaitlistBinding bind(View view) {
        int i = R.id.btn_request_permission;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.description;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.image_container;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.image_waitlist;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.spacer;
                        Space space = (Space) ViewBindings.findChildViewById(view, i);
                        if (space != null) {
                            i = R.id.title;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                return new FragmentWaitlistBinding((ScrollView) view, textView, textView2, frameLayout, imageView, space, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
