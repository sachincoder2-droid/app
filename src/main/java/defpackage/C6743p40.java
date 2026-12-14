package defpackage;

import com.google.crypto.tink.CryptoFormat;

/* JADX INFO: renamed from: p40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6743p40 implements InterfaceC8924xC0 {
    public static final float h1 = (float) (Math.log(10.0d) / 10.0d);
    public final float[] A;
    public int A0;
    public long B;
    public final float[] B0;
    public long C;
    public final float[] C0;
    public final C7106qQ1 D;
    public final float[] D0;
    public boolean E;
    public final float[] E0;
    public long F;
    public final float[] F0;
    public long G;
    public final float[] G0;
    public int H;
    public final float[] H0;
    public float[] I;
    public boolean I0;
    public float[] J;
    public float J0;
    public boolean K;
    public float K0;
    public long L;
    public int L0;
    public long M;
    public int M0;
    public long N;
    public final boolean[] N0;
    public boolean O;
    public final float[] O0;
    public long P;
    public int P0;
    public final float[] Q;
    public int Q0;
    public int R;
    public int R0;
    public int S;
    public int S0;
    public final float[] T;
    public float T0;
    public final float[] U;
    public int U0;
    public float V;
    public final float[] V0;
    public long W;
    public final float[] W0;
    public float X;
    public final float[] X0;
    public int Y;
    public final float[] Y0;
    public final float[] Z;
    public final float[] Z0;
    public final long[] a0;
    public final float a1;
    public final long[] b0;
    public final float b1;
    public final boolean[] c0;
    public final float c1;
    public final float[] d0;
    public final float d1;
    public final float[] e;
    public long e0;
    public final float[][] e1;
    public final float f;
    public long f0;
    public final int[] f1;
    public final C7373rQ1 g;
    public final C3922eY g0;
    public int g1;
    public final Object h;
    public final int h0;
    public volatile boolean i;
    public final long[] i0;
    public final int[] j;
    public final float[] j0;
    public final long[] k;
    public final float[] k0;
    public final long[] l;
    public final float[] l0;
    public int m;
    public final float[] m0;
    public final int[] n;
    public final float[] n0;
    public final long[] o;
    public final float[] o0;
    public final long[] p;
    public final float[] p0;
    public volatile float q;
    public final float[] q0;
    public volatile boolean r;
    public final float[] r0;
    public volatile int s;
    public final float[] s0;
    public volatile float t;
    public final float[] t0;
    public volatile float u;
    public final float[] u0;
    public float v;
    public final float[] v0;
    public float w;
    public final float[] w0;
    public float x;
    public final float[] x0;
    public long y;
    public final float[] y0;
    public boolean z;
    public final float[] z0;
    public final C6475o40 a = new C6475o40();
    public final int b = 20;
    public final C5758lO1 c = new C5758lO1(512);
    public final Xh3 d = new Xh3(100.0f, 7000.0f, 20);

    public C6743p40() {
        float[] fArr = new float[320];
        for (int i = 0; i < 320; i++) {
            fArr[i] = (float) (0.5d - (Math.cos((((double) i) * 6.283185307179586d) / ((double) 320)) * 0.5d));
        }
        this.e = fArr;
        C6475o40 c6475o40 = this.a;
        if (c6475o40.k <= c6475o40.j) {
            throw new IllegalArgumentException("delay range".toString());
        }
        double d = 0.0d;
        for (int i2 = 0; i2 < 320; i2++) {
            float f = fArr[i2];
            d += (double) (f * f);
        }
        this.f = (float) (2.0d / (((double) 512) * d));
        this.g = new C7373rQ1();
        this.h = new Object();
        this.j = new int[32];
        this.k = new long[32];
        this.l = new long[32];
        this.n = new int[32];
        this.o = new long[32];
        this.p = new long[32];
        this.q = Float.NaN;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.A = new float[65536];
        this.B = -2305843009213693952L;
        this.C = Long.MAX_VALUE;
        this.D = new C7106qQ1();
        this.I = new float[4096];
        this.J = new float[4096];
        this.N = Long.MIN_VALUE;
        this.Q = new float[512];
        this.T = new float[512];
        this.U = new float[257];
        this.W = Long.MIN_VALUE;
        this.Z = new float[1024];
        long[] jArr = new long[1024];
        for (int i3 = 0; i3 < 1024; i3++) {
            jArr[i3] = Long.MIN_VALUE;
        }
        this.a0 = jArr;
        long[] jArr2 = new long[1024];
        for (int i4 = 0; i4 < 1024; i4++) {
            jArr2[i4] = Long.MIN_VALUE;
        }
        this.b0 = jArr2;
        this.c0 = new boolean[1024];
        this.d0 = new float[1024];
        this.e0 = Long.MIN_VALUE;
        this.f0 = Long.MIN_VALUE;
        C6475o40 c6475o41 = this.a;
        this.g0 = new C3922eY(c6475o41.j, c6475o41.k);
        this.h0 = Math.max(0, -this.a.j) + 30;
        long[] jArr3 = new long[64];
        for (int i5 = 0; i5 < 64; i5++) {
            jArr3[i5] = Long.MIN_VALUE;
        }
        this.i0 = jArr3;
        int i6 = this.b;
        this.j0 = new float[i6 * 64];
        this.k0 = new float[64];
        this.l0 = new float[i6];
        this.m0 = new float[i6];
        this.n0 = new float[i6];
        this.o0 = new float[i6];
        this.p0 = new float[i6];
        this.q0 = new float[i6];
        this.r0 = new float[i6];
        this.s0 = new float[i6];
        this.t0 = new float[i6];
        this.u0 = new float[i6];
        this.v0 = new float[i6];
        this.w0 = new float[i6];
        this.x0 = new float[i6];
        this.y0 = new float[i6];
        this.z0 = new float[i6];
        this.B0 = new float[i6];
        this.C0 = new float[i6];
        this.D0 = new float[i6];
        this.E0 = new float[i6];
        this.F0 = new float[i6];
        this.G0 = new float[i6];
        this.H0 = new float[i6];
        C6475o40 c6475o42 = this.a;
        this.J0 = c6475o42.E;
        this.K0 = -200.0f;
        this.N0 = new boolean[40];
        this.O0 = new float[i6];
        this.V0 = new float[i6];
        this.W0 = new float[i6];
        this.X0 = new float[i6];
        this.Y0 = new float[i6];
        this.Z0 = new float[i6];
        this.a1 = 1.0f - (1.0f / c6475o42.x);
        this.b1 = (float) Math.exp((-10.0f) / AbstractC9316yf3.b(c6475o42.o, 0.001f));
        this.c1 = (float) Math.exp((-this.a.D) * h1);
        this.d1 = this.a.u * 25.0f;
        g();
        this.e1 = new float[32][];
        int[] iArr = new int[32];
        for (int i7 = 0; i7 < 32; i7++) {
            iArr[i7] = -1;
        }
        this.f1 = iArr;
        this.g1 = -1;
    }

    public final void a(int i, long j) {
        float[] fArr;
        boolean z = false;
        if (i == 1) {
            long j2 = j((((long) this.a.F) * 1000000) + j);
            this.E = false;
            h(j2);
            if (!this.K || j2 < this.L) {
                this.L = j2;
            }
            this.K = true;
            this.M = (((long) this.a.G) * 16) + this.L;
            return;
        }
        if (i == 2) {
            if (this.K) {
                this.K = false;
                this.E = false;
                this.N = (((long) this.a.n) * 16) + j((((long) this.a.F) * 1000000) + j);
                return;
            }
            return;
        }
        if (i == 3) {
            this.E = false;
            h(j((((long) this.a.F) * 1000000) + j));
            this.K = false;
            return;
        }
        int i2 = -1;
        if (i != 4) {
            if (i != 5) {
                return;
            }
            AbstractC0450Ei.w(this.A, 0.0f);
            this.B = -2305843009213693952L;
            this.C = Long.MAX_VALUE;
            this.E = false;
            this.K = false;
            this.N = Long.MIN_VALUE;
            this.O = false;
            this.S = 0;
            this.R = 0;
            AbstractC0450Ei.w(this.Q, 0.0f);
            this.V = 0.0f;
            this.W = Long.MIN_VALUE;
            this.X = 0.0f;
            this.Y = 0;
            AbstractC0450Ei.x(this.a0, Long.MIN_VALUE);
            AbstractC0450Ei.x(this.b0, Long.MIN_VALUE);
            this.e0 = Long.MIN_VALUE;
            this.f0 = Long.MIN_VALUE;
            AbstractC0450Ei.x(this.i0, Long.MIN_VALUE);
            this.g0.b();
            this.r = false;
            this.q = Float.NaN;
            g();
            AbstractC0450Ei.s(-1, this.f1);
            this.g1 = -1;
            this.P0 = 0;
            this.S0 = 0;
            return;
        }
        int i3 = (int) j;
        if (i3 < 0) {
            f(this.a.z);
            return;
        }
        int i4 = this.g1;
        int i5 = this.b;
        float[][] fArr2 = this.e1;
        int[] iArr = this.f1;
        if (i4 >= 0 && i4 != i3) {
            int length = iArr.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    i6 = -1;
                    break;
                } else if (i4 == iArr[i6]) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 < 0) {
                int length2 = iArr.length;
                i6 = 0;
                while (true) {
                    if (i6 >= length2) {
                        i6 = -1;
                        break;
                    } else if (-1 == iArr[i6]) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            if (i6 < 0) {
                i6 = (Integer.MAX_VALUE & i4) % 32;
            }
            float[][] fArrE = e();
            float[] fArr3 = fArr2[i6];
            if (fArr3 == null) {
                fArr3 = new float[(16 * i5) + 1];
                fArr2[i6] = fArr3;
            }
            for (int i7 = 0; i7 < 16; i7++) {
                System.arraycopy(fArrE[i7], 0, fArr3, i7 * i5, i5);
            }
            fArr3[16 * i5] = this.J0;
            iArr[i6] = i4;
        }
        if (this.g1 != i3) {
            int length3 = iArr.length;
            for (int i8 = 0; i8 < length3; i8++) {
                if (i3 == iArr[i8]) {
                    i2 = i8;
                    break;
                }
            }
            if (i2 >= 0 && (fArr = fArr2[i2]) != null) {
                float[][] fArrE2 = e();
                for (int i9 = 0; i9 < 16; i9++) {
                    System.arraycopy(fArr, i9 * i5, fArrE2[i9], 0, i5);
                }
                this.J0 = fArr[16 * i5];
                z = true;
            }
        }
        this.g1 = i3;
        if (z) {
            f(this.a.A);
        } else {
            f(this.a.z);
        }
    }

    public final void b(int i) {
        long j;
        if (i <= 0) {
            return;
        }
        long j2 = this.F + this.G;
        if (j2 < this.C) {
            this.C = j2;
        }
        int i2 = 0;
        while (i2 < i) {
            long j3 = ((long) i2) + j2;
            float f = this.J[i2];
            long j4 = this.B;
            float[] fArr = this.A;
            if (j3 >= j4) {
                if (j3 > j4) {
                    if (j3 - j4 >= 65536) {
                        AbstractC0450Ei.w(fArr, 0.0f);
                    } else {
                        long jMax = Math.max(j4, j3 - ((long) 65536));
                        while (jMax < j3) {
                            fArr[(int) (jMax & 65535)] = 0.0f;
                            jMax++;
                            j2 = j2;
                        }
                    }
                }
                j = j2;
                this.B = 1 + j3;
            } else {
                j = j2;
                if (j3 < j4 - ((long) 65536)) {
                }
                i2++;
                j2 = j;
            }
            fArr[(int) (65535 & j3)] = f;
            i2++;
            j2 = j;
        }
        this.G += (long) i;
    }

    public final void c(int i, long j) {
        synchronized (this.h) {
            try {
                int i2 = this.m;
                if (i2 < 32) {
                    this.j[i2] = i;
                    this.k[i2] = j;
                    this.l[i2] = this.g.i;
                    this.m++;
                }
                this.i = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0202  */
    /* JADX WARN: Code duplicated, block: B:219:0x046c  */
    /* JADX WARN: Code duplicated, block: B:337:0x079b  */
    /* JADX WARN: Code duplicated, block: B:347:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:410:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:413:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x07d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f5  */
    /* JADX WARN: Multi-variable type inference failed */
    public final C1721Qo d(long j) {
        int i;
        int i2;
        long jFloorDiv;
        long jFloorDiv2;
        byte b;
        boolean z;
        int i3;
        float f;
        boolean z2;
        boolean z3;
        int i4;
        float f2;
        long j2;
        float f3;
        float f4;
        int i5;
        float f5;
        boolean z4;
        int i6;
        float f6;
        boolean z5;
        boolean z6;
        boolean z7;
        int i7;
        int i8;
        int i9;
        int i10;
        float fExp;
        int i11;
        long j3;
        boolean z8;
        byte b2;
        int i12;
        int i13;
        int i14;
        float f7;
        float f8;
        float[] fArr;
        if (this.K && j >= this.M) {
            this.K = false;
        }
        long j4 = this.C;
        int i15 = 80;
        if (j4 != Long.MAX_VALUE) {
            this.C = Long.MAX_VALUE;
            for (int i16 = 0; i16 < 64; i16++) {
                long[] jArr = this.i0;
                long j5 = jArr[i16];
                if (j5 != Long.MIN_VALUE && j5 * ((long) 80) > j4) {
                    jArr[i16] = Long.MIN_VALUE;
                }
            }
            long jFloorDiv3 = Math.floorDiv(j4, 16L);
            long j6 = this.e0;
            if (j6 != Long.MIN_VALUE && j6 > jFloorDiv3) {
                this.e0 = jFloorDiv3;
            }
        }
        int i17 = 0;
        while (true) {
            i = 320;
            if (i17 >= 320) {
                break;
            }
            this.T[i17] = this.Q[((this.R - 320) + i17) & 511] * this.e[i17];
            i17++;
        }
        for (int i18 = 320; i18 < 512; i18++) {
            this.T[i18] = 0.0f;
        }
        this.c.a(this.T, this.U);
        float[] fArr2 = this.U;
        float[] fArr3 = this.W0;
        int i19 = 0;
        while (true) {
            i2 = this.b;
            if (i19 >= i2) {
                break;
            }
            Xh3 xh3 = this.d;
            int i20 = ((int[]) xh3.c)[i19];
            float f9 = 0.0f;
            for (int i21 = ((int[]) xh3.b)[i19]; i21 < i20; i21++) {
                f9 += fArr2[i21];
            }
            fArr3[i19] = f9 * this.f;
            i19++;
        }
        if (!this.I0) {
            for (int i22 = 0; i22 < i2; i22++) {
                float[] fArr4 = this.G0;
                float[] fArr5 = this.W0;
                fArr4[i22] = fArr5[i22];
                this.H0[i22] = fArr5[i22];
            }
            this.I0 = true;
        }
        C3922eY c3922eY = this.g0;
        if (c3922eY.o) {
            long jFloorDiv4 = Math.floorDiv((j - AbstractC7404rY0.m(c3922eY.p * 16.0f)) + ((long) 40), 80L);
            long jCeil = (long) Math.ceil((((double) (j < this.N ? this.a.m : this.a.l)) * 16.0d) / ((double) 80));
            jFloorDiv = jFloorDiv4 - jCeil;
            jFloorDiv2 = jFloorDiv4 + jCeil;
        } else {
            jFloorDiv = Math.floorDiv(j - (((long) this.a.k) * 16), 80L) - 1;
            jFloorDiv2 = Math.floorDiv(j - (((long) this.a.j) * 16), 80L) + 1;
        }
        int i23 = this.b;
        int i24 = 0;
        while (true) {
            b = CryptoFormat.LEGACY_START_BYTE;
            if (i24 >= i23) {
                break;
            }
            this.V0[i24] = -120.0f;
            i24++;
        }
        float f10 = -120.0f;
        while (jFloorDiv <= jFloorDiv2) {
            int i25 = (int) (63 & jFloorDiv);
            long[] jArr2 = this.i0;
            if (jArr2[i25] == jFloorDiv) {
                j3 = jFloorDiv2;
                i11 = i25;
                b2 = b;
            } else {
                jArr2[i25] = jFloorDiv;
                int i26 = this.b;
                int i27 = i25 * i26;
                i11 = i25;
                long j7 = ((long) i15) * jFloorDiv;
                long j8 = j7 - ((long) i);
                long j9 = this.B;
                j3 = jFloorDiv2;
                float[] fArr6 = this.T;
                if (j8 >= j9 || j7 <= j9 - ((long) 65536)) {
                    z8 = false;
                } else {
                    z8 = false;
                    for (int i28 = 0; i28 < 320; i28++) {
                        float fI = i(((long) i28) + j8);
                        if (fI != 0.0f) {
                            z8 = true;
                        }
                        fArr6[i28] = fI * this.e[i28];
                    }
                }
                float[] fArr7 = this.k0;
                float[] fArr8 = this.j0;
                if (z8) {
                    b2 = CryptoFormat.LEGACY_START_BYTE;
                    for (int i29 = 320; i29 < 512; i29++) {
                        fArr6[i29] = 0.0f;
                    }
                    C5758lO1 c5758lO1 = this.c;
                    float[] fArr9 = this.U;
                    c5758lO1.a(fArr6, fArr9);
                    float f11 = 0.0f;
                    for (int i30 = 0; i30 < i26; i30++) {
                        Xh3 xh4 = this.d;
                        int i31 = ((int[]) xh4.c)[i30];
                        float f12 = 0.0f;
                        for (int i32 = ((int[]) xh4.b)[i30]; i32 < i31; i32++) {
                            f12 += fArr9[i32];
                        }
                        float f13 = f12 * this.f;
                        f11 += f13;
                        fArr8[i27 + i30] = K53.c(f13);
                    }
                    fArr7[i11] = K53.c(f11);
                } else {
                    for (int i33 = 0; i33 < i26; i33++) {
                        fArr8[i27 + i33] = -120.0f;
                    }
                    b2 = CryptoFormat.LEGACY_START_BYTE;
                    fArr7[i11] = -120.0f;
                }
                i12 = this.b;
                i13 = i11 * i12;
                for (i14 = 0; i14 < i12; i14++) {
                    f8 = this.j0[i13 + i14];
                    fArr = this.V0;
                    if (f8 > fArr[i14]) {
                        fArr[i14] = f8;
                    }
                }
                f7 = this.k0[i11];
                if (f7 > f10) {
                    f10 = f7;
                }
                jFloorDiv++;
                b = b2;
                jFloorDiv2 = j3;
                i = 320;
                i15 = 80;
            }
            i12 = this.b;
            i13 = i11 * i12;
            while (i14 < i12) {
                f8 = this.j0[i13 + i14];
                fArr = this.V0;
                if (f8 > fArr[i14]) {
                    fArr[i14] = f8;
                }
            }
            f7 = this.k0[i11];
            if (f7 > f10) {
                f10 = f7;
            }
            jFloorDiv++;
            b = b2;
            jFloorDiv2 = j3;
            i = 320;
            i15 = 80;
        }
        float f14 = -100.0f;
        boolean z9 = f10 > -100.0f;
        if (z9) {
            this.K0 = Math.max(f10, this.K0 - 0.02f);
        }
        boolean z10 = z9 && f10 >= this.K0 - this.a.C;
        float fExp2 = (float) Math.exp(this.J0 * h1);
        int i34 = this.b;
        float f15 = -200.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        int i35 = 0;
        int i36 = 0;
        int i37 = 0;
        while (i35 < i34) {
            float f19 = this.V0[i35];
            if (f19 > f14) {
                float fC = AbstractC6494o8.c(f10, this.r0[i35], this.w0[i35], AbstractC6494o8.c(f19, this.l0[i35], this.v0[i35], this.m0[i35]));
                if (z10) {
                    fC += this.B0[i35];
                }
                fExp = (float) Math.exp(Math.min(fC, 10.0f) * h1);
            } else {
                fExp = 0.0f;
            }
            this.X0[i35] = fExp;
            float fMax = Math.max(this.C0[i35] * this.c1, this.D0[i35] * fExp2);
            this.C0[i35] = fMax;
            this.D0[i35] = fExp;
            float f20 = fExp2;
            int i38 = i34;
            this.Z0[i35] = (float) Math.exp((Float.isNaN(this.F0[i35]) ? -90.0f : this.F0[i35]) * h1);
            float f21 = fExp + fMax;
            float f22 = this.Z0[i35] + f21;
            float[] fArr10 = this.G0;
            float f23 = this.b1;
            float f24 = 1.0f - f23;
            boolean z11 = z10;
            fArr10[i35] = (this.W0[i35] * f24) + (fArr10[i35] * f23);
            float[] fArr11 = this.H0;
            fArr11[i35] = (f24 * f22) + (f23 * fArr11[i35]);
            float fC2 = K53.c(fArr10[i35]) - K53.c(this.H0[i35]);
            this.Y0[i35] = fC2;
            float fMax2 = Math.max(0.0f, this.G0[i35] - this.H0[i35]);
            f18 += this.H0[i35];
            f16 += fMax2;
            C6475o40 c6475o40 = this.a;
            if (fC2 >= Math.min(c6475o40.e, Math.max(c6475o40.b, this.z0[i35] + c6475o40.d))) {
                i37++;
                f17 += fMax2;
            }
            if (fC2 > f15) {
                f15 = fC2;
            }
            if (f21 >= this.Z0[i35] * 2.0f) {
                i36++;
            }
            i35++;
            fExp2 = f20;
            i34 = i38;
            z10 = z11;
            f14 = -100.0f;
        }
        boolean z12 = z10;
        boolean z13 = i36 >= 2;
        if (f16 > this.v) {
            this.v = f16;
        }
        if (f17 > this.w) {
            this.w = f17;
        }
        if (f18 > this.x) {
            this.x = f18;
        }
        C3922eY c3922eY2 = this.g0;
        boolean z14 = c3922eY2.o;
        boolean z15 = this.M0 > 0 || !z14;
        C6475o40 c6475o41 = this.a;
        boolean z16 = i37 <= c6475o41.B;
        if (z14) {
            int i39 = this.S0;
            int i40 = c3922eY2.q;
            if (i39 != i40) {
                this.S0 = i40;
                f(c6475o41.z);
            }
        }
        if (z14 && z13 && !this.K) {
            C6475o40 c6475o42 = this.a;
            if (i37 <= c6475o42.f || this.A0 > 0) {
                float f25 = c6475o42.c;
                float f26 = f25 * 0.15f;
                float f27 = (1.0f - f25) * 0.15f;
                for (int i41 = 0; i41 < this.b; i41++) {
                    if (this.X0[i41] + this.C0[i41] >= this.Z0[i41]) {
                        float f28 = this.Y0[i41];
                        float[] fArr12 = this.z0;
                        float f29 = fArr12[i41];
                        float f30 = f28 > f29 ? f29 + f26 : f29 - f27;
                        fArr12[i41] = f30;
                        if (f30 < -6.0f) {
                            fArr12[i41] = -6.0f;
                        }
                    }
                }
            }
        }
        if (z14 && z13 && (i10 = this.A0) > 0) {
            this.A0 = i10 - 1;
        }
        if (z13 && this.L0 == 0 && !this.K && z14) {
            int i42 = this.b;
            int i43 = 0;
            int i44 = 0;
            for (int i45 = 0; i45 < i42; i45++) {
                if (this.X0[i45] + this.C0[i45] > this.Z0[i45] * 10.0f) {
                    i43++;
                    if (this.Y0[i45] <= -12.0f) {
                        i44++;
                    }
                }
            }
            if (i43 < 6 || i44 * 2 < i43) {
                i8 = 1;
                i9 = 0;
            } else {
                i8 = 1;
                i9 = this.P0 + 1;
            }
            this.P0 = i9;
            if (i9 >= 4) {
                this.P0 = 0;
                this.s += i8;
                C3922eY c3922eY3 = this.g0;
                long jM = c3922eY3.o ? AbstractC7404rY0.m(c3922eY3.p * 16.0f) : 0L;
                this.E = false;
                h((j - ((long) 320)) - jM);
            }
        }
        if (z14 && z13) {
            boolean z17 = this.L0 > 0;
            if (z16 || z17) {
                int i46 = 0;
                int i47 = 0;
                while (i46 < this.b) {
                    float f31 = this.X0[i46];
                    if (f31 > 0.0f) {
                        float[] fArr13 = this.W0;
                        float fC3 = K53.c(fArr13[i46]);
                        float fMax3 = Math.max(f31, fArr13[i46]);
                        float f32 = this.C0[i46];
                        float f33 = this.Z0[i46];
                        if (fMax3 > (f32 + f33) * 4.0f) {
                            float[] fArr14 = this.m0;
                            float f34 = fArr14[i46];
                            float[] fArr15 = this.v0;
                            float f35 = fArr15[i46];
                            z6 = z15;
                            float[] fArr16 = this.V0;
                            f6 = f15;
                            float f36 = fArr16[i46];
                            i6 = i37;
                            float[] fArr17 = this.l0;
                            float fC4 = AbstractC6494o8.c(f36, fArr17[i46], f35, f34);
                            float[] fArr18 = this.w0;
                            float f37 = fArr18[i46];
                            float[] fArr19 = this.r0;
                            float fC5 = AbstractC6494o8.c(f10, fArr19[i46], f37, fC4);
                            float[] fArr20 = this.B0;
                            float f38 = z12 ? fArr20[i46] : 0.0f;
                            if (z17 || fC3 - (fC5 + f38) >= -20.0f) {
                                z5 = z13;
                                float[] fArr21 = this.y0;
                                float f39 = fArr21[i46];
                                z4 = z16;
                                float f40 = this.a1;
                                float f41 = (f39 * f40) + 1.0f;
                                fArr21[i46] = f41;
                                float f42 = fC3 - fC5;
                                float f43 = (f42 - f38) / f41;
                                fArr14[i46] = fArr14[i46] + f43;
                                float[] fArr22 = this.x0;
                                if (z17) {
                                    fArr22[i46] = fArr22[i46] + f43;
                                }
                                float f44 = fArr16[i46];
                                float[] fArr23 = this.n0;
                                float f45 = (fArr23[i46] * f40) + 1.0f;
                                fArr23[i46] = f45;
                                float f46 = 1.0f / f45;
                                float f47 = fArr17[i46];
                                fArr17[i46] = AbstractC6494o8.c(f44, f47, f46, f47);
                                float f48 = fArr19[i46];
                                fArr19[i46] = AbstractC6494o8.c(f10, f48, f46, f48);
                                float f49 = fArr22[i46];
                                fArr22[i46] = AbstractC6494o8.c(fC3, f49, f46, f49);
                                float[] fArr24 = this.o0;
                                float f50 = (fArr24[i46] * f40) + 1.0f;
                                fArr24[i46] = f50;
                                float f51 = 1.0f / f50;
                                float f52 = f44 - fArr17[i46];
                                float f53 = f10 - fArr19[i46];
                                float f54 = fC3 - fArr22[i46];
                                float f55 = 1.0f - f51;
                                float[] fArr25 = this.p0;
                                float f56 = f51 * f52;
                                fArr25[i46] = (f52 * f56) + (fArr25[i46] * f55);
                                float[] fArr26 = this.q0;
                                fArr26[i46] = (f56 * f54) + (fArr26[i46] * f55);
                                float[] fArr27 = this.s0;
                                fArr27[i46] = (f56 * f53) + (fArr27[i46] * f55);
                                f5 = f10;
                                float[] fArr28 = this.t0;
                                float f57 = f51 * f53;
                                fArr28[i46] = (f53 * f57) + (fArr28[i46] * f55);
                                float[] fArr29 = this.u0;
                                float f58 = (f57 * f54) + (f55 * fArr29[i46]);
                                fArr29[i46] = f58;
                                float f59 = fArr24[i46];
                                float f60 = fArr25[i46] * f59;
                                float f61 = this.d1;
                                float f62 = f60 + f61;
                                float f63 = fArr27[i46] * f59;
                                float f64 = (fArr28[i46] * f59) + f61;
                                float f65 = fArr26[i46] * f59;
                                C6475o40 c6475o43 = this.a;
                                float f66 = (f61 * c6475o43.p) + f65;
                                float f67 = f59 * f58;
                                float f68 = (f62 * f64) - (f63 * f63);
                                if (f68 > 1.0E-6f) {
                                    fArr15[i46] = AbstractC9316yf3.h(((f64 * f66) - (f63 * f67)) / f68, c6475o43.q, c6475o43.r);
                                    fArr18[i46] = AbstractC9316yf3.h(((f62 * f67) - (f63 * f66)) / f68, c6475o43.s, c6475o43.t);
                                }
                                i47++;
                                if (z12) {
                                    float f69 = fArr20[i46];
                                    fArr20[i46] = AbstractC9316yf3.h(AbstractC6494o8.c(f42, f69, 0.05f, f69), -12.0f, 6.0f);
                                }
                            } else {
                                f5 = f10;
                                z4 = z16;
                                z5 = z13;
                            }
                        } else {
                            f5 = f10;
                            z4 = z16;
                            i6 = i37;
                            f6 = f15;
                            z5 = z13;
                            z6 = z15;
                            if (z4) {
                                if (f32 > f31 * 2.0f && f32 > f33 * 2.0f) {
                                    this.J0 = AbstractC9316yf3.h((AbstractC9316yf3.h(fC3 - K53.c((f31 + f32) + f33), -6.0f, 6.0f) * 0.005f) + this.J0, -30.0f, -1.0f);
                                }
                                i46++;
                                z15 = z6;
                                f15 = f6;
                                i37 = i6;
                                z13 = z5;
                                f10 = f5;
                                z16 = z4;
                            }
                            i46++;
                            z15 = z6;
                            f15 = f6;
                            i37 = i6;
                            z13 = z5;
                            f10 = f5;
                            z16 = z4;
                        }
                        i46++;
                        z15 = z6;
                        f15 = f6;
                        i37 = i6;
                        z13 = z5;
                        f10 = f5;
                        z16 = z4;
                    } else {
                        f5 = f10;
                        z4 = z16;
                        i6 = i37;
                        f6 = f15;
                        z5 = z13;
                        z6 = z15;
                    }
                    i46++;
                    z15 = z6;
                    f15 = f6;
                    i37 = i6;
                    z13 = z5;
                    f10 = f5;
                    z16 = z4;
                }
                z = z16;
                i3 = i37;
                f = f15;
                z2 = z13;
                z3 = z15;
                f2 = 0.0f;
                i5 = i47;
            } else {
                z = z16;
                i3 = i37;
                f = f15;
                z2 = z13;
                z3 = z15;
                i5 = 0;
                f2 = 0.0f;
            }
            if (i5 >= 3) {
                float f70 = this.T0;
                float f71 = ((z ? 1.0f - f70 : -f70) / 30.0f) + f70;
                this.T0 = f71;
                int i48 = this.L0;
                if (i48 > 0) {
                    int i49 = i48 - 1;
                    this.L0 = i49;
                    if (i49 == 0 && f71 < 0.8f && (i7 = this.U0) < 250) {
                        this.L0 = 25;
                        this.U0 = i7 + 25;
                        this.M0 = Math.max(this.M0, 25);
                    }
                }
                int i50 = this.M0;
                if (i50 > 0) {
                    this.M0 = i50 - 1;
                }
            }
            if (z17) {
                i4 = 1;
            } else {
                int i51 = this.b;
                int i52 = 0;
                for (int i53 = 0; i53 < i51; i53++) {
                    if (this.X0[i53] > (this.C0[i53] + this.Z0[i53]) * 4.0f) {
                        this.O0[i52] = this.Y0[i53];
                        i52++;
                    }
                }
                if (i52 >= 6) {
                    for (int i54 = 1; i54 < i52; i54++) {
                        float f72 = this.O0[i54];
                        int i55 = i54 - 1;
                        while (i55 >= 0) {
                            float[] fArr30 = this.O0;
                            float f73 = fArr30[i55];
                            if (f73 <= f72) {
                                break;
                            }
                            fArr30[i55 + 1] = f73;
                            i55--;
                        }
                        this.O0[i55 + 1] = f72;
                    }
                    float[] fArr31 = this.O0;
                    float f74 = fArr31[i52 / 4];
                    float f75 = fArr31[(i52 * 3) / 4];
                    z7 = (f74 >= 4.0f || f75 <= -4.0f) && f75 - f74 <= 6.0f;
                } else {
                    z7 = false;
                }
                boolean[] zArr = this.N0;
                int i56 = this.Q0;
                if (zArr[i56]) {
                    this.R0--;
                }
                zArr[i56] = z7;
                if (z7) {
                    i4 = 1;
                    this.R0++;
                } else {
                    i4 = 1;
                }
                this.Q0 = (i56 + i4) % 40;
                if (this.R0 >= 25) {
                    f(this.a.z);
                }
            }
        } else {
            z = z16;
            i3 = i37;
            f = f15;
            z2 = z13;
            z3 = z15;
            i4 = 1;
            f2 = 0.0f;
        }
        for (int i57 = 0; i57 < this.b; i57++) {
            if (this.X0[i57] + this.C0[i57] < this.Z0[i57] * 0.1f) {
                float fC6 = K53.c(this.G0[i57]);
                float[] fArr32 = this.E0;
                if (Float.isNaN(fArr32[i57])) {
                    fArr32[i57] = fC6;
                } else {
                    float f76 = fArr32[i57];
                    if (fC6 < f76) {
                        fArr32[i57] = fC6;
                    } else {
                        fArr32[i57] = f76 + 0.05f;
                    }
                }
                float[] fArr33 = this.F0;
                if (Float.isNaN(fArr33[i57])) {
                    fArr33[i57] = fC6;
                } else {
                    if (fC6 < fArr32[i57] + 6.0f) {
                        float f77 = fArr33[i57];
                        fArr33[i57] = AbstractC6494o8.c(fC6, f77, 0.05f, f77);
                    }
                    f3 = fArr33[i57];
                    f4 = fArr32[i57];
                    if (f3 < f4) {
                        fArr33[i57] = f4;
                    }
                }
                f3 = fArr33[i57];
                f4 = fArr32[i57];
                if (f3 < f4) {
                    fArr33[i57] = f4;
                }
            }
        }
        boolean z18 = (!z2 || this.K || (!z && this.g0.o)) ? false : i4;
        long j10 = j - ((long) 160);
        long jFloorDiv5 = Math.floorDiv(j10, 16L);
        long jFloorDiv6 = Math.floorDiv(j - 1, 16L);
        while (true) {
            j2 = 1023;
            if (jFloorDiv5 > jFloorDiv6) {
                break;
            }
            int i58 = (int) (jFloorDiv5 & 1023);
            this.b0[i58] = jFloorDiv5;
            this.c0[i58] = z18;
            jFloorDiv5++;
        }
        long jFloorDiv7 = (Math.floorDiv(j, 16L) - 1) - ((long) this.h0);
        long j11 = this.f0;
        if (j11 == Long.MIN_VALUE || jFloorDiv7 - j11 > 512) {
            this.f0 = jFloorDiv7;
        }
        while (true) {
            long j12 = this.f0;
            if (j12 > jFloorDiv7) {
                break;
            }
            this.f0 = j12 + 1;
            int i59 = (int) (j12 & j2);
            if (this.a0[i59] == j12 && this.b0[i59] == j12) {
                if (this.c0[i59]) {
                    C6475o40 c6475o44 = this.a;
                    long j13 = j12 - ((long) c6475o44.j);
                    long j14 = (j12 - ((long) c6475o44.k)) - 1;
                    long j15 = this.e0;
                    if (j15 == Long.MIN_VALUE || j15 < j14 || j13 - j15 > 960) {
                        this.e0 = j14;
                    }
                    while (true) {
                        long j16 = this.e0;
                        if (j16 > j13) {
                            break;
                        }
                        this.e0 = j16 + 1;
                        long j17 = ((long) 16) * j16;
                        long j18 = j13;
                        float fI2 = i(j17 - 1);
                        float f78 = f2;
                        int i60 = 0;
                        while (i60 < 16) {
                            long j19 = j17 + 1;
                            float fI3 = i(j17);
                            float f79 = fI3 - (fI2 * 0.9f);
                            f78 += f79 * f79;
                            i60++;
                            fI2 = fI3;
                            j17 = j19;
                        }
                        this.d0[(int) (j16 & 1023)] = Math.max(-80.0f, K53.c(f78 / 16));
                        j13 = j18;
                    }
                    this.g0.a(this.Z[i59], this.d0, 1023, j12);
                    j2 = 1023;
                }
            }
        }
        this.r = this.g0.o;
        C3922eY c3922eY4 = this.g0;
        this.q = c3922eY4.o ? c3922eY4.p : Float.NaN;
        return new C1721Qo((j10 * 62500) + this.y, i3, f, z2, z3);
    }

    public final float[][] e() {
        return new float[][]{this.l0, this.m0, this.x0, this.y0, this.r0, this.n0, this.o0, this.p0, this.q0, this.s0, this.t0, this.u0, this.v0, this.w0, this.B0, this.z0};
    }

    public final void f(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            float[] fArr = this.y0;
            fArr[i2] = Math.min(fArr[i2], 2.0f);
            float[] fArr2 = this.o0;
            fArr2[i2] = Math.min(fArr2[i2], 100.0f);
        }
        this.L0 = this.a.y;
        this.M0 = i;
        this.U0 = 0;
        this.T0 = 0.0f;
        AbstractC0450Ei.z(this.N0);
        this.R0 = 0;
    }

    public final void g() {
        int i = 0;
        while (true) {
            int i2 = this.b;
            C6475o40 c6475o40 = this.a;
            if (i >= i2) {
                this.I0 = false;
                this.J0 = c6475o40.E;
                this.K0 = -200.0f;
                this.L0 = c6475o40.y;
                this.M0 = c6475o40.z;
                this.U0 = 0;
                this.T0 = 0.0f;
                this.A0 = c6475o40.g;
                AbstractC0450Ei.z(this.N0);
                this.R0 = 0;
                this.Q0 = 0;
                return;
            }
            float f = c6475o40.w;
            this.l0[i] = f;
            float f2 = c6475o40.v + f;
            this.m0[i] = f2;
            this.n0[i] = 3.0f;
            this.o0[i] = 0.0f;
            this.p0[i] = 0.0f;
            this.q0[i] = 0.0f;
            this.r0[i] = f + 13.0f;
            this.s0[i] = 0.0f;
            this.t0[i] = 0.0f;
            this.u0[i] = 0.0f;
            this.v0[i] = c6475o40.p;
            this.w0[i] = 0.0f;
            this.x0[i] = f2;
            this.y0[i] = 3.0f;
            this.z0[i] = 0.0f;
            this.B0[i] = 0.0f;
            this.C0[i] = 0.0f;
            this.D0[i] = 0.0f;
            this.E0[i] = Float.NaN;
            this.F0[i] = Float.NaN;
            i++;
        }
    }

    public final void h(long j) {
        long j2 = this.B;
        if (j2 <= j) {
            return;
        }
        for (long jMax = Math.max(j, j2 - ((long) 65536)); jMax < this.B; jMax++) {
            this.A[(int) (65535 & jMax)] = 0.0f;
        }
        if (j < this.C) {
            this.C = j;
        }
    }

    public final float i(long j) {
        long j2 = this.B;
        if (j >= j2 || j < j2 - ((long) 65536)) {
            return 0.0f;
        }
        return this.A[(int) (j & 65535)];
    }

    public final long j(long j) {
        return Math.floorDiv(((j - this.y) * ((long) 16000)) + 500000000, 1000000000L);
    }
}
