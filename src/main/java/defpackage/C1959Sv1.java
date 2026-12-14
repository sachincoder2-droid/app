package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: Sv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1959Sv1 {
    public static final float[] N;
    public static final int O;
    public static final int[] P;
    public static final int[][] Q;
    public static final int[][] R;
    public static final int[][] S;
    public final float[] A;
    public volatile int B;
    public long C;
    public float D;
    public float E;
    public float F;
    public int G;
    public int H;
    public int I;
    public float J;
    public float K;
    public float L;
    public float M;
    public final C7641sQ1 a = new C7641sQ1(0, 0, 7);
    public final C5758lO1 b = new C5758lO1(2048);
    public final float[] c;
    public final float[] d;
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final float[] k;
    public final float[] l;
    public int m;
    public int n;
    public long o;
    public int p;
    public long q;
    public final float[] r;
    public final boolean[][] s;
    public final int[] t;
    public int u;
    public int v;
    public final boolean[] w;
    public final float[] x;
    public int y;
    public final float[] z;

    static {
        int iLog = ((int) ((Math.log(5.714285714285714d) / Math.log(2.0d)) * ((double) 48))) + 1;
        float[] fArr = new float[iLog];
        for (int i = 0; i < iLog; i++) {
            fArr[i] = (float) (Math.pow(2.0d, ((double) i) / 48.0d) * 70.0d);
        }
        N = fArr;
        O = (int) (1600.0f / fArr[0]);
        P = new int[iLog];
        int[][] iArr = new int[iLog][];
        for (int i2 = 0; i2 < iLog; i2++) {
            iArr[i2] = new int[O];
        }
        Q = iArr;
        int length = N.length;
        int[][] iArr2 = new int[length][];
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3] = new int[O];
        }
        R = iArr2;
        int length2 = N.length;
        int[][] iArr3 = new int[length2][];
        for (int i4 = 0; i4 < length2; i4++) {
            iArr3[i4] = new int[O];
        }
        S = iArr3;
        int length3 = N.length;
        for (int i5 = 0; i5 < length3; i5++) {
            float f = N[i5];
            int i6 = 1;
            while (i6 <= O) {
                float f2 = i6;
                float f3 = (f2 + 0.5f) * f;
                if (f3 > 1600.0f) {
                    break;
                }
                int i7 = i6 - 1;
                Q[i5][i7] = AbstractC7404rY0.l((f2 * f) / 7.8125f);
                R[i5][i7] = AbstractC7404rY0.l(((f2 - 0.5f) * f) / 7.8125f);
                S[i5][i7] = AbstractC7404rY0.l(f3 / 7.8125f);
                i6++;
            }
            P[i5] = i6 - 1;
        }
    }

    public C1959Sv1() {
        float[] fArr = new float[1024];
        for (int i = 0; i < 1024; i++) {
            fArr[i] = 0.5f - (((float) Math.cos((((double) i) * 6.283185307179586d) / ((double) 1023))) * 0.5f);
        }
        this.c = fArr;
        this.d = new float[2048];
        this.e = new float[1025];
        this.f = new float[210];
        this.g = new float[210];
        this.h = new float[210];
        this.i = new float[210];
        float[] fArr2 = new float[210];
        for (int i2 = 0; i2 < 210; i2++) {
            fArr2[i2] = Float.MAX_VALUE;
        }
        this.j = fArr2;
        this.k = new float[210];
        this.l = new float[1024];
        this.o = Long.MIN_VALUE;
        this.r = new float[31];
        boolean[][] zArr = new boolean[21][];
        for (int i3 = 0; i3 < 21; i3++) {
            zArr[i3] = new boolean[210];
        }
        this.s = zArr;
        this.t = new int[210];
        this.w = new boolean[12];
        this.x = new float[12];
        this.z = new float[12];
        this.A = new float[N.length];
        this.B = 79;
        this.C = Long.MIN_VALUE;
    }

    public static void c(float[] fArr, float[] fArr2, float[] fArr3) {
        for (int i = 0; i < 208; i++) {
            fArr2[i] = (float) (Math.log10(((double) fArr[i]) + 1.0E-14d) * 10.0d);
        }
        int i2 = 1;
        fArr3[0] = Math.max(fArr2[0], fArr2[1]);
        while (i2 < 207) {
            int i3 = i2 + 1;
            fArr3[i2] = Math.max(fArr2[i2 - 1], Math.max(fArr2[i2], fArr2[i3]));
            i2 = i3;
        }
        fArr3[207] = Math.max(fArr2[206], fArr2[207]);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d A[PHI: r20
  0x006d: PHI (r20v7 float) = (r20v5 float), (r20v6 float) binds: [B:26:0x006b, B:29:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    public final void a(float[] fArr, boolean z) {
        float[] fArr2;
        int[] iArr;
        int i;
        float f;
        float f2;
        float f3;
        int i2;
        int i3;
        int i4;
        int i5;
        float fMin;
        int i6;
        float f4;
        float f5;
        float[] fArr3 = N;
        int length = fArr3.length;
        float f6 = 0.0f;
        int i7 = 0;
        while (true) {
            fArr2 = this.A;
            if (i7 >= length) {
                break;
            }
            if (z) {
                float f7 = this.M;
                if (f7 > 0.0f) {
                    float f8 = this.L;
                    float f9 = fArr3[i7];
                    if (f8 > f9 || f9 > f7) {
                        float f10 = 2;
                        float f11 = f8 * f10;
                        float f12 = f10 * f7;
                        if (f11 > f9 || f9 > f12) {
                            iArr = Q[i7];
                            i = P[i7];
                            f = 0.0f;
                            f2 = 0.0f;
                            f3 = 0.0f;
                            i3 = 0;
                            i4 = 0;
                            i5 = 0;
                            for (i2 = 0; i2 < i; i2++) {
                                i6 = iArr[i2];
                                if (z || this.t[i6] <= 0) {
                                    float f13 = fArr[i6];
                                    f4 = f13 - ((fArr[R[i7][i2]] + fArr[S[i7][i2]]) * 0.5f);
                                    f5 = -5.0f;
                                    if (f4 < -5.0f) {
                                        f4 = f5;
                                    } else {
                                        f5 = 25.0f;
                                        if (f4 > 25.0f) {
                                            f4 = f5;
                                        }
                                    }
                                    if (z && f13 < this.k[i6] + 14.0f && f4 > 0.0f) {
                                        f4 = 0.0f;
                                    }
                                    f += f4;
                                    i3++;
                                    if (i2 % 2 == 0) {
                                        f2 += f4;
                                        i4++;
                                    } else {
                                        f3 += f4;
                                        i5++;
                                    }
                                }
                            }
                            if (i3 >= 4) {
                                fMin = f / i3;
                                if (z) {
                                    if (i4 < 2 && i5 >= 2) {
                                        fMin = Math.min(fMin, Math.min(f2 / i4, f3 / i5) * 1.5f);
                                    }
                                }
                            }
                        }
                    }
                    fMin = 0.0f;
                } else {
                    iArr = Q[i7];
                    i = P[i7];
                    f = 0.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    while (i2 < i) {
                        i6 = iArr[i2];
                        if (z) {
                            float f14 = fArr[i6];
                            f4 = f14 - ((fArr[R[i7][i2]] + fArr[S[i7][i2]]) * 0.5f);
                            f5 = -5.0f;
                            if (f4 < -5.0f) {
                                f4 = f5;
                            } else {
                                f5 = 25.0f;
                                if (f4 > 25.0f) {
                                    f4 = f5;
                                }
                            }
                            if (z) {
                                f4 = 0.0f;
                            }
                            f += f4;
                            i3++;
                            if (i2 % 2 == 0) {
                                f2 += f4;
                                i4++;
                            } else {
                                f3 += f4;
                                i5++;
                            }
                        } else {
                            float f15 = fArr[i6];
                            f4 = f15 - ((fArr[R[i7][i2]] + fArr[S[i7][i2]]) * 0.5f);
                            f5 = -5.0f;
                            if (f4 < -5.0f) {
                                f4 = f5;
                            } else {
                                f5 = 25.0f;
                                if (f4 > 25.0f) {
                                    f4 = f5;
                                }
                            }
                            if (z) {
                                f4 = 0.0f;
                            }
                            f += f4;
                            i3++;
                            if (i2 % 2 == 0) {
                                f2 += f4;
                                i4++;
                            } else {
                                f3 += f4;
                                i5++;
                            }
                        }
                    }
                    if (i3 >= 4) {
                        fMin = f / i3;
                        if (z) {
                            if (i4 < 2) {
                                fMin = 0.0f;
                            } else {
                                fMin = 0.0f;
                            }
                        }
                    } else {
                        fMin = 0.0f;
                    }
                }
            } else {
                iArr = Q[i7];
                i = P[i7];
                f = 0.0f;
                f2 = 0.0f;
                f3 = 0.0f;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                while (i2 < i) {
                    i6 = iArr[i2];
                    if (z) {
                        float f16 = fArr[i6];
                        f4 = f16 - ((fArr[R[i7][i2]] + fArr[S[i7][i2]]) * 0.5f);
                        f5 = -5.0f;
                        if (f4 < -5.0f) {
                            f4 = f5;
                        } else {
                            f5 = 25.0f;
                            if (f4 > 25.0f) {
                                f4 = f5;
                            }
                        }
                        if (z) {
                            f4 = 0.0f;
                        }
                        f += f4;
                        i3++;
                        if (i2 % 2 == 0) {
                            f2 += f4;
                            i4++;
                        } else {
                            f3 += f4;
                            i5++;
                        }
                    } else {
                        float f17 = fArr[i6];
                        f4 = f17 - ((fArr[R[i7][i2]] + fArr[S[i7][i2]]) * 0.5f);
                        f5 = -5.0f;
                        if (f4 < -5.0f) {
                            f4 = f5;
                        } else {
                            f5 = 25.0f;
                            if (f4 > 25.0f) {
                                f4 = f5;
                            }
                        }
                        if (z) {
                            f4 = 0.0f;
                        }
                        f += f4;
                        i3++;
                        if (i2 % 2 == 0) {
                            f2 += f4;
                            i4++;
                        } else {
                            f3 += f4;
                            i5++;
                        }
                    }
                }
                if (i3 >= 4) {
                    fMin = f / i3;
                    if (z) {
                        if (i4 < 2) {
                            fMin = 0.0f;
                        } else {
                            fMin = 0.0f;
                        }
                    }
                } else {
                    fMin = 0.0f;
                }
            }
            fArr2[i7] = fMin;
            if (fMin > f6) {
                f6 = fMin;
            }
            i7++;
        }
        this.J = f6;
        float fMax = Math.max(f6, 1.0E-6f) * 0.85f;
        int length2 = fArr3.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length2) {
                i8 = 0;
                break;
            } else if (fArr2[i8] >= fMax) {
                break;
            } else {
                i8++;
            }
        }
        while (true) {
            int i9 = i8 + 1;
            if (i9 >= fArr3.length || fArr2[i9] <= fArr2[i8]) {
                break;
            } else {
                i8 = i9;
            }
        }
        this.K = fArr3[i8];
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0194  */
    public final void b(byte[] bArr, int i, int i2, long j, boolean z) {
        float[] fArr;
        float f;
        int[] iArr;
        float[] fArr2;
        float f2;
        C7641sQ1 c7641sQ1 = this.a;
        if (!c7641sQ1.p) {
            c7641sQ1.o = j - 10000000000L;
            c7641sQ1.p = true;
        }
        c7641sQ1.c(new K(this, 27));
        long jG = this.a.g(j);
        long j2 = this.o;
        if (j2 == Long.MIN_VALUE || Math.abs(jG - j2) > 80) {
            this.o = jG;
            this.n = 0;
            this.p = 0;
            Arrays.fill(this.w, false);
        }
        int i3 = i2 / 2;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i4 * 2) + i;
            int i6 = bArr[i5] & 255;
            byte b = bArr[i5 + 1];
            float[] fArr3 = this.l;
            int i7 = this.m;
            fArr3[i7] = ((b << 8) | i6) / 32768.0f;
            this.m = (i7 + 1) % 1024;
            int i8 = this.n;
            if (i8 < 1024) {
                this.n = i8 + 1;
            }
            this.o++;
            int i9 = this.p + 1;
            this.p = i9;
            if (i9 >= 160) {
                this.p = 0;
                long j3 = this.q + 1;
                this.q = j3;
                if (this.n >= 1024 && (z || j3 % 5 == 0)) {
                    for (int i10 = 0; i10 < 1024; i10++) {
                        this.d[i10] = this.l[(this.m + i10) % 1024] * this.c[i10];
                    }
                    Arrays.fill(this.d, 1024, 2048, 0.0f);
                    this.b.a(this.d, this.e);
                    c(this.e, this.f, this.g);
                    int i11 = 0;
                    while (true) {
                        fArr = this.j;
                        if (i11 >= 208) {
                            break;
                        }
                        float f3 = fArr[i11];
                        float[] fArr4 = this.g;
                        fArr[i11] = f3 == Float.MAX_VALUE ? fArr4[i11] : Math.min(fArr4[i11], f3 + 0.03f);
                        i11++;
                    }
                    for (int i12 = 0; i12 < 208; i12++) {
                        float f4 = fArr[i12];
                        int iMax = Math.max(0, i12 - 2);
                        int iMin = Math.min(207, i12 + 2);
                        if (iMax <= iMin) {
                            while (true) {
                                float f5 = fArr[iMax];
                                if (f5 > f4) {
                                    f4 = f5;
                                }
                                if (iMax != iMin) {
                                    iMax++;
                                }
                            }
                        }
                        this.k[i12] = f4;
                    }
                    if (z) {
                        long j4 = ((this.o - ((((long) this.B) * ((long) 16000)) / ((long) 1000))) + 800) - ((long) 1024);
                        double d = 0.0d;
                        for (int i13 = 0; i13 < 1024; i13++) {
                            float fB = this.a.b(((long) i13) + j4);
                            d += (double) (fB * fB);
                            this.d[i13] = fB * this.c[i13];
                        }
                        Arrays.fill(this.d, 1024, 2048, 0.0f);
                        if (Math.log10((d / ((double) 1024)) + 1.0E-12d) * 10.0d > -55.0d) {
                            this.b.a(this.d, this.e);
                            c(this.e, this.h, this.i);
                            a(this.i, false);
                            if (this.J >= 8.0f) {
                                f = this.K;
                            } else {
                                f = 0.0f;
                            }
                        } else {
                            f = 0.0f;
                        }
                        int i14 = this.u;
                        float[] fArr5 = this.r;
                        fArr5[i14] = f;
                        this.u = (i14 + 1) % fArr5.length;
                        int i15 = this.v;
                        boolean[][] zArr = this.s;
                        boolean[] zArr2 = zArr[i15];
                        int i16 = 0;
                        while (true) {
                            iArr = this.t;
                            if (i16 >= 208) {
                                break;
                            }
                            if (zArr2[i16]) {
                                zArr2[i16] = false;
                                iArr[i16] = iArr[i16] - 1;
                            }
                            i16++;
                        }
                        if (f > 0.0f) {
                            int i17 = 1;
                            while (true) {
                                float f6 = i17 * f;
                                if (f6 > 1800.0f) {
                                    break;
                                }
                                float f7 = f6 / 7.8125f;
                                float fMax = Math.max(2.0f, 0.035f * f7);
                                int iMax2 = Math.max(0, (int) Math.ceil(f7 - fMax));
                                int iMin2 = Math.min(207, (int) Math.floor(f7 + fMax));
                                if (iMax2 <= iMin2) {
                                    while (true) {
                                        if (!zArr2[iMax2]) {
                                            zArr2[iMax2] = true;
                                            iArr[iMax2] = iArr[iMax2] + 1;
                                        }
                                        if (iMax2 != iMin2) {
                                            iMax2++;
                                        }
                                    }
                                }
                                i17++;
                            }
                        }
                        this.v = (this.v + 1) % zArr.length;
                        float f8 = 0.0f;
                        float f9 = Float.MAX_VALUE;
                        for (float f10 : this.r) {
                            if (f10 > 0.0f) {
                                if (f10 < f9) {
                                    f9 = f10;
                                }
                                if (f10 > f8) {
                                    f8 = f10;
                                }
                            }
                        }
                        this.L = f8 > 0.0f ? f9 * 0.88f : 0.0f;
                        this.M = f8 > 0.0f ? f8 * 1.12f : 0.0f;
                        a(this.g, true);
                        float f11 = this.J;
                        boolean z2 = f11 >= 8.0f;
                        this.D = f11;
                        float f12 = this.K;
                        this.E = f12;
                        float[] fArr6 = this.r;
                        this.F = fArr6[((this.u + fArr6.length) - 6) % fArr6.length];
                        this.G++;
                        if (z2) {
                            this.H++;
                        }
                        boolean[] zArr3 = this.w;
                        int i18 = this.y;
                        zArr3[i18] = z2;
                        this.x[i18] = f12;
                        this.y = (i18 + 1) % 12;
                        if (z2) {
                            int i19 = 0;
                            int i20 = 0;
                            while (true) {
                                fArr2 = this.z;
                                if (i19 >= 12) {
                                    break;
                                }
                                if (this.w[i19]) {
                                    fArr2[i20] = this.x[i19];
                                    i20++;
                                }
                                i19++;
                            }
                            if (i20 >= 8) {
                                Arrays.sort(fArr2, 0, i20);
                                if (i20 % 2 == 1) {
                                    f2 = fArr2[i20 / 2];
                                } else {
                                    int i21 = i20 / 2;
                                    f2 = 0.5f * (fArr2[i21 - 1] + fArr2[i21]);
                                }
                                int i22 = 0;
                                for (int i23 = 0; i23 < i20; i23++) {
                                    if (Math.abs((fArr2[i23] / f2) - 1.0f) <= 0.12f) {
                                        i22++;
                                    }
                                }
                                if (i22 >= 8) {
                                    this.C = (this.o * 62500) + this.a.o;
                                    this.I++;
                                }
                            }
                        }
                    }
                }
            }
        }
        C7641sQ1 c7641sQ2 = this.a;
        long j5 = this.o;
        if (c7641sQ2.z && j5 >= c7641sQ2.B) {
            c7641sQ2.z = false;
        }
        if (z) {
            return;
        }
        Arrays.fill(this.w, false);
    }
}
