package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: g5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4337g5 implements InterfaceC7278r40, InterfaceC8924xC0 {
    public final float[] A;
    public final boolean[] B;
    public final long[] C;
    public final short[] D;
    public long E;
    public long F;
    public final ReentrantLock G;
    public volatile boolean H;
    public volatile boolean I;
    public boolean J;
    public long K;
    public int L;
    public long M;
    public InterfaceC7011q40 N;
    public int O;
    public int P;
    public boolean Q;
    public long R;
    public int S;
    public final short[] T;
    public final short[] U;
    public final short[] V;
    public final float[] W;
    public int X;
    public final float[] Y;
    public final float[] Z;
    public final InterfaceC2389Wz a;
    public final float[] a0;
    public final C7641sQ1 b;
    public final float[] b0;
    public final int c;
    public boolean c0;
    public final C5758lO1 d;
    public final C9319yg1 d0;
    public final Xh3 e;
    public final C9319yg1 e0;
    public final float[] f;
    public final int f0;
    public final float g;
    public final float[] g0;
    public volatile int h;
    public int h0;
    public volatile String i;
    public int i0;
    public volatile float j;
    public float j0;
    public volatile float k;
    public int k0;
    public volatile float l;
    public long l0;
    public volatile float m;
    public int m0;
    public volatile long n;
    public final float[] n0;
    public volatile boolean o;
    public final float o0;
    public volatile long p;
    public final K p0;
    public volatile int q;
    public volatile int r;
    public volatile long s;
    public volatile float t;
    public volatile float u;
    public final C7546s40 v;
    public volatile int w;
    public volatile float x;
    public volatile float y;
    public final float[] z;

    public C4337g5(HT ht) {
        C4605h5 c4605h5 = C4605h5.D;
        this.a = ht;
        this.b = new C7641sQ1(c4605h5.t, c4605h5.u, 4);
        int i = c4605h5.a;
        this.c = i;
        this.d = new C5758lO1(512);
        this.e = new Xh3(c4605h5.b, c4605h5.c, i);
        float[] fArr = new float[320];
        for (int i2 = 0; i2 < 320; i2++) {
            fArr[i2] = (float) (0.5d - (Math.cos((((double) i2) * 6.283185307179586d) / ((double) 320)) * 0.5d));
        }
        this.f = fArr;
        double d = 0.0d;
        for (int i3 = 0; i3 < 320; i3++) {
            float f = fArr[i3];
            d += (double) (f * f);
        }
        this.g = (float) (2.0d / (((double) 512) * d));
        this.h = c4605h5.k;
        this.j = Float.NaN;
        this.k = Float.NaN;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.o = true;
        this.t = Float.NaN;
        this.u = Float.NaN;
        this.v = new C7546s40();
        this.x = Float.NaN;
        this.y = Float.NaN;
        this.z = new float[512];
        this.A = new float[512];
        this.B = new boolean[512];
        long[] jArr = new long[512];
        for (int i4 = 0; i4 < 512; i4++) {
            jArr[i4] = Long.MIN_VALUE;
        }
        this.C = jArr;
        this.D = new short[64000];
        this.E = Long.MIN_VALUE;
        this.F = Long.MIN_VALUE;
        this.G = new ReentrantLock();
        this.J = true;
        this.K = -2305843009213693952L;
        this.M = Long.MIN_VALUE;
        int i5 = c4605h5.k;
        this.O = i5;
        int i6 = c4605h5.j;
        this.P = i6 == -2 ? Math.max(0, i5 - c4605h5.i) : Math.max(-1, i6);
        this.T = new short[160];
        this.U = new short[160];
        this.V = new short[160];
        this.W = new float[512];
        this.Y = new float[512];
        this.Z = new float[257];
        int i7 = this.c;
        this.a0 = new float[i7];
        this.b0 = new float[i7];
        int iMax = Math.max(1, c4605h5.r / 50);
        this.d0 = new C9319yg1(c4605h5.s, this.c, iMax);
        this.e0 = new C9319yg1(c4605h5.s, 1, iMax);
        int iMax2 = Math.max(1, c4605h5.e / 10);
        this.f0 = iMax2;
        this.g0 = new float[iMax2];
        this.k0 = c4605h5.n;
        this.l0 = Long.MIN_VALUE;
        this.n0 = new float[3];
        this.o0 = (float) Math.exp((-10.0f) / AbstractC9316yf3.b(c4605h5.h, 0.001f));
        this.p0 = new K(this, 3);
    }

    public static float e(C4337g5 c4337g5, long j, long j2) {
        C7641sQ1 c7641sQ1 = c4337g5.b;
        ReentrantLock reentrantLock = c4337g5.G;
        float fLog10 = Float.NaN;
        if (reentrantLock.tryLock()) {
            try {
                long jFloorDiv = Math.floorDiv(c7641sQ1.g(j), 160L);
                long jFloorDiv2 = Math.floorDiv(c7641sQ1.g(j2), 160L);
                if (jFloorDiv2 - jFloorDiv <= 512) {
                    int i = 0;
                    double d = 0.0d;
                    double d2 = 0.0d;
                    while (jFloorDiv < jFloorDiv2) {
                        int i2 = (int) (jFloorDiv & 511);
                        if (c4337g5.C[i2] == jFloorDiv && c4337g5.B[i2]) {
                            d += (double) c4337g5.z[i2];
                            d2 += (double) c4337g5.A[i2];
                            i++;
                        }
                        jFloorDiv++;
                    }
                    if (i >= 20 && d > 0.0d) {
                        fLog10 = (float) (Math.log10(d / Math.max(d2, 1.0E-12d)) * 10.0d);
                    }
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        return fLog10;
    }

    @Override // defpackage.InterfaceC7278r40
    public final void a(long j) {
        this.b.e(2, j);
    }

    @Override // defpackage.InterfaceC7278r40
    public final void b(long j) {
        this.b.e(3, j);
    }

    public final C5911ly1 c(int i) {
        C5911ly1 c5911ly1 = null;
        if (!this.G.tryLock()) {
            return null;
        }
        try {
            if (this.i == null) {
                long j = this.F;
                if (j != Long.MIN_VALUE) {
                    long jMax = Math.max(this.E, j - (((long) i) * 16));
                    int i2 = (int) (this.F - jMax);
                    if (i2 > 0) {
                        byte[] bArr = new byte[i2 * 2];
                        for (int i3 = 0; i3 < i2; i3++) {
                            long j2 = (((long) i3) + jMax) % 64000;
                            short s = this.D[(int) (j2 + (64000 & (((j2 ^ 64000) & ((-j2) | j2)) >> 63)))];
                            int i4 = i3 * 2;
                            bArr[i4] = (byte) (s & 255);
                            bArr[i4 + 1] = (byte) (s >> 8);
                        }
                        C7641sQ1 c7641sQ1 = this.b;
                        c5911ly1 = new C5911ly1(Long.valueOf((this.F * 62500) + c7641sQ1.o), bArr);
                    }
                }
            }
            return c5911ly1;
        } finally {
            this.G.unlock();
        }
    }

    public final void d() {
        InterfaceC7011q40 interfaceC7011q40 = this.N;
        if (interfaceC7011q40 == null) {
            return;
        }
        this.N = null;
        try {
            interfaceC7011q40.close();
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:132:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:305:0x0709 A[PHI: r8
  0x0709: PHI (r8v28 long) = (r8v26 long), (r8v29 long) binds: [B:307:0x070d, B:303:0x0706] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:311:0x0720  */
    /* JADX WARN: Code duplicated, block: B:313:0x072a  */
    /* JADX WARN: Code duplicated, block: B:314:0x072c  */
    /* JADX WARN: Code duplicated, block: B:315:0x072f  */
    /* JADX WARN: Code duplicated, block: B:318:0x0739  */
    /* JADX WARN: Code duplicated, block: B:319:0x073c  */
    /* JADX WARN: Code duplicated, block: B:329:0x075a  */
    /* JADX WARN: Code duplicated, block: B:336:0x0774  */
    /* JADX WARN: Code duplicated, block: B:337:0x0777  */
    /* JADX WARN: Code duplicated, block: B:59:0x011d A[PHI: r3
  0x011d: PHI (r3v69 q40) = (r3v3 q40), (r3v71 q40) binds: [B:54:0x010f, B:57:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [int] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v49 */
    public final List f(long j, byte[] bArr, int i, int i2) {
        boolean z;
        long j2;
        C4337g5 c4337g5;
        ArrayList arrayList;
        InterfaceC7011q40 interfaceC7011q40;
        ArrayList arrayList2;
        long j3;
        C4605h5 c4605h5;
        long j4;
        C1721Qo c1721Qo;
        long j5;
        int i3;
        boolean z2;
        C9319yg1 c9319yg1;
        float f;
        float f2;
        boolean z3;
        int iMin;
        int i4;
        float[] fArr;
        int i5;
        long j6;
        long j7;
        int i6;
        C4337g5 c4337g6 = this;
        C7641sQ1 c7641sQ1 = c4337g6.b;
        int i7 = 1;
        if (!c7641sQ1.p) {
            c7641sQ1.o = j - 10000000000L;
            c7641sQ1.p = true;
        }
        c7641sQ1.c(c4337g6.p0);
        InterfaceC7011q40 interfaceC7011q40G = c4337g6.N;
        Q50 q50 = Q50.O;
        if (interfaceC7011q40G == null && (interfaceC7011q40G = g()) == null) {
            return q50;
        }
        int i8 = 2;
        int i9 = i2 / 2;
        if (i9 <= 0) {
            return q50;
        }
        ArrayList arrayList3 = new ArrayList((i9 / 160) + 1);
        long jG = c4337g6.b.g(j);
        boolean z4 = false;
        ?? r10 = 0;
        long j8 = 16;
        if (c4337g6.Q) {
            long j9 = jG - c4337g6.R;
            if (Math.abs(j9) > 800) {
                c4337g6.R = jG;
                c4337g6.S = 0;
                AbstractC0450Ei.w(c4337g6.W, 0.0f);
                c4337g6.X = 0;
                c4337g6.i0 = 0;
            } else if (Math.abs(j9) > 16) {
                c4337g6.R += j9;
            }
        } else {
            c4337g6.Q = true;
            c4337g6.R = jG;
        }
        c4337g6.j0 = 0.0f;
        int i10 = i;
        int i11 = 0;
        while (i11 < i9) {
            short[] sArr = c4337g6.T;
            int i12 = c4337g6.S;
            sArr[i12] = (short) ((bArr[i10 + 1] << 8) | (bArr[i10] & 255));
            int i13 = i10 + i8;
            long j10 = c4337g6.R + 1;
            c4337g6.R = j10;
            int i14 = i12 + i7;
            c4337g6.S = i14;
            if (i14 == 160) {
                c4337g6.S = r10;
                C4605h5 c4605h6 = C4605h5.D;
                if (c4605h6.z) {
                    if (c4337g6.o) {
                        c4337g6.K = j10;
                    }
                    if (c4337g6.e0.k >= c4605h6.q) {
                        long j11 = ((long) c4605h6.A) * j8;
                        if (j10 - c4337g6.K > j11) {
                            C7641sQ1 c7641sQ2 = c4337g6.b;
                            if (c7641sQ2.r + j11 <= j10) {
                                long j12 = c4337g6.R;
                                if (c7641sQ2.z && j12 >= c7641sQ2.B) {
                                    c7641sQ2.z = r10;
                                }
                                if (c4337g6.J) {
                                    c4337g6.J = r10;
                                    c4337g6.t = Float.NaN;
                                }
                                c4337g6.p++;
                                j2 = 16;
                                z = false;
                            }
                            arrayList3 = arrayList;
                            c4337g6 = c4337g5;
                            r10 = r10;
                            j8 = j2;
                            z4 = z;
                            i9 = i9;
                            i7 = 1;
                            i8 = 2;
                            i11++;
                            i10 = i13;
                        }
                    }
                }
                if (!c4337g6.J) {
                    long j13 = c4337g6.R - ((long) 160);
                    c4337g6.J = true;
                    c4337g6.q++;
                    if (interfaceC7011q40G.a()) {
                        AbstractC0450Ei.w(c4337g6.W, 0.0f);
                        c4337g6.X = r10;
                        c4337g6.c0 = r10;
                        c4337g6.i0 = r10;
                        c4337g6.L = c4605h6.B;
                        c4337g6.M = j13;
                    } else {
                        d();
                        interfaceC7011q40G = g();
                        if (interfaceC7011q40G == null) {
                            interfaceC7011q40G = null;
                        } else {
                            AbstractC0450Ei.w(c4337g6.W, 0.0f);
                            c4337g6.X = r10;
                            c4337g6.c0 = r10;
                            c4337g6.i0 = r10;
                            c4337g6.L = c4605h6.B;
                            c4337g6.M = j13;
                        }
                    }
                    if (interfaceC7011q40G == null) {
                        return arrayList3;
                    }
                }
                long j14 = c4337g6.R;
                C7641sQ1 c7641sQ3 = c4337g6.b;
                if (c7641sQ3.z && j14 >= c7641sQ3.B) {
                    c7641sQ3.z = r10;
                }
                long j15 = 0;
                if (c4605h6.C) {
                    boolean z5 = c7641sQ3.z;
                    int i15 = 160;
                    for (?? r5 = r10; r5 < i15; r5++) {
                        C7546s40 c7546s40 = c4337g6.v;
                        long j16 = j14;
                        long j17 = (j14 - ((long) i15)) + ((long) r5);
                        float f3 = c4337g6.T[r5] / 32768.0f;
                        float fB = c4337g6.b.b(j17);
                        int i16 = c4337g6.O;
                        int i17 = c7546s40.b;
                        int i18 = i13;
                        int i19 = i11;
                        long jFloorDiv = Math.floorDiv(j17, i17);
                        long j18 = c7546s40.g;
                        if (jFloorDiv != j18) {
                            boolean z6 = c7546s40.n;
                            C3922eY c3922eY = c7546s40.a;
                            if (z6 && jFloorDiv == j18 + 1 && c7546s40.h == i17) {
                                c7546s40.x = i16;
                                int i20 = (int) (j18 & 2047);
                                boolean[] zArr = c7546s40.e;
                                if (zArr[(int) ((j18 - ((long) 1200)) & 2047)]) {
                                    c7546s40.f--;
                                }
                                double d = i17;
                                double d2 = c7546s40.j / d;
                                float fLog10 = d2 <= 1.0E-10d ? -100.0f : (float) (Math.log10(d2) * 10.0d);
                                boolean z7 = fLog10 > -60.0f;
                                c7546s40.c[i20] = fLog10;
                                double d3 = c7546s40.i / d;
                                float fLog11 = d3 <= 1.0E-10d ? -100.0f : (float) (Math.log10(d3) * 10.0d);
                                float[] fArr2 = c7546s40.d;
                                fArr2[i20] = fLog11;
                                zArr[i20] = z7;
                                if (z7) {
                                    c7546s40.f++;
                                    j7 = jFloorDiv;
                                    long j19 = c7546s40.g - c7546s40.m;
                                    long[] jArr = c7546s40.y;
                                    if (j19 > 1000) {
                                        if (!c7546s40.s) {
                                            int i21 = 128;
                                            for (int i22 = 0; i22 < 257; i22++) {
                                                if (jArr[i22] > jArr[i21]) {
                                                    i21 = i22;
                                                }
                                            }
                                            if (jArr[i21] == 0) {
                                                i6 = 0;
                                            } else {
                                                i6 = ((i21 - 128) * 8) - c7546s40.x;
                                                if (Math.abs(i6) <= 12) {
                                                    i6 = 0;
                                                }
                                            }
                                            if (c7546s40.t != i6) {
                                                c7546s40.t = i6;
                                            }
                                        }
                                        c7546s40.a(true);
                                    }
                                    c7546s40.s = false;
                                    c7546s40.m = c7546s40.g;
                                    int i23 = c7546s40.t + i16;
                                    if (!Float.isNaN(c7546s40.r)) {
                                        float f4 = i23;
                                        if (Math.abs(c7546s40.r - f4) <= 12.0f) {
                                            int i24 = AbstractC9316yf3.i(AbstractC7404rY0.l(f4 / 8) + 128, 0, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                                            jArr[i24] = jArr[i24] + 1;
                                        }
                                    }
                                } else {
                                    j7 = jFloorDiv;
                                }
                                long j20 = c7546s40.g - 400;
                                float f5 = fArr2[(int) (j20 & 2047)];
                                if (!z5 && c7546s40.f >= 100 && f5 > -99.0f) {
                                    c7546s40.a.a(f5, c7546s40.c, 2047, j20);
                                    int i25 = c7546s40.q + 1;
                                    c7546s40.q = i25;
                                    if (i25 >= 100) {
                                        c7546s40.q = 0;
                                        float f6 = c3922eY.r;
                                        if (c3922eY.k < 1000 || Float.isNaN(f6) || c3922eY.s < 0.5f) {
                                            int i26 = 0;
                                            c7546s40.p = i26;
                                        } else {
                                            int iL = AbstractC7404rY0.l(f6 - i16);
                                            if (c7546s40.p <= 0 || Math.abs(iL - c7546s40.o) > 4) {
                                                c7546s40.p = 1;
                                            } else {
                                                c7546s40.p++;
                                            }
                                            c7546s40.o = iL;
                                            if (c7546s40.p >= 8) {
                                                c7546s40.r = f6;
                                                c7546s40.v = f6;
                                                if (Math.abs(iL - c7546s40.t) > 12) {
                                                    c7546s40.t = AbstractC9316yf3.i(iL, (-340) - i16, 790 - i16);
                                                    c7546s40.u++;
                                                }
                                            }
                                        }
                                    }
                                }
                                j6 = j7;
                                i5 = 0;
                            } else {
                                if (z6) {
                                    c3922eY.b();
                                    i5 = 0;
                                    c7546s40.p = 0;
                                    c7546s40.q = 0;
                                    c7546s40.f = 0;
                                    AbstractC0450Ei.z(c7546s40.e);
                                    AbstractC0450Ei.w(c7546s40.c, -100.0f);
                                    AbstractC0450Ei.w(c7546s40.d, -100.0f);
                                } else {
                                    i5 = 0;
                                }
                                j6 = jFloorDiv;
                            }
                            c7546s40.g = j6;
                            c7546s40.h = i5;
                            c7546s40.i = 0.0d;
                            c7546s40.j = 0.0d;
                            c7546s40.n = true;
                        } else {
                            f3 = f3;
                            fB = fB;
                            c4605h6 = c4605h6;
                        }
                        float f7 = f3 - (c7546s40.k * 0.95f);
                        float f8 = fB - (c7546s40.l * 0.95f);
                        c7546s40.k = f3;
                        c7546s40.l = fB;
                        c7546s40.i += (double) (f7 * f7);
                        c7546s40.j += (double) (f8 * f8);
                        c7546s40.h++;
                        c4337g6 = this;
                        j14 = j16;
                        i11 = i19;
                        i13 = i18;
                        i9 = i9;
                        arrayList3 = arrayList3;
                        interfaceC7011q40G = interfaceC7011q40G;
                        c4605h6 = c4605h6;
                        i15 = 160;
                    }
                    i13 = i13;
                    i11 = i11;
                    interfaceC7011q40 = interfaceC7011q40G;
                    arrayList2 = arrayList3;
                    i9 = i9;
                    j3 = j14;
                    c4605h5 = c4605h6;
                    c4337g5 = c4337g6;
                    c4337g5.w = c4337g5.v.t;
                    c4337g5.x = c4337g5.v.r;
                    c4337g5.y = c4337g5.v.v;
                    j4 = 16;
                    j15 = ((long) c4337g5.w) * 16;
                } else {
                    i13 = i13;
                    i11 = i11;
                    interfaceC7011q40 = interfaceC7011q40G;
                    arrayList2 = arrayList3;
                    i9 = i9;
                    j3 = j14;
                    c4605h5 = c4605h6;
                    j4 = 16;
                    c4337g5 = c4337g6;
                }
                long j21 = 160;
                long j22 = j3 - j21;
                C4605h5 c4605h7 = c4605h5;
                long j23 = (j22 - (((long) c4605h7.i) * j4)) - j15;
                int i27 = 0;
                boolean z8 = false;
                for (int i28 = 160; i27 < i28; i28 = 160) {
                    int i29 = AbstractC9316yf3.i(AbstractC7404rY0.l(c4337g5.b.b(((long) i27) + j23) * 32768.0f), -32768, 32767);
                    c4337g5.U[i27] = (short) i29;
                    if (i29 != 0) {
                        z8 = true;
                    }
                    i27++;
                }
                InterfaceC7011q40 interfaceC7011q41 = interfaceC7011q40;
                if (interfaceC7011q41.g(c4337g5.U) && interfaceC7011q41.c(c4337g5.T, c4337g5.V)) {
                    c4337g5.n++;
                    if (z8) {
                        c4337g5.s++;
                    }
                    boolean z9 = c4337g5.L > 0;
                    long jD = j22 - ((long) interfaceC7011q41.d());
                    long jMax = Math.max(jD, c4337g5.M);
                    long j24 = j21 + jD;
                    if (jMax < j24) {
                        if (c4337g5.F != jMax) {
                            c4337g5.E = jMax;
                        }
                        while (jMax < j24) {
                            long j25 = j22;
                            long j26 = jMax % 64000;
                            c4337g5.D[(int) (j26 + ((((j26 ^ 64000) & ((-j26) | j26)) >> 63) & 64000))] = c4337g5.V[(int) (jMax - jD)];
                            jMax++;
                            j22 = j25;
                        }
                        j5 = j22;
                        c4337g5.F = j24;
                        long j27 = j24 - ((long) 64000);
                        if (c4337g5.E < j27) {
                            c4337g5.E = j27;
                        }
                    } else {
                        j5 = j22;
                    }
                    int i30 = c4337g5.m0 + 1;
                    c4337g5.m0 = i30;
                    if (i30 >= c4605h7.v) {
                        c4337g5.m0 = 0;
                        c4337g5.m = interfaceC7011q41.f();
                        if (!Float.isNaN(c4605h7.x) && c4337g5.n >= c4605h7.y && c4337g5.m > c4605h7.x) {
                            String strJ = AbstractC6494o8.j("too_slow block_us=", AbstractC7404rY0.l(c4337g5.m));
                            if (c4337g5.i == null) {
                                c4337g5.i = strJ;
                            }
                            d();
                        } else if (interfaceC7011q41.e(c4337g5.n0)) {
                            c4337g5.l = c4337g5.n0[0];
                            c4337g5.k = c4337g5.n0[1];
                            float f9 = c4337g5.n0[2];
                            if (f9 <= 0.0f) {
                                f9 = Float.NaN;
                            }
                            c4337g5.j = f9;
                        }
                    }
                    for (int i31 = 0; i31 < 160; i31++) {
                        float[] fArr3 = c4337g5.W;
                        int i32 = c4337g5.X;
                        fArr3[i32 & 511] = c4337g5.V[i31] / 32768.0f;
                        c4337g5.X = i32 + 1;
                    }
                    long j28 = (j5 - (((long) c4337g5.O) * 16)) - j15;
                    double d4 = 0.0d;
                    for (int i33 = 0; i33 < 160; i33++) {
                        float fB2 = c4337g5.b.b(((long) i33) + j28);
                        d4 += (double) (fB2 * fB2);
                    }
                    double d5 = 160;
                    long j29 = j3;
                    if (N83.g((float) (d4 / d5)) > c4605h7.m) {
                        c4337g5.l0 = j29;
                    }
                    long j30 = c4337g5.l0;
                    boolean z10 = j30 != Long.MIN_VALUE && j29 - j30 <= ((long) c4605h7.l) * 16;
                    int i34 = 0;
                    double d6 = 0.0d;
                    double d7 = 0.0d;
                    for (int i35 = 160; i34 < i35; i35 = 160) {
                        double d8 = ((double) c4337g5.T[i34]) / 32768.0d;
                        double d9 = ((double) c4337g5.V[i34]) / 32768.0d;
                        d6 += d8 * d8;
                        d7 = (d9 * d9) + d7;
                        i34++;
                    }
                    long jFloorDiv2 = Math.floorDiv(j29, 160L);
                    int i36 = (int) (511 & jFloorDiv2);
                    c4337g5.C[i36] = jFloorDiv2;
                    c4337g5.z[i36] = (float) (d6 / d5);
                    c4337g5.A[i36] = (float) (d7 / d5);
                    c4337g5.B[i36] = z10 && !z9;
                    int i37 = 0;
                    while (true) {
                        if (i37 >= 320) {
                            break;
                        }
                        c4337g5.Y[i37] = c4337g5.W[((c4337g5.X - 320) + i37) & 511] * c4337g5.f[i37];
                        i37++;
                    }
                    for (i3 = 320; i3 < 512; i3++) {
                        c4337g5.Y[i3] = 0.0f;
                    }
                    c4337g5.d.a(c4337g5.Y, c4337g5.Z);
                    int i38 = c4337g5.c;
                    for (int i39 = 0; i39 < i38; i39++) {
                        Xh3 xh3 = c4337g5.e;
                        int i40 = ((int[]) xh3.c)[i39];
                        float f10 = 0.0f;
                        for (int i41 = ((int[]) xh3.b)[i39]; i41 < i40; i41++) {
                            f10 += c4337g5.Z[i41];
                        }
                        c4337g5.a0[i39] = f10 * c4337g5.g;
                    }
                    if (!c4337g5.c0) {
                        int i42 = c4337g5.c;
                        for (int i43 = 0; i43 < i42; i43++) {
                            c4337g5.b0[i43] = c4337g5.a0[i43];
                        }
                        c4337g5.c0 = true;
                    }
                    int i44 = c4337g5.L;
                    boolean z11 = i44 > 0;
                    if (z11) {
                        c4337g5.L = i44 - 1;
                    }
                    boolean z12 = c4337g5.k0 > 0 || c4337g5.e0.k < c4605h7.q || z11;
                    float f11 = -200.0f;
                    float f12 = 0.0f;
                    int i45 = 0;
                    float fMax = 0.0f;
                    int i46 = 0;
                    for (int i47 = c4337g5.c; i45 < i47; i47 = i47) {
                        float f13 = c4337g5.a0[i45];
                        f12 += f13;
                        float[] fArr4 = c4337g5.b0;
                        float f14 = c4337g5.o0;
                        float fC = AbstractC6494o8.c(1.0f, f14, f13, fArr4[i45] * f14);
                        fArr4[i45] = fC;
                        float fG = N83.g(fC);
                        if (!z11) {
                            c4337g5.d0.b(fG, i45);
                        }
                        float[] fArr5 = c4337g5.d0.g;
                        float f15 = Float.isNaN(fArr5[i45]) ? fG : fArr5[i45];
                        float f16 = fG - f15;
                        if (f16 >= c4605h7.g) {
                            i46++;
                            fMax = Math.max(0.0f, c4337g5.b0[i45] - ((float) Math.pow(10.0d, ((double) f15) / 10.0d))) + fMax;
                        }
                        if (f16 > f11) {
                            f11 = f16;
                        }
                        i45++;
                        z11 = z11;
                    }
                    boolean z13 = z11;
                    z = false;
                    c4337g5.d0.a();
                    if (fMax > c4337g5.j0) {
                        c4337g5.j0 = fMax;
                    }
                    float[] fArr6 = c4337g5.g0;
                    int i48 = c4337g5.h0;
                    fArr6[i48] = f12;
                    int i49 = c4337g5.f0;
                    c4337g5.h0 = (i48 + 1) % i49;
                    int i50 = c4337g5.i0;
                    if (i50 < i49) {
                        c4337g5.i0 = i50 + 1;
                    }
                    int i51 = c4337g5.i0;
                    float f17 = 0.0f;
                    for (int i52 = 0; i52 < i51; i52++) {
                        f17 += c4337g5.g0[i52];
                    }
                    float fG2 = N83.g(f17 / c4337g5.i0);
                    long j31 = c4337g5.l0;
                    if (j31 != Long.MIN_VALUE) {
                        long j32 = j29 - j31;
                        j2 = 16;
                        if (j32 <= ((long) c4605h7.f) * 16) {
                            z2 = false;
                        }
                        c9319yg1 = c4337g5.e0;
                        if (c9319yg1.k > 0) {
                            fArr = c9319yg1.g;
                            if (Float.isNaN(fArr[z2 ? 1 : 0])) {
                                f = fG2;
                            } else {
                                f = fArr[z2 ? 1 : 0];
                            }
                        } else {
                            f = Float.NaN;
                        }
                        c4337g5.u = f;
                        if (Float.isNaN(f)) {
                            f2 = Float.NaN;
                        } else {
                            f2 = fG2 - f;
                        }
                        if (!Float.isNaN(f2) || f2 < c4605h7.d || (!Float.isNaN(c4605h7.w) && fG2 < c4605h7.w)) {
                            z3 = z2 ? 1 : 0;
                        } else {
                            z3 = true;
                        }
                        if (z10 && (i4 = c4337g5.k0) > 0) {
                            c4337g5.k0 = i4 - 1;
                        }
                        long j33 = (62500 * j5) + c4337g5.b.o;
                        if (z3) {
                            iMin = i46;
                        } else {
                            iMin = Math.min(i46, 1);
                        }
                        c1721Qo = new C1721Qo(j33, iMin, f11, z10, z12);
                        r10 = z2;
                    } else {
                        j2 = 16;
                    }
                    if (z13) {
                        z2 = false;
                    } else {
                        z2 = false;
                        c4337g5.e0.b(fG2, 0);
                        c4337g5.e0.a();
                    }
                    c9319yg1 = c4337g5.e0;
                    if (c9319yg1.k > 0) {
                        fArr = c9319yg1.g;
                        if (Float.isNaN(fArr[z2 ? 1 : 0])) {
                            f = fG2;
                        } else {
                            f = fArr[z2 ? 1 : 0];
                        }
                    } else {
                        f = Float.NaN;
                    }
                    c4337g5.u = f;
                    if (Float.isNaN(f)) {
                        f2 = Float.NaN;
                    } else {
                        f2 = fG2 - f;
                    }
                    if (Float.isNaN(f2)) {
                        z3 = z2 ? 1 : 0;
                    } else {
                        z3 = z2 ? 1 : 0;
                    }
                    if (z10) {
                        c4337g5.k0 = i4 - 1;
                    }
                    long j34 = (62500 * j5) + c4337g5.b.o;
                    if (z3) {
                        iMin = i46;
                    } else {
                        iMin = Math.min(i46, 1);
                    }
                    c1721Qo = new C1721Qo(j34, iMin, f11, z10, z12);
                    r10 = z2;
                } else {
                    r10 = 0;
                    j2 = 16;
                    z = false;
                    if (c4337g5.i == null) {
                        c4337g5.i = "canceller refused a frame";
                    }
                    d();
                    c1721Qo = null;
                }
                if (c1721Qo == null) {
                    return arrayList2;
                }
                arrayList = arrayList2;
                arrayList.add(c1721Qo);
                interfaceC7011q40G = interfaceC7011q41;
                arrayList3 = arrayList;
                c4337g6 = c4337g5;
                r10 = r10;
                j8 = j2;
                z4 = z;
                i9 = i9;
                i7 = 1;
                i8 = 2;
                i11++;
                i10 = i13;
            } else {
                z = z4;
                j2 = j8;
            }
            c4337g5 = c4337g6;
            arrayList = arrayList3;
            arrayList3 = arrayList;
            c4337g6 = c4337g5;
            r10 = r10;
            j8 = j2;
            z4 = z;
            i9 = i9;
            i7 = 1;
            i8 = 2;
            i11++;
            i10 = i13;
        }
        C4337g5 c4337g7 = c4337g6;
        ArrayList arrayList4 = arrayList3;
        if (!arrayList4.isEmpty()) {
            c4337g7.t = N83.g(c4337g7.j0);
        }
        return arrayList4;
    }

    public final InterfaceC7011q40 g() {
        InterfaceC2389Wz interfaceC2389Wz = this.a;
        InterfaceC7011q40 interfaceC7011q40Create = interfaceC2389Wz.create(16000);
        if (interfaceC7011q40Create != null) {
            interfaceC7011q40Create.b(this.P);
            this.N = interfaceC7011q40Create;
            return interfaceC7011q40Create;
        }
        String unavailable = interfaceC2389Wz.getUnavailable();
        if (unavailable == null) {
            unavailable = "no canceller";
        }
        if (this.i == null) {
            this.i = unavailable;
        }
        d();
        return null;
    }

    public final List h(long j, byte[] bArr, int i, int i2) {
        String str = this.i;
        List listF = Q50.O;
        if (str != null || this.I) {
            return listF;
        }
        if (!this.G.tryLock()) {
            this.r++;
            return listF;
        }
        try {
            if (this.I) {
                if (this.H) {
                    this.H = false;
                    d();
                }
                this.G.unlock();
                return listF;
            }
            try {
                listF = f(j, bArr, i, i2);
            } catch (Throwable th) {
                String strConcat = "onMic threw ".concat(th.getClass().getSimpleName());
                if (this.i == null) {
                    this.i = strConcat;
                }
                d();
            }
            if (this.H) {
                this.H = false;
                d();
            }
            this.G.unlock();
            return listF;
        } catch (Throwable th2) {
            if (this.H) {
                this.H = false;
                d();
            }
            this.G.unlock();
            throw th2;
        }
    }

    public final void i(long j) {
        boolean zTryLock;
        this.I = true;
        if (this.i == null) {
            this.i = "released";
        }
        try {
            zTryLock = j <= 0 ? this.G.tryLock() : this.G.tryLock(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            zTryLock = false;
        }
        if (zTryLock) {
            try {
                d();
                return;
            } finally {
                this.G.unlock();
            }
        }
        this.H = true;
        if (this.G.tryLock()) {
            try {
                if (this.H) {
                    this.H = false;
                    d();
                }
            } finally {
                this.G.unlock();
            }
        }
    }
}
