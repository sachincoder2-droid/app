package defpackage;

/* JADX INFO: renamed from: sQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7641sQ1 {
    public long A;
    public long B;
    public final int a;
    public final int b;
    public final float c;
    public final C7373rQ1 d;
    public final Object e;
    public volatile boolean f;
    public final int[] g;
    public final long[] h;
    public final long[] i;
    public int j;
    public final int[] k;
    public final long[] l;
    public final long[] m;
    public volatile int n;
    public long o;
    public boolean p;
    public final float[] q;
    public long r;
    public final C7106qQ1 s;
    public boolean t;
    public long u;
    public long v;
    public int w;
    public float[] x;
    public float[] y;
    public boolean z;

    public C7641sQ1(int i, int i2, int i3) {
        i = (i3 & 1) != 0 ? 200 : i;
        i2 = (i3 & 2) != 0 ? 3000 : i2;
        this.a = i;
        this.b = i2;
        this.c = 3.0f;
        this.d = new C7373rQ1();
        this.e = new Object();
        this.g = new int[32];
        this.h = new long[32];
        this.i = new long[32];
        this.k = new int[32];
        this.l = new long[32];
        this.m = new long[32];
        this.q = new float[65536];
        this.r = -2305843009213693952L;
        this.s = new C7106qQ1();
        this.x = new float[4096];
        this.y = new float[4096];
    }

    public final void a(int i, long j, InterfaceC0555Fi0 interfaceC0555Fi0) {
        int i2 = this.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 5) {
                        AbstractC0450Ei.w(this.q, 0.0f);
                        this.r = -2305843009213693952L;
                        this.t = false;
                        this.z = false;
                    }
                } else if (this.p) {
                    this.t = false;
                    f(g((((long) i2) * 1000000) + j));
                    this.z = false;
                }
            } else if (this.z) {
                this.z = false;
                this.t = false;
            }
        } else if (this.p) {
            long jG = g((((long) i2) * 1000000) + j);
            this.t = false;
            f(jG);
            if (!this.z || jG < this.A) {
                this.A = jG;
            }
            this.z = true;
            this.B = (((long) this.b) * 16) + this.A;
        }
        interfaceC0555Fi0.j(Integer.valueOf(i), Long.valueOf(j));
    }

    public final float b(long j) {
        long j2 = this.r;
        if (j >= j2 || j < j2 - ((long) 65536)) {
            return 0.0f;
        }
        return this.q[(int) (j & 65535)];
    }

    public final void c(InterfaceC0555Fi0 interfaceC0555Fi0) {
        int i;
        boolean z;
        int i2;
        long j;
        C7106qQ1 c7106qQ1;
        int i3;
        int i4;
        C7106qQ1 c7106qQ2;
        C7641sQ1 c7641sQ1 = this;
        boolean z2 = false;
        if (c7641sQ1.f) {
            synchronized (c7641sQ1.e) {
                i = c7641sQ1.j;
                System.arraycopy(c7641sQ1.g, 0, c7641sQ1.k, 0, i);
                System.arraycopy(c7641sQ1.h, 0, c7641sQ1.l, 0, i);
                System.arraycopy(c7641sQ1.i, 0, c7641sQ1.m, 0, i);
                c7641sQ1.j = 0;
                c7641sQ1.f = false;
            }
        } else {
            i = 0;
        }
        C7373rQ1 c7373rQ1 = c7641sQ1.d;
        long j2 = c7373rQ1.i - c7373rQ1.m;
        int i5 = 0;
        while (j2 > 0) {
            long j3 = c7641sQ1.d.m;
            while (i5 < i && c7641sQ1.m[i5] <= j3) {
                c7641sQ1.a(c7641sQ1.k[i5], c7641sQ1.l[i5], interfaceC0555Fi0);
                i5++;
            }
            C7373rQ1 c7373rQ2 = c7641sQ1.d;
            int iB = c7373rQ2.b();
            long j4 = c7373rQ2.m;
            int i6 = c7373rQ2.f;
            int i7 = c7373rQ2.e[(int) (((long) i6) & j4)];
            long j5 = c7373rQ2.c[(int) (((long) i6) & j4)];
            if (4000 > i7 || i7 >= 192001 || !c7641sQ1.p) {
                z = z2;
                i2 = i;
                j = j2;
                long jB = c7373rQ2.n + ((long) c7373rQ2.b());
                c7373rQ2.n = jB;
                c7373rQ2.m++;
                c7373rQ2.j = jB;
                c7373rQ2.k = c7373rQ2.m;
            } else {
                int i8 = iB / 2;
                if (c7641sQ1.x.length < i8) {
                    c7641sQ1.x = new float[i8];
                }
                c7373rQ2.c(c7641sQ1.x);
                i2 = i;
                long j6 = (((long) i8) * ((long) 16000)) / ((long) i7);
                int i9 = (int) (((long) 64) + j6);
                if (c7641sQ1.y.length < i9) {
                    c7641sQ1.y = new float[i9];
                }
                long jG = c7641sQ1.g(j5);
                if (c7641sQ1.z && jG >= c7641sQ1.B) {
                    c7641sQ1.z = false;
                }
                boolean z3 = c7641sQ1.t;
                float f = c7641sQ1.c;
                C7106qQ1 c7106qQ3 = c7641sQ1.s;
                if (z3 && i7 == c7641sQ1.w) {
                    i4 = i7;
                    long j7 = c7641sQ1.u;
                    if (jG >= j7) {
                        j = j2;
                        long j8 = c7641sQ1.v + j7;
                        c7106qQ1 = c7106qQ3;
                        i3 = i8;
                        long jM = AbstractC7404rY0.m((c7106qQ3.j * 16000.0d) / ((double) i4)) + j7;
                        if (j6 + jG <= j8 + 24 && Math.abs(jG - jM) > f * 16.0f) {
                            z = false;
                            c7641sQ1 = this;
                        }
                    } else {
                        j = j2;
                        c7106qQ1 = c7106qQ3;
                        i3 = i8;
                    }
                } else {
                    j = j2;
                    c7106qQ1 = c7106qQ3;
                    i3 = i8;
                    i4 = i7;
                }
                c7641sQ1 = this;
                boolean z4 = c7641sQ1.t;
                if (z4 && i4 == c7641sQ1.w) {
                    c7106qQ2 = c7106qQ1;
                    if (Math.abs(jG - (AbstractC7404rY0.m((c7106qQ2.j * 16000.0d) / ((double) i4)) + c7641sQ1.u)) > f * 16.0f) {
                        if (c7641sQ1.t) {
                            c7641sQ1.d(c7641sQ1.s.b(c7641sQ1.y));
                            c7641sQ1.t = false;
                        }
                        c7641sQ1.s.e(i4);
                        c7641sQ1.t = true;
                        c7641sQ1.u = jG;
                        c7641sQ1.v = 0L;
                        c7641sQ1.w = i4;
                    }
                } else {
                    c7106qQ2 = c7106qQ1;
                    if (z4) {
                        c7641sQ1.d(c7641sQ1.s.b(c7641sQ1.y));
                        c7641sQ1.t = false;
                    }
                    c7641sQ1.s.e(i4);
                    c7641sQ1.t = true;
                    c7641sQ1.u = jG;
                    c7641sQ1.v = 0L;
                    c7641sQ1.w = i4;
                }
                c7641sQ1.d(c7106qQ2.d(c7641sQ1.x, i3, c7641sQ1.y));
                if (c7641sQ1.z) {
                    c7641sQ1.f(c7641sQ1.A);
                    z = false;
                    c7641sQ1.t = false;
                } else {
                    z = false;
                }
            }
            j2 = j - 1;
            z2 = z;
            i = i2;
        }
        int i10 = i;
        while (i5 < i10) {
            c7641sQ1.a(c7641sQ1.k[i5], c7641sQ1.l[i5], interfaceC0555Fi0);
            i5++;
        }
    }

    public final void d(int i) {
        long j;
        if (i <= 0) {
            return;
        }
        long j2 = this.u + this.v;
        int i2 = 0;
        while (i2 < i) {
            long j3 = ((long) i2) + j2;
            float f = this.y[i2];
            long j4 = this.r;
            float[] fArr = this.q;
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
                this.r = 1 + j3;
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
        this.v += (long) i;
    }

    public final void e(int i, long j) {
        synchronized (this.e) {
            try {
                int i2 = this.j;
                if (i2 < 32) {
                    this.g[i2] = i;
                    this.h[i2] = j;
                    this.i[i2] = this.d.i;
                    this.j++;
                } else {
                    this.n++;
                }
                this.f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(long j) {
        long j2 = this.r;
        if (j2 <= j) {
            return;
        }
        for (long jMax = Math.max(j, j2 - ((long) 65536)); jMax < this.r; jMax++) {
            this.q[(int) (65535 & jMax)] = 0.0f;
        }
    }

    public final long g(long j) {
        return Math.floorDiv(((j - this.o) * ((long) 16000)) + 500000000, 1000000000L);
    }
}
