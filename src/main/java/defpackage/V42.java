package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class V42 {
    public static final byte[] w = new byte[0];
    public int j;
    public int l;
    public boolean n;
    public int o;
    public boolean p;
    public boolean q;
    public long r;
    public long s;
    public int t;
    public long u;
    public final int a = 24000;
    public final int b = 480;
    public final int c = ((24000 * 100) / 1000) * 2;
    public final int d = ((24000 * 20) / 1000) * 2;
    public final int e = ((24000 * 30) / 1000) * 2;
    public final int f = ((24000 * 5) / 1000) * 2;
    public final int g = 50;
    public int v = 1;
    public final C5347jr1 h = new C5347jr1();
    public int[] i = new int[64];
    public final byte[] k = new byte[480];
    public final C5347jr1 m = new C5347jr1();

    public static int c(byte[] bArr, int i, int i2) {
        int i3 = (i2 & (-2)) + i;
        int i4 = 0;
        while (i < i3) {
            int i5 = (bArr[i] & 255) | (bArr[i + 1] << 8);
            if (i5 < 0) {
                i5 = -i5;
            }
            if (i5 > i4) {
                i4 = i5;
            }
            i += 2;
        }
        return i4;
    }

    public final void a(long j) {
        boolean z = false;
        this.h.b = 0;
        this.j = 0;
        this.l = 0;
        this.n = false;
        this.o = 0;
        if (this.q && (-((this.r / 1000) - j)) <= 1500) {
            z = true;
        }
        this.v = z ? 3 : 2;
        this.p = z;
        if (z) {
            this.t++;
        }
    }

    public final byte[] b(long j) {
        C5347jr1 c5347jr1 = this.m;
        if (c5347jr1.b == 0) {
            return w;
        }
        if (this.p) {
            this.p = false;
            this.u = Math.max(this.u, -((this.r / 1000) - j));
        }
        long j2 = j * 1000;
        if (!this.q || this.r < j2) {
            this.r = j2;
        }
        long j3 = this.r;
        int i = c5347jr1.b;
        this.r = ((((long) i) * 1000000) / (((long) this.a) * 2)) + j3;
        this.q = true;
        byte[] bArrCopyOf = Arrays.copyOf(c5347jr1.a, i);
        c5347jr1.b = 0;
        return bArrCopyOf;
    }

    public final C6107mh d() {
        long j = (this.s * 1000) / (((long) this.a) * 2);
        int i = this.t;
        long j2 = this.u;
        C6107mh c6107mh = new C6107mh();
        c6107mh.a = j;
        c6107mh.c = i;
        c6107mh.b = j2;
        this.s = 0L;
        this.t = 0;
        this.u = 0L;
        return c6107mh;
    }

    public final void e(byte[] bArr, int i, int i2) {
        int iC = AbstractC0094Ax.C(this.v);
        C5347jr1 c5347jr1 = this.m;
        if (iC != 0) {
            if (iC == 1) {
                c5347jr1.a(bArr, i, i2);
                if (c(bArr, i, i2) > 1000) {
                    this.v = 4;
                    this.n = true;
                    return;
                }
                return;
            }
            C5347jr1 c5347jr2 = this.h;
            if (iC == 2) {
                c5347jr2.a(bArr, i, i2);
                int iC2 = c(bArr, i, i2);
                int i3 = this.j;
                int[] iArr = this.i;
                if (i3 == iArr.length) {
                    this.i = Arrays.copyOf(iArr, iArr.length * 2);
                }
                int[] iArr2 = this.i;
                int i4 = this.j;
                int i5 = i4 + 1;
                this.j = i5;
                iArr2[i4] = iC2;
                if (iC2 <= 1000) {
                    if (i5 >= this.g) {
                        c5347jr1.getClass();
                        c5347jr1.a(c5347jr2.a, 0, c5347jr2.b);
                        c5347jr2.b = 0;
                        this.j = 0;
                        this.v = 5;
                        return;
                    }
                    return;
                }
                while (i4 > 0 && this.i[i4 - 1] > 130) {
                    i4--;
                }
                int i6 = i4 * this.b;
                int iMax = Math.max(0, i6 - this.d);
                byte[] bArr2 = c5347jr2.a;
                int iMin = Math.min(this.f, i6 - iMax) / 2;
                int i7 = 0;
                while (i7 < iMin) {
                    int i8 = (i7 * 2) + iMax;
                    i7++;
                    int i9 = i8 + 1;
                    int i10 = (int) (((double) ((bArr2[i8] & 255) | (bArr2[i9] << 8))) * (((double) i7) / ((double) iMin)));
                    bArr2[i8] = (byte) i10;
                    bArr2[i9] = (byte) (i10 >> 8);
                }
                c5347jr1.a(c5347jr2.a, iMax, c5347jr2.b - iMax);
                this.s += (long) iMax;
                c5347jr2.b = 0;
                this.j = 0;
                this.v = 4;
                this.n = true;
                this.o = 0;
                return;
            }
            if (iC == 3) {
                int iC3 = c(bArr, i, i2);
                if (iC3 > 1000) {
                    c5347jr1.getClass();
                    c5347jr1.a(c5347jr2.a, 0, c5347jr2.b);
                    c5347jr2.b = 0;
                    c5347jr1.a(bArr, i, i2);
                    this.n = true;
                    this.o = 0;
                    return;
                }
                if (iC3 <= 130 || !this.n) {
                    c5347jr2.a(bArr, i, i2);
                    this.n = false;
                    return;
                } else {
                    c5347jr1.a(bArr, i, i2);
                    this.o = 0;
                    return;
                }
            }
            if (iC != 4) {
                return;
            }
        }
        c5347jr1.a(bArr, i, i2);
    }
}
