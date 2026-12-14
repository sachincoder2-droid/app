package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: Wo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2345Wo {
    public int A;
    public final C2449Xo a;
    public String b;
    public long c;
    public final long[] d;
    public final int[] e;
    public final float[] f;
    public final boolean[] g;
    public int h;
    public int i;
    public long j;
    public long k;
    public int l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public int s;
    public int t;
    public int u;
    public long v;
    public int w;
    public long x;
    public long y;
    public long z;

    public /* synthetic */ C2345Wo() {
        this(new C2449Xo(4, 150, 7, 0.4f, 3, 40, 300, 280, 20, 200, 3, 0.5f, false, 30, 280, 100, 60, 40, 220, 6.0f, 0.5f, 1200L, 50L, 400, 1, 2, 600, 300, 30000, 2000, 50, 10));
    }

    public final void a(long j, String str) {
        this.A = 3;
        this.x = j;
        long j2 = this.m;
        if (j2 != -2305843009213693952L && j2 > this.j) {
            this.j = j2;
        }
        this.l = 0;
        this.i = 0;
        this.b = AbstractC1329Mu.h("commit ", str);
    }

    public final int b(long j) {
        long j2 = this.m;
        long j3 = this.q;
        C2449Xo c2449Xo = this.a;
        long j4 = (((long) c2449Xo.F) + j3) - this.c;
        if (j2 != -2305843009213693952L && j2 - j3 <= c2449Xo.p && j3 >= this.p && j4 >= c2449Xo.o) {
            a(j, AbstractC6079mb1.d(j4, "max_verify speech_ms="));
            return 3;
        }
        if (j2 == -2305843009213693952L) {
            j2 = this.p;
        }
        f(j2, j, "max_verify speech_ms=" + j4 + " clean_ms=" + this.r);
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e5  */
    public final int c(C1721Qo c1721Qo, float f, long j) {
        int i;
        int[] iArr;
        boolean[] zArr;
        long[] jArr;
        int i2;
        int i3;
        C2449Xo c2449Xo;
        int iB;
        C2345Wo c2345Wo = this;
        long j2 = c1721Qo.a / 1000000;
        c2345Wo.m = j2;
        long j3 = c2345Wo.y;
        if (j3 != -2305843009213693952L && j > j3) {
            long j4 = j - j3;
            if (j4 <= 400) {
                long j5 = c2345Wo.z;
                if (j4 < j5) {
                    j4 = j5 - ((j5 - j4) / ((long) 16));
                }
                c2345Wo.z = j4;
            }
        }
        if (j3 == -2305843009213693952L || j > j3) {
            c2345Wo.y = j;
        }
        e(f, c1721Qo.b, j2, c1721Qo.e);
        int i4 = c2345Wo.A;
        C2449Xo c2449Xo2 = c2345Wo.a;
        boolean z = c1721Qo.d;
        if (i4 == 3) {
            if (j - c2345Wo.x >= c2449Xo2.C) {
                g();
            } else {
                if (!z) {
                    return 1;
                }
                long j6 = c2345Wo.j;
                boolean z2 = j6 != -2305843009213693952L && j2 - j6 >= ((long) c2449Xo2.B);
                c2345Wo.j = j2;
                if (!z2) {
                    return 1;
                }
                g();
                e(f, c1721Qo.b, j2, c1721Qo.e);
                c2345Wo.j = j2;
            }
        }
        int iC = AbstractC0094Ax.C(c2345Wo.A);
        if (iC != 0) {
            if (iC != 1) {
                if (iC == 2) {
                    return 1;
                }
                throw new C6288nN();
            }
            if (z != 0) {
                c2345Wo.j = j2;
            }
            if (j2 >= c2345Wo.p || j2 < c2345Wo.v + ((long) c2449Xo2.j)) {
                c2449Xo = c2449Xo2;
            } else {
                int i5 = z ? 0 : c2345Wo.w + 1;
                c2345Wo.w = i5;
                if (i5 >= 2) {
                    c2345Wo.p = j2;
                    c2449Xo = c2449Xo2;
                    c2345Wo.o = Math.min(c2345Wo.o, (j2 - ((long) c2449Xo.i)) - ((long) c2449Xo.F));
                } else {
                    c2449Xo = c2449Xo2;
                }
            }
            long j7 = c2345Wo.p;
            boolean z3 = j2 >= j7;
            int i6 = c1721Qo.b;
            if (z3 ? !(f >= 0.0f ? f < c2449Xo.l || (c2449Xo.m && i6 < c2449Xo.k) : i6 < c2449Xo.k) : !(c1721Qo.e || i6 < c2449Xo.e)) {
                if (j2 > c2345Wo.q) {
                    c2345Wo.q = j2;
                }
                c2345Wo.s++;
                if (z3) {
                    c2345Wo.r += c2449Xo.F;
                } else {
                    c2345Wo.t += i6;
                    c2345Wo.u++;
                }
            }
            long j8 = c2345Wo.q;
            int i7 = c2449Xo.F;
            C2449Xo c2449Xo3 = c2449Xo;
            long j9 = (((long) i7) + j8) - c2345Wo.c;
            int i8 = c2345Wo.r;
            int i9 = c2449Xo3.n;
            int i10 = c2449Xo3.o;
            if (i8 < i9 || j9 < i10) {
                if (j - c2345Wo.n >= (c2449Xo3.v - c2449Xo3.w) - c2345Wo.z) {
                    iB = c2345Wo.b(j);
                } else if (j2 < j7 + ((long) c2449Xo3.q) || j2 - j8 < c2449Xo3.p) {
                    iB = 1;
                } else {
                    float fMax = (c2345Wo.s * i7) / Math.max(j9, i7);
                    if (j9 >= i10 && fMax >= c2449Xo3.u) {
                        long jMin = Math.min(c2345Wo.o, c2345Wo.v + ((long) c2449Xo3.s));
                        long j10 = c2345Wo.q;
                        if (j10 <= jMin - ((long) c2449Xo3.r)) {
                            StringBuilder sbA = AbstractC2868ab2.a(j9, "B speech_ms=", " ended_ms_before_her=");
                            sbA.append(jMin - j10);
                            c2345Wo.a(j, sbA.toString());
                        } else {
                            int i11 = c2345Wo.u;
                            float f2 = i11 > 0 ? c2345Wo.t / i11 : 0.0f;
                            if (f2 >= c2449Xo3.t) {
                                c2345Wo.a(j, "C speech_ms=" + j9 + " mean_bands=" + String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1)));
                            }
                        }
                    }
                    f(j2, j, "over speech_ms=" + j9 + " clean_ms=" + c2345Wo.r);
                    iB = 4;
                }
                return iB;
            }
            c2345Wo.a(j, "A clean_ms=" + i8 + " speech_ms=" + j9);
            iB = 3;
            return iB;
        }
        if (z != 0) {
            c2345Wo.j = j2;
        }
        long j11 = c2345Wo.j;
        if (j11 != -2305843009213693952L && j2 - j11 <= c2449Xo2.A) {
            long j12 = c2345Wo.k;
            if (j12 == -2305843009213693952L || j2 >= j12) {
                int iMin = Math.min(c2345Wo.l * c2449Xo2.y, c2449Xo2.z) + c2449Xo2.a;
                int i12 = c2345Wo.i;
                int i13 = 0;
                int i14 = 0;
                boolean z4 = false;
                float f3 = -1.0f;
                while (true) {
                    iArr = c2345Wo.e;
                    zArr = c2345Wo.g;
                    jArr = c2345Wo.d;
                    if (i13 >= i12) {
                        break;
                    }
                    int i15 = (((c2345Wo.h - 1) - i13) + 128) % 64;
                    int i16 = i12;
                    if (jArr[i15] <= j2 - ((long) c2449Xo2.b)) {
                        break;
                    }
                    if (!zArr[i15] && iArr[i15] >= iMin) {
                        i14++;
                    }
                    float f4 = c2345Wo.f[i15];
                    if (f4 >= 0.0f) {
                        if (f4 > f3) {
                            f3 = f4;
                        }
                        z4 = true;
                    }
                    i13++;
                    i12 = i16;
                }
                if (i14 >= c2449Xo2.c && (!z4 || f3 >= c2449Xo2.d)) {
                    int i17 = c2345Wo.i;
                    float f5 = f3;
                    int i18 = 0;
                    int i19 = 0;
                    long j13 = -2305843009213693952L;
                    int i20 = 0;
                    long j14 = -2305843009213693952L;
                    while (true) {
                        if (i18 >= i17) {
                            i2 = i14;
                            break;
                        }
                        int i21 = i17;
                        int i22 = (((c2345Wo.h - 1) - i18) + 128) % 64;
                        long j15 = jArr[i22];
                        long[] jArr2 = jArr;
                        i2 = i14;
                        if (j15 < j2 - ((long) c2449Xo2.g)) {
                            break;
                        }
                        boolean z5 = zArr[i22];
                        int i23 = c2449Xo2.f;
                        if (!z5 && (i3 = iArr[i22]) >= c2449Xo2.e) {
                            if (j13 != -2305843009213693952L && j13 - j15 > i23 + c2449Xo2.F) {
                                break;
                            }
                            if (j14 == -2305843009213693952L) {
                                j14 = j15;
                            }
                            i19++;
                            i20 += i3;
                            j13 = j15;
                            i18++;
                            c2345Wo = this;
                            i17 = i21;
                            jArr = jArr2;
                            i14 = i2;
                        } else {
                            if ((j13 == -2305843009213693952L ? j2 : j13) - j15 > i23) {
                                break;
                            }
                            i18++;
                            c2345Wo = this;
                            i17 = i21;
                            jArr = jArr2;
                            i14 = i2;
                        }
                    }
                    if (j13 == -2305843009213693952L) {
                        j13 = j2;
                    }
                    this.c = j13;
                    this.q = j14 == -2305843009213693952L ? j2 : j14;
                    this.s = Math.max(i19, 1);
                    this.t = i20;
                    this.u = i19;
                    long j16 = j;
                    this.n = j16;
                    long j17 = j16 - j2;
                    if (-50 > j17 || j17 > c2449Xo2.D) {
                        j16 = ((long) c2449Xo2.E) + j2;
                    }
                    this.v = j16;
                    long j18 = j16 + ((long) c2449Xo2.h);
                    this.o = j18;
                    this.p = j18 + ((long) c2449Xo2.i);
                    this.r = 0;
                    this.w = 0;
                    i = 2;
                    this.A = 2;
                    float f6 = z4 ? f5 : -1.0f;
                    long j19 = j2 - this.c;
                    StringBuilder sbK = AbstractC1329Mu.k(i2, iMin, "pause votes=", " need=", " prob=");
                    sbK.append(f6);
                    sbK.append(" onset_ms_ago=");
                    sbK.append(j19);
                    this.b = sbK.toString();
                }
            }
            return 1;
        }
        i = 1;
        return i;
    }

    public final void d() {
        g();
        this.j = -2305843009213693952L;
        this.m = -2305843009213693952L;
        this.c = -2305843009213693952L;
        this.b = "";
        this.n = 0L;
        this.o = 0L;
        this.p = 0L;
        this.q = -2305843009213693952L;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0L;
        this.w = 0;
        this.x = 0L;
    }

    public final void e(float f, int i, long j, boolean z) {
        int i2 = this.h;
        this.d[i2] = j;
        this.e[i2] = i;
        this.f[i2] = f;
        this.g[i2] = z;
        this.h = (i2 + 1) % 64;
        int i3 = this.i;
        if (i3 < 64) {
            this.i = i3 + 1;
        }
    }

    public final void f(long j, long j2, String str) {
        this.A = 1;
        this.l++;
        long j3 = j2 - j;
        C2449Xo c2449Xo = this.a;
        if (-50 > j3 || j3 > c2449Xo.D) {
            j2 = ((long) c2449Xo.E) + j;
        }
        this.k = j2 + ((long) c2449Xo.h) + ((long) c2449Xo.x);
        this.i = 0;
        this.b = AbstractC1329Mu.h("resume ", str);
    }

    public final void g() {
        this.A = 1;
        this.l = 0;
        this.k = -2305843009213693952L;
        this.i = 0;
    }

    public C2345Wo(C2449Xo c2449Xo) {
        this.a = c2449Xo;
        this.A = 1;
        this.b = "";
        this.c = -2305843009213693952L;
        this.d = new long[64];
        this.e = new int[64];
        this.f = new float[64];
        this.g = new boolean[64];
        this.j = -2305843009213693952L;
        this.k = -2305843009213693952L;
        this.m = -2305843009213693952L;
        this.q = -2305843009213693952L;
        this.y = -2305843009213693952L;
    }
}
