package defpackage;

/* JADX INFO: renamed from: Pf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1582Pf0 extends AbstractC2902ai1 implements InterfaceC9247yQ, InterfaceC0376Dp1 {
    public YJ0 b0;
    public boolean c0;

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void K0() {
        YJ0 yj0 = this.b0;
        if (yj0 != null) {
            yj0.c();
        }
        this.b0 = null;
    }

    @Override // defpackage.InterfaceC0376Dp1
    public final void O() {
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        N73.c(this, new C1458Oa0(2, c5766lQ1, this));
        YJ0 yj0 = (YJ0) c5766lQ1.O;
        if (this.c0) {
            YJ0 yj1 = this.b0;
            if (yj1 != null) {
                yj1.c();
            }
            if (yj0 != null) {
                yj0.b();
            } else {
                yj0 = null;
            }
            this.b0 = yj0;
        }
    }
}
