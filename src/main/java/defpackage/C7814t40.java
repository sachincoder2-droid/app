package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: t40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7814t40 implements InterfaceC7278r40, InterfaceC8924xC0 {
    public final C6743p40 a;
    public final C5139j5 b;
    public int d;
    public int e;
    public volatile boolean g;
    public volatile boolean i;
    public volatile String j;
    public float c = Float.NaN;
    public float f = Float.NaN;
    public final C1959Sv1 h = new C1959Sv1();

    public C7814t40(C6743p40 c6743p40, C5139j5 c5139j5) {
        this.a = c6743p40;
        this.b = c5139j5;
    }

    @Override // defpackage.InterfaceC7278r40
    public final void a(long j) {
        this.a.c(2, j);
        C5139j5 c5139j5 = this.b;
        if (c5139j5.b()) {
            try {
                c5139j5.a.a(j);
            } catch (Throwable th) {
                c5139j5.a("threw ".concat(th.getClass().getSimpleName()));
            }
        }
        if (this.j == null) {
            try {
                this.h.a.e(2, j);
            } catch (Throwable th2) {
                this.j = th2.getClass().getSimpleName();
            }
        }
    }

    @Override // defpackage.InterfaceC7278r40
    public final void b(long j) {
        this.a.c(3, j);
        C5139j5 c5139j5 = this.b;
        if (c5139j5.b()) {
            try {
                c5139j5.a.b(j);
            } catch (Throwable th) {
                c5139j5.a("threw ".concat(th.getClass().getSimpleName()));
            }
        }
        if (this.j == null) {
            try {
                this.h.a.e(3, j);
            } catch (Throwable th2) {
                this.j = th2.getClass().getSimpleName();
            }
        }
    }

    public final boolean c() {
        return this.g && this.b.b();
    }

    public final float d() {
        return this.a.u;
    }

    public final float e() {
        return c() ? this.b.a.t : this.a.t;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0390  */
    /* JADX WARN: Code duplicated, block: B:152:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:153:0x03af  */
    /* JADX WARN: Code duplicated, block: B:184:0x03a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0168  */
    /* JADX WARN: Code duplicated, block: B:70:0x0197  */
    public final List f(long j, byte[] bArr, int i, int i2) {
        int i3;
        long j2;
        int i4;
        int i5;
        C5139j5 c5139j5;
        int iRint;
        float fE;
        C6743p40 c6743p40;
        int i6;
        long j3;
        int i7;
        boolean z;
        int i8 = 1;
        C6743p40 c6743p41 = this.a;
        if (!c6743p41.z) {
            c6743p41.y = j - 10000000000L;
            c6743p41.z = true;
        }
        if (c6743p41.i) {
            synchronized (c6743p41.h) {
                i3 = c6743p41.m;
                System.arraycopy(c6743p41.j, 0, c6743p41.n, 0, i3);
                System.arraycopy(c6743p41.k, 0, c6743p41.o, 0, i3);
                System.arraycopy(c6743p41.l, 0, c6743p41.p, 0, i3);
                c6743p41.m = 0;
                c6743p41.i = false;
            }
        } else {
            i3 = 0;
        }
        C7373rQ1 c7373rQ1 = c6743p41.g;
        long j4 = c7373rQ1.i - c7373rQ1.m;
        int i9 = 0;
        while (j4 > 0) {
            long j5 = c6743p41.g.m;
            while (i9 < i3 && c6743p41.p[i9] <= j5) {
                c6743p41.a(c6743p41.n[i9], c6743p41.o[i9]);
                i9 += i8;
            }
            C7373rQ1 c7373rQ2 = c6743p41.g;
            int iB = c7373rQ2.b();
            long j6 = c7373rQ2.m;
            int i10 = c7373rQ2.f;
            int i11 = c7373rQ2.e[(int) (((long) i10) & j6)];
            int i12 = i3;
            long j7 = c7373rQ2.c[(int) (((long) i10) & j6)];
            if (4000 > i11 || i11 >= 192001) {
                c6743p40 = c6743p41;
                i6 = i9;
                j3 = j4;
                long jB = c7373rQ2.n + ((long) c7373rQ2.b());
                c7373rQ2.n = jB;
                c7373rQ2.m++;
                c7373rQ2.j = jB;
                c7373rQ2.k = c7373rQ2.m;
            } else {
                int i13 = iB / 2;
                if (c6743p41.I.length < i13) {
                    c6743p41.I = new float[i13];
                }
                c7373rQ2.c(c6743p41.I);
                long j8 = (((long) i13) * ((long) 16000)) / ((long) i11);
                int i14 = (int) (((long) 64) + j8);
                c6743p40 = c6743p41;
                if (c6743p40.J.length < i14) {
                    c6743p40.J = new float[i14];
                }
                long j9 = c6743p40.j(j7);
                if (c6743p40.K && j9 >= c6743p40.M) {
                    c6743p40.K = false;
                }
                boolean z2 = c6743p40.E;
                C6475o40 c6475o40 = c6743p40.a;
                C7106qQ1 c7106qQ1 = c6743p40.D;
                if (z2 && i11 == c6743p40.H) {
                    long j10 = c6743p40.F;
                    if (j9 >= j10) {
                        j3 = j4;
                        long j11 = c6743p40.G + j10;
                        i7 = i13;
                        i6 = i9;
                        long jM = AbstractC7404rY0.m((c7106qQ1.j * 16000.0d) / ((double) i11)) + j10;
                        if (j9 + j8 > j11 + 24 || Math.abs(j9 - jM) <= c6475o40.H * 16.0f) {
                            z = c6743p40.E;
                            if (z || i11 != c6743p40.H) {
                                if (z) {
                                    c6743p40.b(c6743p40.D.b(c6743p40.J));
                                    c6743p40.E = false;
                                }
                                c6743p40.D.e(i11);
                                c6743p40.E = true;
                                c6743p40.F = j9;
                                c6743p40.G = 0L;
                                c6743p40.H = i11;
                            } else if (Math.abs(j9 - (AbstractC7404rY0.m((c7106qQ1.j * 16000.0d) / ((double) i11)) + c6743p40.F)) > c6475o40.H * 16.0f) {
                                if (c6743p40.E) {
                                    c6743p40.b(c6743p40.D.b(c6743p40.J));
                                    c6743p40.E = false;
                                }
                                c6743p40.D.e(i11);
                                c6743p40.E = true;
                                c6743p40.F = j9;
                                c6743p40.G = 0L;
                                c6743p40.H = i11;
                            }
                            c6743p40.b(c7106qQ1.d(c6743p40.I, i7, c6743p40.J));
                            if (c6743p40.K) {
                                c6743p40.h(c6743p40.L);
                                c6743p40.E = false;
                            }
                        }
                    } else {
                        i7 = i13;
                    }
                } else {
                    i7 = i13;
                }
                i6 = i9;
                j3 = j4;
                z = c6743p40.E;
                if (z) {
                    if (z) {
                        c6743p40.b(c6743p40.D.b(c6743p40.J));
                        c6743p40.E = false;
                    }
                    c6743p40.D.e(i11);
                    c6743p40.E = true;
                    c6743p40.F = j9;
                    c6743p40.G = 0L;
                    c6743p40.H = i11;
                } else {
                    if (z) {
                        c6743p40.b(c6743p40.D.b(c6743p40.J));
                        c6743p40.E = false;
                    }
                    c6743p40.D.e(i11);
                    c6743p40.E = true;
                    c6743p40.F = j9;
                    c6743p40.G = 0L;
                    c6743p40.H = i11;
                }
                c6743p40.b(c7106qQ1.d(c6743p40.I, i7, c6743p40.J));
                if (c6743p40.K) {
                    c6743p40.h(c6743p40.L);
                    c6743p40.E = false;
                }
            }
            j4 = j3 - 1;
            c6743p41 = c6743p40;
            i3 = i12;
            i9 = i6;
            i8 = 1;
        }
        C6743p40 c6743p42 = c6743p41;
        int i15 = i3;
        while (i9 < i15) {
            c6743p42.a(c6743p42.n[i9], c6743p42.o[i9]);
            i9++;
        }
        int i16 = i2 / 2;
        ArrayList arrayList = new ArrayList((i16 / 160) + 1);
        if (i16 <= 0) {
            i4 = 0;
            j2 = j;
        } else {
            c6743p42.v = 0.0f;
            c6743p42.w = 0.0f;
            c6743p42.x = 0.0f;
            j2 = j;
            long j12 = c6743p42.j(j2);
            long j13 = 16;
            long j14 = Long.MIN_VALUE;
            if (c6743p42.O) {
                long j15 = j12 - c6743p42.P;
                if (Math.abs(j15) > 800) {
                    c6743p42.P = j12;
                    c6743p42.S = 0;
                    c6743p42.R = 0;
                    AbstractC0450Ei.w(c6743p42.Q, 0.0f);
                    c6743p42.W = Long.MIN_VALUE;
                    c6743p42.X = 0.0f;
                    c6743p42.Y = 0;
                    c6743p42.f0 = Long.MIN_VALUE;
                } else if (Math.abs(j15) > 16) {
                    c6743p42.P += j15;
                }
            } else {
                c6743p42.O = true;
                c6743p42.P = j12;
            }
            int i17 = i;
            int i18 = 0;
            while (i18 < i16) {
                float f = ((short) ((bArr[i17 + 1] << 8) | (bArr[i17] & 255))) / 32768.0f;
                i17 += 2;
                float[] fArr = c6743p42.Q;
                int i19 = c6743p42.R;
                fArr[i19 & 511] = f;
                c6743p42.R = i19 + 1;
                float f2 = f - (c6743p42.V * 0.9f);
                c6743p42.V = f;
                long jFloorDiv = Math.floorDiv(c6743p42.P, j13);
                long j16 = c6743p42.W;
                if (jFloorDiv != j16) {
                    if (j16 != j14 && (i5 = c6743p42.Y) != 0) {
                        int i20 = (int) (j16 & 1023);
                        float f3 = C6743p40.h1;
                        c6743p42.Z[i20] = Math.max(-80.0f, K53.c(c6743p42.X / i5));
                        c6743p42.a0[i20] = c6743p42.W;
                        c6743p42.X = 0.0f;
                        c6743p42.Y = 0;
                    }
                    c6743p42.W = jFloorDiv;
                }
                c6743p42.X = (f2 * f2) + c6743p42.X;
                c6743p42.Y++;
                long j17 = c6743p42.P + 1;
                c6743p42.P = j17;
                int i21 = c6743p42.S + 1;
                c6743p42.S = i21;
                if (i21 == 160) {
                    c6743p42.S = 0;
                    arrayList.add(c6743p42.d(j17));
                }
                i18++;
                j14 = Long.MIN_VALUE;
                j13 = 16;
            }
            i4 = 0;
            if (!arrayList.isEmpty()) {
                float f4 = C6743p40.h1;
                K53.c(c6743p42.v);
                c6743p42.t = K53.c(c6743p42.w);
                c6743p42.u = K53.c(c6743p42.x);
            }
        }
        if (this.a.r) {
            float f5 = this.a.q;
            if (!Float.isNaN(f5) && f5 >= 10.0f && f5 <= 250.0f) {
                C4337g5 c4337g5 = this.b.a;
                float f6 = f5 - (Float.isNaN(this.c) ? c4337g5.h : this.c);
                if (Math.abs(f6) >= 8.0f) {
                    c4337g5.getClass();
                    if (C4605h5.D.C) {
                        try {
                            fE = C4337g5.e(c4337g5, j2 - 500000000, j2);
                        } catch (Throwable unused) {
                            fE = Float.NaN;
                        }
                        float f7 = c4337g5.y;
                        String str = null;
                        if (Float.isNaN(f7)) {
                            if (Math.abs(f6) >= 40.0f && !Float.isNaN(fE) && fE >= 30.0f) {
                                str = "cancelling";
                            }
                        } else if (Math.abs(f5 - f7) > 16.0f) {
                            str = "confirmed";
                        }
                        if (str == null) {
                            this.c = f5;
                            this.d++;
                            c5139j5 = this.b;
                            if (c5139j5.b()) {
                                try {
                                    C4337g5 c4337g6 = c5139j5.a;
                                    iRint = (int) Math.rint(f5);
                                    c4337g6.getClass();
                                    if (iRint < 0) {
                                        i4 = iRint;
                                    }
                                    c4337g6.b.e(6, i4);
                                } catch (Throwable th) {
                                    c5139j5.a("threw ".concat(th.getClass().getSimpleName()));
                                }
                            }
                        } else if (f5 != this.f) {
                            this.e++;
                            this.f = f5;
                        }
                    } else {
                        this.c = f5;
                        this.d++;
                        c5139j5 = this.b;
                        if (c5139j5.b()) {
                            C4337g5 c4337g7 = c5139j5.a;
                            iRint = (int) Math.rint(f5);
                            c4337g7.getClass();
                            if (iRint < 0) {
                                i4 = iRint;
                            }
                            c4337g7.b.e(6, i4);
                        }
                    }
                }
            }
        }
        C5139j5 c5139j6 = this.b;
        boolean zB = c5139j6.b();
        List list = Q50.O;
        if (zB) {
            try {
                List listH = c5139j6.a.h(j, bArr, i, i2);
                String str2 = c5139j6.a.i;
                if (str2 != null) {
                    c5139j6.a(str2);
                } else {
                    if (c5139j6.h.size() + listH.size() > 200) {
                        c5139j6.h.clear();
                    }
                    c5139j6.h.addAll(listH);
                    list = listH;
                }
            } catch (Throwable th2) {
                c5139j6.a("threw ".concat(th2.getClass().getSimpleName()));
            }
        }
        if (this.j == null) {
            try {
                C1959Sv1 c1959Sv1 = this.h;
                c1959Sv1.B = this.b.a.h + this.b.a.w;
                c1959Sv1.b(bArr, i, i2, j, this.i);
            } catch (Throwable th3) {
                this.j = th3.getClass().getSimpleName();
            }
        }
        return c() ? list : arrayList;
    }

    public final void g(long j) {
        this.a.c(1, j);
        C5139j5 c5139j5 = this.b;
        if (c5139j5.b()) {
            try {
                c5139j5.a.b.e(1, j);
            } catch (Throwable th) {
                c5139j5.a("threw ".concat(th.getClass().getSimpleName()));
            }
        }
        if (this.j == null) {
            try {
                this.h.a.e(1, j);
            } catch (Throwable th2) {
                this.j = th2.getClass().getSimpleName();
            }
        }
    }

    public final void h(byte[] bArr, int i, int i2, int i3, long j) {
        this.a.g.a(bArr, i, i2, i3, j);
        C5139j5 c5139j5 = this.b;
        if (c5139j5.b()) {
            try {
                c5139j5.a.b.d.a(bArr, i, i2, i3, j);
            } catch (Throwable th) {
                c5139j5.a("threw ".concat(th.getClass().getSimpleName()));
            }
        }
        if (this.j == null) {
            try {
                this.h.a.d.a(bArr, i, i2, i3, j);
            } catch (Throwable th2) {
                this.j = th2.getClass().getSimpleName();
            }
        }
    }

    public final boolean i(long j) {
        if (this.j == null) {
            long j2 = this.h.C;
            if (j2 != Long.MIN_VALUE) {
                long j3 = ((long) 200) * 1000000;
                if (j - j2 <= j3 && j2 - j <= j3) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String j() {
        C1959Sv1 c1959Sv1 = this.h;
        int i = (int) c1959Sv1.E;
        int i2 = (int) c1959Sv1.F;
        String str = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c1959Sv1.D)}, 1));
        StringBuilder sbK = AbstractC1329Mu.k(i, i2, " f0=", " her_f0=", " score=");
        sbK.append(str);
        return sbK.toString();
    }

    public final void k() {
        this.a.c(5, 0L);
        this.c = Float.NaN;
        this.f = Float.NaN;
        C5139j5 c5139j5 = this.b;
        if (c5139j5.b()) {
            try {
                c5139j5.a.b.e(5, 0L);
            } catch (Throwable th) {
                c5139j5.a("threw ".concat(th.getClass().getSimpleName()));
            }
        }
        if (this.j == null) {
            try {
                this.h.a.e(5, 0L);
            } catch (Throwable th2) {
                this.j = th2.getClass().getSimpleName();
            }
        }
    }
}
