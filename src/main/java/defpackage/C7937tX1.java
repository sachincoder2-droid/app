package defpackage;

import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: tX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7937tX1 implements InterfaceC1654Px0 {
    public final InterfaceC1654Px0 R;
    public final Surface S;
    public InterfaceC5304jh0 T;
    public final Object O = new Object();
    public int P = 0;
    public boolean Q = false;
    public final C7777sw0 U = new C7777sw0(this, 1);

    public C7937tX1(InterfaceC1654Px0 interfaceC1654Px0) {
        this.R = interfaceC1654Px0;
        this.S = interfaceC1654Px0.c();
    }

    @Override // defpackage.InterfaceC1654Px0
    public final int a() {
        int iA;
        synchronized (this.O) {
            iA = this.R.a();
        }
        return iA;
    }

    @Override // defpackage.InterfaceC1654Px0
    public final int b() {
        int iB;
        synchronized (this.O) {
            iB = this.R.b();
        }
        return iB;
    }

    @Override // defpackage.InterfaceC1654Px0
    public final Surface c() {
        Surface surfaceC;
        synchronized (this.O) {
            surfaceC = this.R.c();
        }
        return surfaceC;
    }

    @Override // defpackage.InterfaceC1654Px0
    public final void close() {
        synchronized (this.O) {
            try {
                Surface surface = this.S;
                if (surface != null) {
                    surface.release();
                }
                this.R.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.O) {
            try {
                this.Q = true;
                this.R.l();
                if (this.P == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC1654Px0
    public final InterfaceC1446Nx0 h() {
        C8045tw0 c8045tw0;
        synchronized (this.O) {
            InterfaceC1446Nx0 interfaceC1446Nx0H = this.R.h();
            if (interfaceC1446Nx0H != null) {
                this.P++;
                c8045tw0 = new C8045tw0(interfaceC1446Nx0H);
                c8045tw0.c(this.U);
            } else {
                c8045tw0 = null;
            }
        }
        return c8045tw0;
    }

    @Override // defpackage.InterfaceC1654Px0
    public final int k() {
        int iK;
        synchronized (this.O) {
            iK = this.R.k();
        }
        return iK;
    }

    @Override // defpackage.InterfaceC1654Px0
    public final void l() {
        synchronized (this.O) {
            this.R.l();
        }
    }

    @Override // defpackage.InterfaceC1654Px0
    public final void n(InterfaceC1550Ox0 interfaceC1550Ox0, Executor executor) {
        synchronized (this.O) {
            this.R.n(new C1445Nx(10, this, interfaceC1550Ox0), executor);
        }
    }

    @Override // defpackage.InterfaceC1654Px0
    public final int q() {
        int iQ;
        synchronized (this.O) {
            iQ = this.R.q();
        }
        return iQ;
    }

    @Override // defpackage.InterfaceC1654Px0
    public final InterfaceC1446Nx0 r() {
        C8045tw0 c8045tw0;
        synchronized (this.O) {
            InterfaceC1446Nx0 interfaceC1446Nx0R = this.R.r();
            if (interfaceC1446Nx0R != null) {
                this.P++;
                c8045tw0 = new C8045tw0(interfaceC1446Nx0R);
                c8045tw0.c(this.U);
            } else {
                c8045tw0 = null;
            }
        }
        return c8045tw0;
    }
}
