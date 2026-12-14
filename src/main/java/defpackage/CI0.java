package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CI0 extends HR0 {
    public final /* synthetic */ DI0 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CI0(DI0 di0) {
        super(di0);
        this.f0 = di0;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int X(int i) {
        DI0 di0 = this.f0;
        return di0.z0.c(this, di0.b0.X0(), i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int Z(int i) {
        DI0 di0 = this.f0;
        return di0.z0.b(this, di0.b0.X0(), i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int a0(int i) {
        DI0 di0 = this.f0;
        return di0.z0.g(this, di0.b0.X0(), i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final AbstractC4380gE1 b(long j) {
        s0(j);
        new C5772lS(j);
        DI0 di0 = this.f0;
        di0.getClass();
        HR0.N0(this, di0.z0.h(this, di0.b0.X0(), j));
        return this;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int e(int i) {
        DI0 di0 = this.f0;
        return di0.z0.i(this, di0.b0.X0(), i);
    }

    @Override // defpackage.FR0
    public final int t0(C4012es0 c4012es0) {
        int iD = Tg3.d(this, c4012es0);
        this.e0.put(c4012es0, Integer.valueOf(iD));
        return iD;
    }
}
