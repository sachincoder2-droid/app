package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MM implements InterfaceC2611Zc1, YW1 {
    public final InterfaceC7451ri a;
    public final W8 b;

    public MM(InterfaceC7451ri interfaceC7451ri, W8 w8) {
        this.a = interfaceC7451ri;
        this.b = w8;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int a(JC0 jc0, List list, int i) {
        int iV = jc0.V(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(i3);
            float fB = Vg3.b(Vg3.a(interfaceC2299Wc1));
            int iE = interfaceC2299Wc1.e(i);
            if (fB == 0.0f) {
                i2 += iE;
            } else if (fB > 0.0f) {
                f += fB;
                iMax = Math.max(iMax, Math.round(iE / fB));
            }
        }
        return ((list.size() - 1) * iV) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int b(JC0 jc0, List list, int i) {
        int iV = jc0.V(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iV, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(i2);
            float fB = Vg3.b(Vg3.a(interfaceC2299Wc1));
            if (fB == 0.0f) {
                int iMin2 = Math.min(interfaceC2299Wc1.e(Reader.READ_DONE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC2299Wc1.Z(iMin2));
            } else if (fB > 0.0f) {
                f += fB;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) list.get(i3);
            float fB2 = Vg3.b(Vg3.a(interfaceC2299Wc2));
            if (fB2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC2299Wc2.Z(iRound != Integer.MAX_VALUE ? Math.round(iRound * fB2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.YW1
    public final void c(int i, int[] iArr, int[] iArr2, InterfaceC3145bd1 interfaceC3145bd1) {
        this.a.o(interfaceC3145bd1, i, iArr, iArr2);
    }

    @Override // defpackage.YW1
    public final long d(int i, int i2, int i3, boolean z) {
        return KM.b(i, i2, i3, z);
    }

    @Override // defpackage.YW1
    public final int e(AbstractC4380gE1 abstractC4380gE1) {
        return abstractC4380gE1.O;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MM)) {
            return false;
        }
        MM mm = (MM) obj;
        return AbstractC2894ag3.b(this.a, mm.a) && AbstractC2894ag3.b(this.b, mm.b);
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        return Yg3.c(this, C5772lS.j(j), C5772lS.k(j), C5772lS.h(j), C5772lS.i(j), interfaceC3145bd1.V(this.a.b()), interfaceC3145bd1, list, new AbstractC4380gE1[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int g(JC0 jc0, List list, int i) {
        int iV = jc0.V(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(i3);
            float fB = Vg3.b(Vg3.a(interfaceC2299Wc1));
            int iA0 = interfaceC2299Wc1.a0(i);
            if (fB == 0.0f) {
                i2 += iA0;
            } else if (fB > 0.0f) {
                f += fB;
                iMax = Math.max(iMax, Math.round(iA0 / fB));
            }
        }
        return ((list.size() - 1) * iV) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.YW1
    public final int h(AbstractC4380gE1 abstractC4380gE1) {
        return abstractC4380gE1.P;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int i(JC0 jc0, List list, int i) {
        int iV = jc0.V(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iV, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(i2);
            float fB = Vg3.b(Vg3.a(interfaceC2299Wc1));
            if (fB == 0.0f) {
                int iMin2 = Math.min(interfaceC2299Wc1.e(Reader.READ_DONE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC2299Wc1.X(iMin2));
            } else if (fB > 0.0f) {
                f += fB;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            InterfaceC2299Wc1 interfaceC2299Wc2 = (InterfaceC2299Wc1) list.get(i3);
            float fB2 = Vg3.b(Vg3.a(interfaceC2299Wc2));
            if (fB2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC2299Wc2.X(iRound != Integer.MAX_VALUE ? Math.round(iRound * fB2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.YW1
    public final InterfaceC2877ad1 j(AbstractC4380gE1[] abstractC4380gE1Arr, InterfaceC3145bd1 interfaceC3145bd1, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        return interfaceC3145bd1.q(i2, i, R50.O, new LM(abstractC4380gE1Arr, this, i2, interfaceC3145bd1, iArr));
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + ')';
    }
}
