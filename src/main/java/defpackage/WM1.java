package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WM1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ BU0 S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WM1(BU0 bu0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = bu0;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        WM1 wm1 = (WM1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        wm1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WM1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        if (!((Boolean) this.T.getValue()).booleanValue()) {
            this.S.f("android.permission.CAMERA");
        }
        return UG2.a;
    }
}
