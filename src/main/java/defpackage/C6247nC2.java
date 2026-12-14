package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: nC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6247nC2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6783pC2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6247nC2(C6783pC2 c6783pC2, int i) {
        super(0);
        this.P = i;
        this.Q = c6783pC2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                JSONArray jSONArrayD = C6783pC2.d(this.Q.g);
                Set setT0 = AbstractC6552oM.t0(C6783pC2.r);
                ArrayList arrayList = new ArrayList(jSONArrayD.length());
                int length = jSONArrayD.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayD.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("name");
                        if (!(!AbstractC8011tn2.o(strOptString))) {
                            strOptString = null;
                        }
                        String str = strOptString;
                        if (str != null) {
                            String strOptString2 = jSONObjectOptJSONObject.optString("description");
                            String strA = AbstractC5711lC2.a(str);
                            Map map = C5443kC2.d;
                            LinkedHashSet linkedHashSetG = B52.g(UF0.u(str), UF0.u(strOptString2));
                            arrayList.add(new C5979mC2(str, strA, AbstractC6552oM.j0(B52.g(linkedHashSetG, (Set) UF0.p(linkedHashSetG, Q50.O).Q)), strOptString2, AbstractC5711lC2.b(str), setT0.contains(str) || C6783pC2.n.contains(str), C6783pC2.p.contains(str)));
                        }
                    }
                }
                return arrayList;
            case 1:
                List list = (List) this.Q.k.getValue();
                int iF = PU0.f(AbstractC7088qM.r(list, 10));
                if (iF < 16) {
                    iF = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
                for (Object obj : list) {
                    linkedHashMap.put(((C5979mC2) obj).a, obj);
                }
                return linkedHashMap;
            case 2:
                return (C5443kC2) this.Q.j.getValue();
            case 3:
                return this.Q.i;
            default:
                return (Boolean) this.Q.h.a();
        }
    }
}
