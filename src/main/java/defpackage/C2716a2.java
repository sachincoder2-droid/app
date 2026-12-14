package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2716a2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5124j2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2716a2(C5124j2 c5124j2, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5124j2;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2716a2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2716a2(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5124j2 c5124j2 = this.S;
        String strA = C5124j2.a(c5124j2);
        if (strA == null) {
            return EnumC3086bP1.U;
        }
        C5911ly1 c5911ly1L = c5124j2.l("/auth/login", null, c5124j2.e(), new JSONObject().put("email", AbstractC5868ln2.s0(this.T).toString()).put("password", this.U));
        int iIntValue = ((Number) c5911ly1L.O).intValue();
        JSONObject jSONObject = (JSONObject) c5911ly1L.P;
        if (jSONObject == null) {
            return C5124j2.b(c5124j2, iIntValue, false);
        }
        String strC = Jf3.c(jSONObject.optString("access"));
        if (strC == null) {
            return EnumC3086bP1.S;
        }
        return strA.equals(strC) ? EnumC3086bP1.O : EnumC3086bP1.P;
    }
}
