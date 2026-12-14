package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OP0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ C3971ei0 U;
    public final /* synthetic */ FW1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OP0(C5730lH1 c5730lH1, C3971ei0 c3971ei0, FW1 fw1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5730lH1;
        this.U = c3971ei0;
        this.V = fw1;
        this.W = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((OP0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new OP0(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3971ei0 c3971ei0 = this.U;
            XI1 xi1 = new XI1(c3971ei0.a, c3971ei0.b);
            FW1 fw1 = this.V;
            String str = fw1.b;
            this.S = 1;
            obj = this.T.I(xi1, str, fw1.a, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        SF1 sf1 = (SF1) obj;
        if (sf1 instanceof OF1) {
            List list = IP0.a;
            OF1 of1 = (OF1) sf1;
            z = IP0.a(of1.a, of1.b, of1.c) == 8;
        }
        if (!(sf1 instanceof QF1) && !z) {
            this.W.setValue(sf1);
        }
        return UG2.a;
    }
}
