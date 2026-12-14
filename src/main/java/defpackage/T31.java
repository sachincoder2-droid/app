package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class T31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ C3937eb1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C7198ql0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T31(MayaForegroundService mayaForegroundService, C3937eb1 c3937eb1, String str, C7198ql0 c7198ql0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = c3937eb1;
        this.U = str;
        this.V = c7198ql0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        T31 t31 = (T31) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        t31.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new T31(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        long j = this.V.b;
        MayaForegroundService mayaForegroundService = this.S;
        C2020Tk2 c2020Tk2 = mayaForegroundService.R3;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        mayaForegroundService.R3 = AbstractC5030if3.f(mayaForegroundService.O, null, 0, new R61(mayaForegroundService, this.T, this.U, mayaForegroundService.getApplicationContext(), j, null), 3);
        return UG2.a;
    }
}
