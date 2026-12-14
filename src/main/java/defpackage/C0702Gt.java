package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: Gt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0702Gt implements InterfaceC2469Xt, InterfaceC2365Wt, Cloneable, ByteChannel {
    public A22 O;
    public long P;

    @Override // defpackage.InterfaceC2469Xt
    public final String B() {
        return a0(Long.MAX_VALUE);
    }

    public final int C(byte[] bArr, int i, int i2) {
        AbstractC0762Hi.i(bArr.length, i, i2);
        A22 a22 = this.O;
        if (a22 == null) {
            return -1;
        }
        int iMin = Math.min(i2, a22.c - a22.b);
        int i3 = a22.b;
        System.arraycopy(a22.a, i3, bArr, i, (i3 + iMin) - i3);
        int i4 = a22.b + iMin;
        a22.b = i4;
        this.P -= (long) iMin;
        if (i4 == a22.c) {
            this.O = a22.a();
            D22.a(a22);
        }
        return iMin;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final byte[] E() {
        return H(this.P);
    }

    public final C0494Et F(C0494Et c0494Et) {
        byte[] bArr = AbstractC2973b.a;
        if (c0494Et == AbstractC0762Hi.a) {
            c0494Et = new C0494Et();
        }
        if (c0494Et.O != null) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        c0494Et.O = this;
        c0494Et.P = true;
        return c0494Et;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final int G() throws EOFException {
        int i = readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    public final byte[] H(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount: ").toString());
        }
        if (this.P < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final boolean I() {
        return this.P == 0;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final /* bridge */ /* synthetic */ InterfaceC2365Wt J(int i) {
        f0(i);
        return this;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt M(byte[] bArr) {
        c0(bArr, 0, bArr.length);
        return this;
    }

    public final short N() throws EOFException {
        short s = readShort();
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    public final String O(long j, Charset charset) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount: ").toString());
        }
        if (this.P < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        A22 a22 = this.O;
        int i = a22.b;
        if (((long) i) + j > a22.c) {
            return new String(H(j), charset);
        }
        int i2 = (int) j;
        String str = new String(a22.a, i, i2, charset);
        int i3 = a22.b + i2;
        a22.b = i3;
        this.P -= j;
        if (i3 == a22.c) {
            this.O = a22.a();
            D22.a(a22);
        }
        return str;
    }

    public final String Q() {
        return O(this.P, SD.a);
    }

    @Override // defpackage.InterfaceC2469Xt
    public final String R() {
        long jM = m((byte) 10, 0L, Long.MAX_VALUE);
        if (jM != -1) {
            return AbstractC2973b.a(this, jM);
        }
        long j = this.P;
        if (j != 0) {
            return O(j, SD.a);
        }
        return null;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final long S(InterfaceC6656oj2 interfaceC6656oj2) {
        long j = 0;
        while (true) {
            long jX = interfaceC6656oj2.X(this, 8192L);
            if (jX == -1) {
                return j;
            }
            j += jX;
        }
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt T() {
        return this;
    }

    public final C1849Ru U(int i) {
        if (i == 0) {
            return C1849Ru.R;
        }
        AbstractC0762Hi.i(this.P, 0L, i);
        A22 a22 = this.O;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = a22.c;
            int i6 = a22.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            a22 = a22.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        A22 a23 = this.O;
        int i7 = 0;
        while (i2 < i) {
            bArr[i7] = a23.a;
            i2 += a23.c - a23.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = a23.b;
            a23.d = true;
            i7++;
            a23 = a23.f;
        }
        return new E22(bArr, iArr);
    }

    public final A22 V(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        A22 a22 = this.O;
        if (a22 == null) {
            A22 a22B = D22.b();
            this.O = a22B;
            a22B.g = a22B;
            a22B.f = a22B;
            return a22B;
        }
        A22 a23 = a22.g;
        if (a23.c + i <= 8192 && a23.e) {
            return a23;
        }
        A22 a22B2 = D22.b();
        a23.b(a22B2);
        return a22B2;
    }

    public final void W(C1849Ru c1849Ru) {
        c1849Ru.q(this, c1849Ru.d());
    }

    @Override // defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) {
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount < 0: ").toString());
        }
        long j2 = this.P;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c0702Gt.j(this, j);
        return j;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final long Y() throws EOFException {
        long j = readLong();
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    @Override // defpackage.InterfaceC2469Xt
    public final String a0(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "limit < 0: ").toString());
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jM = m((byte) 10, 0L, j2);
        if (jM != -1) {
            return AbstractC2973b.a(this, jM);
        }
        if (j2 < this.P && g(j2 - 1) == 13 && g(j2) == 10) {
            return AbstractC2973b.a(this, j2);
        }
        C0702Gt c0702Gt = new C0702Gt();
        d(c0702Gt, 0L, Math.min(32, this.P));
        throw new EOFException("\\n not found: limit=" + Math.min(this.P, j) + " content=" + c0702Gt.o(c0702Gt.P).e() + (char) 8230);
    }

    public final void c() throws EOFException {
        r(this.P);
    }

    public final void c0(byte[] bArr, int i, int i2) {
        long j = i2;
        AbstractC0762Hi.i(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            A22 a22V = V(1);
            int iMin = Math.min(i3 - i, 8192 - a22V.c);
            int i4 = i + iMin;
            System.arraycopy(bArr, i, a22V.a, a22V.c, i4 - i);
            a22V.c += iMin;
            i = i4;
        }
        this.P += j;
    }

    public final Object clone() {
        C0702Gt c0702Gt = new C0702Gt();
        if (this.P != 0) {
            A22 a22 = this.O;
            A22 a22C = a22.c();
            c0702Gt.O = a22C;
            a22C.g = a22C;
            a22C.f = a22C;
            for (A22 a23 = a22.f; a23 != a22; a23 = a23.f) {
                a22C.g.b(a23.c());
            }
            c0702Gt.P = this.P;
        }
        return c0702Gt;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.InterfaceC1564Pa2
    public final void close() {
    }

    public final void d(C0702Gt c0702Gt, long j, long j2) {
        AbstractC0762Hi.i(this.P, j, j2);
        if (j2 == 0) {
            return;
        }
        c0702Gt.P += j2;
        A22 a22 = this.O;
        while (true) {
            long j3 = a22.c - a22.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            a22 = a22.f;
        }
        while (j2 > 0) {
            A22 a22C = a22.c();
            int i = a22C.b + ((int) j);
            a22C.b = i;
            a22C.c = Math.min(i + ((int) j2), a22C.c);
            A22 a23 = c0702Gt.O;
            if (a23 == null) {
                a22C.g = a22C;
                a22C.f = a22C;
                c0702Gt.O = a22C;
            } else {
                a23.g.b(a22C);
            }
            j2 -= (long) (a22C.c - a22C.b);
            a22 = a22.f;
            j = 0;
        }
    }

    @Override // defpackage.InterfaceC2469Xt
    public final int d0(C6971pv1 c6971pv1) throws EOFException {
        int iB = AbstractC2973b.b(this, c6971pv1, false);
        if (iB == -1) {
            return -1;
        }
        r(c6971pv1.O[iB].d());
        return iB;
    }

    @Override // defpackage.InterfaceC2469Xt, defpackage.InterfaceC2365Wt
    public final C0702Gt e() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0702Gt) {
                long j = this.P;
                C0702Gt c0702Gt = (C0702Gt) obj;
                if (j == c0702Gt.P) {
                    if (j != 0) {
                        A22 a22 = this.O;
                        A22 a23 = c0702Gt.O;
                        int i = a22.b;
                        int i2 = a23.b;
                        long j2 = 0;
                        while (j2 < this.P) {
                            long jMin = Math.min(a22.c - i, a23.c - i2);
                            long j3 = 0;
                            while (j3 < jMin) {
                                int i3 = i + 1;
                                byte b = a22.a[i];
                                int i4 = i2 + 1;
                                if (b == a23.a[i2]) {
                                    j3++;
                                    i2 = i4;
                                    i = i3;
                                }
                            }
                            if (i == a22.c) {
                                A22 a24 = a22.f;
                                i = a24.b;
                                a22 = a24;
                            }
                            if (i2 == a23.c) {
                                a23 = a23.f;
                                i2 = a23.b;
                            }
                            j2 += jMin;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.InterfaceC6656oj2
    public final PB2 f() {
        return PB2.d;
    }

    public final void f0(int i) {
        A22 a22V = V(1);
        int i2 = a22V.c;
        a22V.c = i2 + 1;
        a22V.a[i2] = (byte) i;
        this.P++;
    }

    @Override // defpackage.InterfaceC2365Wt, defpackage.InterfaceC1564Pa2, java.io.Flushable
    public final void flush() {
    }

    public final byte g(long j) {
        AbstractC0762Hi.i(this.P, j, 1L);
        A22 a22 = this.O;
        a22.getClass();
        long j2 = this.P;
        if (j2 - j < j) {
            while (j2 > j) {
                a22 = a22.g;
                j2 -= (long) (a22.c - a22.b);
            }
            return a22.a[(int) ((((long) a22.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = a22.c;
            int i2 = a22.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return a22.a[(int) ((((long) i2) + j) - j3)];
            }
            a22 = a22.f;
            j3 = j4;
        }
    }

    public final void g0(long j) {
        byte[] bArr;
        if (j == 0) {
            f0(48);
            return;
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                u0(0, "-9223372036854775808", 20);
                return;
            }
            z = true;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < 1000000) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        A22 a22V = V(i);
        int i2 = a22V.c + i;
        while (true) {
            bArr = a22V.a;
            if (j == 0) {
                break;
            }
            long j2 = 10;
            i2--;
            bArr[i2] = AbstractC2973b.a[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        a22V.c += i;
        this.P += (long) i;
    }

    public final int hashCode() {
        A22 a22 = this.O;
        if (a22 == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = a22.c;
            for (int i3 = a22.b; i3 < i2; i3++) {
                i = (i * 31) + a22.a[i3];
            }
            a22 = a22.f;
        } while (a22 != this.O);
        return i;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final /* bridge */ /* synthetic */ InterfaceC2365Wt i(byte[] bArr, int i, int i2) {
        c0(bArr, i, i2);
        return this;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final void i0(long j) throws EOFException {
        if (this.P < j) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final void j(C0702Gt c0702Gt, long j) {
        A22 a22B;
        if (c0702Gt == this) {
            throw new IllegalArgumentException("source == this".toString());
        }
        AbstractC0762Hi.i(c0702Gt.P, 0L, j);
        while (j > 0) {
            A22 a22 = c0702Gt.O;
            int i = a22.c - a22.b;
            if (j < i) {
                A22 a23 = this.O;
                A22 a24 = a23 != null ? a23.g : null;
                if (a24 != null && a24.e) {
                    if ((((long) a24.c) + j) - ((long) (a24.d ? 0 : a24.b)) <= 8192) {
                        a22.d(a24, (int) j);
                        c0702Gt.P -= j;
                        this.P += j;
                        return;
                    }
                }
                int i2 = (int) j;
                if (i2 <= 0 || i2 > i) {
                    throw new IllegalArgumentException("byteCount out of range".toString());
                }
                if (i2 >= 1024) {
                    a22B = a22.c();
                } else {
                    a22B = D22.b();
                    int i3 = a22.b;
                    AbstractC0450Ei.p(a22.a, a22B.a, 0, i3, i3 + i2, 2);
                }
                a22B.c = a22B.b + i2;
                a22.b += i2;
                a22.g.b(a22B);
                c0702Gt.O = a22B;
            }
            A22 a25 = c0702Gt.O;
            long j2 = a25.c - a25.b;
            c0702Gt.O = a25.a();
            A22 a26 = this.O;
            if (a26 == null) {
                this.O = a25;
                a25.g = a25;
                a25.f = a25;
            } else {
                a26.g.b(a25);
                A22 a27 = a25.g;
                if (a27 == a25) {
                    throw new IllegalStateException("cannot compact".toString());
                }
                if (a27.e) {
                    int i4 = a25.c - a25.b;
                    if (i4 <= (8192 - a27.c) + (a27.d ? 0 : a27.b)) {
                        a25.d(a27, i4);
                        a25.a();
                        D22.a(a25);
                    }
                }
            }
            c0702Gt.P -= j2;
            this.P += j2;
            j -= j2;
        }
    }

    @Override // defpackage.InterfaceC2365Wt
    public final /* bridge */ /* synthetic */ InterfaceC2365Wt j0(String str) {
        v0(str);
        return this;
    }

    public final void k0(long j) {
        if (j == 0) {
            f0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        A22 a22V = V(i);
        int i2 = a22V.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            a22V.a[i3] = AbstractC2973b.a[(int) (15 & j)];
            j >>>= 4;
        }
        a22V.c += i;
        this.P += (long) i;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final /* bridge */ /* synthetic */ InterfaceC2365Wt l(C1849Ru c1849Ru) {
        W(c1849Ru);
        return this;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final /* bridge */ /* synthetic */ InterfaceC2365Wt l0(long j) {
        g0(j);
        return this;
    }

    public final long m(byte b, long j, long j2) {
        A22 a22;
        long j3 = 0;
        if (0 > j || j > j2) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.P);
            PU1.h(sb, " fromIndex=", j, " toIndex=");
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j4 = this.P;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (a22 = this.O) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                a22 = a22.g;
                j4 -= (long) (a22.c - a22.b);
            }
            while (j4 < j2) {
                int iMin = (int) Math.min(a22.c, (((long) a22.b) + j2) - j4);
                for (int i = (int) ((((long) a22.b) + j) - j4); i < iMin; i++) {
                    if (a22.a[i] == b) {
                        return ((long) (i - a22.b)) + j4;
                    }
                }
                j4 += (long) (a22.c - a22.b);
                a22 = a22.f;
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (a22.c - a22.b)) + j3;
            if (j5 > j) {
                break;
            }
            a22 = a22.f;
            j3 = j5;
        }
        while (j3 < j2) {
            int iMin2 = (int) Math.min(a22.c, (((long) a22.b) + j2) - j3);
            for (int i2 = (int) ((((long) a22.b) + j) - j3); i2 < iMin2; i2++) {
                if (a22.a[i2] == b) {
                    return ((long) (i2 - a22.b)) + j3;
                }
            }
            j3 += (long) (a22.c - a22.b);
            a22 = a22.f;
            j = j3;
        }
        return -1L;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final /* bridge */ /* synthetic */ InterfaceC2365Wt n(long j) {
        k0(j);
        return this;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final void n0(C0702Gt c0702Gt, long j) throws EOFException {
        long j2 = this.P;
        if (j2 >= j) {
            c0702Gt.j(this, j);
        } else {
            c0702Gt.j(this, j2);
            throw new EOFException();
        }
    }

    @Override // defpackage.InterfaceC2469Xt
    public final C1849Ru o(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount: ").toString());
        }
        if (this.P < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new C1849Ru(H(j));
        }
        C1849Ru c1849RuU = U((int) j);
        r(j);
        return c1849RuU;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final long p0() throws EOFException {
        int i;
        if (this.P == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            A22 a22 = this.O;
            int i3 = a22.b;
            int i4 = a22.c;
            while (i3 < i4) {
                byte b = a22.a[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 != 0) {
                            z = true;
                            break;
                        }
                        char[] cArr = AbstractC0834Ia.b;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]})));
                    }
                    i = b - 55;
                }
                if ((j & (-1152921504606846976L)) != 0) {
                    C0702Gt c0702Gt = new C0702Gt();
                    c0702Gt.k0(j);
                    c0702Gt.f0(b);
                    throw new NumberFormatException("Number too large: ".concat(c0702Gt.Q()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.O = a22.a();
                D22.a(a22);
            } else {
                a22.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.O != null);
        this.P -= (long) i2;
        return j;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final String q0(Charset charset) {
        return O(this.P, charset);
    }

    @Override // defpackage.InterfaceC2469Xt
    public final void r(long j) throws EOFException {
        while (j > 0) {
            A22 a22 = this.O;
            if (a22 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, a22.c - a22.b);
            long j2 = iMin;
            this.P -= j2;
            j -= j2;
            int i = a22.b + iMin;
            a22.b = i;
            if (i == a22.c) {
                this.O = a22.a();
                D22.a(a22);
            }
        }
    }

    @Override // defpackage.InterfaceC2469Xt
    public final InputStream r0() {
        return new C0598Ft(this, 0);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        A22 a22 = this.O;
        if (a22 == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), a22.c - a22.b);
        byteBuffer.put(a22.a, a22.b, iMin);
        int i = a22.b + iMin;
        a22.b = i;
        this.P -= (long) iMin;
        if (i == a22.c) {
            this.O = a22.a();
            D22.a(a22);
        }
        return iMin;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final byte readByte() {
        long j = this.P;
        if (j == 0) {
            throw new EOFException();
        }
        A22 a22 = this.O;
        int i = a22.b;
        int i2 = a22.c;
        int i3 = i + 1;
        byte b = a22.a[i];
        this.P = j - 1;
        if (i3 == i2) {
            this.O = a22.a();
            D22.a(a22);
        } else {
            a22.b = i3;
        }
        return b;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iC = C(bArr, i, bArr.length - i);
            if (iC == -1) {
                throw new EOFException();
            }
            i += iC;
        }
    }

    @Override // defpackage.InterfaceC2469Xt
    public final int readInt() throws EOFException {
        long j = this.P;
        if (j < 4) {
            throw new EOFException();
        }
        A22 a22 = this.O;
        int i = a22.b;
        int i2 = a22.c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = a22.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = i4 | (bArr[i3] & 255);
        this.P = j - 4;
        if (i5 == i2) {
            this.O = a22.a();
            D22.a(a22);
        } else {
            a22.b = i5;
        }
        return i6;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final long readLong() throws EOFException {
        long j = this.P;
        if (j < 8) {
            throw new EOFException();
        }
        A22 a22 = this.O;
        int i = a22.b;
        int i2 = a22.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = a22.a;
        int i3 = i + 7;
        long j2 = ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j3 = j2 | (((long) bArr[i3]) & 255);
        this.P = j - 8;
        if (i4 == i2) {
            this.O = a22.a();
            D22.a(a22);
        } else {
            a22.b = i4;
        }
        return j3;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final short readShort() throws EOFException {
        long j = this.P;
        if (j < 2) {
            throw new EOFException();
        }
        A22 a22 = this.O;
        int i = a22.b;
        int i2 = a22.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        int i3 = i + 1;
        byte[] bArr = a22.a;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.P = j - 2;
        if (i5 == i2) {
            this.O = a22.a();
            D22.a(a22);
        } else {
            a22.b = i5;
        }
        return (short) i6;
    }

    public final void s0(int i) {
        A22 a22V = V(4);
        int i2 = a22V.c;
        byte[] bArr = a22V.a;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        a22V.c = i2 + 4;
        this.P += 4;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final InterfaceC2365Wt t() {
        return this;
    }

    public final void t0(int i) {
        A22 a22V = V(2);
        int i2 = a22V.c;
        byte[] bArr = a22V.a;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        a22V.c = i2 + 2;
        this.P += 2;
    }

    public final String toString() {
        long j = this.P;
        if (j <= 2147483647L) {
            return U((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.P).toString());
    }

    @Override // defpackage.InterfaceC2365Wt
    public final /* bridge */ /* synthetic */ InterfaceC2365Wt u(int i) {
        t0(i);
        return this;
    }

    public final void u0(int i, String str, int i2) {
        char cCharAt;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("beginIndex < 0: ", i).toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(AbstractC1258Mc0.h(i2, i, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i2 > str.length()) {
            StringBuilder sbH = AbstractC6079mb1.h("endIndex > string.length: ", i2, " > ");
            sbH.append(str.length());
            throw new IllegalArgumentException(sbH.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                A22 a22V = V(1);
                int i3 = a22V.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                byte[] bArr = a22V.a;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = a22V.c;
                int i6 = (i3 + i) - i5;
                a22V.c = i5 + i6;
                this.P += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    A22 a22V2 = V(2);
                    int i7 = a22V2.c;
                    byte[] bArr2 = a22V2.a;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    a22V2.c = i7 + 2;
                    this.P += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    A22 a22V3 = V(3);
                    int i8 = a22V3.c;
                    byte[] bArr3 = a22V3.a;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    a22V3.c = i8 + 3;
                    this.P += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        f0(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        A22 a22V4 = V(4);
                        int i11 = a22V4.c;
                        byte[] bArr4 = a22V4.a;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        a22V4.c = i11 + 4;
                        this.P += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    @Override // defpackage.InterfaceC2469Xt
    public final boolean v(long j) {
        return this.P >= j;
    }

    public final void v0(String str) {
        u0(0, str, str.length());
    }

    public final long w(C1849Ru c1849Ru) {
        int i;
        int i2;
        A22 a22 = this.O;
        if (a22 == null) {
            return -1L;
        }
        long j = this.P;
        long j2 = 0;
        if (j < 0) {
            while (j > 0) {
                a22 = a22.g;
                j -= (long) (a22.c - a22.b);
            }
            byte[] bArr = c1849Ru.O;
            if (bArr.length == 2) {
                byte b = bArr[0];
                byte b2 = bArr[1];
                while (j < this.P) {
                    i = (int) ((((long) a22.b) + j2) - j);
                    int i3 = a22.c;
                    while (true) {
                        if (i >= i3) {
                            j2 = ((long) (a22.c - a22.b)) + j;
                            a22 = a22.f;
                            j = j2;
                        } else {
                            byte b3 = a22.a[i];
                            if (b3 == b || b3 == b2) {
                                i2 = a22.b;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                return -1L;
            }
            while (j < this.P) {
                i = (int) ((((long) a22.b) + j2) - j);
                int i4 = a22.c;
                while (true) {
                    if (i < i4) {
                        byte b4 = a22.a[i];
                        int length = bArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i++;
                            } else if (b4 == bArr[i5]) {
                                i2 = a22.b;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        j2 = ((long) (a22.c - a22.b)) + j;
                        a22 = a22.f;
                        j = j2;
                    }
                }
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j3 = ((long) (a22.c - a22.b)) + j;
            if (j3 > 0) {
                break;
            }
            a22 = a22.f;
            j = j3;
        }
        byte[] bArr2 = c1849Ru.O;
        if (bArr2.length == 2) {
            byte b5 = bArr2[0];
            byte b6 = bArr2[1];
            while (j < this.P) {
                i = (int) ((((long) a22.b) + j2) - j);
                int i6 = a22.c;
                while (true) {
                    if (i >= i6) {
                        j2 = ((long) (a22.c - a22.b)) + j;
                        a22 = a22.f;
                        j = j2;
                    } else {
                        byte b7 = a22.a[i];
                        if (b7 == b5 || b7 == b6) {
                            i2 = a22.b;
                        } else {
                            i++;
                        }
                    }
                }
            }
            return -1L;
        }
        while (j < this.P) {
            i = (int) ((((long) a22.b) + j2) - j);
            int i7 = a22.c;
            while (true) {
                if (i < i7) {
                    byte b8 = a22.a[i];
                    int length2 = bArr2.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length2) {
                            i++;
                        } else if (b8 == bArr2[i8]) {
                            i2 = a22.b;
                        } else {
                            i8++;
                        }
                    }
                } else {
                    j2 = ((long) (a22.c - a22.b)) + j;
                    a22 = a22.f;
                    j = j2;
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + j;
    }

    public final void w0(int i) {
        String str;
        int i2 = 0;
        if (i < 128) {
            f0(i);
            return;
        }
        if (i < 2048) {
            A22 a22V = V(2);
            int i3 = a22V.c;
            byte[] bArr = a22V.a;
            bArr[i3] = (byte) ((i >> 6) | 192);
            bArr[1 + i3] = (byte) ((i & 63) | 128);
            a22V.c = i3 + 2;
            this.P += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            f0(63);
            return;
        }
        if (i < 65536) {
            A22 a22V2 = V(3);
            int i4 = a22V2.c;
            byte[] bArr2 = a22V2.a;
            bArr2[i4] = (byte) ((i >> 12) | 224);
            bArr2[1 + i4] = (byte) (((i >> 6) & 63) | 128);
            bArr2[2 + i4] = (byte) ((i & 63) | 128);
            a22V2.c = i4 + 3;
            this.P += 3;
            return;
        }
        if (i <= 1114111) {
            A22 a22V3 = V(4);
            int i5 = a22V3.c;
            byte[] bArr3 = a22V3.a;
            bArr3[i5] = (byte) ((i >> 18) | 240);
            bArr3[1 + i5] = (byte) (((i >> 12) & 63) | 128);
            bArr3[2 + i5] = (byte) (((i >> 6) & 63) | 128);
            bArr3[3 + i5] = (byte) ((i & 63) | 128);
            a22V3.c = i5 + 4;
            this.P += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i != 0) {
            char[] cArr = AbstractC0834Ia.b;
            char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
            while (i2 < 8 && cArr2[i2] == '0') {
                i2++;
            }
            if (i2 < 0) {
                throw new IndexOutOfBoundsException(AbstractC1329Mu.g("startIndex: ", i2, ", endIndex: 8, size: 8"));
            }
            if (i2 > 8) {
                throw new IllegalArgumentException(AbstractC1329Mu.g("startIndex: ", i2, " > endIndex: 8"));
            }
            str = new String(cArr2, i2, 8 - i2);
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            A22 a22V = V(1);
            int iMin = Math.min(i, 8192 - a22V.c);
            byteBuffer.get(a22V.a, a22V.c, iMin);
            i -= iMin;
            a22V.c += iMin;
        }
        this.P += (long) iRemaining;
        return iRemaining;
    }

    @Override // defpackage.InterfaceC2365Wt
    public final /* bridge */ /* synthetic */ InterfaceC2365Wt x(int i) {
        s0(i);
        return this;
    }

    public final boolean y(long j, C1849Ru c1849Ru) {
        byte[] bArr = c1849Ru.O;
        int length = bArr.length;
        if (j < 0 || length < 0 || this.P - j < length || bArr.length < length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (g(((long) i) + j) != c1849Ru.O[i]) {
                return false;
            }
        }
        return true;
    }
}
