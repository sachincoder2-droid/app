package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: uw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8313uw0 extends AbstractC6974pw0 {
    public final Executor h0;
    public final Object i0 = new Object();
    public InterfaceC1446Nx0 j0;
    public C8045tw0 k0;

    public C8313uw0(Executor executor) {
        this.h0 = executor;
    }

    @Override // defpackage.AbstractC6974pw0
    public final InterfaceC1446Nx0 a(InterfaceC1654Px0 interfaceC1654Px0) {
        return interfaceC1654Px0.h();
    }

    @Override // defpackage.AbstractC6974pw0
    public final void c() {
        synchronized (this.i0) {
            try {
                InterfaceC1446Nx0 interfaceC1446Nx0 = this.j0;
                if (interfaceC1446Nx0 != null) {
                    interfaceC1446Nx0.close();
                    this.j0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.AbstractC6974pw0
    public final void f(InterfaceC1446Nx0 interfaceC1446Nx0) {
        synchronized (this.i0) {
            try {
                if (!this.g0) {
                    interfaceC1446Nx0.close();
                    return;
                }
                if (this.k0 == null) {
                    C8045tw0 c8045tw0 = new C8045tw0(interfaceC1446Nx0, this);
                    this.k0 = c8045tw0;
                    Z03.a(b(c8045tw0), new C6666om0(c8045tw0, 24), AbstractC3162bg3.b());
                } else {
                    if (interfaceC1446Nx0.p().d() <= this.k0.P.p().d()) {
                        interfaceC1446Nx0.close();
                    } else {
                        InterfaceC1446Nx0 interfaceC1446Nx1 = this.j0;
                        if (interfaceC1446Nx1 != null) {
                            interfaceC1446Nx1.close();
                        }
                        this.j0 = interfaceC1446Nx0;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
