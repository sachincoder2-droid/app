package defpackage;

import android.view.View;
import android.view.Window;

/* JADX INFO: renamed from: rV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7394rV2 extends Cg3 {
    public final Window a;
    public final C1563Pa1 b;

    public C7394rV2(Window window, C1563Pa1 c1563Pa1) {
        this.a = window;
        this.b = c1563Pa1;
    }

    @Override // defpackage.Cg3
    public final void c() {
        for (int i = 1; i <= 256; i <<= 1) {
            if ((7 & i) != 0) {
                if (i == 1) {
                    k(4);
                } else if (i == 2) {
                    k(2);
                } else if (i == 8) {
                    ((RF0) this.b.P).C();
                }
            }
        }
    }

    @Override // defpackage.Cg3
    public final void g(boolean z) {
        if (!z) {
            l(16);
            return;
        }
        Window window = this.a;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        k(16);
    }

    @Override // defpackage.Cg3
    public final void h(boolean z) {
        if (!z) {
            l(8192);
            return;
        }
        Window window = this.a;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        k(8192);
    }

    @Override // defpackage.Cg3
    public final void i() {
        l(2048);
        k(4096);
    }

    public final void k(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void l(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
