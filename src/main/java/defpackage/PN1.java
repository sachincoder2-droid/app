package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PN1 {
    public static final ON1 O = new ON1();
    public static final AbstractC5918m0 P;

    static {
        Integer num = ND0.a;
        P = (num == null || num.intValue() >= 34) ? new C8937xF1() : new C4209fc0();
    }

    public abstract int a(int i);

    public boolean b() {
        return a(1) != 0;
    }

    public double c() {
        return ((((long) a(26)) << 27) + ((long) a(27))) / 9.007199254740992E15d;
    }

    public float d() {
        return a(24) / 1.6777216E7f;
    }

    public abstract int e();

    public int f(int i) {
        return g(0, i);
    }

    public int g(int i, int i2) {
        int iE;
        int i3;
        int iA;
        if (i2 <= i) {
            throw new IllegalArgumentException(("Random range is empty: [" + Integer.valueOf(i) + ", " + Integer.valueOf(i2) + ").").toString());
        }
        int i4 = i2 - i;
        if (i4 > 0 || i4 == Integer.MIN_VALUE) {
            if (((-i4) & i4) == i4) {
                iA = a(31 - Integer.numberOfLeadingZeros(i4));
            } else {
                do {
                    iE = e() >>> 1;
                    i3 = iE % i4;
                } while ((i4 - 1) + (iE - i3) < 0);
                iA = i3;
            }
            return i + iA;
        }
        while (true) {
            int iE2 = e();
            if (i <= iE2 && iE2 < i2) {
                return iE2;
            }
        }
    }

    public long h() {
        return (((long) e()) << 32) + ((long) e());
    }

    public long i(long j) {
        return j(0L, j);
    }

    public long j(long j, long j2) {
        long jH;
        long j3;
        long jA;
        int iE;
        if (j2 <= j) {
            throw new IllegalArgumentException(("Random range is empty: [" + Long.valueOf(j) + ", " + Long.valueOf(j2) + ").").toString());
        }
        long j4 = j2 - j;
        if (j4 > 0) {
            if (((-j4) & j4) == j4) {
                int i = (int) j4;
                int i2 = (int) (j4 >>> 32);
                if (i != 0) {
                    iE = a(31 - Integer.numberOfLeadingZeros(i));
                } else if (i2 == 1) {
                    iE = e();
                } else {
                    jA = (((long) a(31 - Integer.numberOfLeadingZeros(i2))) << 32) + (((long) e()) & 4294967295L);
                }
                jA = ((long) iE) & 4294967295L;
            } else {
                do {
                    jH = h() >>> 1;
                    j3 = jH % j4;
                } while ((j4 - 1) + (jH - j3) < 0);
                jA = j3;
            }
            return j + jA;
        }
        while (true) {
            long jH2 = h();
            if (j <= jH2 && jH2 < j2) {
                return jH2;
            }
        }
    }
}
