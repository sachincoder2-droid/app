package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class P6 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((P6) r((InterfaceC4174fU) obj2, (JSONObject) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        P6 p6 = new P6(2, interfaceC4174fU);
        p6.S = obj;
        return p6;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        return (JSONObject) this.S;
    }
}
