package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: renamed from: Et, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0494Et implements Closeable {
    public C0702Gt O;
    public boolean P;
    public A22 Q;
    public byte[] S;
    public long R = -1;
    public int T = -1;
    public int U = -1;

    public final void c(long j) {
        C0702Gt c0702Gt = this.O;
        if (c0702Gt == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (!this.P) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
        }
        long j2 = c0702Gt.P;
        if (j <= j2) {
            if (j < 0) {
                throw new IllegalArgumentException(AbstractC6079mb1.d(j, "newSize < 0: ").toString());
            }
            long j3 = j2 - j;
            while (j3 > 0) {
                A22 a22 = c0702Gt.O.g;
                int i = a22.c;
                long j4 = i - a22.b;
                if (j4 > j3) {
                    a22.c = i - ((int) j3);
                    break;
                } else {
                    c0702Gt.O = a22.a();
                    D22.a(a22);
                    j3 -= j4;
                }
            }
            this.Q = null;
            this.R = j;
            this.S = null;
            this.T = -1;
            this.U = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            int i2 = 1;
            boolean z = true;
            for (long j6 = 0; j5 > j6; j6 = 0) {
                A22 a22V = c0702Gt.V(i2);
                int iMin = (int) Math.min(j5, 8192 - a22V.c);
                int i3 = a22V.c + iMin;
                a22V.c = i3;
                j5 -= (long) iMin;
                if (z) {
                    this.Q = a22V;
                    this.R = j2;
                    this.S = a22V.a;
                    this.T = i3 - iMin;
                    this.U = i3;
                    z = false;
                }
                i2 = 1;
            }
        }
        c0702Gt.P = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.O == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        this.O = null;
        this.Q = null;
        this.R = -1L;
        this.S = null;
        this.T = -1;
        this.U = -1;
    }

    public final int d(long j) {
        C0702Gt c0702Gt = this.O;
        if (c0702Gt == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (j >= -1) {
            long j2 = c0702Gt.P;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.Q = null;
                    this.R = j;
                    this.S = null;
                    this.T = -1;
                    this.U = -1;
                    return -1;
                }
                A22 a22 = c0702Gt.O;
                A22 a23 = this.Q;
                long j3 = 0;
                if (a23 != null) {
                    long j4 = this.R - ((long) (this.T - a23.b));
                    if (j4 > j) {
                        j2 = j4;
                        a23 = a22;
                        a22 = a23;
                    } else {
                        j3 = j4;
                    }
                } else {
                    a23 = a22;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        long j5 = ((long) (a23.c - a23.b)) + j3;
                        if (j < j5) {
                            break;
                        }
                        a23 = a23.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        a22 = a22.g;
                        j2 -= (long) (a22.c - a22.b);
                    }
                    a23 = a22;
                    j3 = j2;
                }
                if (this.P && a23.d) {
                    byte[] bArr = a23.a;
                    A22 a24 = new A22(Arrays.copyOf(bArr, bArr.length), a23.b, a23.c, false, true);
                    if (c0702Gt.O == a23) {
                        c0702Gt.O = a24;
                    }
                    a23.b(a24);
                    a24.g.a();
                    a23 = a24;
                }
                this.Q = a23;
                this.R = j;
                this.S = a23.a;
                int i = a23.b + ((int) (j - j3));
                this.T = i;
                int i2 = a23.c;
                this.U = i2;
                return i2 - i;
            }
        }
        StringBuilder sbA = AbstractC2868ab2.a(j, "offset=", " > size=");
        sbA.append(c0702Gt.P);
        throw new ArrayIndexOutOfBoundsException(sbA.toString());
    }
}
