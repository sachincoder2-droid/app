package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3935eb implements InterfaceC0820Hw1 {
    public C1935Sp1 O;
    public final C8886x40 P;
    public final C9126xy1 Q;
    public final boolean R;
    public boolean S;
    public long T;
    public C9221yJ1 U;
    public final InterfaceC3170bi1 V;

    public C3935eb(Context context, C0612Fw1 c0612Fw1) {
        C8886x40 c8886x40 = new C8886x40(context, Qh3.n(c0612Fw1.a));
        this.P = c8886x40;
        UG2 ug2 = UG2.a;
        this.Q = T03.h(ug2, C8770wd3.X);
        this.R = true;
        this.T = 0L;
        this.V = AbstractC2456Xp2.a(C2527Yh1.b, ug2, new C3668db(this, null)).k(Build.VERSION.SDK_INT >= 31 ? new Y20(this, c8886x40) : new Y20(this, c8886x40, c0612Fw1));
    }

    public final void a() {
        boolean zIsFinished;
        C8886x40 c8886x40 = this.P;
        EdgeEffect edgeEffect = c8886x40.d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = c8886x40.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished = edgeEffect2.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect3 = c8886x40.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished = edgeEffect3.isFinished() || zIsFinished;
        }
        EdgeEffect edgeEffect4 = c8886x40.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished = edgeEffect4.isFinished() || zIsFinished;
        }
        if (zIsFinished) {
            c();
        }
    }

    public final long b() {
        C1935Sp1 c1935Sp1 = this.O;
        long jH = c1935Sp1 != null ? c1935Sp1.a : AbstractC4986iW.h(this.T);
        return R73.a(C1935Sp1.e(jH) / C2088Ub2.d(this.T), C1935Sp1.f(jH) / C2088Ub2.b(this.T));
    }

    public final void c() {
        if (this.R) {
            this.Q.setValue(UG2.a);
        }
    }

    public final float d(long j) {
        float fE = C1935Sp1.e(b());
        float f = C1935Sp1.f(j) / C2088Ub2.b(this.T);
        EdgeEffect edgeEffectB = this.P.b();
        float fC = -f;
        float f2 = 1 - fE;
        int i = Build.VERSION.SDK_INT;
        C4754he c4754he = C4754he.a;
        if (i >= 31) {
            fC = c4754he.c(edgeEffectB, fC, f2);
        } else {
            edgeEffectB.onPull(fC, f2);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c4754he.b(edgeEffectB) : 0.0f) == 0.0f ? C2088Ub2.b(this.T) * (-fC) : C1935Sp1.f(j);
    }

    public final float e(long j) {
        float f = C1935Sp1.f(b());
        float fE = C1935Sp1.e(j) / C2088Ub2.d(this.T);
        EdgeEffect edgeEffectC = this.P.c();
        float f2 = 1 - f;
        int i = Build.VERSION.SDK_INT;
        C4754he c4754he = C4754he.a;
        if (i >= 31) {
            fE = c4754he.c(edgeEffectC, fE, f2);
        } else {
            edgeEffectC.onPull(fE, f2);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c4754he.b(edgeEffectC) : 0.0f) == 0.0f ? C2088Ub2.d(this.T) * fE : C1935Sp1.e(j);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:112:0x0210  */
    /* JADX WARN: Code duplicated, block: B:78:0x0178  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0196  */
    /* JADX WARN: Code duplicated, block: B:86:0x019e  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c4  */
    @Override // defpackage.InterfaceC0820Hw1
    public final Object f(long j, C8605w12 c8605w12, InterfaceC4174fU interfaceC4174fU) {
        C3133bb c3133bb;
        float fB;
        float fC;
        long jD;
        C3935eb c3935eb;
        long jD2;
        float fB2;
        C8886x40 c8886x40;
        EdgeEffect edgeEffectD;
        int i;
        EdgeEffect edgeEffectB;
        int i2;
        EdgeEffect edgeEffectE;
        int iL;
        EdgeEffect edgeEffectC;
        int iL2;
        if (interfaceC4174fU instanceof C3133bb) {
            c3133bb = (C3133bb) interfaceC4174fU;
            int i3 = c3133bb.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3133bb.V = i3 - Integer.MIN_VALUE;
            } else {
                c3133bb = new C3133bb(this, interfaceC4174fU);
            }
        } else {
            c3133bb = new C3133bb(this, interfaceC4174fU);
        }
        Object objU = c3133bb.T;
        XU xu = XU.O;
        int i4 = c3133bb.V;
        UG2 ug2 = UG2.a;
        if (i4 != 0) {
            if (i4 == 1) {
                Gg3.i(objU);
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jD = c3133bb.S;
            c3935eb = c3133bb.R;
            Gg3.i(objU);
            jD2 = C5475kK2.d(jD, ((C5475kK2) objU).a);
            c3935eb.S = false;
            fB2 = C5475kK2.b(jD2);
            c8886x40 = c3935eb.P;
            if (fB2 > 0.0f) {
                edgeEffectC = c8886x40.c();
                iL2 = AbstractC7404rY0.l(C5475kK2.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectC.isFinished()) {
                    edgeEffectC.onAbsorb(iL2);
                }
            } else if (C5475kK2.b(jD2) < 0.0f) {
                edgeEffectD = c8886x40.d();
                i = -AbstractC7404rY0.l(C5475kK2.b(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectD.isFinished()) {
                    edgeEffectD.onAbsorb(i);
                }
            }
            if (C5475kK2.c(jD2) > 0.0f) {
                edgeEffectE = c8886x40.e();
                iL = AbstractC7404rY0.l(C5475kK2.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectE.isFinished()) {
                    edgeEffectE.onAbsorb(iL);
                }
            } else if (C5475kK2.c(jD2) < 0.0f) {
                edgeEffectB = c8886x40.b();
                i2 = -AbstractC7404rY0.l(C5475kK2.c(jD2));
                if (Build.VERSION.SDK_INT < 31 || edgeEffectB.isFinished()) {
                    edgeEffectB.onAbsorb(i2);
                }
            }
            if (jD2 != 0) {
                c3935eb.c();
            }
            c3935eb.a();
            return ug2;
        }
        Gg3.i(objU);
        if (C2088Ub2.e(this.T)) {
            c3133bb.V = 1;
            c8605w12.getClass();
            C8605w12 c8605w13 = new C8605w12(c8605w12.V, c3133bb);
            c8605w13.U = j;
            return c8605w13.u(ug2) == xu ? xu : ug2;
        }
        float fB3 = C5475kK2.b(j);
        C8886x40 c8886x41 = this.P;
        if (fB3 > 0.0f && C8886x40.g(c8886x41.f)) {
            EdgeEffect edgeEffectC2 = c8886x41.c();
            int iL3 = AbstractC7404rY0.l(C5475kK2.b(j));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectC2.isFinished()) {
                edgeEffectC2.onAbsorb(iL3);
            }
            fB = C5475kK2.b(j);
        } else if (C5475kK2.b(j) >= 0.0f || !C8886x40.g(c8886x41.g)) {
            fB = 0.0f;
        } else {
            EdgeEffect edgeEffectD2 = c8886x41.d();
            int i5 = -AbstractC7404rY0.l(C5475kK2.b(j));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectD2.isFinished()) {
                edgeEffectD2.onAbsorb(i5);
            }
            fB = C5475kK2.b(j);
        }
        if (C5475kK2.c(j) > 0.0f && C8886x40.g(c8886x41.d)) {
            EdgeEffect edgeEffectE2 = c8886x41.e();
            int iL4 = AbstractC7404rY0.l(C5475kK2.c(j));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectE2.isFinished()) {
                edgeEffectE2.onAbsorb(iL4);
            }
            fC = C5475kK2.c(j);
        } else if (C5475kK2.c(j) >= 0.0f || !C8886x40.g(c8886x41.e)) {
            fC = 0.0f;
        } else {
            EdgeEffect edgeEffectB2 = c8886x41.b();
            int i6 = -AbstractC7404rY0.l(C5475kK2.c(j));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectB2.isFinished()) {
                edgeEffectB2.onAbsorb(i6);
            }
            fC = C5475kK2.c(j);
        }
        long jA = AbstractC4495gf3.a(fB, fC);
        if (jA != 0) {
            c();
        }
        jD = C5475kK2.d(j, jA);
        c3133bb.R = this;
        c3133bb.S = jD;
        c3133bb.V = 2;
        c8605w12.getClass();
        C8605w12 c8605w14 = new C8605w12(c8605w12.V, c3133bb);
        c8605w14.U = jD;
        objU = c8605w14.u(ug2);
        if (objU == xu) {
            return xu;
        }
        c3935eb = this;
        jD2 = C5475kK2.d(jD, ((C5475kK2) objU).a);
        c3935eb.S = false;
        fB2 = C5475kK2.b(jD2);
        c8886x40 = c3935eb.P;
        if (fB2 > 0.0f) {
            edgeEffectC = c8886x40.c();
            iL2 = AbstractC7404rY0.l(C5475kK2.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectC.onAbsorb(iL2);
            } else {
                edgeEffectC.onAbsorb(iL2);
            }
        } else if (C5475kK2.b(jD2) < 0.0f) {
            edgeEffectD = c8886x40.d();
            i = -AbstractC7404rY0.l(C5475kK2.b(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectD.onAbsorb(i);
            } else {
                edgeEffectD.onAbsorb(i);
            }
        }
        if (C5475kK2.c(jD2) > 0.0f) {
            edgeEffectE = c8886x40.e();
            iL = AbstractC7404rY0.l(C5475kK2.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectE.onAbsorb(iL);
            } else {
                edgeEffectE.onAbsorb(iL);
            }
        } else if (C5475kK2.c(jD2) < 0.0f) {
            edgeEffectB = c8886x40.b();
            i2 = -AbstractC7404rY0.l(C5475kK2.c(jD2));
            if (Build.VERSION.SDK_INT < 31) {
                edgeEffectB.onAbsorb(i2);
            } else {
                edgeEffectB.onAbsorb(i2);
            }
        }
        if (jD2 != 0) {
            c3935eb.c();
        }
        c3935eb.a();
        return ug2;
    }

    public final float g(long j) {
        float f = C1935Sp1.f(b());
        float fE = C1935Sp1.e(j) / C2088Ub2.d(this.T);
        EdgeEffect edgeEffectD = this.P.d();
        float fC = -fE;
        int i = Build.VERSION.SDK_INT;
        C4754he c4754he = C4754he.a;
        if (i >= 31) {
            fC = c4754he.c(edgeEffectD, fC, f);
        } else {
            edgeEffectD.onPull(fC, f);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c4754he.b(edgeEffectD) : 0.0f) == 0.0f ? C2088Ub2.d(this.T) * (-fC) : C1935Sp1.e(j);
    }

    public final float h(long j) {
        float fE = C1935Sp1.e(b());
        float f = C1935Sp1.f(j) / C2088Ub2.b(this.T);
        EdgeEffect edgeEffectE = this.P.e();
        int i = Build.VERSION.SDK_INT;
        C4754he c4754he = C4754he.a;
        if (i >= 31) {
            f = c4754he.c(edgeEffectE, f, fE);
        } else {
            edgeEffectE.onPull(f, fE);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c4754he.b(edgeEffectE) : 0.0f) == 0.0f ? C2088Ub2.b(this.T) * f : C1935Sp1.f(j);
    }

    @Override // defpackage.InterfaceC0820Hw1
    public final boolean i() {
        C8886x40 c8886x40 = this.P;
        EdgeEffect edgeEffect = c8886x40.d;
        C4754he c4754he = C4754he.a;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c4754he.b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = c8886x40.e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c4754he.b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = c8886x40.f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c4754he.b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = c8886x40.g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? c4754he.b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    public final void j(long j) {
        boolean zA = C2088Ub2.a(this.T, 0L);
        boolean z = !C2088Ub2.a(j, this.T);
        this.T = j;
        if (z) {
            long jA = Mf3.a(AbstractC7404rY0.l(C2088Ub2.d(j)), AbstractC7404rY0.l(C2088Ub2.b(j)));
            C8886x40 c8886x40 = this.P;
            c8886x40.c = jA;
            EdgeEffect edgeEffect = c8886x40.d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jA >> 32), (int) (jA & 4294967295L));
            }
            EdgeEffect edgeEffect2 = c8886x40.e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jA >> 32), (int) (jA & 4294967295L));
            }
            EdgeEffect edgeEffect3 = c8886x40.f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jA & 4294967295L), (int) (jA >> 32));
            }
            EdgeEffect edgeEffect4 = c8886x40.g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jA & 4294967295L), (int) (jA >> 32));
            }
            EdgeEffect edgeEffect5 = c8886x40.h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jA >> 32), (int) (jA & 4294967295L));
            }
            EdgeEffect edgeEffect6 = c8886x40.i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jA >> 32), (int) (jA & 4294967295L));
            }
            EdgeEffect edgeEffect7 = c8886x40.j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jA & 4294967295L), (int) (jA >> 32));
            }
            EdgeEffect edgeEffect8 = c8886x40.k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (jA & 4294967295L), (int) (jA >> 32));
            }
        }
        if (zA || !z) {
            return;
        }
        c();
        a();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x013f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0147  */
    /* JADX WARN: Code duplicated, block: B:70:0x014b  */
    /* JADX WARN: Code duplicated, block: B:72:0x014e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x0152  */
    @Override // defpackage.InterfaceC0820Hw1
    public final long k(long j, int i, C8006tm1 c8006tm1) {
        float fD;
        float fG;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (C2088Ub2.e(this.T)) {
            c8006tm1.getClass();
            C9141y12 c9141y12 = (C9141y12) c8006tm1.Q;
            return new C1935Sp1(C9141y12.a(c9141y12, c9141y12.h, j, c9141y12.g)).a;
        }
        boolean z5 = this.S;
        boolean z6 = true;
        C8886x40 c8886x40 = this.P;
        if (!z5) {
            if (C8886x40.g(c8886x40.f)) {
                e(0L);
            }
            if (C8886x40.g(c8886x40.g)) {
                g(0L);
            }
            if (C8886x40.g(c8886x40.d)) {
                h(0L);
            }
            if (C8886x40.g(c8886x40.e)) {
                d(0L);
            }
            this.S = true;
        }
        if (C1935Sp1.f(j) == 0.0f) {
            fD = 0.0f;
        } else if (C8886x40.g(c8886x40.d)) {
            fD = h(j);
            if (!C8886x40.g(c8886x40.d)) {
                c8886x40.e().onRelease();
            }
        } else if (C8886x40.g(c8886x40.e)) {
            fD = d(j);
            if (!C8886x40.g(c8886x40.e)) {
                c8886x40.b().onRelease();
            }
        } else {
            fD = 0.0f;
        }
        if (C1935Sp1.e(j) == 0.0f) {
            fG = 0.0f;
        } else if (C8886x40.g(c8886x40.f)) {
            fG = e(j);
            if (!C8886x40.g(c8886x40.f)) {
                c8886x40.c().onRelease();
            }
        } else if (C8886x40.g(c8886x40.g)) {
            fG = g(j);
            if (!C8886x40.g(c8886x40.g)) {
                c8886x40.d().onRelease();
            }
        } else {
            fG = 0.0f;
        }
        long jA = R73.a(fG, fD);
        if (!C1935Sp1.c(jA, 0L)) {
            c();
        }
        long jH = C1935Sp1.h(j, jA);
        c8006tm1.getClass();
        C9141y12 c9141y13 = (C9141y12) c8006tm1.Q;
        long j2 = new C1935Sp1(C9141y12.a(c9141y13, c9141y13.h, jH, c9141y13.g)).a;
        long jH2 = C1935Sp1.h(jH, j2);
        if (i == 1) {
            if (C1935Sp1.e(jH2) > 0.5f) {
                e(jH2);
            } else {
                if (C1935Sp1.e(jH2) < -0.5f) {
                    g(jH2);
                } else {
                    z3 = false;
                }
                if (C1935Sp1.f(jH2) > 0.5f) {
                    h(jH2);
                } else {
                    if (C1935Sp1.f(jH2) < -0.5f) {
                        d(jH2);
                    } else {
                        z4 = false;
                    }
                    if (!z3 || z4) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            }
            z3 = true;
            if (C1935Sp1.f(jH2) > 0.5f) {
                h(jH2);
            } else {
                if (C1935Sp1.f(jH2) < -0.5f) {
                    d(jH2);
                } else {
                    z4 = false;
                }
                if (z3) {
                }
                z = true;
            }
            z4 = true;
            if (z3) {
            }
            z = true;
        } else {
            z = false;
        }
        if (!C8886x40.f(c8886x40.f) || C1935Sp1.e(j) >= 0.0f) {
            z2 = false;
        } else {
            EdgeEffect edgeEffectC = c8886x40.c();
            float fE = C1935Sp1.e(j);
            if (edgeEffectC instanceof C9077xm0) {
                C9077xm0 c9077xm0 = (C9077xm0) edgeEffectC;
                float f = c9077xm0.b + fE;
                c9077xm0.b = f;
                if (Math.abs(f) > c9077xm0.a) {
                    c9077xm0.onRelease();
                }
            } else {
                edgeEffectC.onRelease();
            }
            z2 = !C8886x40.f(c8886x40.f);
        }
        if (C8886x40.f(c8886x40.g) && C1935Sp1.e(j) > 0.0f) {
            EdgeEffect edgeEffectD = c8886x40.d();
            float fE2 = C1935Sp1.e(j);
            if (edgeEffectD instanceof C9077xm0) {
                C9077xm0 c9077xm1 = (C9077xm0) edgeEffectD;
                float f2 = c9077xm1.b + fE2;
                c9077xm1.b = f2;
                if (Math.abs(f2) > c9077xm1.a) {
                    c9077xm1.onRelease();
                }
            } else {
                edgeEffectD.onRelease();
            }
            z2 = z2 || !C8886x40.f(c8886x40.g);
        }
        if (C8886x40.f(c8886x40.d) && C1935Sp1.f(j) < 0.0f) {
            EdgeEffect edgeEffectE = c8886x40.e();
            float f3 = C1935Sp1.f(j);
            if (edgeEffectE instanceof C9077xm0) {
                C9077xm0 c9077xm2 = (C9077xm0) edgeEffectE;
                float f4 = c9077xm2.b + f3;
                c9077xm2.b = f4;
                if (Math.abs(f4) > c9077xm2.a) {
                    c9077xm2.onRelease();
                }
            } else {
                edgeEffectE.onRelease();
            }
            z2 = z2 || !C8886x40.f(c8886x40.d);
        }
        if (C8886x40.f(c8886x40.e) && C1935Sp1.f(j) > 0.0f) {
            EdgeEffect edgeEffectB = c8886x40.b();
            float f5 = C1935Sp1.f(j);
            if (edgeEffectB instanceof C9077xm0) {
                C9077xm0 c9077xm3 = (C9077xm0) edgeEffectB;
                float f6 = c9077xm3.b + f5;
                c9077xm3.b = f6;
                if (Math.abs(f6) > c9077xm3.a) {
                    c9077xm3.onRelease();
                }
            } else {
                edgeEffectB.onRelease();
            }
            z2 = z2 || !C8886x40.f(c8886x40.e);
        }
        if (!z2 && !z) {
            z6 = false;
        }
        if (z6) {
            c();
        }
        return C1935Sp1.i(jA, j2);
    }

    @Override // defpackage.InterfaceC0820Hw1
    public final InterfaceC3170bi1 m() {
        return this.V;
    }
}
