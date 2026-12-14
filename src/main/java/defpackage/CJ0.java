package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CJ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ DJ0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJ0(DJ0 dj0, int i, int i2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = dj0;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        CJ0 cj0 = (CJ0) r((InterfaceC4174fU) obj2, (T02) obj);
        UG2 ug2 = UG2.a;
        cj0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new CJ0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        DJ0 dj0 = this.S;
        C8148uJ0 c8148uJ0 = dj0.b;
        int iH = c8148uJ0.b.h();
        int i = this.U;
        int i2 = this.T;
        if (iH != i2 || c8148uJ0.c.h() != i) {
            dj0.k.e();
        }
        c8148uJ0.c(i2, i);
        c8148uJ0.e = null;
        HI0 hi0 = dj0.h;
        if (hi0 != null) {
            hi0.k();
        }
        return UG2.a;
    }
}
