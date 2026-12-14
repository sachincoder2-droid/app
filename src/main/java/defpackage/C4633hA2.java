package defpackage;

/* JADX INFO: renamed from: hA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4633hA2 implements InterfaceC0937Iz2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ C4901iA2 b;

    public /* synthetic */ C4633hA2(C4901iA2 c4901iA2, int i) {
        this.a = i;
        this.b = c4901iA2;
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void j() {
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void a() {
        switch (this.a) {
            case 0:
                C4901iA2 c4901iA2 = this.b;
                C4901iA2.b(c4901iA2, null);
                C4901iA2.a(c4901iA2, null);
                break;
            default:
                i();
                break;
        }
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void b() {
        switch (this.a) {
            case 0:
                C4901iA2 c4901iA2 = this.b;
                C4901iA2.b(c4901iA2, null);
                C4901iA2.a(c4901iA2, null);
                break;
        }
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void c(long j) {
        HA2 ha2D;
        HA2 ha2D2;
        HA2 ha2D3;
        switch (this.a) {
            case 0:
                C4901iA2 c4901iA2 = this.b;
                long jA = AbstractC5132j32.a(c4901iA2.k(true));
                C3875eM0 c3875eM0 = c4901iA2.d;
                if (c3875eM0 != null && (ha2D = c3875eM0.d()) != null) {
                    long jE = ha2D.e(jA);
                    c4901iA2.m = jE;
                    c4901iA2.q.setValue(new C1935Sp1(jE));
                    c4901iA2.o = 0L;
                    c4901iA2.p.setValue(EnumC5338jp0.O);
                    c4901iA2.u(false);
                    break;
                }
                break;
            default:
                C4901iA2 c4901iA3 = this.b;
                if (c4901iA3.j()) {
                    C9126xy1 c9126xy1 = c4901iA3.p;
                    if (((EnumC5338jp0) c9126xy1.getValue()) == null) {
                        c9126xy1.setValue(EnumC5338jp0.Q);
                        c4901iA3.r = -1;
                        c4901iA3.m();
                        C3875eM0 c3875eM1 = c4901iA3.d;
                        if (c3875eM1 == null || (ha2D3 = c3875eM1.d()) == null || !ha2D3.c(j)) {
                            C3875eM0 c3875eM2 = c4901iA3.d;
                            if (c3875eM2 != null && (ha2D2 = c3875eM2.d()) != null) {
                                int iC = c4901iA3.b.c(ha2D2.b(j, true));
                                C6775pA2 c6775pA2E = C4901iA2.e(c4901iA3.l().a, Pa3.b(iC, iC));
                                c4901iA3.h(false);
                                InterfaceC2142Up0 interfaceC2142Up0 = c4901iA3.i;
                                if (interfaceC2142Up0 != null) {
                                    ((C3046bF1) interfaceC2142Up0).a(9);
                                }
                                c4901iA3.c.k(c6775pA2E);
                            }
                        } else if (c4901iA3.l().a.O.length() != 0) {
                            c4901iA3.h(false);
                            c4901iA3.n = Integer.valueOf((int) (C4901iA2.c(c4901iA3, C6775pA2.a(c4901iA3.l(), null, SA2.b, 5), j, true, false, C6536oI.i0, true) >> 32));
                        }
                        c4901iA3.r(EnumC6410np0.O);
                        c4901iA3.m = j;
                        c4901iA3.q.setValue(new C1935Sp1(j));
                        c4901iA3.o = 0L;
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void d() {
        int i = this.a;
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void e(long j) {
        HA2 ha2D;
        InterfaceC2142Up0 interfaceC2142Up0;
        HA2 ha2D2;
        switch (this.a) {
            case 0:
                C4901iA2 c4901iA2 = this.b;
                c4901iA2.o = C1935Sp1.i(c4901iA2.o, j);
                C3875eM0 c3875eM0 = c4901iA2.d;
                if (c3875eM0 != null && (ha2D = c3875eM0.d()) != null) {
                    c4901iA2.q.setValue(new C1935Sp1(C1935Sp1.i(c4901iA2.m, c4901iA2.o)));
                    int iC = c4901iA2.b.c(ha2D.b(c4901iA2.i().a, true));
                    long jB = Pa3.b(iC, iC);
                    if (!SA2.a(jB, c4901iA2.l().b)) {
                        C3875eM0 c3875eM1 = c4901iA2.d;
                        if ((c3875eM1 == null || ((Boolean) c3875eM1.q.getValue()).booleanValue()) && (interfaceC2142Up0 = c4901iA2.i) != null) {
                            ((C3046bF1) interfaceC2142Up0).a(9);
                        }
                        c4901iA2.c.k(C4901iA2.e(c4901iA2.l().a, jB));
                        break;
                    }
                }
                break;
            default:
                C4901iA2 c4901iA3 = this.b;
                if (c4901iA3.j() && c4901iA3.l().a.O.length() != 0) {
                    c4901iA3.o = C1935Sp1.i(c4901iA3.o, j);
                    C3875eM0 c3875eM2 = c4901iA3.d;
                    if (c3875eM2 != null && (ha2D2 = c3875eM2.d()) != null) {
                        c4901iA3.q.setValue(new C1935Sp1(C1935Sp1.i(c4901iA3.m, c4901iA3.o)));
                        Integer num = c4901iA3.n;
                        S22 s22 = C6536oI.i0;
                        if (num != null || ha2D2.c(c4901iA3.i().a)) {
                            Integer num2 = c4901iA3.n;
                            int iIntValue = num2 != null ? num2.intValue() : ha2D2.b(c4901iA3.m, false);
                            int iB = ha2D2.b(c4901iA3.i().a, false);
                            if (c4901iA3.n != null || iIntValue != iB) {
                                C4901iA2.c(c4901iA3, c4901iA3.l(), c4901iA3.i().a, false, false, s22, true);
                            }
                        } else {
                            if (c4901iA3.b.c(ha2D2.b(c4901iA3.m, true)) == c4901iA3.b.c(ha2D2.b(c4901iA3.i().a, true))) {
                                s22 = C6536oI.h0;
                            }
                            C4901iA2.c(c4901iA3, c4901iA3.l(), c4901iA3.i().a, false, false, s22, true);
                        }
                        int i = SA2.c;
                    }
                    c4901iA3.u(false);
                    break;
                }
                break;
        }
    }

    public void i() {
        C4901iA2 c4901iA2 = this.b;
        C4901iA2.b(c4901iA2, null);
        c4901iA2.q.setValue(null);
        c4901iA2.u(true);
        c4901iA2.n = null;
        boolean zB = SA2.b(c4901iA2.l().b);
        c4901iA2.r(zB ? EnumC6410np0.Q : EnumC6410np0.P);
        C3875eM0 c3875eM0 = c4901iA2.d;
        if (c3875eM0 != null) {
            c3875eM0.m.setValue(Boolean.valueOf(!zB && AbstractC7951ta3.f(c4901iA2, true)));
        }
        C3875eM0 c3875eM1 = c4901iA2.d;
        if (c3875eM1 != null) {
            c3875eM1.n.setValue(Boolean.valueOf(!zB && AbstractC7951ta3.f(c4901iA2, false)));
        }
        C3875eM0 c3875eM2 = c4901iA2.d;
        if (c3875eM2 == null) {
            return;
        }
        c3875eM2.o.setValue(Boolean.valueOf(zB && AbstractC7951ta3.f(c4901iA2, true)));
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void onCancel() {
        switch (this.a) {
            case 0:
                break;
            default:
                i();
                break;
        }
    }
}
