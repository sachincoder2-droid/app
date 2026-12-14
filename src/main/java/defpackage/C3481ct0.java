package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: ct0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3481ct0 implements InterfaceC6656oj2 {
    public final long O;
    public boolean P;
    public final C0702Gt Q = new C0702Gt();
    public final C0702Gt R = new C0702Gt();
    public boolean S;
    public final /* synthetic */ C4016et0 T;

    public C3481ct0(C4016et0 c4016et0, long j, boolean z) {
        this.T = c4016et0;
        this.O = j;
        this.P = z;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0084 A[LOOP:0: B:4:0x000a->B:45:0x0084, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0087 A[SYNTHETIC] */
    @Override // defpackage.InterfaceC6656oj2
    public final long X(C0702Gt c0702Gt, long j) throws Throwable {
        int i;
        Throwable c4262fn2;
        boolean z;
        long jX;
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException(AbstractC6079mb1.d(j, "byteCount < 0: ").toString());
        }
        while (true) {
            C4016et0 c4016et0 = this.T;
            synchronized (c4016et0) {
                c4016et0.k.i();
                try {
                    synchronized (c4016et0) {
                        i = c4016et0.m;
                    }
                    if (z) {
                        if (jX != -1) {
                            return jX;
                        }
                        if (c4262fn2 == null) {
                            return -1L;
                        }
                        throw c4262fn2;
                    }
                    j2 = 0;
                } catch (Throwable th) {
                    c4016et0.k.m();
                    throw th;
                }
            }
            if (i == 0 || this.P) {
                c4262fn2 = null;
            } else {
                c4262fn2 = c4016et0.n;
                if (c4262fn2 == null) {
                    synchronized (c4016et0) {
                        c4262fn2 = new C4262fn2(c4016et0.m);
                    }
                }
            }
            if (this.S) {
                throw new IOException("stream closed");
            }
            C0702Gt c0702Gt2 = this.R;
            long j3 = c0702Gt2.P;
            z = false;
            if (j3 > j2) {
                jX = c0702Gt2.X(c0702Gt, Math.min(j, j3));
                long j4 = c4016et0.c + jX;
                c4016et0.c = j4;
                long j5 = j4 - c4016et0.d;
                if (c4262fn2 == null && j5 >= c4016et0.b.f0.a() / 2) {
                    c4016et0.b.H(c4016et0.a, j5);
                    c4016et0.d = c4016et0.c;
                }
            } else {
                if (!this.P && c4262fn2 == null) {
                    c4016et0.j();
                    z = true;
                }
                jX = -1;
            }
            c4016et0.k.m();
            if (z) {
                if (jX != -1) {
                    return jX;
                }
                if (c4262fn2 == null) {
                    return -1L;
                }
                throw c4262fn2;
            }
            j2 = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        C4016et0 c4016et0 = this.T;
        synchronized (c4016et0) {
            this.S = true;
            C0702Gt c0702Gt = this.R;
            j = c0702Gt.P;
            c0702Gt.c();
            c4016et0.notifyAll();
        }
        if (j > 0) {
            byte[] bArr = AbstractC5471kJ2.a;
            this.T.b.y(j);
        }
        this.T.a();
    }

    @Override // defpackage.InterfaceC6656oj2
    public final PB2 f() {
        return this.T.k;
    }
}
