package defpackage;

import org.json.JSONException;

/* JADX INFO: renamed from: nR1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6306nR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ NR1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6306nR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = nr1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6306nR1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6306nR1(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        Jf3 jf3 = this.S.B;
        C0922Iw c0922Iw = jf3 instanceof C0922Iw ? (C0922Iw) jf3 : null;
        UG2 ug2 = UG2.a;
        if (c0922Iw != null && c0922Iw.d.b()) {
            this.S.M(c0922Iw.d.a, c0922Iw.a);
        }
        return ug2;
    }
}
