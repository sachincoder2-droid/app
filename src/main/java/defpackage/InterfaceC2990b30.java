package defpackage;

/* JADX INFO: renamed from: b30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2990b30 extends GY {
    static long C0(long j, long j2) {
        return AbstractC4986iW.a(C2088Ub2.d(j) - C1935Sp1.e(j2), C2088Ub2.b(j) - C1935Sp1.f(j2));
    }

    static /* synthetic */ void Q(InterfaceC2990b30 interfaceC2990b30, InterfaceC0620Fy1 interfaceC0620Fy1, long j, C8279un2 c8279un2, int i) {
        AbstractC3525d30 abstractC3525d30 = c8279un2;
        if ((i & 8) != 0) {
            abstractC3525d30 = C6892pd0.a;
        }
        interfaceC2990b30.i0(interfaceC0620Fy1, j, 1.0f, abstractC3525d30, null, 3);
    }

    static /* synthetic */ void W(InterfaceC2990b30 interfaceC2990b30, AbstractC9449z92 abstractC9449z92, float f, long j, int i) {
        if ((i & 4) != 0) {
            j = interfaceC2990b30.b0();
        }
        interfaceC2990b30.A0(abstractC9449z92, f, j, 1.0f, C6892pd0.a, null, 3);
    }

    static void d0(InterfaceC2990b30 interfaceC2990b30, long j, long j2, long j3, long j4, AbstractC3525d30 abstractC3525d30, int i) {
        long j5 = (i & 2) != 0 ? 0L : j2;
        interfaceC2990b30.N(j, j5, (i & 4) != 0 ? C0(interfaceC2990b30.d(), j5) : j3, j4, (i & 16) != 0 ? C6892pd0.a : abstractC3525d30, 1.0f, null, 3);
    }

    static /* synthetic */ void e0(InterfaceC2990b30 interfaceC2990b30, long j, long j2, long j3, float f, C8279un2 c8279un2, int i) {
        long j4 = (i & 2) != 0 ? 0L : j2;
        interfaceC2990b30.g0(j, j4, (i & 4) != 0 ? C0(interfaceC2990b30.d(), j4) : j3, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? C6892pd0.a : c8279un2, null, (i & 64) != 0 ? 3 : 0);
    }

    static void j(InterfaceC2990b30 interfaceC2990b30, C6613ob c6613ob, long j, long j2, long j3, long j4, float f, C0482Eq c0482Eq, int i, int i2) {
        interfaceC2990b30.y0(c6613ob, (i2 & 2) != 0 ? 0L : j, j2, (i2 & 8) != 0 ? 0L : j3, (i2 & 16) != 0 ? j2 : j4, (i2 & 32) != 0 ? 1.0f : f, C6892pd0.a, (i2 & 128) != 0 ? null : c0482Eq, 3, (i2 & 512) != 0 ? 1 : i);
    }

    static /* synthetic */ void k(InterfaceC2990b30 interfaceC2990b30, InterfaceC0620Fy1 interfaceC0620Fy1, AbstractC8032tt abstractC8032tt, float f, C8279un2 c8279un2, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        AbstractC3525d30 abstractC3525d30 = c8279un2;
        if ((i & 8) != 0) {
            abstractC3525d30 = C6892pd0.a;
        }
        interfaceC2990b30.U(interfaceC0620Fy1, abstractC8032tt, f2, abstractC3525d30, null, (i & 32) != 0 ? 3 : 0);
    }

    static void o0(InterfaceC2990b30 interfaceC2990b30, AbstractC8032tt abstractC8032tt, long j, long j2, long j3, float f, AbstractC3525d30 abstractC3525d30, int i) {
        long j4 = (i & 2) != 0 ? 0L : j;
        interfaceC2990b30.F(abstractC8032tt, j4, (i & 4) != 0 ? C0(interfaceC2990b30.d(), j4) : j2, j3, (i & 16) != 0 ? 1.0f : f, (i & 32) != 0 ? C6892pd0.a : abstractC3525d30, null, 3);
    }

    static /* synthetic */ void u0(InterfaceC2990b30 interfaceC2990b30, AbstractC8032tt abstractC8032tt, long j, long j2, float f, AbstractC3525d30 abstractC3525d30, int i) {
        long j3 = (i & 2) != 0 ? 0L : j;
        interfaceC2990b30.v0(abstractC8032tt, j3, (i & 4) != 0 ? C0(interfaceC2990b30.d(), j3) : j2, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? C6892pd0.a : abstractC3525d30, null, 3);
    }

    void A0(AbstractC9449z92 abstractC9449z92, float f, long j, float f2, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i);

    void E(C6613ob c6613ob, long j, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i);

    void F(AbstractC8032tt abstractC8032tt, long j, long j2, long j3, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i);

    void G(long j, float f, long j2, float f2, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i);

    C7398rW2 H();

    void N(long j, long j2, long j3, long j4, AbstractC3525d30 abstractC3525d30, float f, C0482Eq c0482Eq, int i);

    void U(InterfaceC0620Fy1 interfaceC0620Fy1, AbstractC8032tt abstractC8032tt, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i);

    default long b0() {
        return AbstractC4986iW.h(H().C());
    }

    default long d() {
        return H().C();
    }

    void g0(long j, long j2, long j3, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i);

    EnumC8144uI0 getLayoutDirection();

    void i0(InterfaceC0620Fy1 interfaceC0620Fy1, long j, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i);

    void j0(long j, float f, float f2, long j2, long j3, float f3, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i);

    void n(long j, long j2, long j3, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i);

    void v0(AbstractC8032tt abstractC8032tt, long j, long j2, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i);

    void y(long j, long j2, long j3, float f, int i, C1565Pb c1565Pb, float f2, C0482Eq c0482Eq, int i2);

    void y0(C6613ob c6613ob, long j, long j2, long j3, long j4, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i, int i2);

    void z(C4006eq2 c4006eq2, long j, long j2, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i);
}
