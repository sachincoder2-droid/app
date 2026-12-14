package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class H11 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ C0686Gp V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H11(MayaForegroundService mayaForegroundService, C0686Gp c0686Gp, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
        this.V = c0686Gp;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((H11) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        H11 h11 = new H11(this.U, this.V, interfaceC4174fU);
        h11.T = obj;
        return h11;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                S72 s72D = S72.g.d(this.U.getApplicationContext());
                this.S = 1;
                obj = AbstractC7301r83.d(s72D.f, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (C4205fb1) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C4205fb1 c4205fb1 = (C4205fb1) nu1;
        UG2 ug2 = UG2.a;
        if (c4205fb1 == null) {
            return ug2;
        }
        MayaForegroundService mayaForegroundService = this.U;
        mayaForegroundService.H0 = false;
        this.V.getClass();
        mayaForegroundService.J0 = ((long) 0) * 60000;
        return ug2;
    }
}
