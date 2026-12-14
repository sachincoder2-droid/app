package defpackage;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class UV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ VV0 S;
    public final /* synthetic */ List T;
    public final /* synthetic */ List U;
    public final /* synthetic */ List V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UV0(VV0 vv0, List list, List list2, List list3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = vv0;
        this.T = list;
        this.U = list2;
        this.V = list3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((UV0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new UV0(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        boolean z = (this.S.j && (this.T.isEmpty() && this.U.isEmpty() && this.V.isEmpty())) ? false : true;
        UG2 ug2 = UG2.a;
        if (!z) {
            return ug2;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            List<C5771lR2> list = this.T;
            List<C2354Wq0> list2 = this.U;
            List<ZK1> list3 = this.V;
            JSONArray jSONArray = new JSONArray();
            for (C5771lR2 c5771lR2 : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("symbol", c5771lR2.a);
                jSONObject2.put("name", c5771lR2.b);
                jSONObject2.put("addedAt", c5771lR2.c);
                jSONObject2.put("note", c5771lR2.d);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("watchlist", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (C2354Wq0 c2354Wq0 : list2) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("symbol", c2354Wq0.a);
                jSONObject3.put("name", c2354Wq0.b);
                jSONObject3.put("qty", c2354Wq0.c);
                jSONObject3.put("avgPrice", c2354Wq0.d);
                jSONObject3.put("addedAt", c2354Wq0.e);
                jSONArray2.put(jSONObject3);
            }
            jSONObject.put("holdings", jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            for (ZK1 zk1 : list3) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("id", zk1.a);
                jSONObject4.put("symbol", zk1.b);
                jSONObject4.put("name", zk1.c);
                jSONObject4.put("above", zk1.d);
                jSONObject4.put("price", zk1.e);
                jSONObject4.put("note", zk1.f);
                jSONObject4.put("createdAt", zk1.g);
                jSONObject4.put("repeat", zk1.i);
                Long l = zk1.h;
                if (l != null) {
                    jSONObject4.put("firedAt", l.longValue());
                }
                jSONArray3.put(jSONObject4);
            }
            jSONObject.put("alerts", jSONArray3);
            Bb3.o(this.S.a, jSONObject.toString());
        } catch (Exception unused) {
        }
        return ug2;
    }
}
