package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VT {
    public final C2628Zg2 a = new C2628Zg2();

    public static void b(VT vt, C7524s c7524s, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0) {
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        vt.getClass();
        vt.a.add(new JN(new UT(0, c7524s, c2527Yh1, null, interfaceC0035Ai0, z), true, 262103052));
    }

    public final void a(PT pt, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1320309496);
        int i2 = (i & 6) == 0 ? (c7639sQ.g(pt) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2628Zg2 c2628Zg2 = this.a;
            int size = c2628Zg2.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((InterfaceC0659Gi0) c2628Zg2.get(i3)).i(pt, c7639sQ, Integer.valueOf(i2 & 14));
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(this, pt, i, 15);
        }
    }
}
