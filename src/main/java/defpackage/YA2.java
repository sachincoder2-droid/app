package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class YA2 extends AbstractC2902ai1 implements BI0, InterfaceC2722a30, InterfaceC5941m42 {
    public String b0;
    public ZA2 c0;
    public InterfaceC7175qg0 d0;
    public int e0;
    public boolean f0;
    public int g0;
    public int h0;
    public InterfaceC9499zM i0;
    public Map j0;
    public C7251qy1 k0;
    public XA2 l0;
    public WA2 m0;

    @Override // defpackage.InterfaceC5941m42
    public final void P(C5137j42 c5137j42) {
        XA2 xa2 = this.l0;
        if (xa2 == null) {
            xa2 = new XA2(this, 0);
            this.l0 = xa2;
        }
        C0950Jd c0950Jd = new C0950Jd(6, this.b0, null);
        InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
        c5137j42.f(C7548s42.u, Collections.singletonList(c0950Jd));
        WA2 wa2 = this.m0;
        if (wa2 != null) {
            boolean z = wa2.c;
            C8352v42 c8352v42 = C7548s42.w;
            InterfaceC2777aF0[] interfaceC2777aF0Arr2 = AbstractC8084u42.a;
            InterfaceC2777aF0 interfaceC2777aF0 = interfaceC2777aF0Arr2[15];
            c8352v42.a(c5137j42, Boolean.valueOf(z));
            C0950Jd c0950Jd2 = new C0950Jd(6, wa2.b, null);
            C8352v42 c8352v43 = C7548s42.v;
            InterfaceC2777aF0 interfaceC2777aF1 = interfaceC2777aF0Arr2[14];
            c8352v43.a(c5137j42, c0950Jd2);
        }
        c5137j42.f(AbstractC4871i42.j, new I0(null, new XA2(this, 1)));
        c5137j42.f(AbstractC4871i42.k, new I0(null, new XA2(this, 2)));
        c5137j42.f(AbstractC4871i42.l, new I0(null, new C8918xA2(this, 2)));
        AbstractC8084u42.c(c5137j42, xa2);
    }

    public final C7251qy1 Q0() {
        if (this.k0 == null) {
            this.k0 = new C7251qy1(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0);
        }
        return this.k0;
    }

    public final C7251qy1 R0(GY gy) {
        C7251qy1 c7251qy1;
        WA2 wa2 = this.m0;
        if (wa2 != null && wa2.c && (c7251qy1 = wa2.d) != null) {
            c7251qy1.c(gy);
            return c7251qy1;
        }
        C7251qy1 c7251qy1Q0 = Q0();
        c7251qy1Q0.c(gy);
        return c7251qy1Q0;
    }

    @Override // defpackage.BI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return Z93.d(R0(jc0).d(jc0.getLayoutDirection()).i());
    }

    @Override // defpackage.BI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return Z93.d(R0(jc0).d(jc0.getLayoutDirection()).a());
    }

    @Override // defpackage.InterfaceC2722a30
    public final void e(JI0 ji0) {
        if (this.a0) {
            C7251qy1 c7251qy1R0 = R0(ji0);
            C0942Jb c0942Jb = c7251qy1R0.j;
            if (c0942Jb == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.k0 + ", textSubstitution=" + this.m0 + ')').toString());
            }
            InterfaceC3024bA interfaceC3024bAT = ji0.O.P.t();
            boolean z = c7251qy1R0.k;
            if (z) {
                long j = c7251qy1R0.l;
                interfaceC3024bAT.o();
                interfaceC3024bAT.e(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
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
                if (abstractC8032ttB != null) {
                    c0942Jb.g(interfaceC3024bAT, abstractC8032ttB, this.c0.a.a.c(), b93, c0521Ez3, abstractC3525d31, 3);
                } else {
                    InterfaceC9499zM interfaceC9499zM = this.i0;
                    long jA = interfaceC9499zM != null ? interfaceC9499zM.a() : C8427vM.h;
                    if (jA == 16) {
                        jA = this.c0.c() != 16 ? this.c0.c() : C8427vM.b;
                    }
                    c0942Jb.f(interfaceC3024bAT, jA, b93, c0521Ez3, abstractC3525d31, 3);
                }
            } finally {
                if (z) {
                    interfaceC3024bAT.k();
                }
            }
        }
    }

    @Override // defpackage.BI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return R0(jc0).a(i, jc0.getLayoutDirection());
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        long jA;
        boolean z;
        InterfaceC6983py1 interfaceC6983py1;
        C7251qy1 c7251qy1R0 = R0(interfaceC3145bd1);
        EnumC8144uI0 layoutDirection = interfaceC3145bd1.getLayoutDirection();
        if (c7251qy1R0.g > 1) {
            C8783wg1 c8783wg1A = K53.a(c7251qy1R0.m, layoutDirection, c7251qy1R0.b, c7251qy1R0.i, c7251qy1R0.c);
            c7251qy1R0.m = c8783wg1A;
            jA = c8783wg1A.a(c7251qy1R0.g, j);
        } else {
            jA = j;
        }
        C0942Jb c0942Jb = c7251qy1R0.j;
        if (c0942Jb == null || (interfaceC6983py1 = c7251qy1R0.n) == null || interfaceC6983py1.d() || layoutDirection != c7251qy1R0.o || (!C5772lS.c(jA, c7251qy1R0.p) && (C5772lS.i(jA) != C5772lS.i(c7251qy1R0.p) || C5772lS.h(jA) < c0942Jb.b() || c0942Jb.d.d))) {
            C0942Jb c0942JbB = c7251qy1R0.b(jA, layoutDirection);
            c7251qy1R0.p = jA;
            long jE = AbstractC5848li3.e(jA, Mf3.a(Z93.d(c0942JbB.d()), Z93.d(c0942JbB.b())));
            c7251qy1R0.l = jE;
            c7251qy1R0.k = !Ma3.m(c7251qy1R0.d, 3) && (((float) ((int) (jE >> 32))) < c0942JbB.d() || ((float) ((int) (jE & 4294967295L))) < c0942JbB.b());
            c7251qy1R0.j = c0942JbB;
            z = true;
        } else {
            if (!C5772lS.c(jA, c7251qy1R0.p)) {
                C0942Jb c0942Jb2 = c7251qy1R0.j;
                long jE2 = AbstractC5848li3.e(jA, Mf3.a(Z93.d(Math.min(c0942Jb2.a.i.b(), c0942Jb2.d())), Z93.d(c0942Jb2.b())));
                c7251qy1R0.l = jE2;
                c7251qy1R0.k = !Ma3.m(c7251qy1R0.d, 3) && (((float) ((int) (jE2 >> 32))) < c0942Jb2.d() || ((float) ((int) (jE2 & 4294967295L))) < c0942Jb2.b());
                c7251qy1R0.p = jA;
            }
            z = false;
        }
        InterfaceC6983py1 interfaceC6983py2 = c7251qy1R0.n;
        if (interfaceC6983py2 != null) {
            interfaceC6983py2.d();
        }
        C0942Jb c0942Jb3 = c7251qy1R0.j;
        long j2 = c7251qy1R0.l;
        if (z) {
            S03.f(this, 2).f1();
            Map linkedHashMap = this.j0;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(AbstractC2751a9.a, Integer.valueOf(Math.round(c0942Jb3.d.d(0))));
            C4012es0 c4012es0 = AbstractC2751a9.b;
            EA2 ea2 = c0942Jb3.d;
            linkedHashMap.put(c4012es0, Integer.valueOf(Math.round(ea2.d(ea2.g - 1))));
            this.j0 = linkedHashMap;
        }
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        int iMin = Math.min(i, 262142);
        int iMin2 = Reader.READ_DONE;
        int iMin3 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i, 262142);
        int iC = AbstractC5848li3.c(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
        if (i2 != Integer.MAX_VALUE) {
            iMin2 = Math.min(iC, i2);
        }
        return interfaceC3145bd1.q(i, i2, this.j0, new C3940ec(interfaceC2299Wc1.b(AbstractC5848li3.a(iMin, iMin3, Math.min(iC, i2), iMin2)), 13));
    }

    @Override // defpackage.BI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        return R0(jc0).a(i, jc0.getLayoutDirection());
    }
}
