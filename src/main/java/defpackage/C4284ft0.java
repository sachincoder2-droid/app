package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: ft0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4284ft0 implements Closeable {
    public static final Logger U = Logger.getLogger(AbstractC1115Ks0.class.getName());
    public final InterfaceC2365Wt O;
    public final boolean P;
    public final C0702Gt Q;
    public int R;
    public boolean S;
    public final C9637zs0 T;

    public C4284ft0(InterfaceC2365Wt interfaceC2365Wt, boolean z) {
        this.O = interfaceC2365Wt;
        this.P = z;
        C0702Gt c0702Gt = new C0702Gt();
        this.Q = c0702Gt;
        this.R = 16384;
        this.T = new C9637zs0(c0702Gt);
    }

    public final synchronized void C(int i, long j) {
        if (this.S) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        g(i, 4, 8, 0);
        this.O.x((int) j);
        this.O.flush();
    }

    public final void F(int i, long j) {
        while (j > 0) {
            long jMin = Math.min(this.R, j);
            j -= jMin;
            g(i, (int) jMin, 9, j == 0 ? 4 : 0);
            this.O.j(this.Q, jMin);
        }
    }

    public final synchronized void c(E52 e52) {
        try {
            if (this.S) {
                throw new IOException("closed");
            }
            int i = this.R;
            int i2 = e52.a;
            if ((i2 & 32) != 0) {
                i = e52.b[5];
            }
            this.R = i;
            if (((i2 & 2) != 0 ? e52.b[1] : -1) != -1) {
                C9637zs0 c9637zs0 = this.T;
                int i3 = (i2 & 2) != 0 ? e52.b[1] : -1;
                c9637zs0.getClass();
                int iMin = Math.min(i3, 16384);
                int i4 = c9637zs0.e;
                if (i4 != iMin) {
                    if (iMin < i4) {
                        c9637zs0.c = Math.min(c9637zs0.c, iMin);
                    }
                    c9637zs0.d = true;
                    c9637zs0.e = iMin;
                    int i5 = c9637zs0.i;
                    if (iMin < i5) {
                        if (iMin == 0) {
                            AbstractC0450Ei.y(c9637zs0.f, null);
                            c9637zs0.g = c9637zs0.f.length - 1;
                            c9637zs0.h = 0;
                            c9637zs0.i = 0;
                        } else {
                            c9637zs0.a(i5 - iMin);
                        }
                    }
                }
            }
            g(0, 0, 4, 1);
            this.O.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.S = true;
        this.O.close();
    }

    public final synchronized void d(boolean z, int i, C0702Gt c0702Gt, int i2) {
        if (this.S) {
            throw new IOException("closed");
        }
        g(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            this.O.j(c0702Gt, i2);
        }
    }

    public final synchronized void flush() {
        if (this.S) {
            throw new IOException("closed");
        }
        this.O.flush();
    }

    public final void g(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = U;
        if (logger.isLoggable(level)) {
            logger.fine(AbstractC1115Ks0.a(false, i, i2, i3, i4));
        }
        if (i2 > this.R) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.R + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw new IllegalArgumentException(AbstractC6494o8.j("reserved bit set: ", i).toString());
        }
        byte[] bArr = AbstractC5471kJ2.a;
        InterfaceC2365Wt interfaceC2365Wt = this.O;
        interfaceC2365Wt.J((i2 >>> 16) & 255);
        interfaceC2365Wt.J((i2 >>> 8) & 255);
        interfaceC2365Wt.J(i2 & 255);
        interfaceC2365Wt.J(i3 & 255);
        interfaceC2365Wt.J(i4 & 255);
        interfaceC2365Wt.x(i & Reader.READ_DONE);
    }

    public final synchronized void m(byte[] bArr, int i, int i2) {
        try {
            if (this.S) {
                throw new IOException("closed");
            }
            if (AbstractC0094Ax.C(i2) == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
            g(0, bArr.length + 8, 7, 0);
            this.O.x(i);
            this.O.x(AbstractC0094Ax.C(i2));
            if (!(bArr.length == 0)) {
                this.O.M(bArr);
            }
            this.O.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void w(int i, int i2, boolean z) {
        if (this.S) {
            throw new IOException("closed");
        }
        g(0, 8, 6, z ? 1 : 0);
        this.O.x(i);
        this.O.x(i2);
        this.O.flush();
    }

    public final synchronized void y(int i, int i2) {
        if (this.S) {
            throw new IOException("closed");
        }
        if (AbstractC0094Ax.C(i2) == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        g(i, 4, 3, 0);
        this.O.x(AbstractC0094Ax.C(i2));
        this.O.flush();
    }
}
