package defpackage;

/* JADX INFO: renamed from: fK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4135fK0 implements InterfaceC3867eK0 {
    public final /* synthetic */ C9224yK0 a;
    public final /* synthetic */ boolean b;

    public C4135fK0(C9224yK0 c9224yK0, boolean z) {
        this.a = c9224yK0;
        this.b = z;
    }

    @Override // defpackage.InterfaceC3867eK0
    public final int a() {
        long jA;
        C9224yK0 c9224yK0 = this.a;
        if (c9224yK0.h().n == EnumC1855Rv1.O) {
            InterfaceC2877ad1 interfaceC2877ad1 = c9224yK0.h().q;
            jA = Mf3.a(interfaceC2877ad1.b(), interfaceC2877ad1.a()) & 4294967295L;
        } else {
            InterfaceC2877ad1 interfaceC2877ad2 = c9224yK0.h().q;
            jA = Mf3.a(interfaceC2877ad2.b(), interfaceC2877ad2.a()) >> 32;
        }
        return (int) jA;
    }

    @Override // defpackage.InterfaceC3867eK0
    public final float b() {
        C9224yK0 c9224yK0 = this.a;
        return (c9224yK0.d.b.h() * 500) + c9224yK0.d.c.h();
    }

    @Override // defpackage.InterfaceC3867eK0
    public final C6284nM c() {
        return this.b ? new C6284nM(-1, 1) : new C6284nM(1, -1);
    }

    @Override // defpackage.InterfaceC3867eK0
    public final int d() {
        C9224yK0 c9224yK0 = this.a;
        return (-c9224yK0.h().k) + c9224yK0.h().o;
    }

    @Override // defpackage.InterfaceC3867eK0
    public final Object e(int i, InterfaceC4174fU interfaceC4174fU) {
        YJ1 yj1 = C9224yK0.x;
        Object objJ = this.a.j(i, 0, interfaceC4174fU);
        return objJ == XU.O ? objJ : UG2.a;
    }

    @Override // defpackage.InterfaceC3867eK0
    public final float f() {
        C9224yK0 c9224yK0 = this.a;
        int iH = c9224yK0.d.b.h();
        int iH2 = c9224yK0.d.c.h();
        return c9224yK0.d() ? (iH * 500) + iH2 + 100 : (iH * 500) + iH2;
    }
}
