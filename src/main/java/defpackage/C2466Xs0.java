package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Xs0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2466Xs0 implements Closeable {
    public static final E52 p0;
    public final AbstractC1322Ms0 P;
    public final String R;
    public int S;
    public int T;
    public boolean U;
    public final C2688Zv2 V;
    public final C2584Yv2 W;
    public final C2584Yv2 X;
    public final C2584Yv2 Y;
    public final Rg3 Z;
    public long a0;
    public long b0;
    public long c0;
    public long d0;
    public long e0;
    public final E52 f0;
    public E52 g0;
    public long h0;
    public long i0;
    public long j0;
    public long k0;
    public final Socket l0;
    public final C4284ft0 m0;
    public final C1738Qs0 n0;
    public final LinkedHashSet o0;
    public final boolean O = true;
    public final LinkedHashMap Q = new LinkedHashMap();

    static {
        E52 e52 = new E52();
        e52.b(7, 65535);
        e52.b(5, 16384);
        p0 = e52;
    }

    public C2466Xs0(C4523gm c4523gm) {
        this.P = (AbstractC1322Ms0) c4523gm.U;
        String str = (String) c4523gm.O;
        str = str == null ? null : str;
        this.R = str;
        this.T = 3;
        C2688Zv2 c2688Zv2 = (C2688Zv2) c4523gm.Q;
        this.V = c2688Zv2;
        C2584Yv2 c2584Yv2F = c2688Zv2.f();
        this.W = c2584Yv2F;
        this.X = c2688Zv2.f();
        this.Y = c2688Zv2.f();
        this.Z = Rg3.a0;
        E52 e52 = new E52();
        e52.b(7, 16777216);
        this.f0 = e52;
        E52 e53 = p0;
        this.g0 = e53;
        this.k0 = e53.a();
        Socket socket = (Socket) c4523gm.R;
        this.l0 = socket == null ? null : socket;
        InterfaceC2365Wt interfaceC2365Wt = (InterfaceC2365Wt) c4523gm.T;
        this.m0 = new C4284ft0(interfaceC2365Wt == null ? null : interfaceC2365Wt, true);
        InterfaceC2469Xt interfaceC2469Xt = (InterfaceC2469Xt) c4523gm.S;
        this.n0 = new C1738Qs0(this, new C2946at0(interfaceC2469Xt != null ? interfaceC2469Xt : null, true));
        this.o0 = new LinkedHashSet();
        int i = c4523gm.P;
        if (i != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            c2584Yv2F.c(new C2258Vs0(AbstractC3708dj.j(str, " ping"), this, nanos, 0), nanos);
        }
    }

    public final void C(int i, boolean z, C0702Gt c0702Gt, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.m0.d(z, i, c0702Gt, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.j0;
                            j3 = this.k0;
                            if (j2 >= j3) {
                                if (!this.Q.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.m0.R);
                j4 = iMin;
                this.j0 += j4;
            }
            j -= j4;
            this.m0.d(z && j == 0, i, c0702Gt, iMin);
        }
    }

    public final void F(int i, int i2) {
        this.W.c(new C1530Os0(this.R + '[' + i + "] writeSynReset", this, i, i2, 1), 0L);
    }

    public final void H(int i, long j) {
        this.W.c(new C2362Ws0(this.R + '[' + i + "] windowUpdate", this, i, j), 0L);
    }

    public final void c(int i, int i2, IOException iOException) {
        int i3;
        Object[] array;
        byte[] bArr = AbstractC5471kJ2.a;
        try {
            w(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.Q.isEmpty()) {
                array = this.Q.values().toArray(new C4016et0[0]);
                this.Q.clear();
            } else {
                array = null;
            }
        }
        C4016et0[] c4016et0Arr = (C4016et0[]) array;
        if (c4016et0Arr != null) {
            for (C4016et0 c4016et0 : c4016et0Arr) {
                try {
                    c4016et0.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.m0.close();
        } catch (IOException unused3) {
        }
        try {
            this.l0.close();
        } catch (IOException unused4) {
        }
        this.W.e();
        this.X.e();
        this.Y.e();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c(1, 9, null);
    }

    public final void d(IOException iOException) {
        c(2, 2, iOException);
    }

    public final void flush() {
        this.m0.flush();
    }

    public final synchronized C4016et0 g(int i) {
        return (C4016et0) this.Q.get(Integer.valueOf(i));
    }

    public final synchronized C4016et0 m(int i) {
        C4016et0 c4016et0;
        c4016et0 = (C4016et0) this.Q.remove(Integer.valueOf(i));
        notifyAll();
        return c4016et0;
    }

    public final void w(int i) {
        synchronized (this.m0) {
            synchronized (this) {
                if (this.U) {
                    return;
                }
                this.U = true;
                this.m0.m(AbstractC5471kJ2.a, this.S, i);
            }
        }
    }

    public final synchronized void y(long j) {
        long j2 = this.h0 + j;
        this.h0 = j2;
        long j3 = j2 - this.i0;
        if (j3 >= this.f0.a() / 2) {
            H(0, j3);
            this.i0 += j3;
        }
    }
}
