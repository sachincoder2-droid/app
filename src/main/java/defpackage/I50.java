package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public final class I50 implements TextWatcher {
    public final EditText O;
    public H50 Q;
    public final boolean P = false;
    public boolean R = true;

    public I50(EditText editText) {
        this.O = editText;
    }

    public static void a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C6748p50 c6748p50A = C6748p50.a();
            if (editableText == null) {
                length = 0;
            } else {
                c6748p50A.getClass();
                length = editableText.length();
            }
            c6748p50A.g(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        EditText editText = this.O;
        if (editText.isInEditMode() || !this.R) {
            return;
        }
        if ((this.P || C6748p50.c()) && i2 <= i3 && (charSequence instanceof Spannable)) {
            int iB = C6748p50.a().b();
            if (iB != 0) {
                if (iB == 1) {
                    C6748p50.a().g(i, i3 + i, 0, (Spannable) charSequence);
                    return;
                } else if (iB != 3) {
                    return;
                }
            }
            C6748p50 c6748p50A = C6748p50.a();
            if (this.Q == null) {
                this.Q = new H50(editText);
            }
            c6748p50A.h(this.Q);
        }
    }
}
