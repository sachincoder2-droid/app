package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ib1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0840Ib1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ JSONObject T;
    public final /* synthetic */ C2191Vb1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0840Ib1(JSONObject jSONObject, C2191Vb1 c2191Vb1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = jSONObject;
        this.U = c2191Vb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0840Ib1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0840Ib1(this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:164:0x028b  */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object next;
        Boolean boolJ;
        String string;
        C4473gb1 c4473gb1;
        C4473gb1 c4473gb2;
        Object objD;
        Object objF;
        Object objJ;
        Object objE;
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
                objJ = obj;
                return (JSONObject) objJ;
            }
            if (i == 2) {
                Gg3.i(obj);
                objD = obj;
                return (JSONObject) objD;
            }
            if (i == 3) {
                Gg3.i(obj);
                objF = obj;
                return (JSONObject) objF;
            }
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objE = obj;
            return (JSONObject) objE;
        }
        Gg3.i(obj);
        JSONObject jSONObject = this.T;
        String strJ = jSONObject.has("value") ? AbstractC0094Ax.j("value", jSONObject) : null;
        List list = AbstractC0216Cb1.a;
        String strOptString = jSONObject.optString("action");
        String strOptString2 = jSONObject.optString("key");
        List list2 = C2191Vb1.e;
        int iF = PU0.f(AbstractC7088qM.r(list2, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        for (Object obj2 : list2) {
            linkedHashMap.put(obj2, jSONObject.optString((String) obj2));
        }
        Iterator it = C2191Vb1.f.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!jSONObject.has((String) next));
        String str = (String) next;
        if (str != null) {
            List list3 = AbstractC0216Cb1.a;
            boolJ = AbstractC0216Cb1.j(jSONObject.optString(str));
        } else {
            boolJ = null;
        }
        if (strJ == null) {
            strJ = boolJ != null ? boolJ.booleanValue() ? "on" : "off" : null;
        }
        Iterator it2 = AbstractC6820pM.i("page", "section", "screen").iterator();
        do {
            if (!it2.hasNext()) {
                string = null;
                break;
            }
            String str2 = (String) linkedHashMap.get((String) it2.next());
            if (str2 == null || (string = AbstractC5868ln2.s0(str2).toString()) == null || string.length() <= 0) {
                string = null;
            }
        } while (string == null);
        if (string == null) {
            string = "";
        }
        String string2 = AbstractC5868ln2.s0(strOptString2).toString();
        if (string2.length() == 0) {
            String str3 = (String) linkedHashMap.get("setting");
            string2 = str3 != null ? AbstractC5868ln2.s0(str3).toString() : null;
            if (string2 == null) {
                string2 = "";
            }
        }
        if (string2.length() == 0) {
            String str4 = (String) linkedHashMap.get("name");
            string2 = str4 != null ? AbstractC5868ln2.s0(str4).toString() : null;
            if (string2 == null) {
                string2 = "";
            }
        }
        String strD = AbstractC0216Cb1.d(strOptString);
        if (AbstractC0216Cb1.g.contains(strD)) {
            c4473gb1 = new C4473gb1("list", string2, strJ);
        } else if (AbstractC0216Cb1.h.contains(strD)) {
            if (string2.length() != 0) {
                string = string2;
            }
            c4473gb1 = new C4473gb1("get", string, strJ);
        } else if (AbstractC0216Cb1.i.contains(strD)) {
            if (string2.length() != 0) {
                string = string2;
            }
            c4473gb1 = new C4473gb1("set", string, strJ);
        } else if (AbstractC0216Cb1.j.contains(strD)) {
            if (string2.length() != 0) {
                string = string2;
            }
            if (string.length() == 0) {
                string = strJ != null ? strJ : "";
            }
            c4473gb1 = new C4473gb1("open", string, strJ);
        } else if (strD.length() != 0) {
            C7954tb1 c7954tb1B = AbstractC0216Cb1.b(strD);
            if (c7954tb1B == null || !AbstractC0216Cb1.a(c7954tb1B)) {
                c7954tb1B = null;
            }
            if (c7954tb1B == null || strJ == null) {
                if (c7954tb1B != null) {
                    c4473gb2 = new C4473gb1("get", c7954tb1B.a, null);
                } else if (AbstractC0216Cb1.c(strD) != null) {
                    c4473gb2 = new C4473gb1("open", strD, null);
                } else {
                    c4473gb1 = new C4473gb1(strD, string2, strJ);
                }
                c4473gb1 = c4473gb2;
            } else {
                c4473gb1 = new C4473gb1("set", c7954tb1B.a, strJ);
            }
        } else if (string2.length() <= 0 || strJ == null) {
            c4473gb2 = string2.length() > 0 ? new C4473gb1("get", string2, null) : string.length() > 0 ? new C4473gb1("open", string, null) : new C4473gb1("list", "", null);
            c4473gb1 = c4473gb2;
        } else {
            c4473gb1 = new C4473gb1("set", string2, strJ);
        }
        String str5 = c4473gb1.a;
        C2191Vb1 c2191Vb1 = this.U;
        String str6 = c4473gb1.b;
        switch (str5) {
            case "get":
                this.S = 2;
                objD = C2191Vb1.d(c2191Vb1, str6, this);
                if (objD == xu) {
                    return xu;
                }
                return (JSONObject) objD;
            case "set":
                this.S = 3;
                objF = C2191Vb1.f(c2191Vb1, str6, c4473gb1.c, this);
                if (objF == xu) {
                    return xu;
                }
                return (JSONObject) objF;
            case "list":
                this.S = 1;
                objJ = c2191Vb1.j(this);
                if (objJ == xu) {
                    return xu;
                }
                return (JSONObject) objJ;
            case "open":
                this.S = 4;
                objE = C2191Vb1.e(c2191Vb1, str6, this);
                if (objE == xu) {
                    return xu;
                }
                return (JSONObject) objE;
            default:
                if (str5.equals("get")) {
                    this.S = 2;
                    objD = C2191Vb1.d(c2191Vb1, str6, this);
                    if (objD == xu) {
                        return xu;
                    }
                    return (JSONObject) objD;
                }
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", jSONObject.optString("action"), "' samajh nahi aaya. Aise bhejo: action=set, key=<setting>, value=<nayi value> (jaise key=voice value=next, key=assistant_name value=<naam>); action=get, key=<setting>; action=open, key=<page ka naam>; ya action=list."), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "needs_input");
                return jSONObjectR;
        }
    }
}
