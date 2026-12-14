package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HA2 {
    public final GA2 a;
    public InterfaceC7876tI0 b = null;
    public InterfaceC7876tI0 c;

    public HA2(GA2 ga2, InterfaceC7876tI0 interfaceC7876tI0) {
        this.a = ga2;
        this.c = interfaceC7876tI0;
    }

    public final long a(long j) {
        C6298nP1 c6298nP1P;
        InterfaceC7876tI0 interfaceC7876tI0 = this.b;
        C6298nP1 c6298nP1 = C6298nP1.e;
        if (interfaceC7876tI0 != null) {
            if (interfaceC7876tI0.J()) {
                InterfaceC7876tI0 interfaceC7876tI1 = this.c;
                c6298nP1P = interfaceC7876tI1 != null ? interfaceC7876tI1.P(interfaceC7876tI0, true) : null;
            } else {
                c6298nP1P = c6298nP1;
            }
            if (c6298nP1P != null) {
                c6298nP1 = c6298nP1P;
            }
        }
        float fE = C1935Sp1.e(j);
        float fE2 = c6298nP1.a;
        if (fE >= fE2) {
            float fE3 = C1935Sp1.e(j);
            fE2 = c6298nP1.c;
            if (fE3 <= fE2) {
                fE2 = C1935Sp1.e(j);
            }
        }
        float f = C1935Sp1.f(j);
        float f2 = c6298nP1.b;
        if (f >= f2) {
            float f3 = C1935Sp1.f(j);
            f2 = c6298nP1.d;
            if (f3 <= f2) {
                f2 = C1935Sp1.f(j);
            }
        }
        return R73.a(fE2, f2);
    }

    public final int b(long j, boolean z) {
        if (z) {
            j = a(j);
        }
        return this.a.b.e(d(j));
    }

    public final boolean c(long j) {
        long jD = d(a(j));
        float f = C1935Sp1.f(jD);
        GA2 ga2 = this.a;
        int iC = ga2.b.c(f);
        return C1935Sp1.e(jD) >= ga2.g(iC) && C1935Sp1.e(jD) <= ga2.h(iC);
    }

    public final long d(long j) {
        InterfaceC7876tI0 interfaceC7876tI0;
        InterfaceC7876tI0 interfaceC7876tI1 = this.b;
        if (interfaceC7876tI1 == null) {
            return j;
        }
        if (!interfaceC7876tI1.J()) {
            interfaceC7876tI1 = null;
        }
        if (interfaceC7876tI1 == null || (interfaceC7876tI0 = this.c) == null) {
            return j;
        }
        InterfaceC7876tI0 interfaceC7876tI2 = interfaceC7876tI0.J() ? interfaceC7876tI0 : null;
        return interfaceC7876tI2 == null ? j : interfaceC7876tI1.t(interfaceC7876tI2, j);
    }

    public final long e(long j) {
        InterfaceC7876tI0 interfaceC7876tI0;
        InterfaceC7876tI0 interfaceC7876tI1 = this.b;
        if (interfaceC7876tI1 == null) {
            return j;
        }
        if (!interfaceC7876tI1.J()) {
            interfaceC7876tI1 = null;
        }
        if (interfaceC7876tI1 == null || (interfaceC7876tI0 = this.c) == null) {
            return j;
        }
        InterfaceC7876tI0 interfaceC7876tI2 = interfaceC7876tI0.J() ? interfaceC7876tI0 : null;
        return interfaceC7876tI2 == null ? j : interfaceC7876tI2.t(interfaceC7876tI1, j);
    }
}
