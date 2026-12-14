package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class Q21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q21(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        Q21 q21 = (Q21) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        q21.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        Q21 q21 = new Q21(this.T, interfaceC4174fU);
        q21.S = obj;
        return q21;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C3626dQ2.a.e(this.T);
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
