package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0139Bi0 U;
    public final /* synthetic */ List V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SU0(InterfaceC0139Bi0 interfaceC0139Bi0, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0139Bi0;
        this.V = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((SU0) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        SU0 su0 = new SU0(this.U, this.V, interfaceC4174fU);
        su0.T = obj;
        return su0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            RU0 ru0 = new RU0(this.U, this.V, null);
            this.S = 1;
            if (c3738dq2.Q0(ru0, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
