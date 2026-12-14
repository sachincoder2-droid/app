package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class RM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RM2(String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((RM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new RM2(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strOptString;
        Gg3.i(obj);
        ArrayList arrayList = AbstractC6827pN2.a;
        String str = (String) this.T.getValue();
        String str2 = (String) this.U.getValue();
        String str3 = this.S;
        X7 x7 = new X7(str, str3, str2, false, 0, false, null, null, 0L, null, 1016);
        S72.g.getClass();
        boolean zF = C3809e62.f(str3);
        Q50 q50 = Q50.O;
        if (!zF) {
            return q50;
        }
        String strZ = AbstractC5868ln2.Z(x7.i, "/chat/completions");
        try {
            KT1 kt1 = new KT1();
            kt1.f(strZ.concat("/models"));
            kt1.c.g("Authorization", "Bearer ".concat(str3));
            GU1 gu1F = AbstractC6235n93.c().b(kt1.a()).f();
            try {
                if (!gu1F.c()) {
                    AbstractC8254uh3.a(gu1F, null);
                    return q50;
                }
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                JSONArray jSONArrayOptJSONArray = new JSONObject(strY).optJSONArray("data");
                if (jSONArrayOptJSONArray == null) {
                    AbstractC8254uh3.a(gu1F, null);
                    return q50;
                }
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                ArrayList<String> arrayList2 = new ArrayList();
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
                    if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("id")) == null || strOptString.length() <= 0) {
                        strOptString = null;
                    }
                    if (strOptString != null) {
                        arrayList2.add(strOptString);
                    }
                }
                ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                for (String strX : arrayList2) {
                    if (x7.l) {
                        strX = AbstractC5868ln2.X("models/", strX);
                    }
                    arrayList3.add(strX);
                }
                List listJ0 = AbstractC6552oM.j0(AbstractC6552oM.C(arrayList3));
                AbstractC8254uh3.a(gu1F, null);
                return listJ0;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return q50;
        }
        return q50;
    }
}
