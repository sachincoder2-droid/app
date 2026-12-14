package defpackage;

/* JADX INFO: renamed from: jK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5205jK0 extends AbstractC2902ai1 implements InterfaceC5941m42 {
    public InterfaceC0035Ai0 b0;
    public InterfaceC3867eK0 c0;
    public EnumC1855Rv1 d0;
    public boolean e0;
    public boolean f0;
    public K02 g0;
    public final C4671hK0 h0 = new C4671hK0(this, 0);
    public C4671hK0 i0;

    public C5205jK0(ZE0 ze0, InterfaceC3867eK0 interfaceC3867eK0, EnumC1855Rv1 enumC1855Rv1, boolean z, boolean z2) {
        this.b0 = ze0;
        this.c0 = interfaceC3867eK0;
        this.d0 = enumC1855Rv1;
        this.e0 = z;
        this.f0 = z2;
        Q0();
    }

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.InterfaceC5941m42
    public final void P(C5137j42 c5137j42) {
        AbstractC8084u42.h(c5137j42);
        c5137j42.f(C7548s42.E, this.h0);
        if (this.d0 == EnumC1855Rv1.O) {
            K02 k02 = this.g0;
            if (k02 == null) {
                k02 = null;
            }
            C8352v42 c8352v42 = C7548s42.p;
            InterfaceC2777aF0 interfaceC2777aF0 = AbstractC8084u42.a[11];
            c8352v42.a(c5137j42, k02);
        } else {
            K02 k03 = this.g0;
            if (k03 == null) {
                k03 = null;
            }
            C8352v42 c8352v43 = C7548s42.o;
            InterfaceC2777aF0 interfaceC2777aF1 = AbstractC8084u42.a[10];
            c8352v43.a(c5137j42, k03);
        }
        C4671hK0 c4671hK0 = this.i0;
        if (c4671hK0 != null) {
            c5137j42.f(AbstractC4871i42.f, new I0(null, c4671hK0));
        }
        c5137j42.f(AbstractC4871i42.A, new I0(null, new D7(13, new C4403gK0(this, 0))));
        C6284nM c6284nMC = this.c0.c();
        C8352v42 c8352v44 = C7548s42.f;
        InterfaceC2777aF0 interfaceC2777aF2 = AbstractC8084u42.a[20];
        c8352v44.a(c5137j42, c6284nMC);
    }

    public final void Q0() {
        this.g0 = new K02(new C4403gK0(this, 1), new C4403gK0(this, 2), this.f0);
        this.i0 = this.e0 ? new C4671hK0(this, 1) : null;
    }
}
