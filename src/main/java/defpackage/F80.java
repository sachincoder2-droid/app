package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class F80 implements JJ1 {
    public final int a;
    public final InterfaceC2232Vl2 b;
    public final InterfaceC0555Fi0 c;
    public final C5963m9 d;
    public final C5963m9 e;
    public final PU2 f;
    public final PU2 g;
    public final C6231n9 h;
    public final C6231n9 i;
    public final QU2 j;
    public final QU2 k;

    public F80(GY gy, int i, InterfaceC6123mk1 interfaceC6123mk1, C7808t3 c7808t3) {
        int iV = gy.V(AbstractC5831lf1.a);
        this.a = i;
        this.b = interfaceC6123mk1;
        this.c = c7808t3;
        C1206Lp c1206Lp = C8289uq0.a0;
        this.d = new C5963m9(c1206Lp, c1206Lp, 0);
        C1206Lp c1206Lp2 = C8289uq0.c0;
        this.e = new C5963m9(c1206Lp2, c1206Lp2, 0);
        this.f = new PU2(AbstractC8292ur.c, 0);
        this.g = new PU2(AbstractC8292ur.d, 0);
        C1309Mp c1309Mp = C8289uq0.X;
        C1309Mp c1309Mp2 = C8289uq0.Z;
        this.h = new C6231n9(c1309Mp, c1309Mp2, 0);
        this.i = new C6231n9(c1309Mp2, c1309Mp, 0);
        this.j = new QU2(c1309Mp, iV);
        this.k = new QU2(c1309Mp2, iV);
    }

    @Override // defpackage.JJ1
    public final long a(C2765aC0 c2765aC0, long j, EnumC8144uI0 enumC8144uI0, long j2) {
        long j3;
        int iA;
        int i;
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.b;
        if (interfaceC2232Vl2 != null) {
            interfaceC2232Vl2.getValue();
        }
        char c = ' ';
        long jA = Mf3.a((int) (j >> 32), ((int) (j & 4294967295L)) + this.a);
        int i2 = (int) (jA >> 32);
        List listI = AbstractC6820pM.i(this.d, this.e, ((int) (c2765aC0.a() >> 32)) < i2 / 2 ? this.f : this.g);
        int size = listI.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                j3 = jA;
                iA = 0;
                break;
            }
            int i4 = (int) (j2 >> c);
            int i5 = i3;
            int i6 = i2;
            int i7 = size;
            j3 = jA;
            iA = ((InterfaceC8510vf1) listI.get(i3)).a(c2765aC0, jA, i4, enumC8144uI0);
            if (i5 == AbstractC6820pM.f(listI) || (iA >= 0 && i4 + iA <= i6)) {
                break;
            }
            i3 = i5 + 1;
            i2 = i6;
            size = i7;
            jA = j3;
            c = ' ';
        }
        long j4 = j3;
        int i8 = (int) (j4 & 4294967295L);
        List listI2 = AbstractC6820pM.i(this.h, this.i, ((int) (c2765aC0.a() & 4294967295L)) < i8 / 2 ? this.j : this.k);
        int size2 = listI2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            int i10 = (int) (j2 & 4294967295L);
            int iA2 = ((InterfaceC8778wf1) listI2.get(i9)).a(c2765aC0, j4, i10);
            if (i9 == AbstractC6820pM.f(listI2) || (iA2 >= 0 && i10 + iA2 <= i8)) {
                i = iA2;
                long jA2 = Kf3.a(iA, i);
                this.c.j(c2765aC0, Lf3.a(jA2, j2));
                return jA2;
            }
        }
        i = 0;
        long jA3 = Kf3.a(iA, i);
        this.c.j(c2765aC0, Lf3.a(jA3, j2));
        return jA3;
    }
}
