package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: lM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5748lM extends AbstractC8244uf3 {
    public static final Logger f = Logger.getLogger(C5748lM.class.getName());
    public static final boolean g = YH2.e;
    public C6666om0 a;
    public final byte[] b;
    public final int c;
    public int d;
    public final OutputStream e;

    public C5748lM(OutputStream outputStream, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i, 20);
        this.b = new byte[iMax];
        this.c = iMax;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.e = outputStream;
    }

    public static int A(int i, String str) {
        return B(str) + C(i);
    }

    public static int B(String str) {
        int length;
        try {
            length = AbstractC4937iJ2.b(str);
        } catch (C4669hJ2 unused) {
            length = str.getBytes(AbstractC7049qC0.a).length;
        }
        return E(length) + length;
    }

    public static int C(int i) {
        return E(i << 3);
    }

    public static int D(int i, int i2) {
        return E(i2) + C(i);
    }

    public static int E(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int F(int i, long j) {
        return G(j) + C(i);
    }

    public static int G(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static int k(int i) {
        return C(i) + 1;
    }

    public static int l(int i, C1745Qu c1745Qu) {
        return m(c1745Qu) + C(i);
    }

    public static int m(C1745Qu c1745Qu) {
        int size = c1745Qu.size();
        return E(size) + size;
    }

    public static int n(int i) {
        return C(i) + 8;
    }

    public static int o(int i, int i2) {
        return u(i2) + C(i);
    }

    public static int p(int i) {
        return C(i) + 4;
    }

    public static int q(int i) {
        return C(i) + 8;
    }

    public static int r(int i) {
        return C(i) + 4;
    }

    public static int s(int i, AbstractC4580h0 abstractC4580h0, GZ1 gz1) {
        return abstractC4580h0.b(gz1) + (C(i) * 2);
    }

    public static int t(int i, int i2) {
        return u(i2) + C(i);
    }

    public static int u(int i) {
        if (i >= 0) {
            return E(i);
        }
        return 10;
    }

    public static int v(int i, long j) {
        return G(j) + C(i);
    }

    public static int w(int i) {
        return C(i) + 4;
    }

    public static int x(int i) {
        return C(i) + 8;
    }

    public static int y(int i, int i2) {
        return E((i2 >> 31) ^ (i2 << 1)) + C(i);
    }

    public static int z(int i, long j) {
        return G((j >> 63) ^ (j << 1)) + C(i);
    }

    public final void H() {
        this.e.write(this.b, 0, this.d);
        this.d = 0;
    }

    public final void I(int i) {
        if (this.c - this.d < i) {
            H();
        }
    }

    public final void J(String str, C4669hJ2 c4669hJ2) throws C5480kM {
        f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) c4669hJ2);
        byte[] bytes = str.getBytes(AbstractC7049qC0.a);
        try {
            c0(bytes.length);
            e(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new C5480kM(e);
        }
    }

    public final void K(byte b) {
        if (this.d == this.c) {
            H();
        }
        int i = this.d;
        this.d = i + 1;
        this.b[i] = b;
    }

    public final void L(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.d;
        int i4 = this.c;
        int i5 = i4 - i3;
        byte[] bArr2 = this.b;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.d += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.d = i4;
        H();
        if (i7 > i4) {
            this.e.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.d = i7;
        }
    }

    public final void M(int i, boolean z) {
        I(11);
        h(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.d;
        this.d = i2 + 1;
        this.b[i2] = b;
    }

    public final void N(int i, byte[] bArr) throws IOException {
        c0(i);
        L(bArr, 0, i);
    }

    public final void O(int i, C1745Qu c1745Qu) {
        a0(i, 2);
        P(c1745Qu);
    }

    public final void P(C1745Qu c1745Qu) throws IOException {
        c0(c1745Qu.size());
        e(c1745Qu.P, c1745Qu.h(), c1745Qu.size());
    }

    public final void Q(int i, int i2) {
        I(14);
        h(i, 5);
        f(i2);
    }

    public final void R(int i) {
        I(4);
        f(i);
    }

    public final void S(int i, long j) {
        I(18);
        h(i, 1);
        g(j);
    }

    public final void T(long j) {
        I(8);
        g(j);
    }

    public final void U(int i, int i2) {
        I(20);
        h(i, 0);
        if (i2 >= 0) {
            i(i2);
        } else {
            j(i2);
        }
    }

    public final void V(int i) {
        if (i >= 0) {
            c0(i);
        } else {
            e0(i);
        }
    }

    public final void W(int i, AbstractC4580h0 abstractC4580h0, GZ1 gz1) {
        a0(i, 2);
        c0(abstractC4580h0.b(gz1));
        gz1.b(abstractC4580h0, this.a);
    }

    public final void X(AbstractC4580h0 abstractC4580h0) {
        c0(((AbstractC0979Jk0) abstractC4580h0).b(null));
        abstractC4580h0.c(this);
    }

    public final void Y(int i, String str) throws IOException {
        a0(i, 2);
        Z(str);
    }

    public final void Z(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iE = E(length);
            int i = iE + length;
            int i2 = this.c;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int iE2 = AbstractC4937iJ2.a.e(str, bArr, 0, length);
                c0(iE2);
                L(bArr, 0, iE2);
                return;
            }
            if (i > i2 - this.d) {
                H();
            }
            int iE3 = E(str.length());
            int i3 = this.d;
            byte[] bArr2 = this.b;
            try {
                try {
                    if (iE3 == iE) {
                        int i4 = i3 + iE3;
                        this.d = i4;
                        int iE4 = AbstractC4937iJ2.a.e(str, bArr2, i4, i2 - i4);
                        this.d = i3;
                        i((iE4 - i3) - iE3);
                        this.d = iE4;
                    } else {
                        int iB = AbstractC4937iJ2.b(str);
                        i(iB);
                        this.d = AbstractC4937iJ2.a.e(str, bArr2, this.d, iB);
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new C5480kM(e);
                }
            } catch (C4669hJ2 e2) {
                this.d = i3;
                throw e2;
            }
        } catch (C4669hJ2 e3) {
            J(str, e3);
        }
    }

    public final void a0(int i, int i2) {
        c0((i << 3) | i2);
    }

    public final void b0(int i, int i2) {
        I(20);
        h(i, 0);
        i(i2);
    }

    public final void c0(int i) {
        I(5);
        i(i);
    }

    public final void d0(int i, long j) {
        I(20);
        h(i, 0);
        j(j);
    }

    @Override // defpackage.AbstractC8244uf3
    public final void e(byte[] bArr, int i, int i2) throws IOException {
        L(bArr, i, i2);
    }

    public final void e0(long j) {
        I(10);
        j(j);
    }

    public final void f(int i) {
        int i2 = this.d;
        int i3 = i2 + 1;
        this.d = i3;
        byte[] bArr = this.b;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.d = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.d = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.d = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    public final void g(long j) {
        int i = this.d;
        int i2 = i + 1;
        this.d = i2;
        byte[] bArr = this.b;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.d = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.d = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.d = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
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
    }

    public final void h(int i, int i2) {
        i((i << 3) | i2);
    }

    public final void i(int i) {
        boolean z = g;
        byte[] bArr = this.b;
        if (z) {
            while ((i & (-128)) != 0) {
                int i2 = this.d;
                this.d = i2 + 1;
                YH2.n(bArr, i2, (byte) ((i & 127) | 128));
                i >>>= 7;
            }
            int i3 = this.d;
            this.d = i3 + 1;
            YH2.n(bArr, i3, (byte) i);
            return;
        }
        while ((i & (-128)) != 0) {
            int i4 = this.d;
            this.d = i4 + 1;
            bArr[i4] = (byte) ((i & 127) | 128);
            i >>>= 7;
        }
        int i5 = this.d;
        this.d = i5 + 1;
        bArr[i5] = (byte) i;
    }

    public final void j(long j) {
        boolean z = g;
        byte[] bArr = this.b;
        if (z) {
            while ((j & (-128)) != 0) {
                int i = this.d;
                this.d = i + 1;
                YH2.n(bArr, i, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            int i2 = this.d;
            this.d = i2 + 1;
            YH2.n(bArr, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i3 = this.d;
            this.d = i3 + 1;
            bArr[i3] = (byte) ((((int) j) & 127) | 128);
            j >>>= 7;
        }
        int i4 = this.d;
        this.d = i4 + 1;
        bArr[i4] = (byte) j;
    }
}
