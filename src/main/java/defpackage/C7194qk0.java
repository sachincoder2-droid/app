package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: qk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7194qk0 implements EU1 {
    public static final List d = AbstractC6820pM.i("gemini-3.5-flash-lite", "gemini-3.1-flash-lite", "gemini-flash-latest");
    public final Context a;
    public final C3208br2 b = new C3208br2(C2618Ze0.Z);
    public final C3639dU c = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));

    public C7194qk0(Context context) {
        this.a = context.getApplicationContext();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0215  */
    /* JADX WARN: Code duplicated, block: B:104:0x0223  */
    /* JADX WARN: Code duplicated, block: B:105:0x022d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0238  */
    /* JADX WARN: Code duplicated, block: B:108:0x0242  */
    /* JADX WARN: Code duplicated, block: B:110:0x024a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0251  */
    /* JADX WARN: Code duplicated, block: B:114:0x025a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0292 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0294 A[EDGE_INSN: B:135:0x0294->B:153:0x02f7 BREAK  A[LOOP:1: B:112:0x0254->B:196:0x0254]] */
    /* JADX WARN: Code duplicated, block: B:136:0x029c  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:143:0x02bd A[EDGE_INSN: B:143:0x02bd->B:153:0x02f7 BREAK  A[LOOP:1: B:112:0x0254->B:196:0x0254]] */
    /* JADX WARN: Code duplicated, block: B:144:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:149:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e9 A[EDGE_INSN: B:151:0x02e9->B:153:0x02f7 BREAK  A[LOOP:1: B:112:0x0254->B:196:0x0254]] */
    /* JADX WARN: Code duplicated, block: B:152:0x02f2 A[EDGE_INSN: B:152:0x02f2->B:153:0x02f7 BREAK  A[LOOP:1: B:112:0x0254->B:196:0x0254]] */
    /* JADX WARN: Code duplicated, block: B:155:0x0307  */
    /* JADX WARN: Code duplicated, block: B:157:0x0312  */
    /* JADX WARN: Code duplicated, block: B:159:0x0330  */
    /* JADX WARN: Code duplicated, block: B:161:0x0334  */
    /* JADX WARN: Code duplicated, block: B:164:0x035d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0360  */
    /* JADX WARN: Code duplicated, block: B:167:0x0363  */
    /* JADX WARN: Code duplicated, block: B:168:0x0366  */
    /* JADX WARN: Code duplicated, block: B:181:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x001b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x0169  */
    /* JADX WARN: Code duplicated, block: B:84:0x0184  */
    /* JADX WARN: Code duplicated, block: B:86:0x0187  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fa  */
    public static final String a(C7194qk0 c7194qk0, String str, boolean z, List list, String str2, long j, boolean z2) throws JSONException {
        AbstractC9291ya3 abstractC9291ya3;
        AbstractC9291ya3 abstractC9291ya3B;
        C7997tk0 c7997tk0;
        int i;
        String string;
        String strB;
        String strC;
        int iCharCount;
        int i2;
        int i3;
        boolean z3;
        Object au1;
        C0991Jn0 c0991Jn0E;
        List list2;
        int iCodePointAt;
        long jCurrentTimeMillis;
        boolean z4;
        String strH;
        AU1 au2;
        String strConcat;
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        c7194qk0.getClass();
        String str3 = z2 ? " hedge=1" : "";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            String strX = AbstractC5868ln2.X("models/", str4);
            int i4 = AbstractC8011tn2.u(strX, "gemini-2.5", false) ? 2 : AbstractC8011tn2.u(strX, "gemini-", false) ? 1 : 3;
            C8801wk0 c8801wk0 = C8801wk0.a;
            String strD = Fg3.d(str, i4, z);
            C3208br2 c3208br2 = c7194qk0.b;
            AbstractC9291ya3 abstractC9291ya3B2 = c8801wk0.b(str4, strD, str2, (C4273fq1) c3208br2.getValue());
            if (i4 == 3 || !(abstractC9291ya3B2 instanceof C8533vk0)) {
                abstractC9291ya3 = abstractC9291ya3B2;
            } else {
                C8533vk0 c8533vk0 = (C8533vk0) abstractC9291ya3B2;
                abstractC9291ya3 = abstractC9291ya3B2;
                if (c8533vk0.a == 400 && AbstractC5868ln2.x(c8533vk0.b, "thinking", true)) {
                    abstractC9291ya3B = c8801wk0.b(str4, Fg3.d(str, 3, z), str2, (C4273fq1) c3208br2.getValue());
                }
                if (abstractC9291ya3B instanceof C7997tk0) {
                    if (AbstractC2894ag3.b(abstractC9291ya3B, C8265uk0.a)) {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("TTS respell: nothing answered after " + (System.currentTimeMillis() - j) + "ms" + str3);
                    } else {
                        if (abstractC9291ya3B instanceof C8533vk0) {
                            throw new C6288nN();
                        }
                        C8533vk0 c8533vk1 = (C8533vk0) abstractC9291ya3B;
                        i = c8533vk1.a;
                        String str5 = c8533vk1.b;
                        if (200 > i && i < 300) {
                            try {
                                JSONArray jSONArrayOptJSONArray2 = new JSONObject(str5).optJSONArray("candidates");
                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.optJSONObject(0) : null;
                                String strOptString2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("finishReason") : null;
                                if (strOptString2 == null) {
                                    strOptString2 = "";
                                }
                                if (strOptString2.length() <= 0 || strOptString2.equals("STOP")) {
                                    JSONArray jSONArrayOptJSONArray3 = (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("content")) == null) ? null : jSONObjectOptJSONObject2.optJSONArray("parts");
                                    StringBuilder sb = new StringBuilder();
                                    if (jSONArrayOptJSONArray3 != null) {
                                        int length = jSONArrayOptJSONArray3.length();
                                        for (int i5 = 0; i5 < length; i5++) {
                                            JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray3.optJSONObject(i5);
                                            String strOptString3 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("text") : null;
                                            if (strOptString3 == null) {
                                                strOptString3 = "";
                                            }
                                            sb.append(strOptString3);
                                        }
                                    }
                                    string = sb.toString();
                                    if (!(!AbstractC8011tn2.o(string))) {
                                    }
                                    if (string == null) {
                                        strB = Fg3.b(AbstractC5868ln2.t0(AbstractC8271ul2.b(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(string, "```", " ", false), "<<<", " ", false), ">>>", " ", false).replace('\n', ' ').replace('\r', ' ').replace('\t', ' ')), '\"', '\'', '`', ' '));
                                        if (strB.length() == 0) {
                                            au1 = new BU1("empty");
                                        } else if (!Fg3.c(strB).equals(Fg3.c(Fg3.b(str)))) {
                                            au1 = new BU1("digits");
                                        } else if (strB.length() > (str.length() * 4) + 8) {
                                            au1 = new BU1("too_long");
                                        } else if (strB.length() * 4 < str.length()) {
                                            strC = AbstractC6101mf3.c(strB);
                                            if (strC == null) {
                                                iCharCount = 0;
                                                i2 = 0;
                                                i3 = 0;
                                                while (true) {
                                                    if (iCharCount < strC.length()) {
                                                        if (i2 > 0) {
                                                            z3 = false;
                                                        } else {
                                                            if (z) {
                                                                au1 = new BU1("roman_left:name");
                                                                break;
                                                            }
                                                            C6594oW1 c6594oW1 = C6326nW1.a;
                                                            c0991Jn0E = C6326nW1.e(strC, true);
                                                            list2 = (List) c0991Jn0E.Q;
                                                            if (list2.isEmpty()) {
                                                                Map map = AbstractC8271ul2.a;
                                                                strC = (String) c0991Jn0E.R;
                                                                if (AbstractC8271ul2.f(strC)) {
                                                                    strC = null;
                                                                }
                                                            } else {
                                                                strC = null;
                                                            }
                                                            if (strC == null) {
                                                                au1 = new BU1(AbstractC6494o8.j("roman_left:", Math.max(list2.size(), 1)));
                                                                break;
                                                            }
                                                            z3 = true;
                                                        }
                                                        if (i3 == 0 && !z3) {
                                                            au1 = new BU1("no_devanagari");
                                                            break;
                                                        }
                                                        if (!AbstractC8271ul2.a(strC)) {
                                                            au1 = new AU1(strC, z3);
                                                            break;
                                                        }
                                                        au1 = new BU1("wake_word");
                                                        break;
                                                    }
                                                    iCodePointAt = Character.codePointAt(strC, iCharCount);
                                                    iCharCount += Character.charCount(iCodePointAt);
                                                    if (!Character.isLetter(iCodePointAt)) {
                                                        if (2304 > iCodePointAt && iCodePointAt < 2432) {
                                                            i3++;
                                                        } else {
                                                            if ((97 > iCodePointAt || iCodePointAt >= 123) && (65 > iCodePointAt || iCodePointAt >= 91)) {
                                                                au1 = new BU1("other_script");
                                                                break;
                                                            }
                                                            i2++;
                                                        }
                                                    }
                                                }
                                            } else {
                                                au1 = new BU1("other_script");
                                            }
                                        } else {
                                            au1 = new BU1("too_short");
                                        }
                                    } else {
                                        try {
                                            jSONArrayOptJSONArray = new JSONObject(str5).optJSONArray("candidates");
                                            if (jSONArrayOptJSONArray != null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                                                strOptString = null;
                                            } else {
                                                strOptString = jSONObjectOptJSONObject.optString("finishReason");
                                            }
                                            if (strOptString == null) {
                                                strOptString = "";
                                            }
                                            if (strOptString.length() > 0 || strOptString.equals("STOP")) {
                                                strConcat = "no_text";
                                            } else {
                                                strConcat = "cut_off:".concat(AbstractC5868ln2.p0(20, strOptString.toLowerCase(Locale.ROOT)));
                                            }
                                        } catch (Exception unused) {
                                            strConcat = "unreadable";
                                        }
                                        au1 = new BU1(strConcat);
                                    }
                                    jCurrentTimeMillis = System.currentTimeMillis() - j;
                                    File file2 = AbstractC3806e6.a;
                                    z4 = au1 instanceof AU1;
                                    if (z4) {
                                        int length2 = str.length();
                                        String str6 = ((AU1) au1).b ? " table=1" : "";
                                        StringBuilder sbM = AbstractC0094Ax.m("TTS respell via ", str4, " in ", jCurrentTimeMillis);
                                        sbM.append("ms chars=");
                                        sbM.append(length2);
                                        sbM.append(" accepted=true");
                                        sbM.append(str6);
                                        sbM.append(str3);
                                        strH = sbM.toString();
                                    } else {
                                        if (au1 instanceof BU1) {
                                            throw new C6288nN();
                                        }
                                        int length3 = str.length();
                                        StringBuilder sb2 = new StringBuilder("TTS respell rejected why=");
                                        AbstractC0707Gu0.p(sb2, ((BU1) au1).a, " via ", str4, " in ");
                                        sb2.append(jCurrentTimeMillis);
                                        sb2.append("ms chars=");
                                        sb2.append(length3);
                                        strH = NK.h(sb2, " accepted=false", str3);
                                    }
                                    AbstractC3806e6.c(strH);
                                    if (z4) {
                                        au2 = (AU1) au1;
                                    } else {
                                        au2 = null;
                                    }
                                    if (au2 != null) {
                                        return au2.a;
                                    }
                                }
                            } catch (Exception unused2) {
                            }
                            string = null;
                            if (string == null) {
                                strB = Fg3.b(AbstractC5868ln2.t0(AbstractC8271ul2.b(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(string, "```", " ", false), "<<<", " ", false), ">>>", " ", false).replace('\n', ' ').replace('\r', ' ').replace('\t', ' ')), '\"', '\'', '`', ' '));
                                if (strB.length() == 0) {
                                    au1 = new BU1("empty");
                                } else if (!Fg3.c(strB).equals(Fg3.c(Fg3.b(str)))) {
                                    au1 = new BU1("digits");
                                } else if (strB.length() > (str.length() * 4) + 8) {
                                    au1 = new BU1("too_long");
                                } else if (strB.length() * 4 < str.length()) {
                                    strC = AbstractC6101mf3.c(strB);
                                    if (strC == null) {
                                        iCharCount = 0;
                                        i2 = 0;
                                        i3 = 0;
                                        while (true) {
                                            if (iCharCount < strC.length()) {
                                                if (i2 > 0) {
                                                    z3 = false;
                                                } else {
                                                    if (z) {
                                                        au1 = new BU1("roman_left:name");
                                                        break;
                                                    }
                                                    C6594oW1 c6594oW2 = C6326nW1.a;
                                                    c0991Jn0E = C6326nW1.e(strC, true);
                                                    list2 = (List) c0991Jn0E.Q;
                                                    if (list2.isEmpty()) {
                                                        Map map2 = AbstractC8271ul2.a;
                                                        strC = (String) c0991Jn0E.R;
                                                        if (AbstractC8271ul2.f(strC)) {
                                                            strC = null;
                                                        }
                                                    } else {
                                                        strC = null;
                                                    }
                                                    if (strC == null) {
                                                        au1 = new BU1(AbstractC6494o8.j("roman_left:", Math.max(list2.size(), 1)));
                                                        break;
                                                    }
                                                    z3 = true;
                                                }
                                                if (i3 == 0) {
                                                    if (!AbstractC8271ul2.a(strC)) {
                                                        au1 = new AU1(strC, z3);
                                                        break;
                                                    }
                                                    au1 = new BU1("wake_word");
                                                    break;
                                                }
                                                if (!AbstractC8271ul2.a(strC)) {
                                                    au1 = new AU1(strC, z3);
                                                    break;
                                                }
                                                au1 = new BU1("wake_word");
                                                break;
                                            }
                                            iCodePointAt = Character.codePointAt(strC, iCharCount);
                                            iCharCount += Character.charCount(iCodePointAt);
                                            if (!Character.isLetter(iCodePointAt)) {
                                                if (2304 > iCodePointAt) {
                                                }
                                                if (97 > iCodePointAt) {
                                                    au1 = new BU1("other_script");
                                                    break;
                                                }
                                                au1 = new BU1("other_script");
                                                break;
                                                i2++;
                                            }
                                        }
                                    } else {
                                        au1 = new BU1("other_script");
                                    }
                                } else {
                                    au1 = new BU1("too_short");
                                }
                            } else {
                                jSONArrayOptJSONArray = new JSONObject(str5).optJSONArray("candidates");
                                if (jSONArrayOptJSONArray != null) {
                                    strOptString = null;
                                } else {
                                    strOptString = null;
                                }
                                if (strOptString == null) {
                                    strOptString = "";
                                }
                                if (strOptString.length() > 0) {
                                    strConcat = "no_text";
                                } else {
                                    strConcat = "no_text";
                                }
                                au1 = new BU1(strConcat);
                            }
                            jCurrentTimeMillis = System.currentTimeMillis() - j;
                            File file3 = AbstractC3806e6.a;
                            z4 = au1 instanceof AU1;
                            if (z4) {
                                int length4 = str.length();
                                if (((AU1) au1).b) {
                                }
                                StringBuilder sbM2 = AbstractC0094Ax.m("TTS respell via ", str4, " in ", jCurrentTimeMillis);
                                sbM2.append("ms chars=");
                                sbM2.append(length4);
                                sbM2.append(" accepted=true");
                                sbM2.append(str6);
                                sbM2.append(str3);
                                strH = sbM2.toString();
                            } else {
                                if (au1 instanceof BU1) {
                                    throw new C6288nN();
                                }
                                int length5 = str.length();
                                StringBuilder sb3 = new StringBuilder("TTS respell rejected why=");
                                AbstractC0707Gu0.p(sb3, ((BU1) au1).a, " via ", str4, " in ");
                                sb3.append(jCurrentTimeMillis);
                                sb3.append("ms chars=");
                                sb3.append(length5);
                                strH = NK.h(sb3, " accepted=false", str3);
                            }
                            AbstractC3806e6.c(strH);
                            if (z4) {
                                au2 = (AU1) au1;
                            } else {
                                au2 = null;
                            }
                            if (au2 != null) {
                                return au2.a;
                            }
                        }
                    }
                    return null;
                }
                c7997tk0 = (C7997tk0) abstractC9291ya3B;
                if (!AbstractC2894ag3.b(c7997tk0.a, "model_denied")) {
                    File file4 = AbstractC3806e6.a;
                    AbstractC3806e6.c("TTS respell refused by the relay (" + c7997tk0.a + ")" + str3);
                    return null;
                }
            }
            abstractC9291ya3B = abstractC9291ya3;
            if (abstractC9291ya3B instanceof C7997tk0) {
                if (AbstractC2894ag3.b(abstractC9291ya3B, C8265uk0.a)) {
                    File file5 = AbstractC3806e6.a;
                    AbstractC3806e6.c("TTS respell: nothing answered after " + (System.currentTimeMillis() - j) + "ms" + str3);
                } else {
                    if (abstractC9291ya3B instanceof C8533vk0) {
                        throw new C6288nN();
                    }
                    C8533vk0 c8533vk2 = (C8533vk0) abstractC9291ya3B;
                    i = c8533vk2.a;
                    String str7 = c8533vk2.b;
                    if (200 > i) {
                    }
                }
                return null;
            }
            c7997tk0 = (C7997tk0) abstractC9291ya3B;
            if (!AbstractC2894ag3.b(c7997tk0.a, "model_denied")) {
                File file6 = AbstractC3806e6.a;
                AbstractC3806e6.c("TTS respell refused by the relay (" + c7997tk0.a + ")" + str3);
                return null;
            }
        }
        File file7 = AbstractC3806e6.a;
        AbstractC3806e6.c("TTS respell: no model answered after " + (System.currentTimeMillis() - j) + "ms" + str3);
        return null;
    }

    public final Object b(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C6926pk0(this, str, z, null), interfaceC4174fU);
    }
}
