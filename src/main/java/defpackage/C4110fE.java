package defpackage;

import java.util.List;

/* JADX INFO: renamed from: fE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4110fE extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ List T;
    public final /* synthetic */ C9224yK0 U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4110fE(List list, C9224yK0 c9224yK0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = list;
        this.U = c9224yK0;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4110fE) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4110fE(this.T, this.U, (InterfaceC6123mk1) this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            int size = this.T.size() + ((((Boolean) ((InterfaceC6123mk1) this.V).getValue()).booleanValue() && ((C5244jU) this.W.getValue()) == null) ? 1 : 0);
            if (size > 0) {
                this.S = 1;
                if (C9224yK0.f(this.U, size - 1, this) == xu) {
                    return xu;
                }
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
