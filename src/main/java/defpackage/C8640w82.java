package defpackage;

/* JADX INFO: renamed from: w82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8640w82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ S72 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8640w82(S72 s72, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = s72;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.X = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8640w82 c8640w82 = (C8640w82) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8640w82.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8640w82(this.S, this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        S72 s72 = this.S;
        String strD = s72.D("maps_api_key");
        if (strD == null) {
            strD = "";
        }
        this.T.setValue(strD);
        String strD2 = s72.D("tavily_api_key");
        String string = strD2 != null ? AbstractC5868ln2.s0(strD2).toString() : null;
        if (string == null) {
            string = "";
        }
        this.U.setValue(string);
        String strD3 = s72.D("brave_api_key");
        String string2 = strD3 != null ? AbstractC5868ln2.s0(strD3).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        this.V.setValue(string2);
        String strD4 = s72.D("serpapi_api_key");
        String string3 = strD4 != null ? AbstractC5868ln2.s0(strD4).toString() : null;
        this.W.setValue(string3 != null ? string3 : "");
        this.X.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
