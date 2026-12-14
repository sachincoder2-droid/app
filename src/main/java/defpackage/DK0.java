package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DK0 implements InterfaceC3867eK0 {
    public final /* synthetic */ DJ0 a;

    public DK0(DJ0 dj0) {
        this.a = dj0;
    }

    @Override // defpackage.InterfaceC3867eK0
    public final int a() {
        long jA;
        DJ0 dj0 = this.a;
        if (dj0.g().k == EnumC1855Rv1.O) {
            InterfaceC2877ad1 interfaceC2877ad1 = dj0.g().n;
            jA = Mf3.a(interfaceC2877ad1.b(), interfaceC2877ad1.a()) & 4294967295L;
        } else {
            InterfaceC2877ad1 interfaceC2877ad2 = dj0.g().n;
            jA = Mf3.a(interfaceC2877ad2.b(), interfaceC2877ad2.a()) >> 32;
        }
        return (int) jA;
    }

    @Override // defpackage.InterfaceC3867eK0
    public final float b() {
        DJ0 dj0 = this.a;
        return (dj0.b.b.h() * 500) + dj0.b.c.h();
    }

    @Override // defpackage.InterfaceC3867eK0
    public final C6284nM c() {
        return new C6284nM(-1, -1);
    }

    @Override // defpackage.InterfaceC3867eK0
    public final int d() {
        DJ0 dj0 = this.a;
        return (-dj0.g().h) + dj0.g().l;
    }

    @Override // defpackage.InterfaceC3867eK0
    public final Object e(int i, InterfaceC4174fU interfaceC4174fU) {
        YJ1 yj1 = DJ0.t;
        DJ0 dj0 = this.a;
        dj0.getClass();
        Object objC = dj0.c(EnumC8802wk1.O, new CJ0(dj0, i, 0, null), interfaceC4174fU);
        XU xu = XU.O;
        UG2 ug2 = UG2.a;
        if (objC != xu) {
            objC = ug2;
        }
        return objC == xu ? objC : ug2;
    }

    @Override // defpackage.InterfaceC3867eK0
    public final float f() {
        DJ0 dj0 = this.a;
        int iH = dj0.b.b.h();
        int iH2 = dj0.b.c.h();
        return dj0.d() ? (iH * 500) + iH2 + 100 : (iH * 500) + iH2;
    }
}
