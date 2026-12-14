package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: kB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5436kB extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5436kB(int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        long jD;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C1206Lp c1206Lp = C8289uq0.c0;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    MM mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 48);
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ, mp, mmA);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
                    int i2 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                    if (!z) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, c3118bX1B);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    c7639sQ.b0(684198392);
                    int i3 = 0;
                    while (true) {
                        int i4 = this.Q;
                        if (i3 < 9) {
                            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(a.m(c2527Yh1, 1), 9), RW1.a);
                            if (i3 < i4) {
                                jD = Qh3.d(this.R == 0 ? 4293516484L : 4282004786L);
                            } else {
                                jD = C0247Cj0.c;
                            }
                            AbstractC1837Rr.a(androidx.compose.foundation.a.b(interfaceC3170bi1A, jD, AbstractC5416k63.a), c7639sQ, 0);
                            i3++;
                        } else {
                            c7639sQ.r(false);
                            c7639sQ.r(true);
                            DA2.b(AbstractC5952m63.j(R.string.toolsui_carrom_score, new Object[]{String.valueOf(i4)}, c7639sQ), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.N, c7639sQ, 0, 1575936, 57338);
                            c7639sQ.r(true);
                        }
                    }
                }
                return UG2.a;
            default:
                ((Number) obj2).intValue();
                AbstractC2331Wk1.c(this.Q, Gf3.e(this.R | 1), (C7639sQ) obj);
                return UG2.a;
        }
    }
}
