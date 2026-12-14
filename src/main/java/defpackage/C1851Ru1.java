package defpackage;

/* JADX INFO: renamed from: Ru1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1851Ru1 extends AbstractC2371Wu1 {
    public static final C1851Ru1 c = new C1851Ru1(1, 0, 2);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        int iE = c1961Sw.e(0);
        int iO = c2878ad2.o();
        int i = c2878ad2.v;
        int iH = c2878ad2.H(c2878ad2.p(i), c2878ad2.b);
        int iF = c2878ad2.f(c2878ad2.p(i + 1), c2878ad2.b);
        for (int iMax = Math.max(iH, iF - iE); iMax < iF; iMax++) {
            Object obj = c2878ad2.c[c2878ad2.g(iMax)];
            if (obj instanceof C8185uS1) {
                c8711wQ.j(((C8185uS1) obj).a, iO - iMax, -1, -1);
            } else if (obj instanceof BO1) {
                ((BO1) obj).c();
            }
        }
        AbstractC5255jW2.l(iE > 0);
        int i2 = c2878ad2.v;
        int iH2 = c2878ad2.H(c2878ad2.p(i2), c2878ad2.b);
        int iF2 = c2878ad2.f(c2878ad2.p(i2 + 1), c2878ad2.b) - iE;
        AbstractC5255jW2.l(iF2 >= iH2);
        c2878ad2.E(iF2, iE, i2);
        int i3 = c2878ad2.i;
        if (i3 >= iH2) {
            c2878ad2.i = i3 - iE;
        }
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String b(int i) {
        return AbstractC8909x83.d(i, 0) ? "count" : super.b(i);
    }
}
