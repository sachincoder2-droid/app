package defpackage;

/* JADX INFO: renamed from: r32, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7275r32 implements InterfaceC0937Iz2 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public C7275r32(C4901iA2 c4901iA2, boolean z) {
        this.c = c4901iA2;
        this.b = z;
    }

    private final void f() {
    }

    private final void g(long j) {
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void a() {
        switch (this.a) {
            case 0:
                C7811t32 c7811t32 = (C7811t32) this.c;
                c7811t32.s = true;
                c7811t32.p();
                c7811t32.p.setValue(null);
                c7811t32.q.setValue(null);
                break;
            default:
                C4901iA2 c4901iA2 = (C4901iA2) this.c;
                C4901iA2.b(c4901iA2, null);
                C4901iA2.a(c4901iA2, null);
                c4901iA2.u(true);
                break;
        }
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void b() {
        switch (this.a) {
            case 0:
                C7811t32 c7811t32 = (C7811t32) this.c;
                c7811t32.s = true;
                c7811t32.p();
                c7811t32.p.setValue(null);
                c7811t32.q.setValue(null);
                break;
            default:
                C4901iA2 c4901iA2 = (C4901iA2) this.c;
                C4901iA2.b(c4901iA2, null);
                C4901iA2.a(c4901iA2, null);
                c4901iA2.u(true);
                break;
        }
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void c(long j) {
        switch (this.a) {
            case 0:
                C7811t32 c7811t32 = (C7811t32) this.c;
                if (c7811t32.c() == null) {
                    return;
                }
                R22 r22E = c7811t32.e();
                boolean z = this.b;
                Object objE = c7811t32.a.c.e((z ? r22E.a : r22E.b).c);
                if (objE == null) {
                    throw new IllegalStateException("SelectionRegistrar should contain the current selection's selectableIds".toString());
                }
                C9066xj1 c9066xj1 = (C9066xj1) objE;
                InterfaceC7876tI0 interfaceC7876tI0C = c9066xj1.c();
                if (interfaceC7876tI0C == null) {
                    throw new IllegalStateException("Current selectable should have layout coordinates.".toString());
                }
                long jA = c9066xj1.a(r22E, z);
                if (R73.h(jA)) {
                    return;
                }
                c7811t32.l.setValue(new C1935Sp1(c7811t32.j().t(interfaceC7876tI0C, AbstractC5132j32.a(jA))));
                c7811t32.m.setValue(new C1935Sp1(0L));
                return;
            default:
                return;
        }
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void d() {
        R22 r22E;
        InterfaceC7876tI0 interfaceC7876tI0C;
        HA2 ha2D;
        switch (this.a) {
            case 0:
                C7811t32 c7811t32 = (C7811t32) this.c;
                boolean z = this.b;
                if ((z ? (C1935Sp1) c7811t32.n.getValue() : (C1935Sp1) c7811t32.o.getValue()) != null && (r22E = c7811t32.e()) != null) {
                    C9066xj1 c9066xj1 = (C9066xj1) c7811t32.a.c.e((z ? r22E.a : r22E.b).c);
                    if (c9066xj1 != null && (interfaceC7876tI0C = c9066xj1.c()) != null) {
                        long jA = c9066xj1.a(r22E, z);
                        if (!R73.h(jA)) {
                            c7811t32.q.setValue(new C1935Sp1(c7811t32.j().t(interfaceC7876tI0C, AbstractC5132j32.a(jA))));
                            c7811t32.p.setValue(z ? EnumC5338jp0.P : EnumC5338jp0.Q);
                            c7811t32.s = false;
                            c7811t32.p();
                            break;
                        }
                    }
                }
                break;
            default:
                boolean z2 = this.b;
                EnumC5338jp0 enumC5338jp0 = z2 ? EnumC5338jp0.P : EnumC5338jp0.Q;
                C4901iA2 c4901iA2 = (C4901iA2) this.c;
                C4901iA2.b(c4901iA2, enumC5338jp0);
                long jA2 = AbstractC5132j32.a(c4901iA2.k(z2));
                C3875eM0 c3875eM0 = c4901iA2.d;
                if (c3875eM0 != null && (ha2D = c3875eM0.d()) != null) {
                    long jE = ha2D.e(jA2);
                    c4901iA2.m = jE;
                    c4901iA2.q.setValue(new C1935Sp1(jE));
                    c4901iA2.o = 0L;
                    c4901iA2.r = -1;
                    C3875eM0 c3875eM1 = c4901iA2.d;
                    if (c3875eM1 != null) {
                        c3875eM1.q.setValue(Boolean.TRUE);
                    }
                    c4901iA2.u(false);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void e(long j) {
        switch (this.a) {
            case 0:
                C7811t32 c7811t32 = (C7811t32) this.c;
                if (c7811t32.c() != null) {
                    C9126xy1 c9126xy1 = c7811t32.m;
                    c9126xy1.setValue(new C1935Sp1(C1935Sp1.i(((C1935Sp1) c9126xy1.getValue()).a, j)));
                    C9126xy1 c9126xy2 = c7811t32.l;
                    long jI = C1935Sp1.i(((C1935Sp1) c9126xy2.getValue()).a, ((C1935Sp1) c9126xy1.getValue()).a);
                    if (c7811t32.o(jI, ((C1935Sp1) c9126xy2.getValue()).a, this.b, C6536oI.k0)) {
                        c9126xy2.setValue(new C1935Sp1(jI));
                        c9126xy1.setValue(new C1935Sp1(0L));
                    }
                    break;
                }
                break;
            default:
                C4901iA2 c4901iA2 = (C4901iA2) this.c;
                long jI2 = C1935Sp1.i(c4901iA2.o, j);
                c4901iA2.o = jI2;
                c4901iA2.q.setValue(new C1935Sp1(C1935Sp1.i(c4901iA2.m, jI2)));
                C6775pA2 c6775pA2L = c4901iA2.l();
                C1935Sp1 c1935Sp1I = c4901iA2.i();
                C4901iA2.c(c4901iA2, c6775pA2L, c1935Sp1I.a, false, this.b, C6536oI.k0, true);
                c4901iA2.u(false);
                break;
        }
    }

    @Override // defpackage.InterfaceC0937Iz2
    public final void onCancel() {
        switch (this.a) {
            case 0:
                C7811t32 c7811t32 = (C7811t32) this.c;
                c7811t32.s = true;
                c7811t32.p();
                c7811t32.p.setValue(null);
                c7811t32.q.setValue(null);
                break;
        }
    }

    public C7275r32(boolean z, C7811t32 c7811t32) {
        this.b = z;
        this.c = c7811t32;
    }
}
