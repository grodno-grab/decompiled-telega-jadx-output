package org.telegram.messenger.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBindings;
import org.telegram.messenger.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityDebugMenuBinding {
    public final Button buttonClearInvites;
    public final Button buttonCopyToken;
    public final Button buttonSendRef;
    public final TextView currentDc;
    public final TextView labelBaseUrl;
    public final TextView labelDevicePerformance;
    public final TextView labelTestCooldown;
    public final LinearLayout layoutBaseUrl;
    public final LinearLayout layoutDevicePerformance;
    public final LinearLayout layoutItems;
    public final LinearLayout layoutTestCooldown;
    public final RadioGroup rgDcVersion;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollView;
    public final SwitchCompat switchBaseUrl;
    public final SwitchCompat switchTestCooldown;
    public final RadioButton telegaMode;
    public final RadioButton telegramMode;
    public final TextView textDevicePerformance;
    public final EditText uuidInput;

    private ActivityDebugMenuBinding(NestedScrollView nestedScrollView, Button button, Button button2, Button button3, TextView textView, TextView textView2, TextView textView3, TextView textView4, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, RadioGroup radioGroup, NestedScrollView nestedScrollView2, SwitchCompat switchCompat, SwitchCompat switchCompat2, RadioButton radioButton, RadioButton radioButton2, TextView textView5, EditText editText) {
        this.rootView = nestedScrollView;
        this.buttonClearInvites = button;
        this.buttonCopyToken = button2;
        this.buttonSendRef = button3;
        this.currentDc = textView;
        this.labelBaseUrl = textView2;
        this.labelDevicePerformance = textView3;
        this.labelTestCooldown = textView4;
        this.layoutBaseUrl = linearLayout;
        this.layoutDevicePerformance = linearLayout2;
        this.layoutItems = linearLayout3;
        this.layoutTestCooldown = linearLayout4;
        this.rgDcVersion = radioGroup;
        this.scrollView = nestedScrollView2;
        this.switchBaseUrl = switchCompat;
        this.switchTestCooldown = switchCompat2;
        this.telegaMode = radioButton;
        this.telegramMode = radioButton2;
        this.textDevicePerformance = textView5;
        this.uuidInput = editText;
    }

    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ActivityDebugMenuBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDebugMenuBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_debug_menu, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityDebugMenuBinding bind(View view) {
        int i = R.id.button_clear_invites;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.button_copy_token;
            Button button2 = (Button) ViewBindings.findChildViewById(view, i);
            if (button2 != null) {
                i = R.id.button_send_ref;
                Button button3 = (Button) ViewBindings.findChildViewById(view, i);
                if (button3 != null) {
                    i = R.id.current_dc;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        i = R.id.label_base_url;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.label_device_performance;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.label_test_cooldown;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    i = R.id.layout_base_url;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.layout_device_performance;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.layout_items;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout3 != null) {
                                                i = R.id.layout_test_cooldown;
                                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout4 != null) {
                                                    i = R.id.rg_dc_version;
                                                    RadioGroup radioGroup = (RadioGroup) ViewBindings.findChildViewById(view, i);
                                                    if (radioGroup != null) {
                                                        NestedScrollView nestedScrollView = (NestedScrollView) view;
                                                        i = R.id.switch_base_url;
                                                        SwitchCompat switchCompat = (SwitchCompat) ViewBindings.findChildViewById(view, i);
                                                        if (switchCompat != null) {
                                                            i = R.id.switch_test_cooldown;
                                                            SwitchCompat switchCompat2 = (SwitchCompat) ViewBindings.findChildViewById(view, i);
                                                            if (switchCompat2 != null) {
                                                                i = R.id.telega_mode;
                                                                RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                if (radioButton != null) {
                                                                    i = R.id.telegram_mode;
                                                                    RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                    if (radioButton2 != null) {
                                                                        i = R.id.text_device_performance;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView5 != null) {
                                                                            i = R.id.uuid_input;
                                                                            EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                                                                            if (editText != null) {
                                                                                return new ActivityDebugMenuBinding(nestedScrollView, button, button2, button3, textView, textView2, textView3, textView4, linearLayout, linearLayout2, linearLayout3, linearLayout4, radioGroup, nestedScrollView, switchCompat, switchCompat2, radioButton, radioButton2, textView5, editText);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
