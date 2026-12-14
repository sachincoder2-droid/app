package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PF extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ OJ1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PF(OJ1 oj1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = oj1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((PF) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new PF(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = O60.k;
        return Rg3.r(this.S, F63.e(1400), (C0340Dg1) XF.g.getValue(), XF.i);
    }
}
