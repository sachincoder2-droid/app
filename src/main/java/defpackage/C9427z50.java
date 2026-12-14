package defpackage;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: renamed from: z50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9427z50 implements KeyListener {
    public final KeyListener a;
    public final C1799Rh1 b;

    public C9427z50(KeyListener keyListener) {
        C1799Rh1 c1799Rh1 = new C1799Rh1(26);
        this.a = keyListener;
        this.b = c1799Rh1;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i) {
        this.a.clearMetaKeyState(view, editable, i);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i, KeyEvent keyEvent) {
        boolean zK;
        boolean z;
        this.b.getClass();
        if (i != 67) {
            zK = i != 112 ? false : C7398rW2.k(editable, keyEvent, true);
        } else {
            zK = C7398rW2.k(editable, keyEvent, false);
        }
        if (zK) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z = true;
        } else {
            z = false;
        }
        return z || this.a.onKeyDown(view, editable, i, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i, KeyEvent keyEvent) {
        return this.a.onKeyUp(view, editable, i, keyEvent);
    }
}
