package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: ip0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5071ip0 implements InterfaceC6656oj2 {
    public byte O;
    public final C3349cO1 P;
    public final Inflater Q;
    public final CA0 R;
    public final CRC32 S;

    public C5071ip0(InterfaceC6656oj2 interfaceC6656oj2) {
        C3349cO1 c3349cO1 = new C3349cO1(interfaceC6656oj2);
        this.P = c3349cO1;
        Inflater inflater = new Inflater(true);
        this.Q = inflater;
        this.R = new CA0(c3349cO1, inflater);
        this.S = new CRC32();
    }

    public static void c(int i, String str, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    @Override // defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) throws IOException {
        C3349cO1 c3349cO1;
        long j2;
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount < 0: ").toString());
        }
        if (j == 0) {
            return 0L;
        }
        byte b = this.O;
        CRC32 crc32 = this.S;
        C3349cO1 c3349cO2 = this.P;
        if (b == 0) {
            c3349cO2.i0(10L);
            C0702Gt c0702Gt2 = c3349cO2.P;
            byte bG = c0702Gt2.g(3L);
            boolean z = ((bG >> 1) & 1) == 1;
            if (z) {
                d(c3349cO2.P, 0L, 10L);
            }
            c(8075, "ID1ID2", c3349cO2.readShort());
            c3349cO2.r(8L);
            if (((bG >> 2) & 1) == 1) {
                c3349cO2.i0(2L);
                if (z) {
                    d(c3349cO2.P, 0L, 2L);
                }
                long jN = c0702Gt2.N() & 65535;
                c3349cO2.i0(jN);
                if (z) {
                    d(c3349cO2.P, 0L, jN);
                    j2 = jN;
                } else {
                    j2 = jN;
                }
                c3349cO2.r(j2);
            }
            if (((bG >> 3) & 1) == 1) {
                c3349cO1 = c3349cO2;
                long jC = c3349cO2.c((byte) 0, 0L, Long.MAX_VALUE);
                if (jC == -1) {
                    throw new EOFException();
                }
                if (z) {
                    d(c3349cO1.P, 0L, jC + 1);
                }
                c3349cO1.r(jC + 1);
            } else {
                c3349cO1 = c3349cO2;
            }
            if (((bG >> 4) & 1) == 1) {
                long jC2 = c3349cO1.c((byte) 0, 0L, Long.MAX_VALUE);
                if (jC2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    d(c3349cO1.P, 0L, jC2 + 1);
                }
                c3349cO1.r(jC2 + 1);
            }
            if (z) {
                c(c3349cO1.d(), "FHCRC", (short) crc32.getValue());
                crc32.reset();
            }
            this.O = (byte) 1;
        } else {
            c3349cO1 = c3349cO2;
        }
        if (this.O == 1) {
            long j3 = c0702Gt.P;
            long jX = this.R.X(c0702Gt, j);
            if (jX != -1) {
                d(c0702Gt, j3, jX);
                return jX;
            }
            this.O = (byte) 2;
        }
        if (this.O != 2) {
            return -1L;
        }
        c(c3349cO1.G(), "CRC", (int) crc32.getValue());
        c(c3349cO1.G(), "ISIZE", (int) this.Q.getBytesWritten());
        this.O = (byte) 3;
        if (c3349cO1.I()) {
            return -1L;
        }
        throw new IOException("gzip finished without exhausting source");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.R.close();
    }

    public final void d(C0702Gt c0702Gt, long j, long j2) {
        A22 a22 = c0702Gt.O;
        while (true) {
            int i = a22.c;
            int i2 = a22.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            a22 = a22.f;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) a22.b) + j);
            int iMin = (int) Math.min(a22.c - i3, j2);
            this.S.update(a22.a, i3, iMin);
            j2 -= (long) iMin;
            a22 = a22.f;
            j = 0;
        }
    }

    @Override // defpackage.InterfaceC6656oj2
    public final PB2 f() {
        return this.P.O.f();
    }
}
