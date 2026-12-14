package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Cz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0313Cz2 extends AbstractC2902ai1 implements BI0, InterfaceC2722a30, InterfaceC5941m42 {
    public C0950Jd b0;
    public ZA2 c0;
    public InterfaceC7175qg0 d0;
    public InterfaceC0139Bi0 e0;
    public int f0;
    public boolean g0;
    public int h0;
    public int i0;
    public List j0;
    public InterfaceC0139Bi0 k0;
    public Z22 l0;
    public InterfaceC9499zM m0;
    public InterfaceC0139Bi0 n0;
    public Map o0;
    public C8530vj1 p0;
    public C0209Bz2 q0;
    public C0105Az2 r0;

    public C0313Cz2(C0950Jd c0950Jd, ZA2 za2, InterfaceC7175qg0 interfaceC7175qg0, InterfaceC0139Bi0 interfaceC0139Bi0, int i, boolean z, int i2, int i3, List list, InterfaceC0139Bi0 interfaceC0139Bi1, Z22 z22, InterfaceC9499zM interfaceC9499zM, InterfaceC0139Bi0 interfaceC0139Bi2) {
        this.b0 = c0950Jd;
        this.c0 = za2;
        this.d0 = interfaceC7175qg0;
        this.e0 = interfaceC0139Bi0;
        this.f0 = i;
        this.g0 = z;
        this.h0 = i2;
        this.i0 = i3;
        this.j0 = list;
        this.k0 = interfaceC0139Bi1;
        this.l0 = z22;
        this.m0 = interfaceC9499zM;
        this.n0 = interfaceC0139Bi2;
    }

    @Override // defpackage.InterfaceC5941m42
    public final void P(C5137j42 c5137j42) {
        C0209Bz2 c0209Bz2 = this.q0;
        if (c0209Bz2 == null) {
            c0209Bz2 = new C0209Bz2(this, 0);
            this.q0 = c0209Bz2;
        }
        C0950Jd c0950Jd = this.b0;
        InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
        c5137j42.f(C7548s42.u, Collections.singletonList(c0950Jd));
        C0105Az2 c0105Az2 = this.r0;
        if (c0105Az2 != null) {
            C0950Jd c0950Jd2 = c0105Az2.b;
            C8352v42 c8352v42 = C7548s42.v;
            InterfaceC2777aF0[] interfaceC2777aF0Arr2 = AbstractC8084u42.a;
            InterfaceC2777aF0 interfaceC2777aF0 = interfaceC2777aF0Arr2[14];
            c8352v42.a(c5137j42, c0950Jd2);
            boolean z = c0105Az2.c;
            C8352v42 c8352v43 = C7548s42.w;
            InterfaceC2777aF0 interfaceC2777aF1 = interfaceC2777aF0Arr2[15];
            c8352v43.a(c5137j42, Boolean.valueOf(z));
        }
        c5137j42.f(AbstractC4871i42.j, new I0(null, new C0209Bz2(this, 1)));
        c5137j42.f(AbstractC4871i42.k, new I0(null, new C0209Bz2(this, 2)));
        c5137j42.f(AbstractC4871i42.l, new I0(null, new C4956iO1(this, 29)));
        AbstractC8084u42.c(c5137j42, c0209Bz2);
    }

    public final void Q0(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            C8530vj1 c8530vj1R0 = R0();
            C0950Jd c0950Jd = this.b0;
            ZA2 za2 = this.c0;
            InterfaceC7175qg0 interfaceC7175qg0 = this.d0;
            int i = this.f0;
            boolean z5 = this.g0;
            int i2 = this.h0;
            int i3 = this.i0;
            List list = this.j0;
            c8530vj1R0.a = c0950Jd;
            c8530vj1R0.b = za2;
            c8530vj1R0.c = interfaceC7175qg0;
            c8530vj1R0.d = i;
            c8530vj1R0.e = z5;
            c8530vj1R0.f = i2;
            c8530vj1R0.g = i3;
            c8530vj1R0.h = list;
            c8530vj1R0.l = null;
            c8530vj1R0.n = null;
            c8530vj1R0.p = -1;
            c8530vj1R0.o = -1;
        }
        if (this.a0) {
            if (z2 || (z && this.q0 != null)) {
                AbstractC6820pM.g(this);
            }
            if (z2 || z3 || z4) {
                Ug3.d(this);
                B53.a(this);
            }
            if (z) {
                B53.a(this);
            }
        }
    }

    public final C8530vj1 R0() {
        if (this.p0 == null) {
            this.p0 = new C8530vj1(this.b0, this.c0, this.d0, this.f0, this.g0, this.h0, this.i0, this.j0);
        }
        return this.p0;
    }

    public final C8530vj1 S0(GY gy) {
        C8530vj1 c8530vj1;
        C0105Az2 c0105Az2 = this.r0;
        if (c0105Az2 != null && c0105Az2.c && (c8530vj1 = c0105Az2.d) != null) {
            c8530vj1.c(gy);
            return c8530vj1;
        }
        C8530vj1 c8530vj1R0 = R0();
        c8530vj1R0.c(gy);
        return c8530vj1R0;
    }

    public final boolean T0(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, Z22 z22, InterfaceC0139Bi0 interfaceC0139Bi2) {
        boolean z;
        if (this.e0 != interfaceC0139Bi0) {
            this.e0 = interfaceC0139Bi0;
            z = true;
        } else {
            z = false;
        }
        if (this.k0 != interfaceC0139Bi1) {
            this.k0 = interfaceC0139Bi1;
            z = true;
        }
        if (!AbstractC2894ag3.b(this.l0, z22)) {
            this.l0 = z22;
            z = true;
        }
        if (this.n0 == interfaceC0139Bi2) {
            return z;
        }
        this.n0 = interfaceC0139Bi2;
        return true;
    }

    public final boolean U0(ZA2 za2, List list, int i, int i2, boolean z, InterfaceC7175qg0 interfaceC7175qg0, int i3) {
        boolean z2 = !this.c0.d(za2);
        this.c0 = za2;
        if (!AbstractC2894ag3.b(this.j0, list)) {
            this.j0 = list;
            z2 = true;
        }
        if (this.i0 != i) {
            this.i0 = i;
            z2 = true;
        }
        if (this.h0 != i2) {
            this.h0 = i2;
            z2 = true;
        }
        if (this.g0 != z) {
            this.g0 = z;
            z2 = true;
        }
        if (!AbstractC2894ag3.b(this.d0, interfaceC7175qg0)) {
            this.d0 = interfaceC7175qg0;
            z2 = true;
        }
        if (Ma3.m(this.f0, i3)) {
            return z2;
        }
        this.f0 = i3;
        return true;
    }

    public final boolean V0(C0950Jd c0950Jd) {
        boolean z = true;
        boolean z2 = !AbstractC2894ag3.b(this.b0.O, c0950Jd.O);
        boolean z3 = !this.b0.b().equals(c0950Jd.b());
        List list = this.b0.Q;
        List list2 = Q50.O;
        if (list == null) {
            list = list2;
        }
        List list3 = c0950Jd.Q;
        if (list3 != null) {
            list2 = list3;
        }
        boolean z4 = !list.equals(list2);
        boolean z5 = !AbstractC2894ag3.b(this.b0.R, c0950Jd.R);
        if (!z2 && !z3 && !z4 && !z5) {
            z = false;
        }
        if (z) {
            this.b0 = c0950Jd;
        }
        if (z2) {
            this.r0 = null;
        }
        return z;
    }

    @Override // defpackage.BI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return Z93.d(S0(jc0).d(jc0.getLayoutDirection()).i());
    }

    @Override // defpackage.BI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return Z93.d(S0(jc0).d(jc0.getLayoutDirection()).a());
    }

    @Override // defpackage.InterfaceC2722a30
    public final void e(JI0 ji0) {
        R22 r22;
        GA2 ga2;
        if (this.a0) {
            Z22 z22 = this.l0;
            if (z22 != null && (r22 = (R22) ((C9151y32) z22.P).a().e(z22.O)) != null) {
                Q22 q22 = r22.b;
                Q22 q23 = r22.a;
                boolean z = r22.c;
                int i = !z ? q23.b : q22.b;
                int i2 = !z ? q22.b : q23.b;
                if (i != i2) {
                    C9066xj1 c9066xj1 = z22.S;
                    int iB = (c9066xj1 == null || (ga2 = (GA2) c9066xj1.c.a()) == null) ? 0 : c9066xj1.b(ga2);
                    if (i > iB) {
                        i = iB;
                    }
                    if (i2 > iB) {
                        i2 = iB;
                    }
                    GA2 ga3 = (GA2) z22.R.Q;
                    C1461Ob c1461ObK = ga3 != null ? ga3.k(i, i2) : null;
                    if (c1461ObK != null) {
                        GA2 ga4 = (GA2) z22.R.Q;
                        if (ga4 == null || Ma3.m(ga4.a.f, 3) || !ga4.d()) {
                            InterfaceC2990b30.Q(ji0, c1461ObK, z22.Q, null, 60);
                        } else {
                            float fD = C2088Ub2.d(ji0.O.d());
                            C4898iA c4898iA = ji0.O;
                            float fB = C2088Ub2.b(c4898iA.d());
                            C7398rW2 c7398rW2 = c4898iA.P;
                            long jC = c7398rW2.C();
                            c7398rW2.t().o();
                            try {
                                ((LW1) c7398rW2.P).w(0.0f, 0.0f, fD, fB, 1);
                                InterfaceC2990b30.Q(ji0, c1461ObK, z22.Q, null, 60);
                                AbstractC3708dj.p(c7398rW2, jC);
                            } catch (Throwable th) {
                                AbstractC3708dj.p(c7398rW2, jC);
                                throw th;
                            }
                        }
                    }
                }
            }
            InterfaceC3024bA interfaceC3024bAT = ji0.O.P.t();
            GA2 ga5 = S0(ji0).n;
            if (ga5 == null) {
                throw new IllegalStateException("You must call layoutWithConstraints first");
            }
            boolean z2 = ga5.d() && !Ma3.m(this.f0, 3);
            if (z2) {
                long j = ga5.c;
                C6298nP1 c6298nP1B = Mf3.b(0L, AbstractC4986iW.a((int) (j >> 32), (int) (j & 4294967295L)));
                interfaceC3024bAT.o();
                InterfaceC3024bA.n(interfaceC3024bAT, c6298nP1B);
            }
            try {
                C7192qj2 c7192qj2 = this.c0.a;
                C0521Ez2 c0521Ez2 = c7192qj2.m;
                if (c0521Ez2 == null) {
                    c0521Ez2 = C0521Ez2.b;
                }
                C0521Ez2 c0521Ez3 = c0521Ez2;
                B92 b92 = c7192qj2.n;
                if (b92 == null) {
                    b92 = B92.d;
                }
                B92 b93 = b92;
                AbstractC3525d30 abstractC3525d30 = c7192qj2.p;
                if (abstractC3525d30 == null) {
                    abstractC3525d30 = C6892pd0.a;
                }
                AbstractC3525d30 abstractC3525d31 = abstractC3525d30;
                AbstractC8032tt abstractC8032ttB = c7192qj2.a.b();
                C7994tj1 c7994tj1 = ga5.b;
                if (abstractC8032ttB != null) {
                    c7994tj1.i(interfaceC3024bAT, abstractC8032ttB, this.c0.a.a.c(), b93, c0521Ez3, abstractC3525d31, 3);
                } else {
                    InterfaceC9499zM interfaceC9499zM = this.m0;
                    long jA = interfaceC9499zM != null ? interfaceC9499zM.a() : C8427vM.h;
                    if (jA == 16) {
                        jA = this.c0.c() != 16 ? this.c0.c() : C8427vM.b;
                    }
                    C7994tj1.h(c7994tj1, interfaceC3024bAT, jA, b93, c0521Ez3, abstractC3525d31, 0, 32);
                }
                if (z2) {
                    interfaceC3024bAT.k();
                }
                C0105Az2 c0105Az2 = this.r0;
                if (!((c0105Az2 == null || !c0105Az2.c) ? V93.j(this.b0) : false)) {
                    List list = this.j0;
                    if (list == null || list.isEmpty()) {
                        return;
                    }
                }
                ji0.b();
            } catch (Throwable th2) {
                if (z2) {
                    interfaceC3024bAT.k();
                }
                throw th2;
            }
        }
    }

    @Override // defpackage.BI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return S0(jc0).a(i, jc0.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        boolean z;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        C8530vj1 c8530vj1S0 = S0(interfaceC3145bd1);
        EnumC8144uI0 layoutDirection = interfaceC3145bd1.getLayoutDirection();
        if (c8530vj1S0.g > 1) {
            C8783wg1 c8783wg1A = K53.a(c8530vj1S0.i, layoutDirection, c8530vj1S0.b, c8530vj1S0.k, c8530vj1S0.c);
            c8530vj1S0.i = c8783wg1A;
            j = c8783wg1A.a(c8530vj1S0.g, j);
        }
        GA2 ga2 = c8530vj1S0.n;
        if (ga2 == null) {
            c8530vj1S0.n = c8530vj1S0.e(layoutDirection, j, c8530vj1S0.b(j, layoutDirection));
            z = true;
        } else {
            C7994tj1 c7994tj1 = ga2.b;
            if (c7994tj1.a.d()) {
                c8530vj1S0.n = c8530vj1S0.e(layoutDirection, j, c8530vj1S0.b(j, layoutDirection));
                z = true;
            } else {
                FA2 fa2 = ga2.a;
                if (layoutDirection != fa2.h) {
                    c8530vj1S0.n = c8530vj1S0.e(layoutDirection, j, c8530vj1S0.b(j, layoutDirection));
                    z = true;
                } else {
                    long j2 = fa2.j;
                    if (!C5772lS.c(j, j2) && (C5772lS.i(j) != C5772lS.i(j2) || C5772lS.h(j) < c7994tj1.e || c7994tj1.c)) {
                        c8530vj1S0.n = c8530vj1S0.e(layoutDirection, j, c8530vj1S0.b(j, layoutDirection));
                    } else if (C5772lS.c(j, c8530vj1S0.n.a.j)) {
                        z = false;
                    } else {
                        c8530vj1S0.n = c8530vj1S0.e(layoutDirection, j, c8530vj1S0.n.b);
                    }
                    z = true;
                }
            }
        }
        GA2 ga3 = c8530vj1S0.n;
        if (ga3 == null) {
            throw new IllegalStateException("You must call layoutWithConstraints first");
        }
        ga3.b.a.d();
        if (z) {
            S03.f(this, 2).f1();
            InterfaceC0139Bi0 interfaceC0139Bi1 = this.e0;
            if (interfaceC0139Bi1 != null) {
                interfaceC0139Bi1.k(ga3);
            }
            Z22 z22 = this.l0;
            if (z22 != null) {
                GA2 ga4 = (GA2) z22.R.Q;
                if (ga4 != null && !AbstractC2894ag3.b(ga4.a.a, ga3.a.a) && (interfaceC0139Bi0 = ((C9151y32) z22.P).i) != null) {
                    interfaceC0139Bi0.k(Long.valueOf(z22.O));
                }
                z22.R = YJ1.g(z22.R, null, ga3, 1);
            }
            Map linkedHashMap = this.o0;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(AbstractC2751a9.a, Integer.valueOf(Math.round(ga3.d)));
            linkedHashMap.put(AbstractC2751a9.b, Integer.valueOf(Math.round(ga3.e)));
            this.o0 = linkedHashMap;
        }
        InterfaceC0139Bi0 interfaceC0139Bi2 = this.k0;
        if (interfaceC0139Bi2 != null) {
            interfaceC0139Bi2.k(ga3.f);
        }
        long j3 = ga3.c;
        int i = (int) (j3 >> 32);
        int i2 = (int) (j3 & 4294967295L);
        int iMin = Math.min(i, 262142);
        int iMin2 = Reader.READ_DONE;
        int iMin3 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i, 262142);
        int iC = AbstractC5848li3.c(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
        if (i2 != Integer.MAX_VALUE) {
            iMin2 = Math.min(iC, i2);
        }
        return interfaceC3145bd1.q(i, i2, this.o0, new C3940ec(interfaceC2299Wc1.b(AbstractC5848li3.a(iMin, iMin3, Math.min(iC, i2), iMin2)), 11));
    }

    @Override // defpackage.BI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return S0(jc0).a(i, jc0.getLayoutDirection());
    }

    @Override // defpackage.InterfaceC5941m42
    public final boolean n0() {
        return true;
    }
}
