package defpackage;

import org.json.JSONException;

/* JADX INFO: renamed from: uR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8181uR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8181uR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = nr1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8181uR1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8181uR1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        boolean z = this.S.v;
        UG2 ug2 = UG2.a;
        if (!z) {
            return ug2;
        }
        this.S.O();
        NR1.K(this.S, false, 7);
        return ug2;
    }
}
