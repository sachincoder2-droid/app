package defpackage;

import java.util.HashMap;

/* JADX INFO: renamed from: Rr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1837Rr {
    public static final HashMap a = c(true);
    public static final HashMap b = c(false);
    public static final C2497Ya c = C2497Ya.e;

    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-211209833);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int i3 = c7639sQ.P;
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1);
            AB1 ab1N = c7639sQ.n();
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1733Qr(interfaceC3170bi1, i, 0);
        }
    }

    public static final void b(AbstractC4112fE1 abstractC4112fE1, AbstractC4380gE1 abstractC4380gE1, InterfaceC2299Wc1 interfaceC2299Wc1, EnumC8144uI0 enumC8144uI0, int i, int i2, X8 x8) {
        X8 x9;
        Object objI = interfaceC2299Wc1.i();
        C0070Ar c0070Ar = objI instanceof C0070Ar ? (C0070Ar) objI : null;
        AbstractC4112fE1.e(abstractC4112fE1, abstractC4380gE1, ((c0070Ar == null || (x9 = c0070Ar.b0) == null) ? x8 : x9).a(Mf3.a(abstractC4380gE1.O, abstractC4380gE1.P), Mf3.a(i, i2), enumC8144uI0));
    }

    public static final HashMap c(boolean z) {
        HashMap map = new HashMap(9);
        d(map, z, C8289uq0.O);
        d(map, z, C8289uq0.P);
        d(map, z, C8289uq0.Q);
        d(map, z, C8289uq0.R);
        d(map, z, C8289uq0.S);
        d(map, z, C8289uq0.T);
        d(map, z, C8289uq0.U);
        d(map, z, C8289uq0.V);
        d(map, z, C8289uq0.W);
        return map;
    }

    public static final void d(HashMap map, boolean z, C1413Np c1413Np) {
        map.put(c1413Np, new C2149Ur(c1413Np, z));
    }

    public static final InterfaceC2611Zc1 e(X8 x8, boolean z) {
        InterfaceC2611Zc1 interfaceC2611Zc1 = (InterfaceC2611Zc1) (z ? a : b).get(x8);
        return interfaceC2611Zc1 == null ? new C2149Ur(x8, z) : interfaceC2611Zc1;
    }
}
