package defpackage;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class OK1 implements InterfaceC0064Ap1 {
    public final InterfaceC1449Ny a;
    public final C1807Rj1 b;
    public VK1 c;
    public final XK1 d;
    public C2010Ti0 e;
    public boolean f = false;

    public OK1(InterfaceC1449Ny interfaceC1449Ny, C1807Rj1 c1807Rj1, XK1 xk1) {
        this.a = interfaceC1449Ny;
        this.b = c1807Rj1;
        this.d = xk1;
        synchronized (this) {
            this.c = (VK1) c1807Rj1.c();
        }
    }

    @Override // defpackage.InterfaceC0064Ap1
    public final void a(Throwable th) {
        C2010Ti0 c2010Ti0 = this.e;
        if (c2010Ti0 != null) {
            c2010Ti0.cancel(false);
            this.e = null;
        }
        c(VK1.O);
    }

    @Override // defpackage.InterfaceC0064Ap1
    public final void b(Object obj) {
        EnumC1553Oy enumC1553Oy = (EnumC1553Oy) obj;
        EnumC1553Oy enumC1553Oy2 = EnumC1553Oy.CLOSING;
        VK1 vk1 = VK1.O;
        if (enumC1553Oy == enumC1553Oy2 || enumC1553Oy == EnumC1553Oy.CLOSED || enumC1553Oy == EnumC1553Oy.RELEASING || enumC1553Oy == EnumC1553Oy.RELEASED) {
            c(vk1);
            if (this.f) {
                this.f = false;
                C2010Ti0 c2010Ti0 = this.e;
                if (c2010Ti0 != null) {
                    c2010Ti0.cancel(false);
                    this.e = null;
                    return;
                }
                return;
            }
            return;
        }
        if ((enumC1553Oy == EnumC1553Oy.OPENING || enumC1553Oy == EnumC1553Oy.OPEN || enumC1553Oy == EnumC1553Oy.PENDING_OPEN) && !this.f) {
            c(vk1);
            ArrayList arrayList = new ArrayList();
            InterfaceC1449Ny interfaceC1449Ny = this.a;
            C2010Ti0 c2010Ti0B = C2010Ti0.b(Kf3.i(new C8379vA(this, interfaceC1449Ny, arrayList, 5)));
            O2 o2 = new O2(this, 23);
            ExecutorC3510d00 executorC3510d00B = AbstractC3162bg3.b();
            c2010Ti0B.getClass();
            RunnableC6784pD runnableC6784pDN = Z03.n(c2010Ti0B, o2, executorC3510d00B);
            NK1 nk1 = new NK1(this, 0);
            RunnableC6784pD runnableC6784pDN2 = Z03.n(runnableC6784pDN, new C6666om0(nk1, 21), AbstractC3162bg3.b());
            this.e = runnableC6784pDN2;
            Z03.a(runnableC6784pDN2, new C2231Vl1(this, arrayList, interfaceC1449Ny, 3, false), AbstractC3162bg3.b());
            this.f = true;
        }
    }

    public final void c(VK1 vk1) {
        synchronized (this) {
            try {
                if (this.c.equals(vk1)) {
                    return;
                }
                this.c = vk1;
                Objects.toString(vk1);
                this.b.i(vk1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
