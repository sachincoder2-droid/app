package defpackage;

/* JADX INFO: renamed from: gE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4380gE1 {
    public int O;
    public int P;
    public long Q = Mf3.a(0, 0);
    public long R = AbstractC4648hE1.a;
    public long S = 0;

    public abstract int c0(C4012es0 c4012es0);

    public Object i() {
        return null;
    }

    public int k0() {
        return (int) (this.Q & 4294967295L);
    }

    public int m0() {
        return (int) (this.Q >> 32);
    }

    public final void n0() {
        this.O = AbstractC9316yf3.i((int) (this.Q >> 32), C5772lS.k(this.R), C5772lS.i(this.R));
        int i = AbstractC9316yf3.i((int) (this.Q & 4294967295L), C5772lS.j(this.R), C5772lS.h(this.R));
        this.P = i;
        int i2 = this.O;
        long j = this.Q;
        this.S = Kf3.a((i2 - ((int) (j >> 32))) / 2, (i - ((int) (j & 4294967295L))) / 2);
    }

    public abstract void p0(long j, float f, InterfaceC0139Bi0 interfaceC0139Bi0);

    public final void q0(long j) {
        if (C3568dC0.a(this.Q, j)) {
            return;
        }
        this.Q = j;
        n0();
    }

    public final void s0(long j) {
        if (C5772lS.c(this.R, j)) {
            return;
        }
        this.R = j;
        n0();
    }
}
