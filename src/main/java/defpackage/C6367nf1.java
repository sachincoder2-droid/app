package defpackage;

import android.widget.PopupWindow;

/* JADX INFO: renamed from: nf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6367nf1 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ C6903pf1 O;

    public C6367nf1(C6903pf1 c6903pf1) {
        this.O = c6903pf1;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.O.c();
    }
}
