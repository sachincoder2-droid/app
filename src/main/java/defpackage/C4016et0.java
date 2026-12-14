package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: et0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4016et0 {
    public final int a;
    public final C2466Xs0 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final C3481ct0 i;
    public final C3214bt0 j;
    public final C3748dt0 k;
    public final C3748dt0 l;
    public int m;
    public IOException n;

    public C4016et0(int i, C2466Xs0 c2466Xs0, boolean z, boolean z2, C2558Yp0 c2558Yp0) {
        this.a = i;
        this.b = c2466Xs0;
        this.f = c2466Xs0.g0.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new C3481ct0(this, c2466Xs0.f0.a(), z2);
        this.j = new C3214bt0(this, z);
        this.k = new C3748dt0(this);
        this.l = new C3748dt0(this);
        if (c2558Yp0 == null) {
            if (!g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            if (!(!g())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            arrayDeque.add(c2558Yp0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001b  */
    public final void a() {
        boolean z;
        boolean zH;
        byte[] bArr = AbstractC5471kJ2.a;
        synchronized (this) {
            try {
                C3481ct0 c3481ct0 = this.i;
                if (c3481ct0.P || !c3481ct0.S) {
                    z = false;
                } else {
                    C3214bt0 c3214bt0 = this.j;
                    if (c3214bt0.O || c3214bt0.Q) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zH = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(9, null);
        } else {
            if (zH) {
                return;
            }
            this.b.m(this.a);
        }
    }

    public final void b() throws IOException {
        C3214bt0 c3214bt0 = this.j;
        if (c3214bt0.Q) {
            throw new IOException("stream closed");
        }
        if (c3214bt0.O) {
            throw new IOException("stream finished");
        }
        if (this.m != 0) {
            IOException iOException = this.n;
            if (iOException == null) {
                throw new C4262fn2(this.m);
            }
        }
    }

    public final void c(int i, IOException iOException) {
        if (d(i, iOException)) {
            this.b.m0.y(this.a, i);
        }
    }

    public final boolean d(int i, IOException iOException) {
        byte[] bArr = AbstractC5471kJ2.a;
        synchronized (this) {
            if (this.m != 0) {
                return false;
            }
            this.m = i;
            this.n = iOException;
            notifyAll();
            if (this.i.P && this.j.O) {
                return false;
            }
            this.b.m(this.a);
            return true;
        }
    }

    public final void e(int i) {
        if (d(i, null)) {
            this.b.F(this.a, i);
        }
    }

    public final C3214bt0 f() {
        synchronized (this) {
            if (!this.h && !g()) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
        }
        return this.j;
    }

    public final boolean g() {
        return this.b.O == ((this.a & 1) == 1);
    }

    public final synchronized boolean h() {
        if (this.m != 0) {
            return false;
        }
        C3481ct0 c3481ct0 = this.i;
        if (c3481ct0.P || c3481ct0.S) {
            C3214bt0 c3214bt0 = this.j;
            if ((c3214bt0.O || c3214bt0.Q) && this.h) {
                return false;
            }
        }
        return true;
    }

    public final void i(C2558Yp0 c2558Yp0, boolean z) {
        boolean zH;
        byte[] bArr = AbstractC5471kJ2.a;
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                } else {
                    this.h = true;
                    this.g.add(c2558Yp0);
                }
                if (z) {
                    this.i.P = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.b.m(this.a);
    }

    public final void j() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
