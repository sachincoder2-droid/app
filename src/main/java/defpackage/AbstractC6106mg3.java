package defpackage;

import androidx.compose.ui.draw.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: mg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6106mg3 {
    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-932836462);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC4857i13.a(c7639sQ, a.a(interfaceC3170bi1, interfaceC0139Bi0));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(interfaceC3170bi1, interfaceC0139Bi0, i, 8);
        }
    }

    public static C8392vD0 b(String str) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        long j;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("entries")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int length = jSONArrayOptJSONArray.length();
        int i = 0;
        boolean z = false;
        while (i < length) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                z = true;
            } else {
                long jOptLong = jSONObjectOptJSONObject.optLong("id", 0L);
                if (jOptLong <= 0 || !hashSet.add(Long.valueOf(jOptLong))) {
                    Long l = (Long) AbstractC6552oM.T(hashSet);
                    long jLongValue = l != null ? l.longValue() : 0L;
                    do {
                        jLongValue++;
                    } while (!hashSet.add(Long.valueOf(jLongValue)));
                    z = true;
                    j = jLongValue;
                } else {
                    j = jOptLong;
                }
                arrayList.add(new C8124uD0(j, jSONObjectOptJSONObject.optLong("at"), jSONObjectOptJSONObject.optString("where"), jSONObjectOptJSONObject.optString("who"), jSONObjectOptJSONObject.optString("outcome"), jSONObjectOptJSONObject.optString("photo")));
            }
            i++;
            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
        }
        return new C8392vD0(arrayList, z);
    }

    public static String c(List list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C8124uD0 c8124uD0 = (C8124uD0) it.next();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", c8124uD0.a);
            jSONObject2.put("at", c8124uD0.b);
            jSONObject2.put("where", c8124uD0.c);
            jSONObject2.put("who", c8124uD0.d);
            jSONObject2.put("outcome", c8124uD0.e);
            jSONObject2.put("photo", c8124uD0.f);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("entries", jSONArray);
        return jSONObject.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0085 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String d(String str, String str2) {
        switch (str.hashCode()) {
            case -1396343010:
                if (str.equals("banned")) {
                    if (AbstractC8011tn2.o(str2)) {
                        str2 = "Is phone ka access rok diya gaya hai. Galti lage to getmaya.online/contact pe baat karo.";
                    }
                    return str2;
                }
                return "Abhi main ye nahi kar paa rahi 🥺 Thodi der baad phir bolo.";
            case -1275716934:
                if (str.equals("mint_failed")) {
                    return "Mere server pe kuch gadbad hai — tumhari taraf se sab theek hai. Thodi der me phir try karo na.";
                }
                return "Abhi main ye nahi kar paa rahi 🥺 Thodi der baad phir bolo.";
            case -1040313631:
                if (str.equals("no_key")) {
                    return "Tumhari Gemini key nahi mili 🥺 Settings me apni key daal do na — ek baar daalne ke baad main sab kar dungi.";
                }
                return "Abhi main ye nahi kar paa rahi 🥺 Thodi der baad phir bolo.";
            case -816090938:
                if (str.equals("trial_off")) {
                    if (AbstractC8011tn2.o(str2)) {
                        str2 = "Free trial abhi band hai. License lene par unlimited baat ho sakti hai.";
                    }
                    return str2;
                }
                return "Abhi main ye nahi kar paa rahi 🥺 Thodi der baad phir bolo.";
            case -575883122:
                if (str.equals("unentitled")) {
                    return "Tumhara access verify nahi ho paa raha. App ki Upgrade screen pe key dobara daal do na, phir main sab kar dungi 🥺";
                }
                return "Abhi main ye nahi kar paa rahi 🥺 Thodi der baad phir bolo.";
            case -430748303:
                if (str.equals("model_denied")) {
                    return "Mere server pe kuch gadbad hai — tumhari taraf se sab theek hai. Thodi der me phir try karo na.";
                }
                return "Abhi main ye nahi kar paa rahi 🥺 Thodi der baad phir bolo.";
            case 3035641:
                if (str.equals("busy")) {
                    return "Thoda ruk jao, ek saath bahut requests ho gayi 🙈 Do second me phir bolo.";
                }
                return "Abhi main ye nahi kar paa rahi 🥺 Thodi der baad phir bolo.";
            case 781496937:
                if (str.equals("device_cap")) {
                    return "Tumhari key already itne phones pe chal rahi hai jitne allowed hain. getmaya.online dashboard se ek phone unlink karke yahan key dobara daalo 🥺";
                }
                return "Abhi main ye nahi kar paa rahi 🥺 Thodi der baad phir bolo.";
            case 934298178:
                if (str.equals("quota_exhausted")) {
                    return "Aaj ke free minutes khatam ho gaye 🥺 Kal phir se baat kar sakte hain — ya license le lo, phir koi limit nahi.";
                }
                return "Abhi main ye nahi kar paa rahi 🥺 Thodi der baad phir bolo.";
            case 1769520603:
                if (str.equals("upstream")) {
                    return "Mere server pe kuch gadbad hai — tumhari taraf se sab theek hai. Thodi der me phir try karo na.";
                }
                return "Abhi main ye nahi kar paa rahi 🥺 Thodi der baad phir bolo.";
            default:
                return "Abhi main ye nahi kar paa rahi 🥺 Thodi der baad phir bolo.";
        }
    }

    public abstract void e(HS2 hs2, int i, String str);

    public abstract void f(HS2 hs2, int i, String str);

    public abstract void g(HS2 hs2, Throwable th, GU1 gu1);

    public void h(C7098qO1 c7098qO1, C1849Ru c1849Ru) {
    }

    public abstract void i(C7098qO1 c7098qO1, String str);

    public abstract void j(HS2 hs2);
}
