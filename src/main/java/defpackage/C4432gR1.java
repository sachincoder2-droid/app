package defpackage;

import org.json.JSONException;

/* JADX INFO: renamed from: gR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4432gR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4432gR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = nr1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws JSONException {
        C4432gR1 c4432gR1 = (C4432gR1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4432gR1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4432gR1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        NR1.K(this.S, false, 7);
        return UG2.a;
    }
}
