package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class HJ2 {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final C9078xm1 e;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public float m;
    public final C8791wi n;
    public int o;

    public HJ2(C9078xm1 c9078xm1, int i) {
        c9078xm1 = (i & 16) != 0 ? null : c9078xm1;
        this.a = 800L;
        this.b = 150L;
        this.c = 400;
        this.d = 30000L;
        this.e = c9078xm1;
        this.m = 0.005f;
        this.n = new C8791wi();
    }

    public final void a() {
        C9078xm1 c9078xm1 = this.e;
        if (c9078xm1 != null) {
            float f = c9078xm1.i;
            float f2 = c9078xm1.k > 0 ? c9078xm1.j : Float.NaN;
            if (!Float.isNaN(f) && (Float.isNaN(f2) || f >= f2 - c9078xm1.a)) {
                c9078xm1.j = f;
                c9078xm1.k = c9078xm1.d;
            }
            c9078xm1.b();
        }
        this.f = false;
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.k = 0L;
        this.l = 0L;
        this.n.clear();
        this.o = 0;
    }

    public final AbstractC3424cf3 b(byte[] bArr) {
        int iD;
        int length = bArr.length;
        EJ2 ej2 = EJ2.a;
        if (length < 2) {
            return ej2;
        }
        long jC = AbstractC9316yf3.c(bArr.length / 32, 1L);
        C9078xm1 c9078xm1 = this.e;
        if (c9078xm1 != null) {
            long j = c9078xm1.k;
            if (j > 0) {
                c9078xm1.k = j - jC;
            }
        }
        double d = 0.0d;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= bArr.length) {
                break;
            }
            int i4 = (bArr[i3] << 8) | (bArr[i] & 255);
            d += (double) (i4 * i4);
            i2++;
            i += 2;
        }
        float fH = i2 != 0 ? AbstractC9316yf3.h((float) (Math.sqrt(d / ((double) i2)) / 32768.0d), 0.0f, 1.0f) : 0.0f;
        float fMax = Math.max(0.012f, this.m * 3.0f);
        float fMax2 = Math.max(0.008f, this.m * 1.8f);
        if (this.f) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            this.l += jC;
            if (fH < fMax2) {
                iD = 0;
            } else {
                iD = c9078xm1 == null ? 1 : c9078xm1.d(fH);
            }
            int i5 = iD == 0 ? -1 : GJ2.a[AbstractC0094Ax.C(iD)];
            if (i5 == -1) {
                this.h += jC;
            } else if (i5 != 1) {
                this.h = 0L;
                this.i += jC;
                if (iD == 1) {
                    this.j += jC;
                }
                if (c9078xm1 != null) {
                    c9078xm1.h += jC;
                    c9078xm1.a(bArr, fMax2);
                    c9078xm1.i = c9078xm1.c();
                }
            } else {
                this.h += jC;
                this.k += jC;
            }
            long j2 = this.h;
            boolean z = j2 >= this.a;
            boolean z2 = this.l >= this.d;
            if (!z && !z2) {
                return new DJ2(bArrCopyOf, this.i, this.j);
            }
            long j3 = this.i;
            long j4 = this.k;
            float fC = c();
            a();
            return new CJ2(bArrCopyOf, j3, z2 && !z, j2, j4, fC);
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr, bArr.length);
        C8791wi c8791wi = this.n;
        c8791wi.h(bArrCopyOf2);
        this.o += bArr.length;
        int i6 = this.c * 32;
        while (true) {
            int i7 = this.o;
            if (i7 <= i6 || c8791wi.Q <= 1) {
                break;
            }
            this.o = i7 - ((byte[]) c8791wi.o()).length;
        }
        if (fH >= fMax) {
            long j5 = this.g + jC;
            this.g = j5;
            if (j5 >= this.b) {
                this.f = true;
                this.h = 0L;
                this.i = j5;
                this.k = 0L;
                List listQ0 = AbstractC6552oM.q0(c8791wi);
                if (c9078xm1 != null) {
                    long j6 = this.g;
                    c9078xm1.b();
                    c9078xm1.h = j6;
                    Iterator it = listQ0.iterator();
                    while (it.hasNext()) {
                        c9078xm1.a((byte[]) it.next(), fMax2);
                    }
                    c9078xm1.i = c9078xm1.c();
                }
                this.j = (c9078xm1 == null || c9078xm1.d(fH) == 1) ? this.g : 0L;
                this.l = this.o / 32;
                c8791wi.clear();
                this.o = 0;
                return new FJ2(listQ0);
            }
        } else {
            this.g = 0L;
            float f = this.m;
            this.m = AbstractC9316yf3.h(fH < f ? AbstractC6494o8.c(fH, f, 0.25f, f) : AbstractC6494o8.c(fH, f, 0.02f, f), 0.002f, 0.08f);
        }
        return ej2;
    }

    public final float c() {
        C9078xm1 c9078xm1;
        if (!this.f || (c9078xm1 = this.e) == null) {
            return Float.NaN;
        }
        return c9078xm1.i;
    }
}
