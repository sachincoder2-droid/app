package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: Gr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0697Gr2 {
    public static final C0697Gr2 a = new C0697Gr2();

    public final void a(float f, int i, long j, C7639sQ c7639sQ, InterfaceC3170bi1 interfaceC3170bi1) {
        int i2;
        c7639sQ.d0(-1498258020);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 = i2 | 176;
        }
        if ((i3 & 147) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.X();
            if ((i & 1) == 0 || c7639sQ.D()) {
                f = AbstractC2802aL1.a;
                j = BM.d(26, c7639sQ);
            } else {
                c7639sQ.V();
            }
            c7639sQ.s();
            AbstractC1837Rr.a(a.b(d.f(d.d(interfaceC3170bi1, 1.0f), f), j, AbstractC5416k63.a), c7639sQ, 0);
        }
        float f2 = f;
        long j2 = j;
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0593Fr2(this, interfaceC3170bi1, f2, j2, i);
        }
    }
}
