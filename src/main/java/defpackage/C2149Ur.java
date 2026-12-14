package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Ur, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2149Ur implements InterfaceC2611Zc1 {
    public final X8 a;
    public final boolean b;

    public C2149Ur(X8 x8, boolean z) {
        this.a = x8;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2149Ur)) {
            return false;
        }
        C2149Ur c2149Ur = (C2149Ur) obj;
        return AbstractC2894ag3.b(this.a, c2149Ur.a) && this.b == c2149Ur.b;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        int iK;
        int iJ;
        AbstractC4380gE1 abstractC4380gE1B;
        boolean zIsEmpty = list.isEmpty();
        R50 r50 = R50.O;
        if (zIsEmpty) {
            return interfaceC3145bd1.q(C5772lS.k(j), C5772lS.j(j), r50, C9616zn.W);
        }
        long jB = this.b ? j : C5772lS.b(j, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(0);
            Object objI = interfaceC2299Wc1.i();
            C0070Ar c0070Ar = objI instanceof C0070Ar ? (C0070Ar) objI : null;
            if (c0070Ar != null ? c0070Ar.c0 : false) {
                iK = C5772lS.k(j);
                iJ = C5772lS.j(j);
                int iK2 = C5772lS.k(j);
                int iJ2 = C5772lS.j(j);
                if (!(iK2 >= 0 && iJ2 >= 0)) {
                    Bf3.r("width(" + iK2 + ") and height(" + iJ2 + ") must be >= 0");
                    throw null;
                }
                abstractC4380gE1B = interfaceC2299Wc1.b(AbstractC5848li3.i(iK2, iK2, iJ2, iJ2));
            } else {
                abstractC4380gE1B = interfaceC2299Wc1.b(jB);
                iK = Math.max(C5772lS.k(j), abstractC4380gE1B.O);
                iJ = Math.max(C5772lS.j(j), abstractC4380gE1B.P);
            }
            int i = iK;
            int i2 = iJ;
            return interfaceC3145bd1.q(i, i2, r50, new C1941Sr(abstractC4380gE1B, interfaceC2299Wc1, interfaceC3145bd1, i, i2, this));
        }
        AbstractC4380gE1[] abstractC4380gE1Arr = new AbstractC4380gE1[list.size()];
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        c5230jQ1.O = C5772lS.k(j);
        C5230jQ1 c5230jQ2 = new C5230jQ1();
        c5230jQ2.O = C5772lS.j(j);
        int size = list.size();
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) list.get(i3);
            Object objI2 = interfaceC2299Wc2.i();
            C0070Ar c0070Ar2 = objI2 instanceof C0070Ar ? (C0070Ar) objI2 : null;
            if (c0070Ar2 != null ? c0070Ar2.c0 : false) {
                z = true;
            } else {
                AbstractC4380gE1 abstractC4380gE1B2 = interfaceC2299Wc2.b(jB);
                abstractC4380gE1Arr[i3] = abstractC4380gE1B2;
                c5230jQ1.O = Math.max(c5230jQ1.O, abstractC4380gE1B2.O);
                c5230jQ2.O = Math.max(c5230jQ2.O, abstractC4380gE1B2.P);
            }
        }
        if (z) {
            int i4 = c5230jQ1.O;
            int i5 = i4 != Integer.MAX_VALUE ? i4 : 0;
            int i6 = c5230jQ2.O;
            long jA = AbstractC5848li3.a(i5, i4, i6 != Integer.MAX_VALUE ? i6 : 0, i6);
            int size2 = list.size();
            for (int i7 = 0; i7 < size2; i7++) {
                InterfaceC2299Wc1 interfaceC2299Wc3 = (InterfaceC2299Wc1) list.get(i7);
                Object objI3 = interfaceC2299Wc3.i();
                C0070Ar c0070Ar3 = objI3 instanceof C0070Ar ? (C0070Ar) objI3 : null;
                if (c0070Ar3 != null ? c0070Ar3.c0 : false) {
                    abstractC4380gE1Arr[i7] = interfaceC2299Wc3.b(jA);
                }
            }
        }
        return interfaceC3145bd1.q(c5230jQ1.O, c5230jQ2.O, r50, new C2045Tr(abstractC4380gE1Arr, list, interfaceC3145bd1, c5230jQ1, c5230jQ2, this, 0));
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ')';
    }
}
