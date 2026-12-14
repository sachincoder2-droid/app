package defpackage;

import org.json.JSONException;

/* JADX INFO: renamed from: eL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3870eL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ML S;
    public final /* synthetic */ C3064bK T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3870eL(ML ml, C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ml;
        this.T = c3064bK;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws JSONException {
        C3870eL c3870eL = (C3870eL) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3870eL.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3870eL(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        this.S.e.r(C3064bK.a(this.T, null, null, null, System.currentTimeMillis(), null, null, null, null, null, null, 8127));
        return UG2.a;
    }
}
