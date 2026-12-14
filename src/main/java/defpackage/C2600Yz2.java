package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Yz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2600Yz2 {
    public final C0950Jd a;
    public final long b;
    public final GA2 c;
    public final InterfaceC2247Vp1 d;
    public final RA2 e;
    public long f;
    public final C0950Jd g;
    public final C6775pA2 h;
    public final HA2 i;

    public C2600Yz2(C6775pA2 c6775pA2, InterfaceC2247Vp1 interfaceC2247Vp1, HA2 ha2, RA2 ra2) {
        C0950Jd c0950Jd = c6775pA2.a;
        GA2 ga2 = ha2 != null ? ha2.a : null;
        long j = c6775pA2.b;
        this.a = c0950Jd;
        this.b = j;
        this.c = ga2;
        this.d = interfaceC2247Vp1;
        this.e = ra2;
        this.f = j;
        this.g = c0950Jd;
        this.h = c6775pA2;
        this.i = ha2;
    }

    public final List a(InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (!SA2.b(this.f)) {
            return AbstractC6820pM.i(new XM("", 0), new A52(SA2.e(this.f), SA2.e(this.f)));
        }
        InterfaceC9154y40 interfaceC9154y40 = (InterfaceC9154y40) interfaceC0139Bi0.k(this);
        if (interfaceC9154y40 != null) {
            return Collections.singletonList(interfaceC9154y40);
        }
        return null;
    }

    public final Integer b() {
        GA2 ga2 = this.c;
        if (ga2 == null) {
            return null;
        }
        int iD = SA2.d(this.f);
        InterfaceC2247Vp1 interfaceC2247Vp1 = this.d;
        return Integer.valueOf(interfaceC2247Vp1.c(ga2.e(ga2.f(interfaceC2247Vp1.d(iD)), true)));
    }

    public final Integer c() {
        GA2 ga2 = this.c;
        if (ga2 == null) {
            return null;
        }
        int iE = SA2.e(this.f);
        InterfaceC2247Vp1 interfaceC2247Vp1 = this.d;
        return Integer.valueOf(interfaceC2247Vp1.c(ga2.i(ga2.f(interfaceC2247Vp1.d(iE)))));
    }

    public final Integer d() {
        int length;
        GA2 ga2 = this.c;
        if (ga2 == null) {
            return null;
        }
        int iQ = q();
        while (true) {
            C0950Jd c0950Jd = this.a;
            if (iQ < c0950Jd.O.length()) {
                int length2 = this.g.O.length() - 1;
                if (iQ <= length2) {
                    length2 = iQ;
                }
                long jL = ga2.l(length2);
                int i = SA2.c;
                int i2 = (int) (jL & 4294967295L);
                if (i2 > iQ) {
                    length = this.d.c(i2);
                    break;
                }
                iQ++;
            } else {
                length = c0950Jd.O.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int iC;
        GA2 ga2 = this.c;
        if (ga2 == null) {
            return null;
        }
        for (int iQ = q(); iQ > 0; iQ--) {
            int length = this.g.O.length() - 1;
            if (iQ <= length) {
                length = iQ;
            }
            long jL = ga2.l(length);
            int i = SA2.c;
            int i2 = (int) (jL >> 32);
            if (i2 < iQ) {
                iC = this.d.c(i2);
                return Integer.valueOf(iC);
            }
        }
        iC = 0;
        return Integer.valueOf(iC);
    }

    public final boolean f() {
        GA2 ga2 = this.c;
        return (ga2 != null ? ga2.j(q()) : null) != EnumC6050mU1.P;
    }

    public final int g(GA2 ga2, int i) {
        int iQ = q();
        RA2 ra2 = this.e;
        if (ra2.a == null) {
            ra2.a = Float.valueOf(ga2.c(iQ).a);
        }
        int iF = ga2.f(iQ) + i;
        if (iF < 0) {
            return 0;
        }
        C7994tj1 c7994tj1 = ga2.b;
        if (iF >= c7994tj1.f) {
            return this.g.O.length();
        }
        float fB = c7994tj1.b(iF) - 1;
        Float f = ra2.a;
        float fFloatValue = f.floatValue();
        if ((f() && fFloatValue >= ga2.h(iF)) || (!f() && fFloatValue <= ga2.g(iF))) {
            return ga2.e(iF, true);
        }
        return this.d.c(c7994tj1.e(R73.a(f.floatValue(), fB)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public final int h(HA2 ha2, int i) {
        C6298nP1 c6298nP1P;
        InterfaceC7876tI0 interfaceC7876tI0 = ha2.b;
        if (interfaceC7876tI0 == null) {
            c6298nP1P = C6298nP1.e;
        } else {
            InterfaceC7876tI0 interfaceC7876tI1 = ha2.c;
            c6298nP1P = interfaceC7876tI1 != null ? interfaceC7876tI1.P(interfaceC7876tI0, true) : null;
            if (c6298nP1P == null) {
                c6298nP1P = C6298nP1.e;
            }
        }
        long j = this.h.b;
        int i2 = SA2.c;
        InterfaceC2247Vp1 interfaceC2247Vp1 = this.d;
        int iD = interfaceC2247Vp1.d((int) (j & 4294967295L));
        GA2 ga2 = ha2.a;
        C6298nP1 c6298nP1C = ga2.c(iD);
        return interfaceC2247Vp1.c(ga2.b.e(R73.a(c6298nP1C.a, (C2088Ub2.b(c6298nP1P.e()) * i) + c6298nP1C.b)));
    }

    public final void i() {
        C0950Jd c0950Jd = this.g;
        RA2 ra2 = this.e;
        ra2.a = null;
        if (c0950Jd.O.length() > 0) {
            if (f()) {
                ra2.a = null;
                if (c0950Jd.O.length() > 0) {
                    String str = c0950Jd.O;
                    long j = this.f;
                    int i = SA2.c;
                    int iC = AbstractC4882i63.c((int) (j & 4294967295L), str);
                    if (iC != -1) {
                        p(iC, iC);
                        return;
                    }
                    return;
                }
                return;
            }
            ra2.a = null;
            if (c0950Jd.O.length() > 0) {
                String str2 = c0950Jd.O;
                long j2 = this.f;
                int i2 = SA2.c;
                int iA = AbstractC4882i63.a((int) (j2 & 4294967295L), str2);
                if (iA != -1) {
                    p(iA, iA);
                }
            }
        }
    }

    public final void j() {
        this.e.a = null;
        C0950Jd c0950Jd = this.g;
        if (c0950Jd.O.length() > 0) {
            int iD = SA2.d(this.f);
            String str = c0950Jd.O;
            int iA = AbstractC4346g63.a(iD, str);
            if (iA == SA2.d(this.f) && iA != str.length()) {
                iA = AbstractC4346g63.a(iA + 1, str);
            }
            p(iA, iA);
        }
    }

    public final void k() {
        this.e.a = null;
        C0950Jd c0950Jd = this.g;
        if (c0950Jd.O.length() > 0) {
            int iE = SA2.e(this.f);
            String str = c0950Jd.O;
            int iB = AbstractC4346g63.b(iE, str);
            if (iB == SA2.e(this.f) && iB != 0) {
                iB = AbstractC4346g63.b(iB - 1, str);
            }
            p(iB, iB);
        }
    }

    public final void l() {
        C0950Jd c0950Jd = this.g;
        RA2 ra2 = this.e;
        ra2.a = null;
        if (c0950Jd.O.length() > 0) {
            if (f()) {
                ra2.a = null;
                if (c0950Jd.O.length() > 0) {
                    String str = c0950Jd.O;
                    long j = this.f;
                    int i = SA2.c;
                    int iA = AbstractC4882i63.a((int) (j & 4294967295L), str);
                    if (iA != -1) {
                        p(iA, iA);
                        return;
                    }
                    return;
                }
                return;
            }
            ra2.a = null;
            if (c0950Jd.O.length() > 0) {
                String str2 = c0950Jd.O;
                long j2 = this.f;
                int i2 = SA2.c;
                int iC = AbstractC4882i63.c((int) (j2 & 4294967295L), str2);
                if (iC != -1) {
                    p(iC, iC);
                }
            }
        }
    }

    public final void m() {
        Integer numB;
        this.e.a = null;
        if (this.g.O.length() <= 0 || (numB = b()) == null) {
            return;
        }
        int iIntValue = numB.intValue();
        p(iIntValue, iIntValue);
    }

    public final void n() {
        Integer numC;
        this.e.a = null;
        if (this.g.O.length() <= 0 || (numC = c()) == null) {
            return;
        }
        int iIntValue = numC.intValue();
        p(iIntValue, iIntValue);
    }

    public final void o() {
        if (this.g.O.length() > 0) {
            int i = SA2.c;
            this.f = Pa3.b((int) (this.b >> 32), (int) (this.f & 4294967295L));
        }
    }

    public final void p(int i, int i2) {
        this.f = Pa3.b(i, i2);
    }

    public final int q() {
        long j = this.f;
        int i = SA2.c;
        return this.d.d((int) (j & 4294967295L));
    }
}
