package ru.dahl.messenger.utils;

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.telegram.messenger.AndroidUtilities;
import ru.dahl.messenger.ui.components.InputExpandAnimatedIconView;
import ru.dahl.messenger.utils.InputState;

/* JADX INFO: compiled from: InputHeightController.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class InputHeightController {
    private static final int DEFAULT_MAX_LINES = 6;
    private int additionalLineBreaksCount;
    private boolean additionalLinesAppended;
    private InputState currentState;
    private int defaultLineHeight;
    private EditText editText;
    private boolean isKeyboardOpen;
    private int keyboardHeight;
    private int maxInputHeight;
    private int maxInputHeightWithKeyboard;
    private int maxLines;
    private int maxLinesWithKeyboard;
    private InputExpandAnimatedIconView toggleButton;
    public static final Companion Companion = new Companion(null);
    private static final int defaultPaddings = AndroidUtilities.dp(11.0f) + AndroidUtilities.dp(12.0f);

    /* JADX INFO: compiled from: InputHeightController.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public InputHeightController() {
        int iDp = AndroidUtilities.dp(18.0f);
        this.defaultLineHeight = iDp;
        this.maxLines = 6;
        int i = iDp + defaultPaddings;
        this.maxInputHeight = i;
        this.maxInputHeightWithKeyboard = i;
        this.maxLinesWithKeyboard = 6;
        this.currentState = InputState.CollapsedByUser.INSTANCE;
    }

    private final void setCurrentState(InputState inputState) {
        renderState(inputState);
        this.currentState = inputState;
    }

    public final void initController(EditText editText, InputExpandAnimatedIconView toggleButton, int i, int i2) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(toggleButton, "toggleButton");
        this.editText = editText;
        int lineHeight = editText.getLineHeight();
        this.defaultLineHeight = lineHeight;
        this.toggleButton = toggleButton;
        this.maxLines = i2;
        this.maxInputHeight = i;
        int i3 = this.keyboardHeight;
        this.maxInputHeightWithKeyboard = i - i3;
        this.maxLinesWithKeyboard = i2 - (i3 / lineHeight);
        renderState(InputState.CollapsedByUser.INSTANCE);
        toggleButton.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.utils.InputHeightController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InputHeightController.initController$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void initController$lambda$0(ru.dahl.messenger.utils.InputHeightController r2, android.view.View r3) {
        /*
            ru.dahl.messenger.utils.InputState r3 = r2.currentState
            boolean r0 = r3 instanceof ru.dahl.messenger.utils.InputState.Adaptive.CollapsedAdaptive
            if (r0 != 0) goto L22
            ru.dahl.messenger.utils.InputState$CollapsedByUser r0 = ru.dahl.messenger.utils.InputState.CollapsedByUser.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r1 == 0) goto Lf
            goto L22
        Lf:
            boolean r1 = r3 instanceof ru.dahl.messenger.utils.InputState.Adaptive.ExpandedAdaptive
            if (r1 != 0) goto L24
            ru.dahl.messenger.utils.InputState$ExpandedByUser r1 = ru.dahl.messenger.utils.InputState.ExpandedByUser.INSTANCE
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r3 == 0) goto L1c
            goto L24
        L1c:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
        L22:
            ru.dahl.messenger.utils.InputState$ExpandedByUser r0 = ru.dahl.messenger.utils.InputState.ExpandedByUser.INSTANCE
        L24:
            r2.setCurrentState(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.utils.InputHeightController.initController$lambda$0(ru.dahl.messenger.utils.InputHeightController, android.view.View):void");
    }

    public final void onLinesChanged(int i, int i2) {
        Editable text;
        CharSequence charSequenceSubSequence;
        Editable text2;
        InputState inputState;
        if (!(this.currentState instanceof InputState.ExpandedByUser)) {
            if (i2 > 6) {
                inputState = InputState.Adaptive.ExpandedAdaptive.INSTANCE;
            } else {
                inputState = InputState.Adaptive.CollapsedAdaptive.INSTANCE;
            }
            setCurrentState(inputState);
            return;
        }
        EditText editText = this.editText;
        int length = 0;
        int length2 = (((editText == null || (text2 = editText.getText()) == null) ? 0 : text2.length()) - this.additionalLineBreaksCount) + 1;
        EditText editText2 = this.editText;
        if (editText2 != null && (text = editText2.getText()) != null) {
            int lastIndex = StringsKt.getLastIndex(text);
            while (true) {
                if (-1 < lastIndex) {
                    if (text.charAt(lastIndex) != '\n') {
                        charSequenceSubSequence = text.subSequence(lastIndex + 1, text.length());
                        break;
                    }
                    lastIndex--;
                } else {
                    charSequenceSubSequence = text.subSequence(0, text.length());
                    break;
                }
            }
            if (charSequenceSubSequence != null) {
                length = charSequenceSubSequence.length();
            }
        }
        if (i2 >= i || length >= this.additionalLineBreaksCount || !this.additionalLinesAppended) {
            return;
        }
        Iterator it = new IntRange(length, this.additionalLineBreaksCount).iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            EditText editText3 = this.editText;
            if (editText3 != null) {
                Editable text3 = editText3.getText();
                editText3.setText(text3 != null ? text3.append((CharSequence) "\n") : null);
            }
            EditText editText4 = this.editText;
            if (editText4 != null) {
                editText4.setSelection(length2);
            }
        }
    }

    public final void onKeyboardOpened(int i) {
        this.keyboardHeight = i;
        this.maxLinesWithKeyboard = this.maxLines - (i / this.defaultLineHeight);
        this.maxInputHeightWithKeyboard = this.maxInputHeight - i;
        this.isKeyboardOpen = true;
        setCurrentState(this.currentState);
    }

    public final void onKeyboardClosed() {
        this.keyboardHeight = 0;
        this.maxLinesWithKeyboard = this.maxLines;
        this.isKeyboardOpen = false;
        setCurrentState(this.currentState);
    }

    public final void reset() {
        setCurrentState(InputState.Adaptive.CollapsedAdaptive.INSTANCE);
    }

    private final void renderState(InputState inputState) {
        Editable text;
        DahlUtils.setExpandedInputOffsetHeight(0);
        boolean z = this.isKeyboardOpen;
        int i = z ? this.maxLinesWithKeyboard : this.maxLines;
        int i2 = z ? this.maxInputHeightWithKeyboard : this.maxInputHeight;
        if (inputState instanceof InputState.Adaptive) {
            EditText editText = this.editText;
            int lineCount = editText != null ? editText.getLineCount() : 1;
            int i3 = lineCount > i ? i : lineCount;
            if (lineCount < i) {
                i2 = defaultPaddings + (this.defaultLineHeight * i3);
            }
            InputExpandAnimatedIconView.State state = InputExpandAnimatedIconView.State.COLLAPSED;
            if (1 <= i3 && i3 < 5) {
                InputExpandAnimatedIconView inputExpandAnimatedIconView = this.toggleButton;
                if (inputExpandAnimatedIconView != null) {
                    inputExpandAnimatedIconView.setVisibility(8);
                }
            } else if (5 <= i3 && i3 < 7) {
                InputExpandAnimatedIconView inputExpandAnimatedIconView2 = this.toggleButton;
                if (inputExpandAnimatedIconView2 != null) {
                    inputExpandAnimatedIconView2.setVisibility(0);
                }
            } else {
                InputExpandAnimatedIconView inputExpandAnimatedIconView3 = this.toggleButton;
                if (inputExpandAnimatedIconView3 != null) {
                    inputExpandAnimatedIconView3.setVisibility(0);
                }
                state = InputExpandAnimatedIconView.State.EXPANDED;
            }
            applyHeightTransition(i2);
            InputExpandAnimatedIconView inputExpandAnimatedIconView4 = this.toggleButton;
            if (inputExpandAnimatedIconView4 != null) {
                inputExpandAnimatedIconView4.setState(state, true);
                return;
            }
            return;
        }
        CharSequence charSequenceSubSequence = null;
        if (Intrinsics.areEqual(inputState, InputState.CollapsedByUser.INSTANCE)) {
            EditText editText2 = this.editText;
            int lineCount2 = editText2 != null ? editText2.getLineCount() : 1;
            int iMin = Math.min(lineCount2, 6);
            InputExpandAnimatedIconView inputExpandAnimatedIconView5 = this.toggleButton;
            if (inputExpandAnimatedIconView5 != null) {
                inputExpandAnimatedIconView5.setVisibility(lineCount2 > 4 ? 0 : 8);
            }
            this.additionalLinesAppended = false;
            EditText editText3 = this.editText;
            if (editText3 != null && (text = editText3.getText()) != null) {
                int lastIndex = StringsKt.getLastIndex(text);
                while (true) {
                    if (-1 < lastIndex) {
                        if (text.charAt(lastIndex) != '\n') {
                            charSequenceSubSequence = text.subSequence(0, lastIndex + 1);
                            break;
                        }
                        lastIndex--;
                    } else {
                        charSequenceSubSequence = "";
                        break;
                    }
                }
            }
            EditText editText4 = this.editText;
            if (editText4 != null) {
                editText4.setText(charSequenceSubSequence);
            }
            applyHeightTransition((this.defaultLineHeight * iMin) + defaultPaddings);
            InputExpandAnimatedIconView inputExpandAnimatedIconView6 = this.toggleButton;
            if (inputExpandAnimatedIconView6 != null) {
                inputExpandAnimatedIconView6.setState(InputExpandAnimatedIconView.State.COLLAPSED, true);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(inputState, InputState.ExpandedByUser.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        EditText editText5 = this.editText;
        DahlUtils.setExpandedInputOffsetHeight(i2 - (editText5 != null ? DahlUtils.INSTANCE.getActualHeight(editText5) : 0));
        InputExpandAnimatedIconView inputExpandAnimatedIconView7 = this.toggleButton;
        if (inputExpandAnimatedIconView7 != null) {
            inputExpandAnimatedIconView7.setVisibility(0);
        }
        if (!this.additionalLinesAppended) {
            EditText editText6 = this.editText;
            int lineCount3 = editText6 != null ? editText6.getLineCount() : 1;
            int i4 = i - lineCount3;
            this.additionalLineBreaksCount = i4;
            if (i4 > 0) {
                Iterator it = new IntRange(lineCount3, i).iterator();
                while (it.hasNext()) {
                    ((IntIterator) it).nextInt();
                    EditText editText7 = this.editText;
                    if (editText7 != null) {
                        Editable text2 = editText7.getText();
                        editText7.setText(text2 != null ? text2.append((CharSequence) "\n") : null);
                    }
                }
            }
            this.additionalLinesAppended = true;
        }
        applyHeightTransition(i2);
        InputExpandAnimatedIconView inputExpandAnimatedIconView8 = this.toggleButton;
        if (inputExpandAnimatedIconView8 != null) {
            inputExpandAnimatedIconView8.setState(InputExpandAnimatedIconView.State.EXPANDED, true);
        }
    }

    private final void applyHeightTransition(int i) {
        EditText editText = this.editText;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(editText, "height", editText != null ? editText.getHeight() : this.defaultLineHeight, i);
        objectAnimatorOfInt.setDuration(150L);
        objectAnimatorOfInt.start();
    }
}
