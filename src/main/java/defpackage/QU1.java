package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QU1 implements GY {
    public int O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public long V;
    public long W;
    public float X;
    public float Y;
    public float Z;
    public float a0;
    public long b0;
    public E92 c0;
    public boolean d0;
    public int e0;
    public long f0;
    public GY g0;
    public EnumC8144uI0 h0;
    public NS1 i0;
    public AbstractC2959aw1 j0;

    @Override // defpackage.GY
    public final float a() {
        return this.g0.a();
    }

    public final void b(float f) {
        if (this.R == f) {
            return;
        }
        this.O |= 4;
        this.R = f;
    }

    public final void c(long j) {
        if (C8427vM.c(this.V, j)) {
            return;
        }
        this.O |= 64;
        this.V = j;
    }

    public final void e(boolean z) {
        if (this.d0 != z) {
            this.O |= 16384;
            this.d0 = z;
        }
    }

    public final void f(int i) {
        if (AbstractC3707di3.c(this.e0, i)) {
            return;
        }
        this.O |= 32768;
        this.e0 = i;
    }

    public final void g(NS1 ns1) {
        if (AbstractC2894ag3.b(this.i0, ns1)) {
            return;
        }
        this.O |= 131072;
        this.i0 = ns1;
    }

    public final void h(float f) {
        if (this.Z == f) {
            return;
        }
        this.O |= 1024;
        this.Z = f;
    }

    public final void i(float f) {
        if (this.P == f) {
            return;
        }
        this.O |= 1;
        this.P = f;
    }

    public final void l(float f) {
        if (this.Q == f) {
            return;
        }
        this.O |= 2;
        this.Q = f;
    }

    public final void m(float f) {
        if (this.U == f) {
            return;
        }
        this.O |= 32;
        this.U = f;
    }

    public final void o(E92 e92) {
        if (AbstractC2894ag3.b(this.c0, e92)) {
            return;
        }
        this.O |= 8192;
        this.c0 = e92;
    }

    @Override // defpackage.GY
    public final float p() {
        return this.g0.p();
    }

    public final void r(long j) {
        if (C8427vM.c(this.W, j)) {
            return;
        }
        this.O |= 128;
        this.W = j;
    }

    public final void s(long j) {
        if (BE2.a(this.b0, j)) {
            return;
        }
        this.O |= 4096;
        this.b0 = j;
    }

    public final void t(float f) {
        if (this.S == f) {
            return;
        }
        this.O |= 8;
        this.S = f;
    }

    public final void v(float f) {
        if (this.T == f) {
            return;
        }
        this.O |= 16;
        this.T = f;
    }
}
