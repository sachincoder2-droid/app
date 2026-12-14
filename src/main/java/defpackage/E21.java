package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class E21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ C7409rZ1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E21(MayaForegroundService mayaForegroundService, C7409rZ1 c7409rZ1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = c7409rZ1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((E21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new E21(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return MayaForegroundService.N(this.S).c(this.T.a);
    }
}
