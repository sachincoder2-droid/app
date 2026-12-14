package defpackage;

import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: lc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5814lc extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ InterfaceC2455Xp1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5814lc(long j, boolean z, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC2455Xp1 interfaceC2455Xp1) {
        super(2);
        this.P = j;
        this.Q = z;
        this.R = interfaceC3170bi1;
        this.S = interfaceC2455Xp1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            long j = this.P;
            C6536oI c6536oI = C6300nQ.a;
            InterfaceC2455Xp1 interfaceC2455Xp1 = this.S;
            boolean z = this.Q;
            if (j != 9205357640488583168L) {
                c7639sQ.b0(-837727128);
                InterfaceC6916pi interfaceC6916pi = z ? AbstractC7864tF0.b : AbstractC7864tF0.a;
                InterfaceC3170bi1 interfaceC3170bi1K = d.k(this.R, N10.b(j), N10.a(j), 0.0f, 0.0f, 12);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(interfaceC6916pi, C8289uq0.X, c7639sQ, 0);
                int i = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1K);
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
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                    AbstractC6494o8.n(i, c7639sQ, i, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                boolean zI = c7639sQ.i(interfaceC2455Xp1);
                Object objQ = c7639sQ.Q();
                if (zI || objQ == c6536oI) {
                    objQ = new C5546kc(interfaceC2455Xp1, 0);
                    c7639sQ.l0(objQ);
                }
                AbstractC7951ta3.c(6, c7639sQ, (InterfaceC0035Ai0) objQ, c2527Yh1, z);
                c7639sQ.r(true);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-836867312);
                boolean zI2 = c7639sQ.i(interfaceC2455Xp1);
                Object objQ2 = c7639sQ.Q();
                if (zI2 || objQ2 == c6536oI) {
                    objQ2 = new C5546kc(interfaceC2455Xp1, 1);
                    c7639sQ.l0(objQ2);
                }
                AbstractC7951ta3.c(0, c7639sQ, (InterfaceC0035Ai0) objQ2, this.R, z);
                c7639sQ.r(false);
            }
        }
        return UG2.a;
    }
}
