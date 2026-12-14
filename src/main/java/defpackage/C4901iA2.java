package defpackage;

import android.content.ClipDescription;
import android.view.ActionMode;

/* JADX INFO: renamed from: iA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4901iA2 {
    public final PG2 a;
    public InterfaceC2247Vp1 b = OJ2.a;
    public InterfaceC0139Bi0 c = C2288Vz2.T;
    public C3875eM0 d;
    public final C9126xy1 e;
    public InterfaceC9234yM2 f;
    public InterfaceC6268nI g;
    public InterfaceC2763aB2 h;
    public InterfaceC2142Up0 i;
    public C0335Df0 j;
    public final C9126xy1 k;
    public final C9126xy1 l;
    public long m;
    public Integer n;
    public long o;
    public final C9126xy1 p;
    public final C9126xy1 q;
    public int r;
    public C6775pA2 s;
    public C1356Na2 t;
    public final C4633hA2 u;
    public final RF0 v;

    public C4901iA2(PG2 pg2) {
        this.a = pg2;
        C6775pA2 c6775pA2 = new C6775pA2(0L, 7, (String) null);
        H53 h53 = H53.Y;
        this.e = T03.h(c6775pA2, h53);
        this.f = Rg3.e0;
        Boolean bool = Boolean.TRUE;
        this.k = T03.h(bool, h53);
        this.l = T03.h(bool, h53);
        this.m = 0L;
        this.o = 0L;
        this.p = T03.h(null, h53);
        this.q = T03.h(null, h53);
        this.r = -1;
        this.s = new C6775pA2(0L, 7, (String) null);
        this.u = new C4633hA2(this, 1);
        this.v = new RF0(this, 15);
    }

    public static final void a(C4901iA2 c4901iA2, C1935Sp1 c1935Sp1) {
        c4901iA2.q.setValue(c1935Sp1);
    }

    public static final void b(C4901iA2 c4901iA2, EnumC5338jp0 enumC5338jp0) {
        c4901iA2.p.setValue(enumC5338jp0);
    }

    public static final long c(C4901iA2 c4901iA2, C6775pA2 c6775pA2, long j, boolean z, boolean z2, S22 s22, boolean z3) {
        HA2 ha2D;
        R22 r22;
        boolean z4;
        boolean z5;
        InterfaceC2142Up0 interfaceC2142Up0;
        int i;
        C3875eM0 c3875eM0 = c4901iA2.d;
        if (c3875eM0 == null || (ha2D = c3875eM0.d()) == null) {
            return SA2.b;
        }
        InterfaceC2247Vp1 interfaceC2247Vp1 = c4901iA2.b;
        long j2 = c6775pA2.b;
        int i2 = SA2.c;
        int iD = interfaceC2247Vp1.d((int) (j2 >> 32));
        InterfaceC2247Vp1 interfaceC2247Vp2 = c4901iA2.b;
        long j3 = c6775pA2.b;
        long jB = Pa3.b(iD, interfaceC2247Vp2.d((int) (j3 & 4294967295L)));
        int iB = ha2D.b(j, false);
        int i3 = (z2 || z) ? iB : (int) (jB >> 32);
        int i4 = (!z2 || z) ? iB : (int) (jB & 4294967295L);
        C1356Na2 c1356Na2 = c4901iA2.t;
        int i5 = (z || c1356Na2 == null || (i = c4901iA2.r) == -1) ? -1 : i;
        GA2 ga2 = ha2D.a;
        if (z) {
            r22 = null;
        } else {
            int i6 = (int) (jB >> 32);
            Q22 q22 = new Q22(Lh3.b(ga2, i6), i6, 1L);
            int i7 = (int) (jB & 4294967295L);
            r22 = new R22(q22, new Q22(Lh3.b(ga2, i7), i7, 1L), SA2.f(jB));
        }
        C1356Na2 c1356Na3 = new C1356Na2(z2, 1, 1, r22, new N22(1L, 1, i3, i4, i5, ga2));
        if (!c1356Na3.g(c1356Na2)) {
            return j3;
        }
        c4901iA2.t = c1356Na3;
        c4901iA2.r = iB;
        R22 r22A = s22.a(c1356Na3);
        long jB2 = Pa3.b(c4901iA2.b.c(r22A.a.b), c4901iA2.b.c(r22A.b.b));
        if (SA2.a(jB2, j3)) {
            return j3;
        }
        boolean z6 = SA2.f(jB2) != SA2.f(j3) && SA2.a(Pa3.b((int) (jB2 & 4294967295L), (int) (jB2 >> 32)), j3);
        boolean z7 = SA2.b(jB2) && SA2.b(j3);
        C0950Jd c0950Jd = c6775pA2.a;
        if (z3 && c0950Jd.O.length() > 0 && !z6 && !z7 && (interfaceC2142Up0 = c4901iA2.i) != null) {
            ((C3046bF1) interfaceC2142Up0).a(9);
        }
        c4901iA2.c.k(e(c0950Jd, jB2));
        if (!z3) {
            c4901iA2.u(!SA2.b(jB2));
        }
        C3875eM0 c3875eM1 = c4901iA2.d;
        if (c3875eM1 != null) {
            c3875eM1.q.setValue(Boolean.valueOf(z3));
        }
        C3875eM0 c3875eM2 = c4901iA2.d;
        if (c3875eM2 != null) {
            c3875eM2.m.setValue(Boolean.valueOf(!SA2.b(jB2) && AbstractC7951ta3.f(c4901iA2, true)));
        }
        C3875eM0 c3875eM3 = c4901iA2.d;
        if (c3875eM3 == null) {
            z4 = false;
        } else {
            if (SA2.b(jB2)) {
                z4 = false;
            } else {
                z4 = false;
                if (AbstractC7951ta3.f(c4901iA2, false)) {
                    z5 = true;
                }
                c3875eM3.n.setValue(Boolean.valueOf(z5));
            }
            z5 = z4;
            c3875eM3.n.setValue(Boolean.valueOf(z5));
        }
        C3875eM0 c3875eM4 = c4901iA2.d;
        if (c3875eM4 != null) {
            c3875eM4.o.setValue(Boolean.valueOf((SA2.b(jB2) && AbstractC7951ta3.f(c4901iA2, true)) ? true : z4));
        }
        return jB2;
    }

    public static C6775pA2 e(C0950Jd c0950Jd, long j) {
        return new C6775pA2(c0950Jd, j, (SA2) null);
    }

    public final void d(boolean z) {
        if (SA2.b(l().b)) {
            return;
        }
        InterfaceC6268nI interfaceC6268nI = this.g;
        if (interfaceC6268nI != null) {
            ((U9) interfaceC6268nI).b(AbstractC9291ya3.a(l()));
        }
        if (z) {
            int iD = SA2.d(l().b);
            this.c.k(e(l().a, Pa3.b(iD, iD)));
            r(EnumC6410np0.O);
        }
    }

    public final void f() {
        if (SA2.b(l().b)) {
            return;
        }
        InterfaceC6268nI interfaceC6268nI = this.g;
        if (interfaceC6268nI != null) {
            ((U9) interfaceC6268nI).b(AbstractC9291ya3.a(l()));
        }
        C0950Jd c0950JdC = AbstractC9291ya3.c(l(), l().a.O.length());
        C0950Jd c0950JdB = AbstractC9291ya3.b(l(), l().a.O.length());
        C0742Hd c0742Hd = new C0742Hd(c0950JdC);
        c0742Hd.b(c0950JdB);
        C0950Jd c0950JdG = c0742Hd.g();
        int iE = SA2.e(l().b);
        this.c.k(e(c0950JdG, Pa3.b(iE, iE)));
        r(EnumC6410np0.O);
        PG2 pg2 = this.a;
        if (pg2 != null) {
            pg2.f = true;
        }
    }

    public final void g(C1935Sp1 c1935Sp1) {
        if (!SA2.b(l().b)) {
            C3875eM0 c3875eM0 = this.d;
            HA2 ha2D = c3875eM0 != null ? c3875eM0.d() : null;
            int iD = (c1935Sp1 == null || ha2D == null) ? SA2.d(l().b) : this.b.c(ha2D.b(c1935Sp1.a, true));
            this.c.k(C6775pA2.a(l(), null, Pa3.b(iD, iD), 5));
        }
        r((c1935Sp1 == null || l().a.O.length() <= 0) ? EnumC6410np0.O : EnumC6410np0.Q);
        u(false);
    }

    public final void h(boolean z) {
        C0335Df0 c0335Df0;
        C3875eM0 c3875eM0 = this.d;
        if (c3875eM0 != null && !c3875eM0.b() && (c0335Df0 = this.j) != null) {
            c0335Df0.b();
        }
        this.s = l();
        u(z);
        r(EnumC6410np0.P);
    }

    public final C1935Sp1 i() {
        return (C1935Sp1) this.q.getValue();
    }

    public final boolean j() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final long k(boolean z) {
        HA2 ha2D;
        GA2 ga2;
        long j;
        C0729Gz2 c0729Gz2;
        C3875eM0 c3875eM0 = this.d;
        if (c3875eM0 == null || (ha2D = c3875eM0.d()) == null || (ga2 = ha2D.a) == null) {
            return 9205357640488583168L;
        }
        C3875eM0 c3875eM1 = this.d;
        C0950Jd c0950Jd = (c3875eM1 == null || (c0729Gz2 = c3875eM1.a) == null) ? null : c0729Gz2.a;
        if (c0950Jd == null) {
            return 9205357640488583168L;
        }
        if (!AbstractC2894ag3.b(c0950Jd.O, ga2.a.a.O)) {
            return 9205357640488583168L;
        }
        C6775pA2 c6775pA2L = l();
        if (z) {
            long j2 = c6775pA2L.b;
            int i = SA2.c;
            j = j2 >> 32;
        } else {
            long j3 = c6775pA2L.b;
            int i2 = SA2.c;
            j = j3 & 4294967295L;
        }
        return Ra3.a(ga2, this.b.d((int) j), z, SA2.f(l().b));
    }

    public final C6775pA2 l() {
        return (C6775pA2) this.e.getValue();
    }

    public final void m() {
        InterfaceC2763aB2 interfaceC2763aB2 = this.h;
        if ((interfaceC2763aB2 != null ? ((C9029xc) interfaceC2763aB2).d : 0) != 1 || interfaceC2763aB2 == null) {
            return;
        }
        C9029xc c9029xc = (C9029xc) interfaceC2763aB2;
        c9029xc.d = 2;
        ActionMode actionMode = c9029xc.b;
        if (actionMode != null) {
            actionMode.finish();
        }
        c9029xc.b = null;
    }

    public final void n() {
        C0950Jd c0950JdA;
        InterfaceC6268nI interfaceC6268nI = this.g;
        if (interfaceC6268nI == null || (c0950JdA = ((U9) interfaceC6268nI).a()) == null) {
            return;
        }
        C0742Hd c0742Hd = new C0742Hd(AbstractC9291ya3.c(l(), l().a.O.length()));
        c0742Hd.b(c0950JdA);
        C0950Jd c0950JdG = c0742Hd.g();
        C0950Jd c0950JdB = AbstractC9291ya3.b(l(), l().a.O.length());
        C0742Hd c0742Hd2 = new C0742Hd(c0950JdG);
        c0742Hd2.b(c0950JdB);
        C0950Jd c0950JdG2 = c0742Hd2.g();
        int length = c0950JdA.O.length() + SA2.e(l().b);
        this.c.k(e(c0950JdG2, Pa3.b(length, length)));
        r(EnumC6410np0.O);
        PG2 pg2 = this.a;
        if (pg2 != null) {
            pg2.f = true;
        }
    }

    public final void o() {
        C6775pA2 c6775pA2E = e(l().a, Pa3.b(0, l().a.O.length()));
        this.c.k(c6775pA2E);
        this.s = C6775pA2.a(this.s, null, c6775pA2E.b, 5);
        h(true);
    }

    public final void p(boolean z) {
        this.k.setValue(Boolean.valueOf(z));
    }

    public final void q(boolean z) {
        this.l.setValue(Boolean.valueOf(z));
    }

    public final void r(EnumC6410np0 enumC6410np0) {
        C3875eM0 c3875eM0 = this.d;
        if (c3875eM0 != null) {
            if (c3875eM0.a() == enumC6410np0) {
                c3875eM0 = null;
            }
            if (c3875eM0 != null) {
                c3875eM0.k.setValue(enumC6410np0);
            }
        }
    }

    public final void s(C6775pA2 c6775pA2) {
        this.e.setValue(c6775pA2);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:80:0x019d  */
    public final void t() {
        CU cu;
        C6298nP1 c6298nP1;
        float f;
        InterfaceC7876tI0 interfaceC7876tI0C;
        GA2 ga2;
        InterfaceC7876tI0 interfaceC7876tI0C2;
        GA2 ga3;
        InterfaceC7876tI0 interfaceC7876tI0C3;
        InterfaceC7876tI0 interfaceC7876tI0C4;
        InterfaceC6268nI interfaceC6268nI;
        if (j()) {
            C3875eM0 c3875eM0 = this.d;
            if (c3875eM0 == null || ((Boolean) c3875eM0.q.getValue()).booleanValue()) {
                boolean z = this.f instanceof C0412Dy1;
                CU cu2 = (SA2.b(l().b) || z) ? null : new CU(this, 4);
                boolean zB = SA2.b(l().b);
                C9126xy1 c9126xy1 = this.k;
                CU cu3 = (zB || !((Boolean) c9126xy1.getValue()).booleanValue() || z) ? null : new CU(this, 5);
                if (!((Boolean) c9126xy1.getValue()).booleanValue() || (interfaceC6268nI = this.g) == null) {
                    cu = null;
                } else {
                    ClipDescription primaryClipDescription = ((U9) interfaceC6268nI).a.getPrimaryClipDescription();
                    if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                        cu = new CU(this, 6);
                    } else {
                        cu = null;
                    }
                }
                CU cu4 = SA2.c(l().b) != l().a.O.length() ? new CU(this, 7) : null;
                InterfaceC2763aB2 interfaceC2763aB2 = this.h;
                if (interfaceC2763aB2 != null) {
                    C3875eM0 c3875eM1 = this.d;
                    if (c3875eM1 == null) {
                        cu4 = cu4;
                        c6298nP1 = C6298nP1.e;
                    } else {
                        C3875eM0 c3875eM2 = c3875eM1.p ^ true ? c3875eM1 : null;
                        if (c3875eM2 != null) {
                            int iD = this.b.d((int) (l().b >> 32));
                            int iD2 = this.b.d((int) (l().b & 4294967295L));
                            C3875eM0 c3875eM3 = this.d;
                            long jT = 0;
                            long jT2 = (c3875eM3 == null || (interfaceC7876tI0C4 = c3875eM3.c()) == null) ? 0L : interfaceC7876tI0C4.T(k(true));
                            C3875eM0 c3875eM4 = this.d;
                            if (c3875eM4 != null && (interfaceC7876tI0C3 = c3875eM4.c()) != null) {
                                jT = interfaceC7876tI0C3.T(k(false));
                            }
                            C3875eM0 c3875eM5 = this.d;
                            float f2 = 0.0f;
                            if (c3875eM5 == null || (interfaceC7876tI0C2 = c3875eM5.c()) == null) {
                                f = 0.0f;
                            } else {
                                HA2 ha2D = c3875eM2.d();
                                f = C1935Sp1.f(interfaceC7876tI0C2.T(R73.a(0.0f, (ha2D == null || (ga3 = ha2D.a) == null) ? 0.0f : ga3.c(iD).b)));
                            }
                            C3875eM0 c3875eM6 = this.d;
                            if (c3875eM6 != null && (interfaceC7876tI0C = c3875eM6.c()) != null) {
                                HA2 ha2D2 = c3875eM2.d();
                                f2 = C1935Sp1.f(interfaceC7876tI0C.T(R73.a(0.0f, (ha2D2 == null || (ga2 = ha2D2.a) == null) ? 0.0f : ga2.c(iD2).b)));
                            }
                            c6298nP1 = new C6298nP1(Math.min(C1935Sp1.e(jT2), C1935Sp1.e(jT)), Math.min(f, f2), Math.max(C1935Sp1.e(jT2), C1935Sp1.e(jT)), (c3875eM2.a.g.a() * 25) + Math.max(C1935Sp1.f(jT2), C1935Sp1.f(jT)));
                        } else {
                            cu4 = cu4;
                            c6298nP1 = C6298nP1.e;
                        }
                    }
                    ((C9029xc) interfaceC2763aB2).a(c6298nP1, cu2, cu, cu3, cu4);
                }
            }
        }
    }

    public final void u(boolean z) {
        C3875eM0 c3875eM0 = this.d;
        if (c3875eM0 != null) {
            c3875eM0.l.setValue(Boolean.valueOf(z));
        }
        if (z) {
            t();
        } else {
            m();
        }
    }
}
