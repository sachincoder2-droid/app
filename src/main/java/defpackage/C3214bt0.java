package defpackage;

/* JADX INFO: renamed from: bt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3214bt0 implements InterfaceC1564Pa2 {
    public final boolean O;
    public final C0702Gt P = new C0702Gt();
    public boolean Q;
    public final /* synthetic */ C4016et0 R;

    public C3214bt0(C4016et0 c4016et0, boolean z) {
        this.R = c4016et0;
        this.O = z;
    }

    public final void c(boolean z) {
        long jMin;
        boolean z2;
        C4016et0 c4016et0 = this.R;
        synchronized (c4016et0) {
            c4016et0.l.i();
            while (c4016et0.e >= c4016et0.f && !this.O && !this.Q) {
                try {
                    synchronized (c4016et0) {
                        int i = c4016et0.m;
                        if (i != 0) {
                            break;
                        } else {
                            c4016et0.j();
                        }
                    }
                } catch (Throwable th) {
                    c4016et0.l.m();
                    throw th;
                }
            }
            c4016et0.l.m();
            c4016et0.b();
            jMin = Math.min(c4016et0.f - c4016et0.e, this.P.P);
            c4016et0.e += jMin;
            z2 = z && jMin == this.P.P;
        }
        this.R.l.i();
        try {
            C4016et0 c4016et1 = this.R;
            c4016et1.b.C(c4016et1.a, z2, this.P, jMin);
        } finally {
            this.R.l.m();
        }
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        C4016et0 c4016et0 = this.R;
        byte[] bArr = AbstractC5471kJ2.a;
        synchronized (c4016et0) {
            if (this.Q) {
                return;
            }
            synchronized (c4016et0) {
                z = c4016et0.m == 0;
            }
            C4016et0 c4016et1 = this.R;
            if (!c4016et1.j.O) {
                if (this.P.P > 0) {
                    while (this.P.P > 0) {
                        c(true);
                    }
                } else if (z) {
                    c4016et1.b.C(c4016et1.a, true, null, 0L);
                }
            }
            synchronized (this.R) {
                this.Q = true;
            }
            this.R.b.flush();
            this.R.a();
        }
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final PB2 f() {
        return this.R.l;
    }

    @Override // defpackage.InterfaceC1564Pa2, java.io.Flushable
    public final void flush() {
        C4016et0 c4016et0 = this.R;
        byte[] bArr = AbstractC5471kJ2.a;
        synchronized (c4016et0) {
            c4016et0.b();
        }
        while (this.P.P > 0) {
            c(false);
            this.R.b.flush();
        }
    }

    @Override // defpackage.InterfaceC1564Pa2
    public final void j(C0702Gt c0702Gt, long j) {
        byte[] bArr = AbstractC5471kJ2.a;
        C0702Gt c0702Gt2 = this.P;
        c0702Gt2.j(c0702Gt, j);
        while (c0702Gt2.P >= 16384) {
            c(false);
        }
    }
}
