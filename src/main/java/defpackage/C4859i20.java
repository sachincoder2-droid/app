package defpackage;

import android.view.DragEvent;

/* JADX INFO: renamed from: i20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4859i20 extends AbstractC2902ai1 implements InterfaceC3047bF2, InterfaceC4458gY {
    public C4859i20 b0;
    public C4859i20 c0;

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        this.c0 = null;
        this.b0 = null;
    }

    public final boolean Q0(LW1 lw1) {
        C4859i20 c4859i20 = this.b0;
        if (c4859i20 != null) {
            return c4859i20.Q0(lw1);
        }
        C4859i20 c4859i21 = this.c0;
        if (c4859i21 != null) {
            return c4859i21.Q0(lw1);
        }
        return false;
    }

    public final void R0(LW1 lw1) {
        C4859i20 c4859i20 = this.c0;
        if (c4859i20 != null) {
            c4859i20.R0(lw1);
            return;
        }
        C4859i20 c4859i21 = this.b0;
        if (c4859i21 != null) {
            c4859i21.R0(lw1);
        }
    }

    public final void S0(LW1 lw1) {
        C4859i20 c4859i20 = this.c0;
        if (c4859i20 != null) {
            c4859i20.S0(lw1);
        }
        C4859i20 c4859i21 = this.b0;
        if (c4859i21 != null) {
            c4859i21.S0(lw1);
        }
        this.b0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public final void T0(LW1 lw1) {
        InterfaceC3047bF2 interfaceC3047bF2;
        C4859i20 c4859i20;
        C4859i20 c4859i21 = this.b0;
        if (c4859i21 != null) {
            DragEvent dragEvent = (DragEvent) lw1.P;
            if (AbstractC9162y53.b(c4859i21, R73.a(dragEvent.getX(), dragEvent.getY()))) {
                c4859i20 = c4859i21;
            } else {
                if (this.O.a0) {
                    C5766lQ1 c5766lQ1 = new C5766lQ1();
                    Wb3.g(this, new A1(c5766lQ1, this, lw1, 17));
                    interfaceC3047bF2 = (InterfaceC3047bF2) c5766lQ1.O;
                } else {
                    interfaceC3047bF2 = null;
                }
                c4859i20 = (C4859i20) interfaceC3047bF2;
            }
        } else {
            if (this.O.a0) {
                interfaceC3047bF2 = null;
            } else {
                C5766lQ1 c5766lQ2 = new C5766lQ1();
                Wb3.g(this, new A1(c5766lQ2, this, lw1, 17));
                interfaceC3047bF2 = (InterfaceC3047bF2) c5766lQ2.O;
            }
            c4859i20 = (C4859i20) interfaceC3047bF2;
        }
        if (c4859i20 != null && c4859i21 == null) {
            c4859i20.R0(lw1);
            c4859i20.T0(lw1);
            C4859i20 c4859i22 = this.c0;
            if (c4859i22 != null) {
                c4859i22.S0(lw1);
            }
        } else if (c4859i20 == null && c4859i21 != null) {
            C4859i20 c4859i23 = this.c0;
            if (c4859i23 != null) {
                c4859i23.R0(lw1);
                c4859i23.T0(lw1);
            }
            c4859i21.S0(lw1);
        } else if (!AbstractC2894ag3.b(c4859i20, c4859i21)) {
            if (c4859i20 != null) {
                c4859i20.R0(lw1);
                c4859i20.T0(lw1);
            }
            if (c4859i21 != null) {
                c4859i21.S0(lw1);
            }
        } else if (c4859i20 != null) {
            c4859i20.T0(lw1);
        } else {
            C4859i20 c4859i24 = this.c0;
            if (c4859i24 != null) {
                c4859i24.T0(lw1);
            }
        }
        this.b0 = c4859i20;
    }

    public final void U0(LW1 lw1) {
        C4859i20 c4859i20 = this.c0;
        if (c4859i20 != null) {
            c4859i20.U0(lw1);
            return;
        }
        C4859i20 c4859i21 = this.b0;
        if (c4859i21 != null) {
            c4859i21.U0(lw1);
        }
    }

    @Override // defpackage.InterfaceC3047bF2
    public final Object s() {
        return H53.Q;
    }
}
