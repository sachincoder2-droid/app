package defpackage;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: renamed from: ue0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8236ue0 extends ActionMode.Callback2 {
    public final C4561gv1 a;

    public C8236ue0(C4561gv1 c4561gv1) {
        this.a = c4561gv1;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return this.a.p(actionMode, menuItem);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        this.a.q(actionMode, menu);
        return true;
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.a.a;
        if (interfaceC0035Ai0 != null) {
            interfaceC0035Ai0.a();
        }
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        C6298nP1 c6298nP1 = (C6298nP1) this.a.b;
        if (rect != null) {
            rect.set((int) c6298nP1.a, (int) c6298nP1.b, (int) c6298nP1.c, (int) c6298nP1.d);
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        C4561gv1 c4561gv1 = this.a;
        c4561gv1.getClass();
        if (actionMode == null || menu == null) {
            return false;
        }
        C4561gv1.d(menu, 1, (InterfaceC0035Ai0) c4561gv1.c);
        C4561gv1.d(menu, 2, (InterfaceC0035Ai0) c4561gv1.d);
        C4561gv1.d(menu, 3, (InterfaceC0035Ai0) c4561gv1.e);
        C4561gv1.d(menu, 4, (InterfaceC0035Ai0) c4561gv1.f);
        return true;
    }
}
