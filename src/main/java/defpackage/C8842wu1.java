package defpackage;

/* JADX INFO: renamed from: wu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8842wu1 extends AbstractC2371Wu1 {
    public static final C8842wu1 c = new C8842wu1(0, 2, 1);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        int i;
        int iX;
        C3033bC0 c3033bC0 = (C3033bC0) c1961Sw.f(0);
        int iC = c2878ad2.c((C5695l9) c1961Sw.f(1));
        AbstractC5255jW2.l(c2878ad2.t < iC);
        G83.m(c2878ad2, interfaceC5041ii, iC);
        int i2 = c2878ad2.t;
        int iZ = c2878ad2.v;
        while (iZ >= 0) {
            if (AbstractC9264yU0.v(c2878ad2.p(iZ), c2878ad2.b)) {
                break;
            } else {
                iZ = c2878ad2.z(iZ, c2878ad2.b);
            }
        }
        int iQ = iZ + 1;
        int iF = 0;
        while (iQ < i2) {
            if (c2878ad2.r(i2, iQ)) {
                if (AbstractC9264yU0.v(c2878ad2.p(iQ), c2878ad2.b)) {
                    iF = 0;
                }
                iQ++;
            } else {
                if (AbstractC9264yU0.v(c2878ad2.p(iQ), c2878ad2.b)) {
                    iX = 1;
                } else {
                    iX = AbstractC9264yU0.x(c2878ad2.p(iQ), c2878ad2.b);
                }
                iF += iX;
                iQ += c2878ad2.q(iQ);
            }
        }
        while (true) {
            i = c2878ad2.t;
            if (i >= iC) {
                break;
            }
            if (c2878ad2.r(iC, i)) {
                int i3 = c2878ad2.t;
                if (i3 < c2878ad2.u) {
                    if (AbstractC9264yU0.v(c2878ad2.p(i3), c2878ad2.b)) {
                        interfaceC5041ii.b(c2878ad2.y(c2878ad2.t));
                        iF = 0;
                    }
                }
                c2878ad2.K();
            } else {
                iF += c2878ad2.F();
            }
        }
        AbstractC5255jW2.l(i == iC);
        c3033bC0.a = iF;
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        if (AbstractC9445z83.a(i, 0)) {
            return "effectiveNodeIndexOut";
        }
        return AbstractC9445z83.a(i, 1) ? "anchor" : super.c(i);
    }
}
