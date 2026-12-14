package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class R1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5124j2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ JSONObject W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R1(C5124j2 c5124j2, String str, String str2, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5124j2;
        this.U = str;
        this.V = str2;
        this.W = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((R1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        R1 r1 = new R1(this.T, this.U, this.V, this.W, interfaceC4174fU);
        r1.S = obj;
        return r1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C8289uq0 c8289uq0 = C5124j2.f;
        C5124j2 c5124j2 = this.T;
        String string = c5124j2.h().getString("access", null);
        if (string == null) {
            return null;
        }
        String str = this.U;
        String str2 = this.V;
        JSONObject jSONObject = this.W;
        C5911ly1 c5911ly1C = C5124j2.c(c5124j2, str, str2, jSONObject, string);
        if (c5911ly1C != null && ((Number) c5911ly1C.O).intValue() == 401) {
            String strO = c5124j2.o();
            if (strO == null) {
                return null;
            }
            c5911ly1C = C5124j2.c(c5124j2, str, str2, jSONObject, strO);
        }
        if (c5911ly1C == null) {
            return null;
        }
        int iIntValue = ((Number) c5911ly1C.O).intValue();
        String str3 = (String) c5911ly1C.P;
        if (iIntValue / 100 != 2 || str3 == null) {
            return null;
        }
        try {
            nu1 = new JSONObject(str3);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (JSONObject) (nu1 instanceof NU1 ? null : nu1);
    }
}
