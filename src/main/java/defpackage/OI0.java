package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OI0 {
    public final HI0 a;
    public boolean b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public int n;
    public boolean o;
    public boolean p;
    public int q;
    public MI0 s;
    public int c = 5;
    public final NI0 r = new NI0(this);
    public long t = AbstractC5848li3.b(0, 0, 15);
    public final QA0 u = new QA0(this, 5);

    public OI0(HI0 hi0) {
        this.a = hi0;
    }

    public final AbstractC0472En1 a() {
        return (AbstractC0472En1) this.a.k0.d;
    }

    public final void b(int i) {
        int i2 = this.n;
        this.n = i;
        if ((i2 == 0) != (i == 0)) {
            HI0 hi0S = this.a.s();
            OI0 oi0 = hi0S != null ? hi0S.l0 : null;
            if (oi0 != null) {
                if (i == 0) {
                    oi0.b(oi0.n - 1);
                } else {
                    oi0.b(oi0.n + 1);
                }
            }
        }
    }

    public final void c(int i) {
        int i2 = this.q;
        this.q = i;
        if ((i2 == 0) != (i == 0)) {
            HI0 hi0S = this.a.s();
            OI0 oi0 = hi0S != null ? hi0S.l0 : null;
            if (oi0 != null) {
                if (i == 0) {
                    oi0.c(oi0.q - 1);
                } else {
                    oi0.c(oi0.q + 1);
                }
            }
        }
    }

    public final void d(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.l) {
                b(this.n + 1);
            } else {
                if (z || this.l) {
                    return;
                }
                b(this.n - 1);
            }
        }
    }

    public final void e(boolean z) {
        if (this.l != z) {
            this.l = z;
            if (z && !this.m) {
                b(this.n + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                b(this.n - 1);
            }
        }
    }

    public final void f(boolean z) {
        if (this.p != z) {
            this.p = z;
            if (z && !this.o) {
                c(this.q + 1);
            } else {
                if (z || this.o) {
                    return;
                }
                c(this.q - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.o != z) {
            this.o = z;
            if (z && !this.p) {
                c(this.q + 1);
            } else {
                if (z || this.p) {
                    return;
                }
                c(this.q - 1);
            }
        }
    }

    public final void h() {
        NI0 ni0 = this.r;
        Object obj = ni0.f0;
        HI0 hi0 = this.a;
        OI0 oi0 = ni0.v0;
        if ((obj != null || oi0.a().i() != null) && ni0.e0) {
            ni0.e0 = false;
            ni0.f0 = oi0.a().i();
            HI0 hi0S = hi0.s();
            if (hi0S != null) {
                HI0.U(hi0S, false, 7);
            }
        }
        MI0 mi0 = this.s;
        if (mi0 != null) {
            Object obj2 = mi0.k0;
            OI0 oi1 = mi0.m0;
            if (!(obj2 == null && oi1.a().X0().Z.i() == null) && mi0.j0) {
                mi0.j0 = false;
                mi0.k0 = oi1.a().X0().Z.i();
                if (Vg3.c(hi0)) {
                    HI0 hi0S2 = hi0.s();
                    if (hi0S2 != null) {
                        HI0.U(hi0S2, false, 7);
                        return;
                    }
                    return;
                }
                HI0 hi0S3 = hi0.s();
                if (hi0S3 != null) {
                    HI0.S(hi0S3, false, 7);
                }
            }
        }
    }
}
