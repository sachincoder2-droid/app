package defpackage;

/* JADX INFO: renamed from: hN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4683hN0 implements InterfaceC5485kN0, WU {
    public final C6825pN0 O;
    public final PU P;

    public C4683hN0(C6825pN0 c6825pN0, PU pu) {
        this.O = c6825pN0;
        this.P = pu;
        if (c6825pN0.d == EnumC3344cN0.O) {
            AbstractC7981tg3.e(pu, null);
        }
    }

    @Override // defpackage.WU
    public final PU i() {
        return this.P;
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        C6825pN0 c6825pN0 = this.O;
        if (c6825pN0.d.compareTo(EnumC3344cN0.O) <= 0) {
            c6825pN0.f(this);
            AbstractC7981tg3.e(this.P, null);
        }
    }
}
