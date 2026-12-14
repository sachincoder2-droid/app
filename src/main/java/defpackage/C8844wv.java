package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: wv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8844wv {
    public static final C8844wv a = new C8844wv();
    public static final List b = AbstractC6820pM.i("gemini-3.5-flash-lite", "gemini-3.1-flash-lite", "gemini-2.5-flash-lite", "gemini-flash-latest");
    public static final C3639dU c = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final C3208br2 d = new C3208br2(C2921an.Y);

    public static final C7772sv a(String str, String str2) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("contents", new JSONArray().put(AbstractC0094Ax.p("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", str2)))));
        jSONObject.put("generationConfig", new JSONObject().put("maxOutputTokens", 16).put("temperature", 0));
        String string = jSONObject.toString();
        Iterator it = b.iterator();
        String strConcat = "no model answered";
        while (true) {
            String str3 = null;
            if (!it.hasNext()) {
                return new C7772sv(null, "", strConcat);
            }
            String str4 = (String) it.next();
            AbstractC9291ya3 abstractC9291ya3B = C8801wk0.a.b(str4, string, str, (C4273fq1) d.getValue());
            if (abstractC9291ya3B instanceof C7997tk0) {
                return new C7772sv(null, str4, AbstractC1329Mu.h("relay ", ((C7997tk0) abstractC9291ya3B).a));
            }
            if (abstractC9291ya3B instanceof C8265uk0) {
                strConcat = str4.concat(" no response");
            } else if (abstractC9291ya3B instanceof C8533vk0) {
                C8533vk0 c8533vk0 = (C8533vk0) abstractC9291ya3B;
                int i = c8533vk0.a;
                if (200 <= i && i < 300) {
                    try {
                        JSONArray jSONArrayOptJSONArray2 = new JSONObject(c8533vk0.b).optJSONArray("candidates");
                        if (jSONArrayOptJSONArray2 != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("parts")) != null && (jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(0)) != null && (strOptString = jSONObjectOptJSONObject3.optString("text")) != null && (!AbstractC8011tn2.o(strOptString))) {
                            str3 = strOptString;
                        }
                    } catch (Exception unused) {
                    }
                    return new C7772sv(str3, str4, str3 == null ? str4.concat(" empty reply") : "");
                }
                strConcat = AbstractC6494o8.k(str4, i, " http ");
                int i2 = c8533vk0.a;
                if (i2 != 404 && i2 != 400 && i2 != 429 && i2 != 500 && i2 != 502 && i2 != 503) {
                    return new C7772sv(null, str4, strConcat);
                }
            } else {
                continue;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d7  */
    public final Enum b(String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        C8040tv c8040tv;
        String str4;
        C8844wv c8844wv;
        EnumC4827hv enumC4827hv;
        String str5;
        String str6;
        String string;
        String strT0;
        if (interfaceC4174fU instanceof C8040tv) {
            c8040tv = (C8040tv) interfaceC4174fU;
            int i = c8040tv.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8040tv.V = i - Integer.MIN_VALUE;
            } else {
                c8040tv = new C8040tv(this, interfaceC4174fU);
            }
        } else {
            c8040tv = new C8040tv(this, interfaceC4174fU);
        }
        Object obj = c8040tv.T;
        XU xu = XU.O;
        int i2 = c8040tv.V;
        EnumC4827hv enumC4827hv2 = EnumC4827hv.Q;
        if (i2 == 0) {
            Gg3.i(obj);
            String string2 = AbstractC5868ln2.s0(str3).toString();
            if (string2.length() == 0) {
                return enumC4827hv2;
            }
            EnumC4827hv enumC4827hv3 = AbstractC1541Ov.c(string2).a;
            if (enumC4827hv3 != null) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("CALL brain not asked — list=" + enumC4827hv3 + " heard=\"" + AbstractC5868ln2.p0(60, string2) + "\"");
                return enumC4827hv3;
            }
            if (str.length() == 0) {
                C0432Ed1 c0432Ed1 = C8648wA0.a;
                if (!C8648wA0.a()) {
                    File file2 = AbstractC3806e6.a;
                    AbstractC0094Ax.v("CALL brain unavailable (no key, no relay) — list=none heard=\"", AbstractC5868ln2.p0(60, string2), "\"");
                    return enumC4827hv2;
                }
            }
            C8576vv c8576vv = new C8576vv(AbstractC5030if3.c(c, null, new C8308uv(str, str2, string2, null), 3), null);
            c8040tv.R = this;
            c8040tv.S = string2;
            c8040tv.V = 1;
            Object objQ = AbstractC6885pb3.q(3000L, c8576vv, c8040tv);
            if (objQ == xu) {
                return xu;
            }
            str4 = string2;
            obj = objQ;
            c8844wv = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = c8040tv.S;
            c8844wv = c8040tv.R;
            Gg3.i(obj);
        }
        C7772sv c7772sv = (C7772sv) obj;
        String str7 = c7772sv != null ? c7772sv.a : null;
        c8844wv.getClass();
        if (str7 == null || (string = AbstractC5868ln2.s0(str7).toString()) == null || (strT0 = AbstractC5868ln2.t0(string.toLowerCase(Locale.ROOT), '\"', '\'', '.', '!', ' ', '\n')) == null) {
            enumC4827hv = null;
        } else {
            List listN = Z42.n(new HE2(LQ1.c(new LQ1("[a-z_]+"), strT0), C9616zn.e0));
            if (listN.contains("accept")) {
                enumC4827hv = EnumC4827hv.O;
            } else if (listN.contains("reject")) {
                enumC4827hv = EnumC4827hv.P;
            } else if (listN.contains("none") || listN.contains("ignore")) {
                enumC4827hv = enumC4827hv2;
            } else {
                enumC4827hv = null;
            }
        }
        if (enumC4827hv != null) {
            Set set = AbstractC2273Vw.a;
            if (enumC4827hv != enumC4827hv2) {
                List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(str4)), new char[]{' '}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listD0) {
                    if (((String) obj2).length() > 0) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    File file3 = AbstractC3806e6.a;
                    if (c7772sv != null) {
                        str6 = c7772sv.b;
                    } else {
                        str6 = null;
                    }
                    String strP0 = AbstractC5868ln2.p0(60, str4);
                    StringBuilder sb = new StringBuilder("CALL brain=");
                    sb.append(enumC4827hv);
                    sb.append(" REFUSED — no word in it is about a call, model=");
                    sb.append(str6);
                    sb.append(" heard=\"");
                    AbstractC0094Ax.z(sb, strP0, "\"");
                    enumC4827hv = enumC4827hv2;
                } else {
                    C5911ly1 c5911ly1 = AbstractC2169Uw.a[enumC4827hv.ordinal()] == 1 ? new C5911ly1(AbstractC2273Vw.a, AbstractC2273Vw.b) : new C5911ly1(AbstractC2273Vw.c, AbstractC2273Vw.d);
                    Set set2 = (Set) c5911ly1.O;
                    List list = (List) c5911ly1.P;
                    if (arrayList.isEmpty()) {
                        File file4 = AbstractC3806e6.a;
                        if (c7772sv != null) {
                            str6 = c7772sv.b;
                        } else {
                            str6 = null;
                        }
                        String strP1 = AbstractC5868ln2.p0(60, str4);
                        StringBuilder sb2 = new StringBuilder("CALL brain=");
                        sb2.append(enumC4827hv);
                        sb2.append(" REFUSED — no word in it is about a call, model=");
                        sb2.append(str6);
                        sb2.append(" heard=\"");
                        AbstractC0094Ax.z(sb2, strP1, "\"");
                        enumC4827hv = enumC4827hv2;
                    } else {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str8 = (String) it.next();
                                if (!set2.contains(str8)) {
                                    if (!(list instanceof Collection) || !list.isEmpty()) {
                                        Iterator it2 = list.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                continue;
                                            } else if (AbstractC8011tn2.u(str8, (String) it2.next(), false)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                File file5 = AbstractC3806e6.a;
                                if (c7772sv != null) {
                                    str6 = c7772sv.b;
                                } else {
                                    str6 = null;
                                }
                                String strP2 = AbstractC5868ln2.p0(60, str4);
                                StringBuilder sb3 = new StringBuilder("CALL brain=");
                                sb3.append(enumC4827hv);
                                sb3.append(" REFUSED — no word in it is about a call, model=");
                                sb3.append(str6);
                                sb3.append(" heard=\"");
                                AbstractC0094Ax.z(sb3, strP2, "\"");
                                enumC4827hv = enumC4827hv2;
                            }
                        }
                    }
                }
            }
        }
        if (enumC4827hv != null) {
            File file6 = AbstractC3806e6.a;
            String str9 = c7772sv != null ? c7772sv.b : null;
            String strP3 = AbstractC5868ln2.p0(60, str4);
            StringBuilder sb4 = new StringBuilder("CALL brain=");
            sb4.append(enumC4827hv);
            sb4.append(" list=none model=");
            sb4.append(str9);
            sb4.append(r11);
            AbstractC0094Ax.z(sb4, strP3, "\"");
            return enumC4827hv;
        }
        File file7 = AbstractC3806e6.a;
        if (c7772sv == null || (str5 = c7772sv.c) == null) {
            str5 = "no reply in 3000ms";
        }
        AbstractC3806e6.c("CALL brain unavailable (" + str5 + ") — list=none heard=\"" + AbstractC5868ln2.p0(60, str4) + "\"");
        return enumC4827hv2;
    }
}
