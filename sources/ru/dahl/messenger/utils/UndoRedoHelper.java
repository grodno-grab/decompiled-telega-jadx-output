package ru.dahl.messenger.utils;

import android.content.SharedPreferences;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.text.style.UnderlineSpan;
import android.widget.TextView;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UndoRedoHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UndoRedoHelper {
    private final EditTextChangeListener mChangeListener;
    private final EditHistory mEditHistory;
    private boolean mIsUndoOrRedo;
    private final TextView mTextView;

    public UndoRedoHelper(TextView mTextView) {
        Intrinsics.checkNotNullParameter(mTextView, "mTextView");
        this.mTextView = mTextView;
        this.mEditHistory = new EditHistory();
        EditTextChangeListener editTextChangeListener = new EditTextChangeListener();
        this.mChangeListener = editTextChangeListener;
        mTextView.addTextChangedListener(editTextChangeListener);
    }

    public final void disconnect() {
        this.mTextView.removeTextChangedListener(this.mChangeListener);
    }

    public final void setMaxHistorySize(int i) {
        this.mEditHistory.setMaxHistorySize(i);
    }

    public final void clearHistory() {
        this.mEditHistory.clear();
    }

    public final boolean getCanUndo() {
        return this.mEditHistory.getMmPosition() > 0;
    }

    public final void undo() {
        EditItem previous = this.mEditHistory.getPrevious();
        if (previous == null) {
            return;
        }
        Editable editableText = this.mTextView.getEditableText();
        int mmStart = previous.getMmStart();
        int length = previous.getMmAfter() != null ? previous.getMmAfter().length() : 0;
        this.mIsUndoOrRedo = true;
        editableText.replace(mmStart, length + mmStart, previous.getMmBefore());
        this.mIsUndoOrRedo = false;
        Iterator it = ArrayIteratorKt.iterator(editableText.getSpans(0, editableText.length(), UnderlineSpan.class));
        while (it.hasNext()) {
            editableText.removeSpan((UnderlineSpan) it.next());
        }
        if (previous.getMmBefore() != null) {
            mmStart += previous.getMmBefore().length();
        }
        Selection.setSelection(editableText, mmStart);
    }

    public final boolean getCanRedo() {
        return this.mEditHistory.getMmPosition() < this.mEditHistory.getMmHistory().size();
    }

    public final void redo() {
        EditItem next = this.mEditHistory.getNext();
        if (next == null) {
            return;
        }
        Editable editableText = this.mTextView.getEditableText();
        int mmStart = next.getMmStart();
        int length = next.getMmBefore() != null ? next.getMmBefore().length() : 0;
        this.mIsUndoOrRedo = true;
        editableText.replace(mmStart, length + mmStart, next.getMmAfter());
        this.mIsUndoOrRedo = false;
        Iterator it = ArrayIteratorKt.iterator(editableText.getSpans(0, editableText.length(), UnderlineSpan.class));
        while (it.hasNext()) {
            editableText.removeSpan((UnderlineSpan) it.next());
        }
        if (next.getMmAfter() != null) {
            mmStart += next.getMmAfter().length();
        }
        Selection.setSelection(editableText, mmStart);
    }

    public final void storePersistentState(SharedPreferences.Editor editor, String str) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        editor.putString(str + ".hash", String.valueOf(this.mTextView.getText().toString().hashCode()));
        editor.putInt(str + ".maxSize", this.mEditHistory.getMmMaxHistorySize());
        editor.putInt(str + ".position", this.mEditHistory.getMmPosition());
        editor.putInt(str + ".size", this.mEditHistory.getMmHistory().size());
        Iterator<EditItem> it = this.mEditHistory.getMmHistory().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i = 0;
        while (it.hasNext()) {
            EditItem next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            EditItem editItem = next;
            String str2 = str + "." + i;
            editor.putInt(str2 + ".start", editItem.getMmStart());
            editor.putString(str2 + ".before", String.valueOf(editItem.getMmBefore()));
            editor.putString(str2 + ".after", String.valueOf(editItem.getMmAfter()));
            i++;
        }
    }

    public final boolean restorePersistentState(SharedPreferences sp, String str) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(sp, "sp");
        boolean zDoRestorePersistentState = doRestorePersistentState(sp, str);
        if (!zDoRestorePersistentState) {
            this.mEditHistory.clear();
        }
        return zDoRestorePersistentState;
    }

    private final boolean doRestorePersistentState(SharedPreferences sharedPreferences, String str) {
        String string = sharedPreferences.getString(str + ".hash", null);
        if (string == null) {
            return true;
        }
        if (Integer.parseInt(string) != this.mTextView.getText().toString().hashCode()) {
            return false;
        }
        this.mEditHistory.clear();
        this.mEditHistory.setMmMaxHistorySize(sharedPreferences.getInt(str + ".maxSize", -1));
        int i = sharedPreferences.getInt(str + ".size", -1);
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            String str2 = str + "." + i2;
            int i3 = sharedPreferences.getInt(str2 + ".start", -1);
            String string2 = sharedPreferences.getString(str2 + ".before", null);
            String string3 = sharedPreferences.getString(str2 + ".after", null);
            if (i3 == -1 || string2 == null || string3 == null) {
                return false;
            }
            this.mEditHistory.add(new EditItem(i3, string2, string3));
        }
        this.mEditHistory.setMmPosition(sharedPreferences.getInt(str + ".position", -1));
        return this.mEditHistory.getMmPosition() != -1;
    }

    /* JADX INFO: compiled from: UndoRedoHelper.kt */
    private final class EditHistory {
        private int mmPosition;
        private int mmMaxHistorySize = -1;
        private final LinkedList<EditItem> mmHistory = new LinkedList<>();

        public EditHistory() {
        }

        public final int getMmPosition() {
            return this.mmPosition;
        }

        public final void setMmPosition(int i) {
            this.mmPosition = i;
        }

        public final int getMmMaxHistorySize() {
            return this.mmMaxHistorySize;
        }

        public final void setMmMaxHistorySize(int i) {
            this.mmMaxHistorySize = i;
        }

        public final LinkedList<EditItem> getMmHistory() {
            return this.mmHistory;
        }

        public final void clear() {
            this.mmPosition = 0;
            this.mmHistory.clear();
        }

        public final void add(EditItem editItem) {
            while (this.mmHistory.size() > this.mmPosition) {
                this.mmHistory.removeLast();
            }
            LinkedList<EditItem> linkedList = this.mmHistory;
            Intrinsics.checkNotNull(editItem);
            linkedList.add(editItem);
            this.mmPosition++;
            if (this.mmMaxHistorySize >= 0) {
                trimHistory();
            }
        }

        public final void setMaxHistorySize(int i) {
            this.mmMaxHistorySize = i;
            if (i >= 0) {
                trimHistory();
            }
        }

        public final void trimHistory() {
            while (this.mmHistory.size() > this.mmMaxHistorySize) {
                this.mmHistory.removeFirst();
                this.mmPosition--;
            }
            if (this.mmPosition < 0) {
                this.mmPosition = 0;
            }
        }

        public final EditItem getPrevious() {
            int i = this.mmPosition;
            if (i == 0) {
                return null;
            }
            int i2 = i - 1;
            this.mmPosition = i2;
            return this.mmHistory.get(i2);
        }

        public final EditItem getNext() {
            if (this.mmPosition >= this.mmHistory.size()) {
                return null;
            }
            EditItem editItem = this.mmHistory.get(this.mmPosition);
            Intrinsics.checkNotNullExpressionValue(editItem, "get(...)");
            EditItem editItem2 = editItem;
            this.mmPosition++;
            return editItem2;
        }
    }

    /* JADX INFO: compiled from: UndoRedoHelper.kt */
    private final class EditItem {
        private final CharSequence mmAfter;
        private final CharSequence mmBefore;
        private final int mmStart;

        public EditItem(int i, CharSequence charSequence, CharSequence charSequence2) {
            this.mmStart = i;
            this.mmBefore = charSequence;
            this.mmAfter = charSequence2;
        }

        public final int getMmStart() {
            return this.mmStart;
        }

        public final CharSequence getMmBefore() {
            return this.mmBefore;
        }

        public final CharSequence getMmAfter() {
            return this.mmAfter;
        }
    }

    /* JADX INFO: compiled from: UndoRedoHelper.kt */
    private final class EditTextChangeListener implements TextWatcher {
        private CharSequence mAfterChange;
        private CharSequence mBeforeChange;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        public EditTextChangeListener() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(s, "s");
            if (UndoRedoHelper.this.mIsUndoOrRedo) {
                return;
            }
            this.mBeforeChange = s.subSequence(i, i2 + i);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(s, "s");
            if (UndoRedoHelper.this.mIsUndoOrRedo) {
                return;
            }
            this.mAfterChange = s.subSequence(i, i3 + i);
            UndoRedoHelper.this.mEditHistory.add(UndoRedoHelper.this.new EditItem(i, this.mBeforeChange, this.mAfterChange));
        }
    }
}
