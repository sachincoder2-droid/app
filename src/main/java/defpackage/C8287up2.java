package defpackage;

import android.util.Size;

/* JADX INFO: renamed from: up2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8287up2 extends SX {
    public final C4031ex n;
    public C3229bx o;
    public SX p;

    public C8287up2(Size size, int i) {
        super(size, i);
        this.n = Kf3.i(new C8019tp2(this, 0));
    }

    @Override // defpackage.SX
    public final InterfaceFutureC7364rO0 e() {
        return this.n;
    }

    public final boolean f(SX sx, Runnable runnable) {
        boolean z;
        AbstractC3672db3.d();
        sx.getClass();
        SX sx2 = this.p;
        if (sx2 == sx) {
            return false;
        }
        Re3.f("A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider", sx2 == null);
        Re3.b("The provider's size must match the parent", this.h.equals(sx.h));
        Re3.b("The provider's format must match the parent", this.i == sx.i);
        synchronized (this.a) {
            z = this.c;
        }
        Re3.f("The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.", !z);
        this.p = sx;
        Z03.i(true, sx.c(), this.o, AbstractC3162bg3.b());
        sx.d();
        Z03.h(this.e).a(new QX(sx, 2), AbstractC3162bg3.b());
        Z03.h(sx.g).a(runnable, AbstractC3162bg3.g());
        return true;
    }
}
