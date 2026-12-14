package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WF extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public OJ1 T;
    public int U;
    public final /* synthetic */ OJ1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WF(OJ1 oj1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = oj1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((WF) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WF(this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C0772Hk1 c0772Hk1;
        OJ1 oj1;
        XU xu = XU.O;
        int i = this.U;
        if (i == 0) {
            Gg3.i(obj);
            c0772Hk1 = XF.d;
            this.S = c0772Hk1;
            OJ1 oj2 = this.V;
            this.T = oj2;
            this.U = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            oj1 = oj2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oj1 = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            List list = MI.a;
            return new Integer(MI.e(oj1, (C0340Dg1) XF.h.getValue()));
        } finally {
            c0772Hk1.f(null);
        }
    }
}
