package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: cO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3349cO1 implements InterfaceC2469Xt {
    public final InterfaceC6656oj2 O;
    public final C0702Gt P = new C0702Gt();
    public boolean Q;

    public C3349cO1(InterfaceC6656oj2 interfaceC6656oj2) {
        this.O = interfaceC6656oj2;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final String B() {
        return a0(Long.MAX_VALUE);
    }

    @Override // defpackage.InterfaceC2469Xt
    public final byte[] E() {
        InterfaceC6656oj2 interfaceC6656oj2 = this.O;
        C0702Gt c0702Gt = this.P;
        c0702Gt.S(interfaceC6656oj2);
        return c0702Gt.H(c0702Gt.P);
    }

    @Override // defpackage.InterfaceC2469Xt
    public final int G() {
        i0(4L);
        return this.P.G();
    }

    @Override // defpackage.InterfaceC2469Xt
    public final boolean I() {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        C0702Gt c0702Gt = this.P;
        return c0702Gt.I() && this.O.X(c0702Gt, 8192L) == -1;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final String R() {
        long jC = c((byte) 10, 0L, Long.MAX_VALUE);
        C0702Gt c0702Gt = this.P;
        if (jC != -1) {
            return AbstractC2973b.a(c0702Gt, jC);
        }
        long j = c0702Gt.P;
        if (j != 0) {
            return g(j);
        }
        return null;
    }

    @Override // defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) {
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount < 0: ").toString());
        }
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        C0702Gt c0702Gt2 = this.P;
        if (c0702Gt2.P == 0 && this.O.X(c0702Gt2, 8192L) == -1) {
            return -1L;
        }
        return c0702Gt2.X(c0702Gt, Math.min(j, c0702Gt2.P));
    }

    @Override // defpackage.InterfaceC2469Xt
    public final long Y() {
        i0(8L);
        return this.P.Y();
    }

    @Override // defpackage.InterfaceC2469Xt
    public final String a0(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "limit < 0: ").toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jC = c((byte) 10, 0L, j2);
        C0702Gt c0702Gt = this.P;
        if (jC != -1) {
            return AbstractC2973b.a(c0702Gt, jC);
        }
        if (j2 < Long.MAX_VALUE && v(j2) && c0702Gt.g(j2 - 1) == 13 && v(1 + j2) && c0702Gt.g(j2) == 10) {
            return AbstractC2973b.a(c0702Gt, j2);
        }
        C0702Gt c0702Gt2 = new C0702Gt();
        c0702Gt.d(c0702Gt2, 0L, Math.min(32, c0702Gt.P));
        throw new EOFException("\\n not found: limit=" + Math.min(c0702Gt.P, j) + " content=" + c0702Gt2.o(c0702Gt2.P).e() + (char) 8230);
    }

    public final long c(byte b, long j, long j2) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        long jMax = 0;
        if (0 > j2) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j2, "fromIndex=0 toIndex=").toString());
        }
        while (jMax < j2) {
            long jM = this.P.m(b, jMax, j2);
            if (jM != -1) {
                return jM;
            }
            C0702Gt c0702Gt = this.P;
            long j3 = c0702Gt.P;
            if (j3 >= j2 || this.O.X(c0702Gt, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j3);
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.Q) {
            return;
        }
        this.Q = true;
        this.O.close();
        this.P.c();
    }

    public final short d() {
        i0(2L);
        return this.P.N();
    }

    @Override // defpackage.InterfaceC2469Xt
    public final int d0(C6971pv1 c6971pv1) throws EOFException {
        C0702Gt c0702Gt;
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            c0702Gt = this.P;
            int iB = AbstractC2973b.b(c0702Gt, c6971pv1, true);
            if (iB != -2) {
                if (iB == -1) {
                    break;
                }
                c0702Gt.r(c6971pv1.O[iB].d());
                return iB;
            }
        } while (this.O.X(c0702Gt, 8192L) != -1);
        return -1;
    }

    @Override // defpackage.InterfaceC2469Xt, defpackage.InterfaceC2365Wt
    public final C0702Gt e() {
        return this.P;
    }

    @Override // defpackage.InterfaceC6656oj2
    public final PB2 f() {
        return this.O.f();
    }

    public final String g(long j) {
        i0(j);
        C0702Gt c0702Gt = this.P;
        c0702Gt.getClass();
        return c0702Gt.O(j, SD.a);
    }

    @Override // defpackage.InterfaceC2469Xt
    public final void i0(long j) {
        if (!v(j)) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.Q;
    }

    @Override // defpackage.InterfaceC2469Xt
    public final void n0(C0702Gt c0702Gt, long j) throws EOFException {
        C0702Gt c0702Gt2 = this.P;
        try {
            i0(j);
            c0702Gt2.n0(c0702Gt, j);
        } catch (EOFException e) {
            c0702Gt.S(c0702Gt2);
            throw e;
        }
    }

    @Override // defpackage.InterfaceC2469Xt
    public final C1849Ru o(long j) {
        i0(j);
        return this.P.o(j);
    }

    @Override // defpackage.InterfaceC2469Xt
    public final long p0() {
        C0702Gt c0702Gt;
        i0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zV = v(i2);
            c0702Gt = this.P;
            if (!zV) {
                break;
            }
            byte bG = c0702Gt.g(i);
            if ((bG < 48 || bG > 57) && ((bG < 97 || bG > 102) && (bG < 65 || bG > 70))) {
                if (i != 0) {
                    break;
                }
                Qg3.g(16);
                Qg3.g(16);
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(Integer.toString(bG, 16)));
            }
            i = i2;
        }
        return c0702Gt.p0();
    }

    @Override // defpackage.InterfaceC2469Xt
    public final String q0(Charset charset) {
        C0702Gt c0702Gt = this.P;
        c0702Gt.S(this.O);
        return c0702Gt.O(c0702Gt.P, charset);
    }

    @Override // defpackage.InterfaceC2469Xt
    public final void r(long j) {
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j > 0) {
            C0702Gt c0702Gt = this.P;
            if (c0702Gt.P == 0 && this.O.X(c0702Gt, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, c0702Gt.P);
            c0702Gt.r(jMin);
            j -= jMin;
        }
    }

    @Override // defpackage.InterfaceC2469Xt
    public final InputStream r0() {
        return new C0598Ft(this, 1);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        C0702Gt c0702Gt = this.P;
        if (c0702Gt.P == 0 && this.O.X(c0702Gt, 8192L) == -1) {
            return -1;
        }
        return c0702Gt.read(byteBuffer);
    }

    @Override // defpackage.InterfaceC2469Xt
    public final byte readByte() {
        i0(1L);
        return this.P.readByte();
    }

    @Override // defpackage.InterfaceC2469Xt
    public final void readFully(byte[] bArr) throws EOFException {
        C0702Gt c0702Gt = this.P;
        try {
            i0(bArr.length);
            c0702Gt.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = c0702Gt.P;
                if (j <= 0) {
                    throw e;
                }
                int iC = c0702Gt.C(bArr, i, (int) j);
                if (iC == -1) {
                    throw new AssertionError();
                }
                i += iC;
            }
        }
    }

    @Override // defpackage.InterfaceC2469Xt
    public final int readInt() {
        i0(4L);
        return this.P.readInt();
    }

    @Override // defpackage.InterfaceC2469Xt
    public final long readLong() {
        i0(8L);
        return this.P.readLong();
    }

    @Override // defpackage.InterfaceC2469Xt
    public final short readShort() {
        i0(2L);
        return this.P.readShort();
    }

    public final String toString() {
        return "buffer(" + this.O + ')';
    }

    @Override // defpackage.InterfaceC2469Xt
    public final boolean v(long j) {
        C0702Gt c0702Gt;
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount < 0: ").toString());
        }
        if (!(!this.Q)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            c0702Gt = this.P;
            if (c0702Gt.P >= j) {
                return true;
            }
        } while (this.O.X(c0702Gt, 8192L) != -1);
        return false;
    }
}
