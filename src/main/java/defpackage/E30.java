package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class E30 implements JJ1 {
    public final long a;
    public final GY b;
    public final int c;
    public final InterfaceC0555Fi0 d;
    public final C5963m9 e;
    public final C5963m9 f;
    public final PU2 g;
    public final PU2 h;
    public final C6231n9 i;
    public final C6231n9 j;
    public final C6231n9 k;
    public final QU2 l;
    public final QU2 m;

    public E30(long j, GY gy, C7808t3 c7808t3) {
        int iV = gy.V(AbstractC5831lf1.a);
        this.a = j;
        this.b = gy;
        this.c = iV;
        this.d = c7808t3;
        int iV2 = gy.V(Float.intBitsToFloat((int) (j >> 32)));
        C1206Lp c1206Lp = C8289uq0.a0;
        this.e = new C5963m9(c1206Lp, c1206Lp, iV2);
        C1206Lp c1206Lp2 = C8289uq0.c0;
        this.f = new C5963m9(c1206Lp2, c1206Lp2, iV2);
        this.g = new PU2(AbstractC8292ur.c, 0);
        this.h = new PU2(AbstractC8292ur.d, 0);
        int iV3 = gy.V(Float.intBitsToFloat((int) (j & 4294967295L)));
        C1309Mp c1309Mp = C8289uq0.X;
        C1309Mp c1309Mp2 = C8289uq0.Z;
        this.i = new C6231n9(c1309Mp, c1309Mp2, iV3);
        this.j = new C6231n9(c1309Mp2, c1309Mp, iV3);
        this.k = new C6231n9(C8289uq0.Y, c1309Mp, iV3);
        this.l = new QU2(c1309Mp, iV);
        this.m = new QU2(c1309Mp2, iV);
    }

    @Override // defpackage.JJ1
    public final long a(C2765aC0 c2765aC0, long j, EnumC8144uI0 enumC8144uI0, long j2) {
        int iA;
        int iA2;
        int i;
        int i2 = (int) (j >> 32);
        List listI = AbstractC6820pM.i(this.e, this.f, ((int) (c2765aC0.a() >> 32)) < i2 / 2 ? this.g : this.h);
        int size = listI.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                iA = 0;
                break;
            }
            int i4 = (int) (j2 >> 32);
            int i5 = size;
            int i6 = i3;
            List list = listI;
            int i7 = i2;
            iA = ((InterfaceC8510vf1) listI.get(i3)).a(c2765aC0, j, i4, enumC8144uI0);
            if (i6 == AbstractC6820pM.f(list) || (iA >= 0 && i4 + iA <= i7)) {
                break;
            }
            i3 = i6 + 1;
            size = i5;
            i2 = i7;
            listI = list;
        }
        int i8 = (int) (j & 4294967295L);
        List listI2 = AbstractC6820pM.i(this.i, this.j, this.k, ((int) (c2765aC0.a() & 4294967295L)) < i8 / 2 ? this.l : this.m);
        int size2 = listI2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            int i10 = (int) (j2 & 4294967295L);
            iA2 = ((InterfaceC8778wf1) listI2.get(i9)).a(c2765aC0, j, i10);
            if (i9 == AbstractC6820pM.f(listI2) || (iA2 >= (i = this.c) && i10 + iA2 <= i8 - i)) {
                long jA = Kf3.a(iA, iA2);
                this.d.j(c2765aC0, Lf3.a(jA, j2));
                return jA;
            }
        }
        iA2 = 0;
        long jA2 = Kf3.a(iA, iA2);
        this.d.j(c2765aC0, Lf3.a(jA2, j2));
        return jA2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E30)) {
            return false;
        }
        E30 e30 = (E30) obj;
        return this.a == e30.a && AbstractC2894ag3.b(this.b, e30.b) && this.c == e30.c && AbstractC2894ag3.b(this.d, e30.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC0707Gu0.q(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) M10.a(this.a)) + ", density=" + this.b + ", verticalMargin=" + this.c + ", onPositionCalculated=" + this.d + ')';
    }
}
