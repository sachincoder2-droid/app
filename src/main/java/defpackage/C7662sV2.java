package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: renamed from: sV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7662sV2 extends Cg3 {
    public final WindowInsetsController a;
    public final Window b;

    public C7662sV2(Window window, C1563Pa1 c1563Pa1) {
        this.a = window.getInsetsController();
        this.b = window;
    }

    @Override // defpackage.Cg3
    public final void c() {
        this.a.hide(7);
    }

    @Override // defpackage.Cg3
    public final void g(boolean z) {
        Window window = this.b;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.a.setSystemBarsAppearance(0, 16);
    }

    @Override // defpackage.Cg3
    public final void h(boolean z) {
        Window window = this.b;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.a.setSystemBarsAppearance(0, 8);
    }

    @Override // defpackage.Cg3
    public final void i() {
        this.a.setSystemBarsBehavior(2);
    }
}
