package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2984b2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public EnumC3086bP1 S;
    public int T;
    public final /* synthetic */ C5124j2 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2984b2(C5124j2 c5124j2, InterfaceC4174fU interfaceC4174fU, String str, String str2, String str3) {
        super(2, interfaceC4174fU);
        this.U = c5124j2;
        this.V = str;
        this.W = str2;
        this.X = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2984b2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2984b2(this.U, interfaceC4174fU, this.V, this.W, this.X);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        EnumC3086bP1 enumC3086bP1;
        EnumC3086bP1 enumC3086bP2;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C5124j2 c5124j2 = this.U;
            String strA = C5124j2.a(c5124j2);
            if (strA == null) {
                return EnumC3086bP1.U;
            }
            C5911ly1 c5911ly1L = c5124j2.l("/auth/reset-password", null, c5124j2.e(), new JSONObject().put("email", AbstractC5868ln2.s0(this.V).toString()).put("code", AbstractC5868ln2.s0(this.W).toString()).put("new_password", this.X));
            int iIntValue = ((Number) c5911ly1L.O).intValue();
            JSONObject jSONObject = (JSONObject) c5911ly1L.P;
            if (jSONObject == null) {
                return C5124j2.b(c5124j2, iIntValue, true);
            }
            String strC = Jf3.c(jSONObject.optString("access"));
            EnumC3086bP1 enumC3086bP3 = EnumC3086bP1.O;
            if (strC == null) {
                enumC3086bP1 = EnumC3086bP1.S;
            } else {
                enumC3086bP1 = strA.equals(strC) ? enumC3086bP3 : EnumC3086bP1.P;
            }
            if (enumC3086bP1 != enumC3086bP3) {
                return enumC3086bP1;
            }
            C5124j2.d(c5124j2, jSONObject);
            this.S = enumC3086bP1;
            this.T = 1;
            if (c5124j2.j(null, this) == xu) {
                return xu;
            }
            enumC3086bP2 = enumC3086bP1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enumC3086bP2 = this.S;
            Gg3.i(obj);
            ((OU1) obj).getClass();
        }
        return enumC3086bP2;
    }
}
