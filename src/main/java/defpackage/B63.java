package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class B63 {
    public static final B63 f = new B63(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public B63(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static B63 b() {
        return new B63(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iC;
        int iD;
        int iC2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iC3 = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int i6 = i4 << 3;
                        X23 x23 = (X23) this.c[i2];
                        int iC4 = C3528d33.c(i6);
                        int iG = x23.g();
                        iC3 = C3528d33.c(iG) + iG + iC4 + iC3;
                    } else if (i5 == 3) {
                        int iC5 = C3528d33.c(i4 << 3);
                        iC = iC5 + iC5;
                        iD = ((B63) this.c[i2]).a();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(new C6210n43());
                        }
                        ((Integer) this.c[i2]).getClass();
                        iC2 = C3528d33.c(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).getClass();
                    iC2 = C3528d33.c(i4 << 3) + 8;
                }
                iC3 = iC2 + iC3;
            } else {
                int i7 = i4 << 3;
                long jLongValue = ((Long) this.c[i2]).longValue();
                iC = C3528d33.c(i7);
                iD = C3528d33.d(jLongValue);
            }
            iC3 = iD + iC + iC3;
        }
        this.d = iC3;
        return iC3;
    }

    public final void c(int i, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        e(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void d(RF0 rf0) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    rf0.Y(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    rf0.U(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    rf0.P(i4, (X23) obj);
                } else if (i3 == 3) {
                    ((C3528d33) rf0.P).o(i4, 3);
                    ((B63) obj).d(rf0);
                    ((C3528d33) rf0.P).o(i4, 4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new C6210n43());
                    }
                    rf0.T(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void e(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof B63)) {
            return false;
        }
        B63 b63 = (B63) obj;
        int i = this.a;
        if (i == b63.a) {
            int[] iArr = this.b;
            int[] iArr2 = b63.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = b63.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
