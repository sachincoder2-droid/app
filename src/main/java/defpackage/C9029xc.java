package defpackage;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: renamed from: xc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9029xc implements InterfaceC2763aB2 {
    public final View a;
    public ActionMode b;
    public final C4561gv1 c;
    public int d;

    public C9029xc(View view) {
        this.a = view;
        C8864x c8864x = new C8864x(this, 7);
        C6298nP1 c6298nP1 = C6298nP1.e;
        C4561gv1 c4561gv1 = new C4561gv1();
        c4561gv1.a = c8864x;
        c4561gv1.b = c6298nP1;
        c4561gv1.c = null;
        c4561gv1.d = null;
        c4561gv1.e = null;
        c4561gv1.f = null;
        this.c = c4561gv1;
        this.d = 2;
    }

    public final void a(C6298nP1 c6298nP1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2, InterfaceC0035Ai0 interfaceC0035Ai3) {
        C4561gv1 c4561gv1 = this.c;
        c4561gv1.b = c6298nP1;
        c4561gv1.c = interfaceC0035Ai0;
        c4561gv1.e = interfaceC0035Ai2;
        c4561gv1.d = interfaceC0035Ai1;
        c4561gv1.f = interfaceC0035Ai3;
        ActionMode actionMode = this.b;
        if (actionMode != null) {
            actionMode.invalidate();
            return;
        }
        this.d = 1;
        this.b = C3031bB2.a.b(this.a, new C8236ue0(c4561gv1), 1);
    }
}
