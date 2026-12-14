package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class F61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3937eb1 U;
    public final /* synthetic */ MayaForegroundService V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F61(InterfaceC4174fU interfaceC4174fU, C3937eb1 c3937eb1, MayaForegroundService mayaForegroundService) {
        super(2, interfaceC4174fU);
        this.U = c3937eb1;
        this.V = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((F61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        F61 f61 = new F61(interfaceC4174fU, this.U, this.V);
        f61.T = obj;
        return f61;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                S72 s72D = S72.g.d(this.V.getApplicationContext());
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
            ((C4205fb1) obj).getClass();
            nu1 = new Float(1.0f);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object f = new Float(1.0f);
        if (nu1 instanceof NU1) {
            nu1 = f;
        }
        this.U.C0(((Number) nu1).floatValue());
        return UG2.a;
    }
}
