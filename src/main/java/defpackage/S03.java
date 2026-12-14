package defpackage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class S03 {
    public static final C1799Rh1 a = new C1799Rh1(27);

    public static final void a(C8266uk1 c8266uk1, AbstractC2902ai1 abstractC2902ai1) {
        C8266uk1 c8266uk1V = h(abstractC2902ai1).v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = c8266uk1V.O;
            do {
                c8266uk1.c((AbstractC2902ai1) ((HI0) objArr[i2]).k0.f);
                i2--;
            } while (i2 >= 0);
        }
    }

    public static final AbstractC2902ai1 b(C8266uk1 c8266uk1) {
        if (c8266uk1 == null || c8266uk1.l()) {
            return null;
        }
        return (AbstractC2902ai1) c8266uk1.o(c8266uk1.Q - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final BI0 c(AbstractC2902ai1 abstractC2902ai1) {
        if ((abstractC2902ai1.Q & 2) != 0) {
            if (abstractC2902ai1 instanceof BI0) {
                return (BI0) abstractC2902ai1;
            }
            if (abstractC2902ai1 instanceof AbstractC5260jY) {
                AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) abstractC2902ai1).c0;
                while (abstractC2902ai2 != 0) {
                    if (abstractC2902ai2 instanceof BI0) {
                        return (BI0) abstractC2902ai2;
                    }
                    abstractC2902ai2 = (!(abstractC2902ai2 instanceof AbstractC5260jY) || (abstractC2902ai2.Q & 2) == 0) ? abstractC2902ai2.T : ((AbstractC5260jY) abstractC2902ai2).c0;
                }
            }
        }
        return null;
    }

    public static C6352nc1 d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("plans");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("months", 0);
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("price", 0);
                    if (iOptInt > 0 && iOptInt2 > 0) {
                        arrayList.add(new C2399Xb1(iOptInt, iOptInt2));
                    }
                }
            }
        }
        if (arrayList.isEmpty() && jSONObject.optInt("price", 0) > 0) {
            int iOptInt3 = jSONObject.optInt("term_months", 1);
            arrayList.add(new C2399Xb1(iOptInt3 >= 1 ? iOptInt3 : 1, jSONObject.optInt("price")));
        }
        return new C6352nc1(jSONObject.optInt("max_sites", 3), jSONObject.optInt("db_mb", 10), jSONObject.optString("state", "none"), jSONObject.optString("buy_url", "https://getmaya.online/sites"), AbstractC6552oM.k0(arrayList, new C6793pF0(15)));
    }

    public static final C8590vy1 e(long j) {
        int i = T2.b;
        return new C8590vy1(j);
    }

    public static final AbstractC0472En1 f(InterfaceC4458gY interfaceC4458gY, int i) {
        AbstractC0472En1 abstractC0472En1 = ((AbstractC2902ai1) interfaceC4458gY).O.V;
        return (abstractC0472En1.Z0() == interfaceC4458gY && AbstractC0576Fn1.h(i)) ? abstractC0472En1.b0 : abstractC0472En1;
    }

    public static final AbstractC0472En1 g(InterfaceC4458gY interfaceC4458gY) {
        if (!((AbstractC2902ai1) interfaceC4458gY).O.a0) {
            Cf3.d("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
            throw null;
        }
        AbstractC0472En1 abstractC0472En1F = f(interfaceC4458gY, 2);
        if (abstractC0472En1F.Z0().a0) {
            return abstractC0472En1F;
        }
        Cf3.d("LayoutCoordinates is not attached.");
        throw null;
    }

    public static final HI0 h(InterfaceC4458gY interfaceC4458gY) {
        AbstractC0472En1 abstractC0472En1 = ((AbstractC2902ai1) interfaceC4458gY).O.V;
        if (abstractC0472En1 != null) {
            return abstractC0472En1.Z;
        }
        Cf3.e("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    }

    public static final InterfaceC1443Nw1 i(InterfaceC4458gY interfaceC4458gY) {
        InterfaceC1443Nw1 interfaceC1443Nw1 = h(interfaceC4458gY).W;
        if (interfaceC1443Nw1 != null) {
            return interfaceC1443Nw1;
        }
        Cf3.e("This node does not have an owner.");
        throw null;
    }
}
