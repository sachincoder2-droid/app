package defpackage;

import android.hardware.display.DisplayManager;
import android.view.Display;

/* JADX INFO: loaded from: classes.dex */
public final class RK1 implements DisplayManager.DisplayListener {
    public final /* synthetic */ WK1 a;

    public RK1(WK1 wk1) {
        this.a = wk1;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        WK1 wk1 = this.a;
        Display display = wk1.getDisplay();
        if (display == null || display.getDisplayId() != i) {
            return;
        }
        wk1.a();
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
