package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class T41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T41(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        T41 t41 = (T41) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        t41.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        T41 t41 = new T41(this.T, interfaceC4174fU);
        t41.S = obj;
        return t41;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        MayaForegroundService mayaForegroundService = this.T;
        try {
            GD0 gd0 = MayaForegroundService.T5;
            ((C9169y70) mayaForegroundService.a1.getValue()).b();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
