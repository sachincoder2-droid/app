package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class KH1 {
    public static final List a = Collections.singletonList("rooms4");

    public static String a(Object obj) {
        if (obj == null ? true : obj.equals(JSONObject.NULL)) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof Number)) {
            return obj.toString();
        }
        Number number = (Number) obj;
        return number.doubleValue() == ((double) number.longValue()) ? String.valueOf(number.longValue()) : number.toString();
    }

    public static List b(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return Q50.O;
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        Iterator it = zb0O.iterator();
        while (((YB0) it).Q) {
            arrayList.add(jSONArrayOptJSONArray.opt(((TB0) it).a()));
        }
        return arrayList;
    }

    public static E00 c(JSONObject jSONObject) {
        String strU;
        XI1 xi1M = m(jSONObject.opt("from"));
        if ((xi1M == null || (strU = xi1M.a) == null) && (strU = u("from", jSONObject)) == null) {
            return null;
        }
        String str = strU;
        if (jSONObject.has("text")) {
            return new E00(str, false, jSONObject.optString("text"), d(jSONObject.optLong("ts", 0L)), jSONObject.optLong("seq", 0L));
        }
        return null;
    }

    public static long d(long j) {
        if (j <= 0) {
            return 0L;
        }
        return j < 100000000000L ? j * 1000 : j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0211, code lost:
    
        if (r21.equals("room.back") == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0219, code lost:
    
        if (r21.equals("room.away") == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x021d, code lost:
    
        r17 = a(r22.opt("seat"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0225, code lost:
    
        if (r17 == null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0227, code lost:
    
        r14 = new defpackage.C8945xH1(u("room", r22), r17, r21.equals("room.away"), d(r22.optLong("claimable_at", 0)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:?, code lost:
    
        return f(r21, r14, "seat");
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.AbstractC4480gc3 e(java.lang.String r21, org.json.JSONObject r22) {
        /*
            Method dump skipped, instruction units count: 932
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.KH1.e(java.lang.String, org.json.JSONObject):gc3");
    }

    public static final AbstractC4480gc3 f(String str, AbstractC3944ec3 abstractC3944ec3, String str2) {
        return abstractC3944ec3 != null ? new GH1(abstractC3944ec3) : new HH1(NK.g(str, ": ", str2));
    }

    public static C3971ei0 g(JSONObject jSONObject) {
        String strU;
        if (jSONObject == null || (strU = u("id", jSONObject)) == null) {
            return null;
        }
        String strOptString = jSONObject.optString("name");
        C7781sx0 c7781sx0 = EnumC8689wK1.P;
        String strOptString2 = jSONObject.optString("status");
        c7781sx0.getClass();
        return new C3971ei0(strU, strOptString, C7781sx0.g(strOptString2), d(jSONObject.optLong("last_seen", 0L)));
    }

    public static C1662Pz0 h(JSONObject jSONObject) {
        XI1 xi1M;
        String string;
        int iIntValue;
        String strU = u("invite", jSONObject);
        if (strU == null || (xi1M = m(jSONObject.opt("from"))) == null) {
            return null;
        }
        String strOptString = jSONObject.optString("game");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("options");
        if (jSONObjectOptJSONObject == null || (string = jSONObjectOptJSONObject.toString()) == null) {
            string = "{}";
        }
        String str = string;
        int i = AbstractC9316yf3.i(jSONObject.optInt("expires_in", 120), 0, 120);
        String strU2 = u("room", jSONObject);
        Integer numI = i("size", jSONObject);
        return new C1662Pz0(strU, xi1M, strOptString, str, i, strU2, (numI == null || 2 > (iIntValue = numI.intValue()) || iIntValue >= 5) ? null : numI);
    }

    public static Integer i(String str, JSONObject jSONObject) {
        Object objOpt = jSONObject.opt(str);
        if (objOpt instanceof Number) {
            return Integer.valueOf(((Number) objOpt).intValue());
        }
        if (objOpt instanceof String) {
            return AbstractC7743sn2.j(10, (String) objOpt);
        }
        return null;
    }

    public static JSONObject j(String str) {
        Object nu1;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            nu1 = new JSONObject();
        }
        return (JSONObject) nu1;
    }

    public static C7130qW1 k(int i, String str, JSONObject jSONObject) {
        String str2;
        String str3;
        String strU = u("room", jSONObject);
        if (strU == null || !jSONObject.has(str)) {
            return null;
        }
        XI1 xi1M = m(jSONObject.opt("from"));
        if (xi1M == null || (str3 = xi1M.a) == null) {
            String strU2 = u("from", jSONObject);
            if (strU2 == null && (strU2 = a(jSONObject.opt("seat"))) == null && (strU2 = u("by", jSONObject)) == null) {
                strU2 = "";
            }
            str2 = strU2;
        } else {
            str2 = str3;
        }
        return new C7130qW1(i, d(jSONObject.optLong("ts", 0L)), strU, str2, jSONObject.optString(str));
    }

    public static C7397rW1 l(JSONObject jSONObject, Integer num) {
        int iIntValue;
        String string;
        Object objOpt = jSONObject.opt("move");
        Integer numI = i("seq", jSONObject);
        C4513gj1 c4513gj1 = null;
        if (numI == null) {
            if (num != null) {
                iIntValue = num.intValue();
            }
            return null;
        }
        iIntValue = numI.intValue();
        int i = iIntValue;
        if (i <= 0) {
            return null;
        }
        if (objOpt instanceof JSONObject) {
            string = objOpt.toString();
        } else {
            if (!(objOpt instanceof String)) {
                if (objOpt == null && num != null) {
                    string = jSONObject.toString();
                }
                return null;
            }
            string = new JSONObject().put("raw", objOpt).toString();
        }
        String str = string;
        String strA = a(jSONObject.opt("seat"));
        if (strA == null) {
            strA = "";
        }
        String str2 = strA;
        String strOptString = jSONObject.optString("hash");
        boolean zOptBoolean = jSONObject.optBoolean("by_maya", false);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("end");
        if (jSONObjectOptJSONObject != null) {
            String strOptString2 = jSONObjectOptJSONObject.optString("reason");
            if (strOptString2.length() <= 0) {
                strOptString2 = null;
            }
            if (strOptString2 != null) {
                c4513gj1 = new C4513gj1(a(jSONObjectOptJSONObject.opt("winner")), strOptString2);
            }
        }
        return new C7397rW1(i, c4513gj1, str2, str, strOptString, null, zOptBoolean);
    }

    public static XI1 m(Object obj) {
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            String strU = u("id", jSONObject);
            if (strU != null) {
                return new XI1(strU, jSONObject.optString("name"));
            }
            return null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        if (!(!AbstractC8011tn2.o((String) obj))) {
            obj = null;
        }
        String str = (String) obj;
        if (str != null) {
            return new XI1(str, "");
        }
        return null;
    }

    public static String n(int i, String str, int i2) {
        String string;
        if (str.equals("carrom")) {
            Set set = AbstractC6508oB.a;
            string = new JSONObject().put("physics", 1).toString();
        } else {
            string = "{}";
        }
        C5911ly1 c5911ly1 = new C5911ly1("game", str);
        C5911ly1 c5911ly2 = new C5911ly1("options", j(string));
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 == 2) {
            numValueOf = null;
        }
        return p("queue.join", i, c5911ly1, c5911ly2, new C5911ly1("size", numValueOf));
    }

    public static String o(int i) {
        return p("queue.leave", i, new C5911ly1[0]);
    }

    public static String p(String str, int i, C5911ly1... c5911ly1Arr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("t", str);
        jSONObject.put("id", i);
        for (C5911ly1 c5911ly1 : c5911ly1Arr) {
            String str2 = (String) c5911ly1.O;
            Object obj = c5911ly1.P;
            if (obj != null) {
                jSONObject.put(str2, obj);
            }
        }
        return jSONObject.toString();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c9 A[PHI: r11
  0x01c9: PHI (r11v7 java.lang.String) = (r11v6 java.lang.String), (r11v28 java.lang.String), (r11v29 java.lang.String) binds: [B:95:0x01ba, B:100:0x01c6, B:101:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:107:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:109:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:113:0x021a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0232  */
    /* JADX WARN: Code duplicated, block: B:120:0x0249  */
    /* JADX WARN: Code duplicated, block: B:122:0x024f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0252  */
    /* JADX WARN: Code duplicated, block: B:131:0x026a  */
    /* JADX WARN: Code duplicated, block: B:135:0x028b  */
    /* JADX WARN: Code duplicated, block: B:140:0x029f  */
    /* JADX WARN: Code duplicated, block: B:141:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:153:0x019d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0295 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:57:0x010b  */
    /* JADX WARN: Code duplicated, block: B:68:0x014c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0151  */
    /* JADX WARN: Code duplicated, block: B:76:0x0162  */
    /* JADX WARN: Code duplicated, block: B:79:0x0172  */
    /* JADX WARN: Code duplicated, block: B:83:0x018b  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:96:0x01bc  */
    public static FW1 q(JSONObject jSONObject) {
        int i;
        int iIntValue;
        JSONObject jSONObjectOptJSONObject;
        CW1 cw1;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        List list;
        C5438kB1 c5438kB1;
        JSONObject jSONObjectOptJSONObject3;
        String string;
        String strA;
        String strOptString;
        Iterator it;
        Object next;
        GW1 gw1;
        GW1 gw2;
        String strOptString2;
        String str;
        ArrayList arrayList;
        Iterator it2;
        Set setT0;
        boolean z;
        Integer numI;
        Integer num;
        ArrayList arrayList2;
        Iterator it3;
        Integer numValueOf;
        String strA2;
        int iIntValue2;
        ArrayList arrayList3;
        YB0 it4;
        String strA3;
        String strA4;
        Integer numI2;
        C5438kB1 c5438kB2;
        String strU;
        C8201uW1 c8201uW1;
        String strU2 = u("room", jSONObject);
        if (strU2 == null && (strU2 = u("id", jSONObject)) == null) {
            return null;
        }
        String str2 = strU2;
        String strU3 = u("game", jSONObject);
        if (strU3 == null) {
            return null;
        }
        List listB = b("players", jSONObject);
        ArrayList arrayList4 = new ArrayList();
        Iterator it5 = listB.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next2 = it5.next();
            JSONObject jSONObject2 = next2 instanceof JSONObject ? (JSONObject) next2 : null;
            if (jSONObject2 == null || (strU = u("id", jSONObject2)) == null) {
                c8201uW1 = null;
            } else {
                String strOptString3 = jSONObject2.optString("name");
                String strA5 = a(jSONObject2.opt("seat"));
                c8201uW1 = new C8201uW1(strU, strOptString3, strA5 != null ? strA5 : "");
            }
            if (c8201uW1 != null) {
                arrayList4.add(c8201uW1);
            }
        }
        List listB2 = b("moves", jSONObject);
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        for (Object obj : listB2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C7397rW1 c7397rW1L = obj instanceof JSONObject ? l((JSONObject) obj, Integer.valueOf(i3)) : null;
            if (c7397rW1L != null) {
                arrayList5.add(c7397rW1L);
            }
            i2 = i3;
        }
        List listK0 = AbstractC6552oM.k0(arrayList5, new C9086xo1(11));
        Integer numI3 = i("seq", jSONObject);
        if (numI3 == null) {
            C7397rW1 c7397rW1 = (C7397rW1) AbstractC6552oM.S(listK0);
            if (c7397rW1 != null) {
                iIntValue = c7397rW1.a;
            } else {
                i = 0;
            }
            jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
            if (jSONObjectOptJSONObject != null) {
                cw1 = new CW1(i("seq", jSONObjectOptJSONObject), a(jSONObjectOptJSONObject.opt("winner")), jSONObjectOptJSONObject.optString("reason"), a(jSONObjectOptJSONObject.opt("by")));
            } else {
                cw1 = null;
            }
            jSONArrayOptJSONArray = jSONObject.optJSONArray("away");
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("roll");
            if (jSONObjectOptJSONObject2 != null) {
                numI2 = i("seq", jSONObjectOptJSONObject2);
                Integer numI4 = i("value", jSONObjectOptJSONObject2);
                if (numI2 != null || numI2.intValue() <= 0 || numI4 == null) {
                    list = listK0;
                } else {
                    list = listK0;
                    if (new ZB0(1, 6, 1).e(numI4.intValue())) {
                        int iIntValue3 = numI2.intValue();
                        String strA6 = a(jSONObjectOptJSONObject2.opt("seat"));
                        if (strA6 == null) {
                            strA6 = "";
                        }
                        c5438kB2 = new C5438kB1(iIntValue3, strA6, numI4.intValue());
                    }
                    c5438kB1 = c5438kB2;
                }
                c5438kB2 = null;
                c5438kB1 = c5438kB2;
            } else {
                list = listK0;
                c5438kB1 = null;
            }
            jSONObjectOptJSONObject3 = jSONObject.optJSONObject("options");
            if (jSONObjectOptJSONObject3 != null || (string = jSONObjectOptJSONObject3.toString()) == null) {
                string = "{}";
            }
            strA = a(jSONObject.opt("turn"));
            if (strA == null) {
                strA = r9;
            }
            C0715Gw0 c0715Gw0 = GW1.P;
            strOptString = jSONObject.optString("status");
            c0715Gw0.getClass();
            it = GW1.V.iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((GW1) next).O, strOptString));
            gw1 = (GW1) next;
            if (gw1 == null) {
                gw2 = GW1.ABORTED;
            } else {
                gw2 = gw1;
            }
            String strA7 = a(jSONObject.opt("result"));
            strOptString2 = jSONObject.optString("reason");
            if (strOptString2.length() == 0) {
                strOptString2 = null;
            }
            if (strOptString2 != null) {
                str = strOptString2;
            } else if (cw1 != null || (strOptString2 = cw1.b) == null) {
                str = null;
            } else {
                if (strOptString2.length() == 0) {
                    strOptString2 = null;
                }
                str = strOptString2;
            }
            boolean zOptBoolean = jSONObject.optBoolean("chat_open", false);
            String strA8 = a(jSONObject.opt("draw_offer"));
            List listB3 = b("rematch", jSONObject);
            arrayList = new ArrayList();
            it2 = listB3.iterator();
            while (it2.hasNext()) {
                Iterator it6 = it2;
                strA4 = a(it2.next());
                if (strA4 != null) {
                    arrayList.add(strA4);
                }
                it2 = it6;
            }
            Set setT1 = AbstractC6552oM.t0(arrayList);
            String strU4 = u("next_room", jSONObject);
            String strA9 = a(jSONObject.opt("chat_request"));
            if (jSONArrayOptJSONArray != null) {
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                arrayList3 = new ArrayList();
                it4 = zb0O.iterator();
                while (it4.Q) {
                    strA3 = a(jSONArrayOptJSONArray.opt(it4.a()));
                    if (strA3 != null) {
                        arrayList3.add(strA3);
                    }
                }
                setT0 = AbstractC6552oM.t0(arrayList3);
            } else {
                setT0 = V50.O;
            }
            if (jSONArrayOptJSONArray != null) {
                z = true;
            } else {
                z = false;
            }
            numI = i("size", jSONObject);
            if (numI != null || 1 > (iIntValue2 = numI.intValue()) || iIntValue2 >= 9) {
                num = null;
            } else {
                num = numI;
            }
            String strA10 = a(jSONObject.opt("host"));
            List listB4 = b("left", jSONObject);
            arrayList2 = new ArrayList();
            it3 = listB4.iterator();
            while (it3.hasNext()) {
                strA2 = a(it3.next());
                if (strA2 != null) {
                    arrayList2.add(strA2);
                }
            }
            Set setT2 = AbstractC6552oM.t0(arrayList2);
            if (c5438kB1 != null) {
                numValueOf = Integer.valueOf(c5438kB1.c);
            } else {
                numValueOf = null;
            }
            return new FW1(str2, strU3, arrayList4, string, strA, i, list, gw2, strA7, str, zOptBoolean, setT0, numValueOf, 1, cw1, strA8, setT1, strU4, strA9, z, R50.O, num, strA10, setT2, c5438kB1);
        }
        iIntValue = numI3.intValue();
        i = iIntValue;
        jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
        if (jSONObjectOptJSONObject != null) {
            cw1 = new CW1(i("seq", jSONObjectOptJSONObject), a(jSONObjectOptJSONObject.opt("winner")), jSONObjectOptJSONObject.optString("reason"), a(jSONObjectOptJSONObject.opt("by")));
        } else {
            cw1 = null;
        }
        jSONArrayOptJSONArray = jSONObject.optJSONArray("away");
        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("roll");
        if (jSONObjectOptJSONObject2 != null) {
            numI2 = i("seq", jSONObjectOptJSONObject2);
            Integer numI5 = i("value", jSONObjectOptJSONObject2);
            if (numI2 != null) {
                list = listK0;
                c5438kB2 = null;
            } else {
                list = listK0;
                c5438kB2 = null;
            }
            c5438kB1 = c5438kB2;
        } else {
            list = listK0;
            c5438kB1 = null;
        }
        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("options");
        if (jSONObjectOptJSONObject3 != null) {
            string = "{}";
        } else {
            string = "{}";
        }
        strA = a(jSONObject.opt("turn"));
        if (strA == null) {
            strA = r9;
        }
        C0715Gw0 c0715Gw1 = GW1.P;
        strOptString = jSONObject.optString("status");
        c0715Gw1.getClass();
        it = GW1.V.iterator();
        do {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((GW1) next).O, strOptString));
        gw1 = (GW1) next;
        if (gw1 == null) {
            gw2 = GW1.ABORTED;
        } else {
            gw2 = gw1;
        }
        String strA11 = a(jSONObject.opt("result"));
        strOptString2 = jSONObject.optString("reason");
        if (strOptString2.length() == 0) {
            strOptString2 = null;
        }
        if (strOptString2 != null) {
            str = strOptString2;
        } else {
            if (cw1 != null) {
            }
            str = null;
        }
        boolean zOptBoolean2 = jSONObject.optBoolean("chat_open", false);
        String strA12 = a(jSONObject.opt("draw_offer"));
        List listB5 = b("rematch", jSONObject);
        arrayList = new ArrayList();
        it2 = listB5.iterator();
        while (it2.hasNext()) {
            Iterator it7 = it2;
            strA4 = a(it2.next());
            if (strA4 != null) {
                arrayList.add(strA4);
            }
            it2 = it7;
        }
        Set setT3 = AbstractC6552oM.t0(arrayList);
        String strU5 = u("next_room", jSONObject);
        String strA13 = a(jSONObject.opt("chat_request"));
        if (jSONArrayOptJSONArray != null) {
            ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            arrayList3 = new ArrayList();
            it4 = zb0O2.iterator();
            while (it4.Q) {
                strA3 = a(jSONArrayOptJSONArray.opt(it4.a()));
                if (strA3 != null) {
                    arrayList3.add(strA3);
                }
            }
            setT0 = AbstractC6552oM.t0(arrayList3);
        } else {
            setT0 = V50.O;
        }
        if (jSONArrayOptJSONArray != null) {
            z = true;
        } else {
            z = false;
        }
        numI = i("size", jSONObject);
        if (numI != null) {
            num = null;
        } else {
            num = null;
        }
        String strA14 = a(jSONObject.opt("host"));
        List listB6 = b("left", jSONObject);
        arrayList2 = new ArrayList();
        it3 = listB6.iterator();
        while (it3.hasNext()) {
            strA2 = a(it3.next());
            if (strA2 != null) {
                arrayList2.add(strA2);
            }
        }
        Set setT4 = AbstractC6552oM.t0(arrayList2);
        if (c5438kB1 != null) {
            numValueOf = Integer.valueOf(c5438kB1.c);
        } else {
            numValueOf = null;
        }
        return new FW1(str2, strU3, arrayList4, string, strA, i, list, gw2, strA11, str, zOptBoolean2, setT0, numValueOf, 1, cw1, strA12, setT3, strU5, strA13, z, R50.O, num, strA14, setT4, c5438kB1);
    }

    public static String r(JSONObject jSONObject) {
        String strU;
        String strU2 = u("room", jSONObject);
        if (strU2 != null) {
            return strU2;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("room");
        if (jSONObjectOptJSONObject != null) {
            String strU3 = u("room", jSONObjectOptJSONObject);
            if (strU3 == null) {
                strU3 = u("id", jSONObjectOptJSONObject);
            }
            if (strU3 != null) {
                return strU3;
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("status");
        if (jSONObjectOptJSONObject2 == null) {
            return null;
        }
        String strU4 = u("room", jSONObjectOptJSONObject2);
        if (strU4 != null) {
            return strU4;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
        while (itKeys.hasNext()) {
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(itKeys.next());
            if (jSONObjectOptJSONObject3 != null && (strU = u("room", jSONObjectOptJSONObject3)) != null) {
                return strU;
            }
        }
        return null;
    }

    public static final Map s(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return R50.O;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Integer numI = i(next, jSONObjectOptJSONObject);
            if (numI != null) {
                int iIntValue = numI.intValue();
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                map.put(next, Integer.valueOf(iIntValue));
            }
        }
        return map;
    }

    public static String t(JSONObject jSONObject) {
        Object objOpt = jSONObject.opt("status");
        if (objOpt == null) {
            return null;
        }
        if (objOpt instanceof String) {
            if (((String) objOpt).length() <= 0) {
                objOpt = null;
            }
            return (String) objOpt;
        }
        if (!(objOpt instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject2 = (JSONObject) objOpt;
        String strOptString = jSONObject2.optString("name");
        return strOptString.length() == 0 ? (String) Z42.g(Z42.d(jSONObject2.keys())) : strOptString;
    }

    public static String u(String str, JSONObject jSONObject) {
        Object objOpt = jSONObject.opt(str);
        if ((objOpt instanceof String) && (!AbstractC8011tn2.o((CharSequence) objOpt))) {
            return (String) objOpt;
        }
        return null;
    }

    public static String v(String str, int i, String str2, C5911ly1... c5911ly1Arr) {
        C0724Gy1 c0724Gy1 = new C0724Gy1(3);
        C5911ly1 c5911ly1 = new C5911ly1("to", str2);
        ArrayList arrayList = c0724Gy1.O;
        arrayList.add(c5911ly1);
        arrayList.add(new C5911ly1("player", str2));
        c0724Gy1.a(c5911ly1Arr);
        return p(str, i, (C5911ly1[]) arrayList.toArray(new C5911ly1[arrayList.size()]));
    }
}
