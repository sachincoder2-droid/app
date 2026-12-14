package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class TN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ C1199Ln0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TN2(Context context, C1199Ln0 c1199Ln0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = c1199Ln0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        TN2 tn2 = (TN2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        tn2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new TN2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2238Vn0.a.i(this.S, this.T.a);
        return UG2.a;
    }
}
