package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: tr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8025tr0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9633zr0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8025tr0(C9633zr0 c9633zr0, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9633zr0;
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8025tr0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8025tr0(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        JSONObject jSONObjectPut = new JSONObject().put("old", this.U).put("new", this.V);
        C0432Ed1 c0432Ed1 = C9633zr0.d;
        C5062in c5062inC = this.S.c(this.T, "/password", "", jSONObjectPut);
        LQ1 lq1 = AbstractC2950au0.a;
        return AbstractC2950au0.a(c5062inC != null ? (JSONObject) c5062inC.b : null);
    }
}
