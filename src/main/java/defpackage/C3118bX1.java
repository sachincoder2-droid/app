package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: renamed from: bX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3118bX1 implements InterfaceC2611Zc1, YW1 {
    public final InterfaceC6916pi a;
    public final C1309Mp b;

    public C3118bX1(InterfaceC6916pi interfaceC6916pi, C1309Mp c1309Mp) {
        this.a = interfaceC6916pi;
        this.b = c1309Mp;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int a(JC0 jc0, List list, int i) {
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
                int iMin2 = Math.min(interfaceC2299Wc1.Z(Reader.READ_DONE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC2299Wc1.e(iMin2));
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
                iMax = Math.max(iMax, interfaceC2299Wc2.e(iRound != Integer.MAX_VALUE ? Math.round(iRound * fB2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int b(JC0 jc0, List list, int i) {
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
            int iZ = interfaceC2299Wc1.Z(i);
            if (fB == 0.0f) {
                i2 += iZ;
            } else if (fB > 0.0f) {
                f += fB;
                iMax = Math.max(iMax, Math.round(iZ / fB));
            }
        }
        return ((list.size() - 1) * iV) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.YW1
    public final void c(int i, int[] iArr, int[] iArr2, InterfaceC3145bd1 interfaceC3145bd1) {
        this.a.j(interfaceC3145bd1, i, iArr, interfaceC3145bd1.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.YW1
    public final long d(int i, int i2, int i3, boolean z) {
        return AbstractC2850aX1.a(i, i2, i3, z);
    }

    @Override // defpackage.YW1
    public final int e(AbstractC4380gE1 abstractC4380gE1) {
        return abstractC4380gE1.P;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3118bX1)) {
            return false;
        }
        C3118bX1 c3118bX1 = (C3118bX1) obj;
        return AbstractC2894ag3.b(this.a, c3118bX1.a) && AbstractC2894ag3.b(this.b, c3118bX1.b);
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final InterfaceC2877ad1 f(InterfaceC3145bd1 interfaceC3145bd1, List list, long j) {
        return Yg3.c(this, C5772lS.k(j), C5772lS.j(j), C5772lS.i(j), C5772lS.h(j), interfaceC3145bd1.V(this.a.b()), interfaceC3145bd1, list, new AbstractC4380gE1[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.InterfaceC2611Zc1
    public final int g(JC0 jc0, List list, int i) {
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
                int iMin2 = Math.min(interfaceC2299Wc1.Z(Reader.READ_DONE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC2299Wc1.a0(iMin2));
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
                iMax = Math.max(iMax, interfaceC2299Wc2.a0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fB2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.YW1
    public final int h(AbstractC4380gE1 abstractC4380gE1) {
        return abstractC4380gE1.O;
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
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC2299Wc1 interfaceC2299Wc1 = (InterfaceC2299Wc1) list.get(i3);
            float fB = Vg3.b(Vg3.a(interfaceC2299Wc1));
            int iX = interfaceC2299Wc1.X(i);
            if (fB == 0.0f) {
                i2 += iX;
            } else if (fB > 0.0f) {
                f += fB;
                iMax = Math.max(iMax, Math.round(iX / fB));
            }
        }
        return ((list.size() - 1) * iV) + Math.round(iMax * f) + i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.YW1
    public final InterfaceC2877ad1 j(AbstractC4380gE1[] abstractC4380gE1Arr, InterfaceC3145bd1 interfaceC3145bd1, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        return interfaceC3145bd1.q(i, i2, R50.O, new QY(i2, 4, (Serializable) iArr, (Object) abstractC4380gE1Arr, (Object) this));
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.a + ", verticalAlignment=" + this.b + ')';
    }
}
