package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC6196n2 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ ActionBarOverlayLayout P;

    public /* synthetic */ RunnableC6196n2(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.O = i;
        this.P = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.P;
                actionBarOverlayLayout.d();
                actionBarOverlayLayout.k0 = actionBarOverlayLayout.Q.animate().translationY(0.0f).setListener(actionBarOverlayLayout.l0);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.P;
                actionBarOverlayLayout2.d();
                actionBarOverlayLayout2.k0 = actionBarOverlayLayout2.Q.animate().translationY(-actionBarOverlayLayout2.Q.getHeight()).setListener(actionBarOverlayLayout2.l0);
                break;
        }
    }
}
