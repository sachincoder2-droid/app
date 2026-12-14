package defpackage;

/* JADX INFO: renamed from: ud0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8231ud0 {
    public static final float a = AbstractC8499vd0.a;

    public static J22 a(long j, long j2, long j3, long j4, C7639sQ c7639sQ, int i) {
        long j5 = (i & 1) != 0 ? C8427vM.h : j;
        long j6 = (i & 2) != 0 ? C8427vM.h : j2;
        long j7 = C8427vM.h;
        long j8 = (i & 512) != 0 ? j7 : j4;
        J22 j22B = b((AM) c7639sQ.l(BM.a));
        if (j5 == 16) {
            j5 = j22B.a;
        }
        long j9 = j5;
        if (j6 == 16) {
            j6 = j22B.b;
        }
        long j10 = j6;
        long j11 = j7 != 16 ? j7 : j22B.c;
        long j12 = j7 != 16 ? j7 : j22B.d;
        long j13 = j7 != 16 ? j7 : j22B.e;
        long j14 = j7 != 16 ? j7 : j22B.f;
        long j15 = j7 != 16 ? j7 : j22B.g;
        long j16 = j7 != 16 ? j7 : j22B.h;
        long j17 = j3 != 16 ? j3 : j22B.i;
        long j18 = j7 != 16 ? j7 : j22B.j;
        if (j8 == 16) {
            j8 = j22B.k;
        }
        long j19 = j8;
        long j20 = j7 != 16 ? j7 : j22B.l;
        if (j7 == 16) {
            j7 = j22B.m;
        }
        return new J22(j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j7);
    }

    public static J22 b(AM am) {
        J22 j22 = am.O;
        if (j22 != null) {
            return j22;
        }
        long j = C8427vM.g;
        long jC = BM.c(am, AbstractC8499vd0.r);
        int i = AbstractC8499vd0.u;
        long jC2 = BM.c(am, i);
        long jC3 = BM.c(am, i);
        long jB = C8427vM.b(0.38f, BM.c(am, 18));
        int i2 = AbstractC8499vd0.s;
        long jC4 = BM.c(am, i2);
        float f = AbstractC8499vd0.k;
        long jB2 = C8427vM.b(f, jC4);
        long jB3 = C8427vM.b(f, BM.c(am, i2));
        long jC5 = BM.c(am, AbstractC8499vd0.n);
        long jB4 = C8427vM.b(AbstractC8499vd0.d, BM.c(am, AbstractC8499vd0.l));
        long jC6 = BM.c(am, AbstractC8499vd0.q);
        int i3 = AbstractC8499vd0.t;
        J22 j23 = new J22(j, jC, jC2, jC3, j, jB, jB2, jB3, jC5, jB4, jC6, BM.c(am, i3), BM.c(am, i3));
        am.O = j23;
        return j23;
    }
}
