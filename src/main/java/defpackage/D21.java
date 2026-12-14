package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class D21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ C7409rZ1 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D21(MayaForegroundService mayaForegroundService, C7409rZ1 c7409rZ1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = c7409rZ1;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((D21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new D21(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return MayaForegroundService.N(this.S).h(this.T.a, new BY0(this.U, 4));
    }
}
