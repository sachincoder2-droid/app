package defpackage;

/* JADX INFO: renamed from: ky1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5643ky1 extends AbstractC2902ai1 implements BI0, InterfaceC2722a30 {
    public AbstractC5375jy1 b0;
    public boolean c0;
    public X8 d0;
    public InterfaceC6312nT e0;
    public float f0;
    public C0482Eq g0;

    public static boolean R0(long j) {
        if (!C2088Ub2.a(j, 9205357640488583168L)) {
            float fB = C2088Ub2.b(j);
            if (!Float.isInfinite(fB) && !Float.isNaN(fB)) {
                return true;
            }
        }
        return false;
    }

    public static boolean S0(long j) {
        if (!C2088Ub2.a(j, 9205357640488583168L)) {
            float fD = C2088Ub2.d(j);
            if (!Float.isInfinite(fD) && !Float.isNaN(fD)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    public final boolean Q0() {
        return this.c0 && this.b0.d() != 9205357640488583168L;
    }

    public final long T0(long j) {
        boolean z = false;
        boolean z2 = C5772lS.e(j) && C5772lS.d(j);
        if (C5772lS.g(j) && C5772lS.f(j)) {
            z = true;
        }
        if ((!Q0() && z2) || z) {
            return C5772lS.b(j, C5772lS.i(j), 0, C5772lS.h(j), 0, 10);
        }
        long jD = this.b0.d();
        long jA = AbstractC4986iW.a(AbstractC5848li3.h(S0(jD) ? Math.round(C2088Ub2.d(jD)) : C5772lS.k(j), j), AbstractC5848li3.g(R0(jD) ? Math.round(C2088Ub2.b(jD)) : C5772lS.j(j), j));
        if (Q0()) {
            long jA2 = AbstractC4986iW.a(!S0(this.b0.d()) ? C2088Ub2.d(jA) : C2088Ub2.d(this.b0.d()), !R0(this.b0.d()) ? C2088Ub2.b(jA) : C2088Ub2.b(this.b0.d()));
            jA = (C2088Ub2.d(jA) == 0.0f || C2088Ub2.b(jA) == 0.0f) ? 0L : AbstractC4773hh3.g(jA2, this.e0.e(jA2, jA));
        }
        return C5772lS.b(j, AbstractC5848li3.h(Math.round(C2088Ub2.d(jA)), j), 0, AbstractC5848li3.g(Math.round(C2088Ub2.b(jA)), j), 0, 10);
    }

    @Override // defpackage.BI0
    public final int b(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        if (!Q0()) {
            return interfaceC2299Wc1.Z(i);
        }
        long jT0 = T0(AbstractC5848li3.b(0, i, 7));
        return Math.max(C5772lS.k(jT0), interfaceC2299Wc1.Z(i));
    }

    @Override // defpackage.BI0
    public final int c(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        if (!Q0()) {
            return interfaceC2299Wc1.X(i);
        }
        long jT0 = T0(AbstractC5848li3.b(0, i, 7));
        return Math.max(C5772lS.k(jT0), interfaceC2299Wc1.X(i));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    @Override // defpackage.InterfaceC2722a30
    public final void e(JI0 ji0) {
        long jG;
        long jD = this.b0.d();
        long jA = AbstractC4986iW.a(S0(jD) ? C2088Ub2.d(jD) : C2088Ub2.d(ji0.O.d()), R0(jD) ? C2088Ub2.b(jD) : C2088Ub2.b(ji0.O.d()));
        if (C2088Ub2.d(ji0.O.d()) == 0.0f) {
            jG = 0;
        } else {
            C4898iA c4898iA = ji0.O;
            if (C2088Ub2.b(c4898iA.d()) == 0.0f) {
                jG = 0;
            } else {
                jG = AbstractC4773hh3.g(jA, this.e0.e(jA, c4898iA.d()));
            }
        }
        long j = jG;
        X8 x8 = this.d0;
        long jA2 = Mf3.a(Math.round(C2088Ub2.d(j)), Math.round(C2088Ub2.b(j)));
        C4898iA c4898iA2 = ji0.O;
        long jA3 = x8.a(jA2, Mf3.a(Math.round(C2088Ub2.d(c4898iA2.d())), Math.round(C2088Ub2.b(c4898iA2.d()))), ji0.getLayoutDirection());
        float f = (int) (jA3 >> 32);
        float f2 = (int) (jA3 & 4294967295L);
        ((LW1) ji0.O.P.P).M(f, f2);
        try {
            this.b0.c(ji0, j, this.f0, this.g0);
            ((LW1) ji0.O.P.P).M(-f, -f2);
            ji0.b();
        } catch (Throwable th) {
            ((LW1) ji0.O.P.P).M(-f, -f2);
            throw th;
        }
    }

    @Override // defpackage.BI0
    public final int g(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        if (!Q0()) {
            return interfaceC2299Wc1.a0(i);
        }
        long jT0 = T0(AbstractC5848li3.b(i, 0, 13));
        return Math.max(C5772lS.j(jT0), interfaceC2299Wc1.a0(i));
    }

    @Override // defpackage.BI0
    public final InterfaceC2877ad1 h(InterfaceC3145bd1 interfaceC3145bd1, InterfaceC2299Wc1 interfaceC2299Wc1, long j) {
        AbstractC4380gE1 abstractC4380gE1B = interfaceC2299Wc1.b(T0(j));
        return interfaceC3145bd1.q(abstractC4380gE1B.O, abstractC4380gE1B.P, R50.O, new C3940ec(abstractC4380gE1B, 8));
    }

    @Override // defpackage.BI0
    public final int i(JC0 jc0, InterfaceC2299Wc1 interfaceC2299Wc1, int i) {
        if (!Q0()) {
            return interfaceC2299Wc1.e(i);
        }
        long jT0 = T0(AbstractC5848li3.b(i, 0, 13));
        return Math.max(C5772lS.j(jT0), interfaceC2299Wc1.e(i));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.b0 + ", sizeToIntrinsics=" + this.c0 + ", alignment=" + this.d0 + ", alpha=" + this.f0 + ", colorFilter=" + this.g0 + ')';
    }
}
