package defpackage;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;

/* JADX INFO: renamed from: x50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8891x50 extends InputConnectionWrapper {
    public final TextView a;
    public final C8289uq0 b;

    public C8891x50(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        C8289uq0 c8289uq0 = new C8289uq0();
        super(inputConnection, false);
        this.a = textView;
        this.b = c8289uq0;
        if (C6748p50.c()) {
            C6748p50.a().i(editorInfo);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return C8289uq0.s(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.a.getEditableText();
        this.b.getClass();
        return C8289uq0.s(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
