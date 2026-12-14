package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: d33, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3528d33 extends AbstractC3702dh3 {
    public static final Logger e = Logger.getLogger(C3528d33.class.getName());
    public static final boolean f = S63.e;
    public RF0 a;
    public final byte[] b;
    public final int c;
    public int d;

    public C3528d33(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i)));
        }
        this.b = bArr;
        this.d = 0;
        this.c = i;
    }

    public static int c(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int d(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int t(int i, AbstractC7539s23 abstractC7539s23, T53 t53) {
        int iC = c(i << 3);
        return abstractC7539s23.b(t53) + iC + iC;
    }

    public static int u(AbstractC7539s23 abstractC7539s23, T53 t53) {
        int iB = abstractC7539s23.b(t53);
        return c(iB) + iB;
    }

    public static int v(String str) {
        int length;
        try {
            length = AbstractC5153j73.c(str);
        } catch (C4351g73 unused) {
            length = str.getBytes(AbstractC5674l43.a).length;
        }
        return c(length) + length;
    }

    public final void e(byte b) {
        try {
            byte[] bArr = this.b;
            int i = this.d;
            this.d = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e2) {
            throw new C5480kM(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }
    }

    public final void f(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, this.b, this.d, i2);
            this.d += i2;
        } catch (IndexOutOfBoundsException e2) {
            throw new C5480kM(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), Integer.valueOf(i2)), e2);
        }
    }

    public final void g(int i, X23 x23) {
        q((i << 3) | 2);
        q(x23.g());
        x23.o(this);
    }

    public final void h(int i, int i2) {
        q((i << 3) | 5);
        i(i2);
    }

    public final void i(int i) {
        try {
            byte[] bArr = this.b;
            int i2 = this.d;
            int i3 = i2 + 1;
            this.d = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.d = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.d = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.d = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new C5480kM(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }
    }

    public final void j(int i, long j) {
        q((i << 3) | 1);
        k(j);
    }

    public final void k(long j) {
        try {
            byte[] bArr = this.b;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.d = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.d = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i + 4;
            this.d = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i + 5;
            this.d = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.d = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.d = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.d = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new C5480kM(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }
    }

    public final void l(int i, int i2) {
        q(i << 3);
        m(i2);
    }

    public final void m(int i) {
        if (i >= 0) {
            q(i);
        } else {
            s(i);
        }
    }

    public final void n(int i, String str) {
        q((i << 3) | 2);
        int i2 = this.d;
        try {
            int iC = c(str.length() * 3);
            int iC2 = c(str.length());
            int i3 = this.c;
            byte[] bArr = this.b;
            if (iC2 == iC) {
                int i4 = i2 + iC2;
                this.d = i4;
                int iB = AbstractC5153j73.b(str, bArr, i4, i3 - i4);
                this.d = i2;
                q((iB - i2) - iC2);
                this.d = iB;
            } else {
                q(AbstractC5153j73.c(str));
                int i5 = this.d;
                this.d = AbstractC5153j73.b(str, bArr, i5, i3 - i5);
            }
        } catch (C4351g73 e2) {
            this.d = i2;
            e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e2);
            byte[] bytes = str.getBytes(AbstractC5674l43.a);
            try {
                int length = bytes.length;
                q(length);
                f(bytes, 0, length);
            } catch (IndexOutOfBoundsException e3) {
                throw new C5480kM(e3);
            }
        } catch (IndexOutOfBoundsException e4) {
            throw new C5480kM(e4);
        }
    }

    public final void o(int i, int i2) {
        q((i << 3) | i2);
    }

    public final void p(int i, int i2) {
        q(i << 3);
        q(i2);
    }

    public final void q(int i) {
        while (true) {
            int i2 = i & (-128);
            byte[] bArr = this.b;
            if (i2 == 0) {
                int i3 = this.d;
                this.d = i3 + 1;
                bArr[i3] = (byte) i;
                return;
            } else {
                try {
                    int i4 = this.d;
                    this.d = i4 + 1;
                    bArr[i4] = (byte) ((i | 128) & 255);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new C5480kM(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
                }
            }
            throw new C5480kM(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(this.c), 1), e2);
        }
    }

    public final void r(int i, long j) {
        q(i << 3);
        s(j);
    }

    public final void s(long j) {
        boolean z = f;
        int i = this.c;
        byte[] bArr = this.b;
        if (!z || i - this.d < 10) {
            while ((j & (-128)) != 0) {
                try {
                    int i2 = this.d;
                    this.d = i2 + 1;
                    bArr[i2] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new C5480kM(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.d), Integer.valueOf(i), 1), e2);
                }
            }
            int i3 = this.d;
            this.d = i3 + 1;
            bArr[i3] = (byte) j;
            return;
        }
        while (true) {
            int i4 = (int) j;
            if ((j & (-128)) == 0) {
                int i5 = this.d;
                this.d = i5 + 1;
                S63.c.y(bArr, S63.f + ((long) i5), (byte) i4);
                return;
            }
            int i6 = this.d;
            this.d = i6 + 1;
            S63.c.y(bArr, S63.f + i6, (byte) ((i4 | 128) & 255));
            j >>>= 7;
        }
    }
}
