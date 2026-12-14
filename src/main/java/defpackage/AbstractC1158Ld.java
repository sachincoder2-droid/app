package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1158Ld {
    public static final C5911ly1 a;

    static {
        Q50 q50 = Q50.O;
        a = new C5911ly1(q50, q50);
    }

    public static final void a(C0950Jd c0950Jd, List list, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1794596951);
        int i2 = (i & 6) == 0 ? (c7639sQ.g(c0950Jd) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(list) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                C0846Id c0846Id = (C0846Id) list.get(i3);
                InterfaceC0659Gi0 interfaceC0659Gi0 = (InterfaceC0659Gi0) c0846Id.a;
                C2497Ya c2497Ya = C2497Ya.d;
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                int i4 = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                Ve3.g(c7639sQ, C4962iQ.f, c2497Ya);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                interfaceC0659Gi0.i(c0950Jd.subSequence(c0846Id.b, c0846Id.c).O, c7639sQ, 0);
                c7639sQ.r(true);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(c0950Jd, list, i, 4);
        }
    }
}
