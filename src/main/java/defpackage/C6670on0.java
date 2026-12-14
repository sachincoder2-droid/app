package defpackage;

import android.content.Context;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: on0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6670on0 implements InterfaceC3035bC2 {
    public static final List g = AbstractC6820pM.i("password", "passwd", "\"otp\"", "api_key", "apikey", "secret", "\"pin\"", "cvv", "token");
    public final C6734p21 a;
    public final Context b;
    public final C3208br2 c = new C3208br2(new C4260fn0(this, 0));
    public final C3208br2 d = new C3208br2(new C4260fn0(this, 1));
    public final ArrayList e;
    public final C3208br2 f;

    public C6670on0(C6734p21 c6734p21, Context context) {
        this.a = c6734p21;
        this.b = context;
        List listI = AbstractC6820pM.i(C7854tC2.a("kpi_log"), C7854tC2.a("generate_n8n_workflow"), C7854tC2.a("send_webhook"));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(((JSONObject) it.next()).getString("name"));
        }
        this.e = arrayList;
        this.f = new C3208br2(C2618Ze0.g0);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x005f  */
    public static String h(C7604sH0 c7604sH0, List list, C5911ly1 c5911ly1) {
        String strConcat;
        String strConcat2;
        List list2 = C6533oH0.a;
        String strA = C6533oH0.a(((Number) c5911ly1.O).longValue(), ((Number) c5911ly1.P).longValue());
        EnumC8408vH0 enumC8408vH0 = EnumC8408vH0.LEADS;
        Map map = c7604sH0.c;
        String strE = C8140uH0.e((Double) map.get(enumC8408vH0));
        String strD = C8140uH0.d((Double) map.get(EnumC8408vH0.SPEND));
        String strD2 = C8140uH0.d(c7604sH0.d);
        Double d = c7604sH0.f;
        if (d != null) {
            strConcat = String.format(Locale.ENGLISH, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d.doubleValue() * ((double) 100))}, 1)).concat("%");
            if (strConcat == null) {
                strConcat = "data nahi";
            }
        } else {
            strConcat = "data nahi";
        }
        String strQ = AbstractC6552oM.Q(c7604sH0.h, ", ", null, null, null, 62);
        if (AbstractC8011tn2.o(strQ)) {
            strQ = "-";
        }
        String strH = C8140uH0.h(c7604sH0);
        if (strH == null || (strConcat2 = strH.concat(" ")) == null) {
            strConcat2 = "";
        }
        String strConcat3 = list.isEmpty() ? "Koi alert nahi." : "Alerts: ".concat(AbstractC6552oM.Q(list, " ", null, null, C3169bi0.l0, 30));
        StringBuilder sbC = AbstractC2868ab2.c(strA, ": leads ", strE, ", spend ", strD);
        AbstractC0707Gu0.p(sbC, ", cost per lead ", strD2, ", conversion rate ", strConcat);
        sbC.append(". Source: ");
        sbC.append((Object) strQ);
        sbC.append(". ");
        sbC.append(strConcat2);
        return NK.h(sbC, strConcat3, " 'data nahi' ka matlab wo number bataya hi nahi gaya - 0 mat samajhna.");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.e;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        int iHashCode = str.hashCode();
        if (iHashCode != -514981847) {
            if (iHashCode != -355048256) {
                if (iHashCode == -83204092 && str.equals("generate_n8n_workflow")) {
                    return g(jSONObject, interfaceC4174fU);
                }
            } else if (str.equals("send_webhook")) {
                return j(jSONObject, interfaceC4174fU);
            }
        } else if (str.equals("kpi_log")) {
            return f(jSONObject, interfaceC4174fU);
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("kpi_log"), C7854tC2.a("generate_n8n_workflow"), C7854tC2.a("send_webhook"));
    }

    public final EH0 d() {
        return (EH0) this.d.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x019e  */
    /* JADX WARN: Code duplicated, block: B:54:0x01db  */
    /* JADX WARN: Code duplicated, block: B:56:0x0244 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0245  */
    /* JADX WARN: Code duplicated, block: B:60:0x027b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0290  */
    /* JADX WARN: Code duplicated, block: B:63:0x0296  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0245 -> B:58:0x0251). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(org.json.JSONObject r44, defpackage.C5625ku r45, long r46, defpackage.InterfaceC4174fU r48) {
        /*
            Method dump skipped, instruction units count: 965
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6670on0.e(org.json.JSONObject, ku, long, fU):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0337  */
    /* JADX WARN: Code duplicated, block: B:131:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:135:0x0498 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x0499  */
    /* JADX WARN: Code duplicated, block: B:147:0x051b  */
    /* JADX WARN: Code duplicated, block: B:149:0x052a  */
    /* JADX WARN: Code duplicated, block: B:163:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:166:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:171:0x0629 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:172:0x062a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0638  */
    /* JADX WARN: Code duplicated, block: B:176:0x063c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0646  */
    /* JADX WARN: Code duplicated, block: B:179:0x0649  */
    /* JADX WARN: Code duplicated, block: B:182:0x065d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0669  */
    /* JADX WARN: Code duplicated, block: B:190:0x0679  */
    /* JADX WARN: Code duplicated, block: B:192:0x067d  */
    /* JADX WARN: Code duplicated, block: B:194:0x069b  */
    /* JADX WARN: Code duplicated, block: B:195:0x069d  */
    /* JADX WARN: Code duplicated, block: B:197:0x06a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:198:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:204:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:206:0x0710 A[LOOP:0: B:180:0x064e->B:206:0x0710, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x0719  */
    /* JADX WARN: Code duplicated, block: B:214:0x0741  */
    /* JADX WARN: Code duplicated, block: B:224:0x0775  */
    /* JADX WARN: Code duplicated, block: B:229:0x078f  */
    /* JADX WARN: Code duplicated, block: B:230:0x0793  */
    /* JADX WARN: Code duplicated, block: B:233:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:235:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:238:0x0665 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0439 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x052f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x011f  */
    /* JADX WARN: Code duplicated, block: B:30:0x012d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0131  */
    /* JADX WARN: Code duplicated, block: B:34:0x015b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0161  */
    /* JADX WARN: Code duplicated, block: B:40:0x0171  */
    /* JADX WARN: Code duplicated, block: B:43:0x017b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0183  */
    /* JADX WARN: Code duplicated, block: B:48:0x0193  */
    /* JADX WARN: Code duplicated, block: B:51:0x019c  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x0499 -> B:137:0x04a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0274 -> B:85:0x0279). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x02e3 -> B:92:0x02dd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(org.json.JSONObject r44, defpackage.InterfaceC4174fU r45) {
        /*
            Method dump skipped, instruction units count: 2098
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6670on0.f(org.json.JSONObject, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object g(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5330jn0 c5330jn0;
        C6670on0 c6670on0;
        JSONObject jSONObject2;
        if (interfaceC4174fU instanceof C5330jn0) {
            c5330jn0 = (C5330jn0) interfaceC4174fU;
            int i = c5330jn0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5330jn0.V = i - Integer.MIN_VALUE;
            } else {
                c5330jn0 = new C5330jn0(this, interfaceC4174fU);
            }
        } else {
            c5330jn0 = new C5330jn0(this, interfaceC4174fU);
        }
        Object objA = c5330jn0.T;
        XU xu = XU.O;
        int i2 = c5330jn0.V;
        if (i2 == 0) {
            Gg3.i(objA);
            C9644zu c9644zu = (C9644zu) this.c.getValue();
            c5330jn0.R = this;
            c5330jn0.S = jSONObject;
            c5330jn0.V = 1;
            objA = c9644zu.a(c5330jn0);
            if (objA == xu) {
                return xu;
            }
            c6670on0 = this;
            jSONObject2 = jSONObject;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONObject2 = c5330jn0.S;
            c6670on0 = c5330jn0.R;
            Gg3.i(objA);
        }
        C5625ku c5625ku = (C5625ku) objA;
        String strReplace = AbstractC0094Ax.j("template", jSONObject2).toLowerCase(Locale.ROOT).replace(' ', '_');
        String str = (String) AbstractC2915al1.a().get(strReplace);
        String strJ = AbstractC0094Ax.j("description", jSONObject2);
        if (strJ.length() == 0 && str == null) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Workflow kya kare? Batao, ya template chuno: ", AbstractC6552oM.Q(AbstractC2915al1.a().keySet(), ", ", null, null, null, 62), "."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        String strH = null;
        String strConcat = str != null ? "STARTING TEMPLATE: ".concat(str) : null;
        String str2 = strJ.length() > 0 ? strJ : null;
        String strConcat2 = str2 != null ? "WHAT THE USER ASKED FOR (this wins over the template): ".concat(str2) : null;
        if (c5625ku != null) {
            String str3 = c5625ku.c;
            strH = NK.h(new StringBuilder("BUSINESS: "), c5625ku.b, AbstractC8011tn2.o(str3) ? "" : ", ".concat(str3));
        }
        String strQ = AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{strConcat, strConcat2, strH}), "\n", null, null, null, 62);
        if (AbstractC8011tn2.o(strJ)) {
            strJ = strReplace.replace('_', ' ');
        }
        C7586sC2 c7586sC2F = c6670on0.a.f(new DW0(17, AbstractC5868ln2.p0(60, strJ), null, null, null, 0, null, strQ, 0L, 0, 0, null, null, 0, null, 32636), true);
        if (c7586sC2F == null) {
            return AbstractC0094Ax.r("success", "message", "n8n workflow bana rahi hoon - ek minute me JSON file ke saath aati hoon.", true);
        }
        JSONObject jSONObjectJ = AbstractC7896tN0.j("success", false);
        jSONObjectJ.put("message", c7586sC2F.a);
        String str4 = c7586sC2F.b;
        if (str4 != null && !AbstractC8011tn2.o(str4)) {
            jSONObjectJ.put("_reason", str4);
        }
        return jSONObjectJ;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x036e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0375  */
    /* JADX WARN: Code duplicated, block: B:104:0x037a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0395  */
    /* JADX WARN: Code duplicated, block: B:109:0x039f  */
    /* JADX WARN: Code duplicated, block: B:110:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:119:0x0407  */
    /* JADX WARN: Code duplicated, block: B:122:0x041f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0440  */
    /* JADX WARN: Code duplicated, block: B:129:0x045a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0479  */
    /* JADX WARN: Code duplicated, block: B:135:0x049b A[LOOP:1: B:133:0x0495->B:135:0x049b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:141:0x050b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0546  */
    /* JADX WARN: Code duplicated, block: B:147:0x054c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0556 A[LOOP:3: B:148:0x0550->B:150:0x0556, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x0580  */
    /* JADX WARN: Code duplicated, block: B:155:0x0588  */
    /* JADX WARN: Code duplicated, block: B:156:0x058a  */
    /* JADX WARN: Code duplicated, block: B:158:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:159:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:163:0x05db  */
    /* JADX WARN: Code duplicated, block: B:164:0x05de  */
    /* JADX WARN: Code duplicated, block: B:168:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:170:0x0606  */
    /* JADX WARN: Code duplicated, block: B:172:0x0650  */
    /* JADX WARN: Code duplicated, block: B:174:0x066b  */
    /* JADX WARN: Code duplicated, block: B:176:0x03d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x03db A[EDGE_INSN: B:177:0x03db->B:114:0x03db BREAK  A[LOOP:0: B:93:0x033b->B:179:0x033b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0359 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0531 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0505 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x027d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x01d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:50:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x0214  */
    /* JADX WARN: Code duplicated, block: B:74:0x0250  */
    /* JADX WARN: Code duplicated, block: B:76:0x026d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0275  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a0 A[LOOP:6: B:82:0x029a->B:84:0x02a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x02fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:91:0x0330  */
    /* JADX WARN: Code duplicated, block: B:95:0x0347  */
    /* JADX WARN: Code duplicated, block: B:99:0x035f  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x045a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:132:0x0479, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:138:0x04e9, please report this as an issue */
    public final Object i(C5625ku c5625ku, String str, long j, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5598kn0 c5598kn0;
        C5911ly1 c5911ly1C;
        Object objH;
        C6670on0 c6670on0;
        List list;
        C5625ku c5625ku2;
        C5911ly1 c5911ly1;
        C6670on0 c6670on1;
        List list2;
        C7604sH0 c7604sH0;
        C7604sH0 c7604sH1;
        Iterable<JK0> iterable;
        int i;
        String str2;
        long jLongValue;
        long j2;
        String strH;
        long jLongValue2;
        long jLongValue3;
        Iterator it;
        String str3;
        String str4;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Integer num;
        C5911ly1 c5911ly2;
        List list3;
        int i2;
        C7604sH0 c7604sH2;
        String str5;
        C7604sH0 c7604sH3;
        List list4;
        C6670on0 c6670on2;
        LinkedHashMap linkedHashMap3;
        C8140uH0 c8140uH0;
        String lowerCase;
        Object arrayList;
        C6801pH0 c6801pH0;
        Map map;
        StringBuilder sb;
        C7604sH0 c7604sH4;
        int i3;
        String strA;
        Map map2;
        C2974b0 c2974b0K;
        C6670on0 c6670on3;
        C5911ly1 c5911ly3;
        String strH2;
        C7604sH0 c7604sH5;
        Double d;
        List<C7069qH0> list5;
        String strConcat;
        String strQ;
        String string;
        List list6;
        String str6;
        String str7;
        String strConcat2;
        JSONObject jSONObjectR;
        EnumC8408vH0 enumC8408vH0;
        String strG;
        EnumC8408vH0 enumC8408vH1;
        Double d2;
        Double dC;
        String strE;
        String str8;
        C5625ku c5625ku3 = c5625ku;
        if (interfaceC4174fU instanceof C5598kn0) {
            c5598kn0 = (C5598kn0) interfaceC4174fU;
            int i4 = c5598kn0.f0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c5598kn0.f0 = i4 - Integer.MIN_VALUE;
            } else {
                c5598kn0 = new C5598kn0(this, interfaceC4174fU);
            }
        } else {
            c5598kn0 = new C5598kn0(this, interfaceC4174fU);
        }
        Object objH2 = c5598kn0.d0;
        XU xu = XU.O;
        int i5 = c5598kn0.f0;
        C8140uH0 c8140uH1 = C8140uH0.a;
        String str9 = "nothing_to_do";
        String str10 = "_reason";
        String str11 = "message";
        String str12 = "success";
        if (i5 != 0) {
            if (i5 == 1) {
                C5911ly1 c5911ly4 = (C5911ly1) c5598kn0.T;
                C5625ku c5625ku4 = (C5625ku) c5598kn0.S;
                c6670on0 = c5598kn0.R;
                Gg3.i(objH2);
                c5911ly1C = c5911ly4;
                c5625ku3 = c5625ku4;
                objH = objH2;
            } else if (i5 == 2) {
                List list7 = (List) c5598kn0.X;
                c7604sH1 = (C7604sH0) c5598kn0.W;
                C7604sH0 c7604sH6 = (C7604sH0) c5598kn0.V;
                list = c5598kn0.U;
                C5911ly1 c5911ly5 = (C5911ly1) c5598kn0.T;
                c5625ku2 = (C5625ku) c5598kn0.S;
                c6670on1 = c5598kn0.R;
                Gg3.i(objH2);
                list2 = list7;
                c5911ly1 = c5911ly5;
                c7604sH0 = c7604sH6;
                iterable = (Iterable) objH2;
                if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    i = 0;
                    for (JK0 jk0 : iterable) {
                        jLongValue = ((Number) c5911ly1.O).longValue();
                        long jLongValue4 = ((Number) c5911ly1.P).longValue();
                        String str13 = str11;
                        j2 = jk0.m;
                        if (jLongValue > j2 && j2 <= jLongValue4 && (i = i + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                        str11 = str13;
                    }
                    str2 = str11;
                } else {
                    str2 = "message";
                    i = 0;
                }
                strH = AbstractC1329Mu.h("Marketing numbers: ", c5625ku2.b);
                if (!(!c7604sH1.c.isEmpty())) {
                    c7604sH1 = null;
                }
                jLongValue2 = ((Number) c5911ly1.O).longValue();
                List list8 = list2;
                jLongValue3 = ((Number) c5911ly1.P).longValue();
                ArrayList arrayList2 = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    String str14 = str12;
                    Object next = it.next();
                    Iterator it2 = it;
                    c6801pH0 = (C6801pH0) next;
                    String str15 = strH;
                    C5911ly1 c5911ly6 = c5911ly1;
                    if (c6801pH0.f < jLongValue2 && c6801pH0.g <= jLongValue3) {
                        arrayList2.add(next);
                    }
                    it = it2;
                    strH = str15;
                    str12 = str14;
                    c5911ly1 = c5911ly6;
                }
                str3 = strH;
                C5911ly1 c5911ly7 = c5911ly1;
                str4 = str12;
                linkedHashMap = new LinkedHashMap();
                for (Object obj : arrayList2) {
                    lowerCase = AbstractC5868ln2.s0(((C6801pH0) obj).e).toString().toLowerCase(Locale.ROOT);
                    if (lowerCase.length() == 0) {
                        lowerCase = "other";
                    }
                    arrayList = linkedHashMap.get(lowerCase);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(lowerCase, arrayList);
                    }
                    ((List) arrayList).add(obj);
                }
                linkedHashMap2 = new LinkedHashMap(PU0.f(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(entry.getKey(), C8140uH0.i((List) entry.getValue(), jLongValue2, jLongValue3));
                }
                num = new Integer(i);
                EH0 eh0D = c6670on1.d();
                c5598kn0.R = c6670on1;
                c5911ly2 = c5911ly7;
                c5598kn0.S = c5911ly2;
                c5598kn0.T = c7604sH0;
                list3 = list8;
                c5598kn0.U = list3;
                c5598kn0.V = c8140uH1;
                c5598kn0.W = str3;
                c5598kn0.X = c7604sH0;
                c5598kn0.Y = c7604sH1;
                c5598kn0.Z = linkedHashMap2;
                c5598kn0.a0 = list3;
                c5598kn0.b0 = num;
                c5598kn0.c0 = i;
                c5598kn0.f0 = 3;
                eh0D.getClass();
                i2 = i;
                objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new CH0(eh0D, c5625ku2.a, null), c5598kn0);
                if (objH2 == xu) {
                    return xu;
                }
                c7604sH2 = c7604sH1;
                str5 = str3;
                c7604sH3 = c7604sH0;
                list4 = list3;
                c6670on2 = c6670on1;
                linkedHashMap3 = linkedHashMap2;
                c8140uH0 = c8140uH1;
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = c5598kn0.c0;
                num = c5598kn0.b0;
                List list9 = c5598kn0.a0;
                linkedHashMap3 = c5598kn0.Z;
                C7604sH0 c7604sH7 = c5598kn0.Y;
                c7604sH0 = (C7604sH0) c5598kn0.X;
                str5 = (String) c5598kn0.W;
                c8140uH0 = (C8140uH0) c5598kn0.V;
                List list10 = c5598kn0.U;
                C7604sH0 c7604sH8 = (C7604sH0) c5598kn0.T;
                C5911ly1 c5911ly8 = (C5911ly1) c5598kn0.S;
                c6670on2 = c5598kn0.R;
                Gg3.i(objH2);
                list4 = list9;
                str9 = "nothing_to_do";
                str10 = "_reason";
                str2 = "message";
                str4 = "success";
                i2 = i6;
                list3 = list10;
                c5911ly2 = c5911ly8;
                c7604sH2 = c7604sH7;
                c7604sH3 = c7604sH8;
            }
            map = (Map) objH2;
            c8140uH0.getClass();
            sb = new StringBuilder();
            List list11 = C6533oH0.a;
            c7604sH4 = c7604sH2;
            i3 = i2;
            strA = C6533oH0.a(c7604sH0.a, c7604sH0.b);
            sb.append(AbstractC6079mb1.f("# ", str5, "\n## Numbers (", strA, ") - measured\n"));
            map2 = c7604sH0.c;
            if (map2.isEmpty()) {
                sb.append("- Is period ka koi data entered nahi hai.\n");
            }
            C5954m70 c5954m70 = EnumC8408vH0.b0;
            c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
            while (true) {
                list3 = list3;
                if (c2974b0K.hasNext()) {
                    break;
                }
                enumC8408vH1 = (EnumC8408vH0) c2974b0K.next();
                c2974b0K = c2974b0K;
                d2 = (Double) map2.get(enumC8408vH1);
                if (d2 != null) {
                    C6670on0 c6670on4 = c6670on2;
                    C5911ly1 c5911ly9 = c5911ly2;
                    if (c7604sH4 != null) {
                        dC = C8140uH0.c(d2, (Double) c7604sH4.c.get(enumC8408vH1));
                    } else {
                        dC = null;
                    }
                    String str16 = enumC8408vH1.P;
                    if (enumC8408vH1.Q) {
                        strE = C8140uH0.d(d2);
                    } else {
                        strE = C8140uH0.e(d2);
                    }
                    sb.append("- " + str16 + ": " + strE);
                    if (dC != null) {
                        if (dC.doubleValue() >= 0.0d) {
                            str8 = "+";
                        } else {
                            str8 = "";
                        }
                        sb.append(" (" + str8 + C8140uH0.f(0, dC.doubleValue()) + "% pichhle period se)");
                    }
                    sb.append('\n');
                    c6670on2 = c6670on4;
                    c5911ly2 = c5911ly9;
                }
            }
            c6670on3 = c6670on2;
            c5911ly3 = c5911ly2;
            strH2 = C8140uH0.h(c7604sH0);
            if (strH2 != null) {
                AbstractC2951au1.i("- ", strH2, "\n", sb);
            }
            c7604sH5 = c7604sH3;
            sb.append(AbstractC6079mb1.f("- Cost per lead: ", C8140uH0.d(c7604sH0.d), "\n- Cost per conversion: ", C8140uH0.d(c7604sH0.e), "\n"));
            d = c7604sH0.f;
            if (d != null) {
                list5 = list4;
                strConcat = C8140uH0.f(1, d.doubleValue() * ((double) 100)).concat("%");
                if (strConcat == null) {
                }
                AbstractC2951au1.i("- Conversion rate: ", strConcat, "\n", sb);
                strQ = AbstractC6552oM.Q(c7604sH0.h, ", ", null, null, null, 62);
                if (AbstractC8011tn2.o(strQ)) {
                    strQ = "-";
                }
                sb.append("- Source: " + ((Object) strQ) + " (jaisa tumne bataya)\n");
                if (num != null) {
                    sb.append("- Maya ki lead list me is period me " + num + " leads add hue (source: Maya, khud gine)\n");
                }
                if (linkedHashMap3.size() > 1) {
                    sb.append("## Channel comparison (" + strA + ")\n");
                    for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                        String str17 = (String) entry2.getKey();
                        C7604sH0 c7604sH9 = (C7604sH0) entry2.getValue();
                        sb.append(AbstractC1329Mu.j(AbstractC0094Ax.n("- ", str17, ": leads ", C8140uH0.e((Double) c7604sH9.c.get(EnumC8408vH0.LEADS)), ", spend "), C8140uH0.d((Double) c7604sH9.c.get(EnumC8408vH0.SPEND)), ", CPL ", C8140uH0.d(c7604sH9.d), "\n"));
                    }
                }
                if (!map.isEmpty()) {
                    sb.append("## Goals (monthly target vs " + strA + ")\n");
                    for (Map.Entry entry3 : map.entrySet()) {
                        enumC8408vH0 = (EnumC8408vH0) entry3.getKey();
                        strG = c8140uH1.g((Double) map2.get(enumC8408vH0), Double.valueOf(((Number) entry3.getValue()).doubleValue()));
                        if (strG != null) {
                            sb.append(AbstractC6079mb1.f("- ", enumC8408vH0.P, ": ", strG, "\n"));
                        }
                    }
                }
                sb.append("## Alerts (rules - koi change apne aap nahi hota)\n");
                if (list5.isEmpty()) {
                    sb.append("- Koi alert nahi.\n");
                } else {
                    for (C7069qH0 c7069qH0 : list5) {
                        StringBuilder sbB = AbstractC2868ab2.b("- ", c7069qH0.a, ": ");
                        sbB.append(c7069qH0.b);
                        sbB.append("\n");
                        sb.append(sbB.toString());
                    }
                }
                string = sb.toString();
                if (c7604sH5.c.isEmpty()) {
                    String str18 = str2;
                    String str19 = str4;
                    C6734p21 c6734p21 = c6670on3.a;
                    List list12 = C6533oH0.a;
                    C7586sC2 c7586sC2F = c6734p21.f(new DW0(18, C6533oH0.a(((Number) c5911ly3.O).longValue(), ((Number) c5911ly3.P).longValue()), null, null, null, 0, null, string, 0L, 0, 0, null, null, 0, null, 32636), true);
                    return c7586sC2F != null ? AbstractC0094Ax.r(str19, str18, AbstractC7055qD2.k(h(c7604sH5, list3, c5911ly3), " (AI reading abhi nahi ho payi: ", AbstractC5868ln2.p0(80, c7586sC2F.a), ")"), true) : AbstractC0094Ax.r(str19, str18, AbstractC3708dj.j(h(c7604sH5, list3, c5911ly3), " Board pe poora dashboard aa raha hai, neeche AI reading ke saath."), true);
                }
                list6 = c7604sH5.i;
                if (list6.isEmpty()) {
                    str7 = null;
                } else {
                    int size = list6.size();
                    String strQ2 = AbstractC6552oM.Q(AbstractC6552oM.l0(list6, 4), "; ", null, null, C7872tH0.R, 30);
                    if (list6.size() > 4) {
                        str6 = " aur baaki.";
                    } else {
                        str6 = ".";
                    }
                    str7 = size + " entry is period me poori nahi aati, isliye gini nahi gayi: " + strQ2 + str6;
                }
                List list13 = C6533oH0.a;
                String strA2 = C6533oH0.a(((Number) c5911ly3.O).longValue(), ((Number) c5911ly3.P).longValue());
                if (str7 == null) {
                    strConcat2 = "Pehle numbers batao.";
                } else {
                    strConcat2 = str7.concat(" Us period ka hisaab poochho, ya usi hafte/mahine ke hisaab se entry karo.");
                }
                jSONObjectR = AbstractC0094Ax.r(str4, str2, AbstractC1258Mc0.i(strA2, i3, " ka koi data entered nahi hai (Maya ki list me ", " leads hain). ", strConcat2), false);
                if (!AbstractC8011tn2.o(str9)) {
                    jSONObjectR.put(str10, str9);
                }
                return jSONObjectR;
            }
            list5 = list4;
            strConcat = "data nahi";
            AbstractC2951au1.i("- Conversion rate: ", strConcat, "\n", sb);
            strQ = AbstractC6552oM.Q(c7604sH0.h, ", ", null, null, null, 62);
            if (AbstractC8011tn2.o(strQ)) {
                strQ = "-";
            }
            sb.append("- Source: " + ((Object) strQ) + " (jaisa tumne bataya)\n");
            if (num != null) {
                sb.append("- Maya ki lead list me is period me " + num + " leads add hue (source: Maya, khud gine)\n");
            }
            if (linkedHashMap3.size() > 1) {
                sb.append("## Channel comparison (" + strA + ")\n");
                while (r0.hasNext()) {
                    String str110 = (String) entry2.getKey();
                    C7604sH0 c7604sH10 = (C7604sH0) entry2.getValue();
                    sb.append(AbstractC1329Mu.j(AbstractC0094Ax.n("- ", str110, ": leads ", C8140uH0.e((Double) c7604sH10.c.get(EnumC8408vH0.LEADS)), ", spend "), C8140uH0.d((Double) c7604sH10.c.get(EnumC8408vH0.SPEND)), ", CPL ", C8140uH0.d(c7604sH10.d), "\n"));
                }
            }
            if (!map.isEmpty()) {
                sb.append("## Goals (monthly target vs " + strA + ")\n");
                while (r0.hasNext()) {
                    enumC8408vH0 = (EnumC8408vH0) entry3.getKey();
                    strG = c8140uH1.g((Double) map2.get(enumC8408vH0), Double.valueOf(((Number) entry3.getValue()).doubleValue()));
                    if (strG != null) {
                        sb.append(AbstractC6079mb1.f("- ", enumC8408vH0.P, ": ", strG, "\n"));
                    }
                }
            }
            sb.append("## Alerts (rules - koi change apne aap nahi hota)\n");
            if (list5.isEmpty()) {
                sb.append("- Koi alert nahi.\n");
            } else {
                while (r0.hasNext()) {
                    StringBuilder sbB2 = AbstractC2868ab2.b("- ", c7069qH0.a, ": ");
                    sbB2.append(c7069qH0.b);
                    sbB2.append("\n");
                    sb.append(sbB2.toString());
                }
            }
            string = sb.toString();
            if (c7604sH5.c.isEmpty()) {
                String str111 = str2;
                String str112 = str4;
                C6734p21 c6734p22 = c6670on3.a;
                List list14 = C6533oH0.a;
                C7586sC2 c7586sC2F2 = c6734p22.f(new DW0(18, C6533oH0.a(((Number) c5911ly3.O).longValue(), ((Number) c5911ly3.P).longValue()), null, null, null, 0, null, string, 0L, 0, 0, null, null, 0, null, 32636), true);
                if (c7586sC2F2 != null) {
                }
            }
            list6 = c7604sH5.i;
            if (list6.isEmpty()) {
                str7 = null;
            } else {
                int size2 = list6.size();
                String strQ3 = AbstractC6552oM.Q(AbstractC6552oM.l0(list6, 4), "; ", null, null, C7872tH0.R, 30);
                if (list6.size() > 4) {
                    str6 = " aur baaki.";
                } else {
                    str6 = ".";
                }
                str7 = size2 + " entry is period me poori nahi aati, isliye gini nahi gayi: " + strQ3 + str6;
            }
            List list15 = C6533oH0.a;
            String strA3 = C6533oH0.a(((Number) c5911ly3.O).longValue(), ((Number) c5911ly3.P).longValue());
            if (str7 == null) {
                strConcat2 = "Pehle numbers batao.";
            } else {
                strConcat2 = str7.concat(" Us period ka hisaab poochho, ya usi hafte/mahine ke hisaab se entry karo.");
            }
            jSONObjectR = AbstractC0094Ax.r(str4, str2, AbstractC1258Mc0.i(strA3, i3, " ka koi data entered nahi hai (Maya ki list me ", " leads hain). ", strConcat2), false);
            if (!AbstractC8011tn2.o(str9)) {
                jSONObjectR.put(str10, str9);
            }
            return jSONObjectR;
        }
        Gg3.i(objH2);
        c5911ly1C = C6533oH0.c(j, str);
        if (c5911ly1C == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Kis period ka hisaab - is hafte, is mahine, pichhle mahine?", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR2.put("_reason", "needs_input");
            }
            return jSONObjectR2;
        }
        EH0 eh0D2 = d();
        long j3 = c5625ku3.a;
        c5598kn0.R = this;
        c5598kn0.S = c5625ku3;
        c5598kn0.T = c5911ly1C;
        c5598kn0.f0 = 1;
        eh0D2.getClass();
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new BH0(eh0D2, j3, null), c5598kn0);
        if (objH == xu) {
            return xu;
        }
        c6670on0 = this;
        list = (List) objH;
        if (list.isEmpty()) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Abhi koi number record nahi hai. Dashboard se dekh ke bolo, jaise: 'is hafte Meta ads pe 3000 kharch hue, 12 leads aaye'.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR3.put("_reason", "nothing_to_do");
            }
            return jSONObjectR3;
        }
        List list16 = C6533oH0.a;
        long jLongValue5 = ((Number) c5911ly1C.O).longValue();
        Number number = (Number) c5911ly1C.P;
        C5911ly1 c5911ly1D = C6533oH0.d(jLongValue5, number.longValue());
        C7604sH0 c7604sH0I = C8140uH0.i(list, ((Number) c5911ly1C.O).longValue(), number.longValue());
        C7604sH0 c7604sH0I2 = C8140uH0.i(list, ((Number) c5911ly1D.O).longValue(), ((Number) c5911ly1D.P).longValue());
        AX0 ax0 = BX0.a;
        ArrayList arrayListA = C8140uH0.a(c7604sH0I, c7604sH0I2, BX0.a(c6670on0.b));
        C2801aL0 c2801aL0K = C2801aL0.i.k(c6670on0.b);
        long j4 = c5625ku3.a;
        c5598kn0.R = c6670on0;
        c5598kn0.S = c5625ku3;
        c5598kn0.T = c5911ly1C;
        c5598kn0.U = list;
        c5598kn0.V = c7604sH0I;
        c5598kn0.W = c7604sH0I2;
        c5598kn0.X = arrayListA;
        c5598kn0.f0 = 2;
        Object objD = c2801aL0K.d(j4, c5598kn0);
        if (objD == xu) {
            return xu;
        }
        c5625ku2 = c5625ku3;
        c5911ly1 = c5911ly1C;
        c6670on1 = c6670on0;
        list2 = arrayListA;
        objH2 = objD;
        c7604sH0 = c7604sH0I;
        c7604sH1 = c7604sH0I2;
        iterable = (Iterable) objH2;
        if (iterable instanceof Collection) {
            i = 0;
            while (r0.hasNext()) {
                jLongValue = ((Number) c5911ly1.O).longValue();
                long jLongValue6 = ((Number) c5911ly1.P).longValue();
                String str113 = str11;
                j2 = jk0.m;
                if (jLongValue > j2) {
                }
                str11 = str113;
            }
            str2 = str11;
        } else {
            i = 0;
            while (r0.hasNext()) {
                jLongValue = ((Number) c5911ly1.O).longValue();
                long jLongValue7 = ((Number) c5911ly1.P).longValue();
                String str114 = str11;
                j2 = jk0.m;
                if (jLongValue > j2) {
                }
                str11 = str114;
            }
            str2 = str11;
        }
        strH = AbstractC1329Mu.h("Marketing numbers: ", c5625ku2.b);
        if (!(!c7604sH1.c.isEmpty())) {
            c7604sH1 = null;
        }
        jLongValue2 = ((Number) c5911ly1.O).longValue();
        List list17 = list2;
        jLongValue3 = ((Number) c5911ly1.P).longValue();
        ArrayList arrayList3 = new ArrayList();
        it = list.iterator();
        while (it.hasNext()) {
            String str115 = str12;
            Object next2 = it.next();
            Iterator it3 = it;
            c6801pH0 = (C6801pH0) next2;
            String str116 = strH;
            C5911ly1 c5911ly10 = c5911ly1;
            if (c6801pH0.f < jLongValue2) {
            }
            it = it3;
            strH = str116;
            str12 = str115;
            c5911ly1 = c5911ly10;
        }
        str3 = strH;
        C5911ly1 c5911ly11 = c5911ly1;
        str4 = str12;
        linkedHashMap = new LinkedHashMap();
        while (r1.hasNext()) {
            lowerCase = AbstractC5868ln2.s0(((C6801pH0) obj).e).toString().toLowerCase(Locale.ROOT);
            if (lowerCase.length() == 0) {
                lowerCase = "other";
            }
            arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        linkedHashMap2 = new LinkedHashMap(PU0.f(linkedHashMap.size()));
        while (r0.hasNext()) {
            linkedHashMap2.put(entry.getKey(), C8140uH0.i((List) entry.getValue(), jLongValue2, jLongValue3));
        }
        num = new Integer(i);
        EH0 eh0D3 = c6670on1.d();
        c5598kn0.R = c6670on1;
        c5911ly2 = c5911ly11;
        c5598kn0.S = c5911ly2;
        c5598kn0.T = c7604sH0;
        list3 = list17;
        c5598kn0.U = list3;
        c5598kn0.V = c8140uH1;
        c5598kn0.W = str3;
        c5598kn0.X = c7604sH0;
        c5598kn0.Y = c7604sH1;
        c5598kn0.Z = linkedHashMap2;
        c5598kn0.a0 = list3;
        c5598kn0.b0 = num;
        c5598kn0.c0 = i;
        c5598kn0.f0 = 3;
        eh0D3.getClass();
        i2 = i;
        objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new CH0(eh0D3, c5625ku2.a, null), c5598kn0);
        if (objH2 == xu) {
            return xu;
        }
        c7604sH2 = c7604sH1;
        str5 = str3;
        c7604sH3 = c7604sH0;
        list4 = list3;
        c6670on2 = c6670on1;
        linkedHashMap3 = linkedHashMap2;
        c8140uH0 = c8140uH1;
        map = (Map) objH2;
        c8140uH0.getClass();
        sb = new StringBuilder();
        List list18 = C6533oH0.a;
        c7604sH4 = c7604sH2;
        i3 = i2;
        strA = C6533oH0.a(c7604sH0.a, c7604sH0.b);
        sb.append(AbstractC6079mb1.f("# ", str5, "\n## Numbers (", strA, ") - measured\n"));
        map2 = c7604sH0.c;
        if (map2.isEmpty()) {
            sb.append("- Is period ka koi data entered nahi hai.\n");
        }
        C5954m70 c5954m71 = EnumC8408vH0.b0;
        c2974b0K = AbstractC0707Gu0.k(c5954m71, c5954m71);
        while (true) {
            list3 = list3;
            if (c2974b0K.hasNext()) {
                break;
                break;
            }
            enumC8408vH1 = (EnumC8408vH0) c2974b0K.next();
            c2974b0K = c2974b0K;
            d2 = (Double) map2.get(enumC8408vH1);
            if (d2 != null) {
                C6670on0 c6670on5 = c6670on2;
                C5911ly1 c5911ly12 = c5911ly2;
                if (c7604sH4 != null) {
                    dC = C8140uH0.c(d2, (Double) c7604sH4.c.get(enumC8408vH1));
                } else {
                    dC = null;
                }
                String str117 = enumC8408vH1.P;
                if (enumC8408vH1.Q) {
                    strE = C8140uH0.d(d2);
                } else {
                    strE = C8140uH0.e(d2);
                }
                sb.append("- " + str117 + ": " + strE);
                if (dC != null) {
                    if (dC.doubleValue() >= 0.0d) {
                        str8 = "+";
                    } else {
                        str8 = "";
                    }
                    sb.append(" (" + str8 + C8140uH0.f(0, dC.doubleValue()) + "% pichhle period se)");
                }
                sb.append('\n');
                c6670on2 = c6670on5;
                c5911ly2 = c5911ly12;
            }
        }
        c6670on3 = c6670on2;
        c5911ly3 = c5911ly2;
        strH2 = C8140uH0.h(c7604sH0);
        if (strH2 != null) {
            AbstractC2951au1.i("- ", strH2, "\n", sb);
        }
        c7604sH5 = c7604sH3;
        sb.append(AbstractC6079mb1.f("- Cost per lead: ", C8140uH0.d(c7604sH0.d), "\n- Cost per conversion: ", C8140uH0.d(c7604sH0.e), "\n"));
        d = c7604sH0.f;
        if (d != null) {
            list5 = list4;
            strConcat = C8140uH0.f(1, d.doubleValue() * ((double) 100)).concat("%");
            if (strConcat == null) {
            }
            AbstractC2951au1.i("- Conversion rate: ", strConcat, "\n", sb);
            strQ = AbstractC6552oM.Q(c7604sH0.h, ", ", null, null, null, 62);
            if (AbstractC8011tn2.o(strQ)) {
                strQ = "-";
            }
            sb.append("- Source: " + ((Object) strQ) + " (jaisa tumne bataya)\n");
            if (num != null) {
                sb.append("- Maya ki lead list me is period me " + num + " leads add hue (source: Maya, khud gine)\n");
            }
            if (linkedHashMap3.size() > 1) {
                sb.append("## Channel comparison (" + strA + ")\n");
                while (r0.hasNext()) {
                    String str118 = (String) entry2.getKey();
                    C7604sH0 c7604sH11 = (C7604sH0) entry2.getValue();
                    sb.append(AbstractC1329Mu.j(AbstractC0094Ax.n("- ", str118, ": leads ", C8140uH0.e((Double) c7604sH11.c.get(EnumC8408vH0.LEADS)), ", spend "), C8140uH0.d((Double) c7604sH11.c.get(EnumC8408vH0.SPEND)), ", CPL ", C8140uH0.d(c7604sH11.d), "\n"));
                }
            }
            if (!map.isEmpty()) {
                sb.append("## Goals (monthly target vs " + strA + ")\n");
                while (r0.hasNext()) {
                    enumC8408vH0 = (EnumC8408vH0) entry3.getKey();
                    strG = c8140uH1.g((Double) map2.get(enumC8408vH0), Double.valueOf(((Number) entry3.getValue()).doubleValue()));
                    if (strG != null) {
                        sb.append(AbstractC6079mb1.f("- ", enumC8408vH0.P, ": ", strG, "\n"));
                    }
                }
            }
            sb.append("## Alerts (rules - koi change apne aap nahi hota)\n");
            if (list5.isEmpty()) {
                sb.append("- Koi alert nahi.\n");
            } else {
                while (r0.hasNext()) {
                    StringBuilder sbB3 = AbstractC2868ab2.b("- ", c7069qH0.a, ": ");
                    sbB3.append(c7069qH0.b);
                    sbB3.append("\n");
                    sb.append(sbB3.toString());
                }
            }
            string = sb.toString();
            if (c7604sH5.c.isEmpty()) {
                String str119 = str2;
                String str1110 = str4;
                C6734p21 c6734p23 = c6670on3.a;
                List list19 = C6533oH0.a;
                C7586sC2 c7586sC2F3 = c6734p23.f(new DW0(18, C6533oH0.a(((Number) c5911ly3.O).longValue(), ((Number) c5911ly3.P).longValue()), null, null, null, 0, null, string, 0L, 0, 0, null, null, 0, null, 32636), true);
                if (c7586sC2F3 != null) {
                }
            }
            list6 = c7604sH5.i;
            if (list6.isEmpty()) {
                str7 = null;
            } else {
                int size3 = list6.size();
                String strQ4 = AbstractC6552oM.Q(AbstractC6552oM.l0(list6, 4), "; ", null, null, C7872tH0.R, 30);
                if (list6.size() > 4) {
                    str6 = " aur baaki.";
                } else {
                    str6 = ".";
                }
                str7 = size3 + " entry is period me poori nahi aati, isliye gini nahi gayi: " + strQ4 + str6;
            }
            List list110 = C6533oH0.a;
            String strA4 = C6533oH0.a(((Number) c5911ly3.O).longValue(), ((Number) c5911ly3.P).longValue());
            if (str7 == null) {
                strConcat2 = "Pehle numbers batao.";
            } else {
                strConcat2 = str7.concat(" Us period ka hisaab poochho, ya usi hafte/mahine ke hisaab se entry karo.");
            }
            jSONObjectR = AbstractC0094Ax.r(str4, str2, AbstractC1258Mc0.i(strA4, i3, " ka koi data entered nahi hai (Maya ki list me ", " leads hain). ", strConcat2), false);
            if (!AbstractC8011tn2.o(str9)) {
                jSONObjectR.put(str10, str9);
            }
            return jSONObjectR;
        }
        list5 = list4;
        strConcat = "data nahi";
        AbstractC2951au1.i("- Conversion rate: ", strConcat, "\n", sb);
        strQ = AbstractC6552oM.Q(c7604sH0.h, ", ", null, null, null, 62);
        if (AbstractC8011tn2.o(strQ)) {
            strQ = "-";
        }
        sb.append("- Source: " + ((Object) strQ) + " (jaisa tumne bataya)\n");
        if (num != null) {
            sb.append("- Maya ki lead list me is period me " + num + " leads add hue (source: Maya, khud gine)\n");
        }
        if (linkedHashMap3.size() > 1) {
            sb.append("## Channel comparison (" + strA + ")\n");
            while (r0.hasNext()) {
                String str1111 = (String) entry2.getKey();
                C7604sH0 c7604sH12 = (C7604sH0) entry2.getValue();
                sb.append(AbstractC1329Mu.j(AbstractC0094Ax.n("- ", str1111, ": leads ", C8140uH0.e((Double) c7604sH12.c.get(EnumC8408vH0.LEADS)), ", spend "), C8140uH0.d((Double) c7604sH12.c.get(EnumC8408vH0.SPEND)), ", CPL ", C8140uH0.d(c7604sH12.d), "\n"));
            }
        }
        if (!map.isEmpty()) {
            sb.append("## Goals (monthly target vs " + strA + ")\n");
            while (r0.hasNext()) {
                enumC8408vH0 = (EnumC8408vH0) entry3.getKey();
                strG = c8140uH1.g((Double) map2.get(enumC8408vH0), Double.valueOf(((Number) entry3.getValue()).doubleValue()));
                if (strG != null) {
                    sb.append(AbstractC6079mb1.f("- ", enumC8408vH0.P, ": ", strG, "\n"));
                }
            }
        }
        sb.append("## Alerts (rules - koi change apne aap nahi hota)\n");
        if (list5.isEmpty()) {
            sb.append("- Koi alert nahi.\n");
        } else {
            while (r0.hasNext()) {
                StringBuilder sbB4 = AbstractC2868ab2.b("- ", c7069qH0.a, ": ");
                sbB4.append(c7069qH0.b);
                sbB4.append("\n");
                sb.append(sbB4.toString());
            }
        }
        string = sb.toString();
        if (c7604sH5.c.isEmpty()) {
            String str1112 = str2;
            String str1113 = str4;
            C6734p21 c6734p24 = c6670on3.a;
            List list111 = C6533oH0.a;
            C7586sC2 c7586sC2F4 = c6734p24.f(new DW0(18, C6533oH0.a(((Number) c5911ly3.O).longValue(), ((Number) c5911ly3.P).longValue()), null, null, null, 0, null, string, 0L, 0, 0, null, null, 0, null, 32636), true);
            if (c7586sC2F4 != null) {
            }
        }
        list6 = c7604sH5.i;
        if (list6.isEmpty()) {
            str7 = null;
        } else {
            int size4 = list6.size();
            String strQ5 = AbstractC6552oM.Q(AbstractC6552oM.l0(list6, 4), "; ", null, null, C7872tH0.R, 30);
            if (list6.size() > 4) {
                str6 = " aur baaki.";
            } else {
                str6 = ".";
            }
            str7 = size4 + " entry is period me poori nahi aati, isliye gini nahi gayi: " + strQ5 + str6;
        }
        List list112 = C6533oH0.a;
        String strA5 = C6533oH0.a(((Number) c5911ly3.O).longValue(), ((Number) c5911ly3.P).longValue());
        if (str7 == null) {
            strConcat2 = "Pehle numbers batao.";
        } else {
            strConcat2 = str7.concat(" Us period ka hisaab poochho, ya usi hafte/mahine ke hisaab se entry karo.");
        }
        jSONObjectR = AbstractC0094Ax.r(str4, str2, AbstractC1258Mc0.i(strA5, i3, " ka koi data entered nahi hai (Maya ki list me ", " leads hain). ", strConcat2), false);
        if (!AbstractC8011tn2.o(str9)) {
            jSONObjectR.put(str10, str9);
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:109:0x0219  */
    /* JADX WARN: Code duplicated, block: B:111:0x021d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0240 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d5  */
    public final Object j(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5866ln0 c5866ln0;
        Object nu1;
        JSONObject jSONObject2;
        String str;
        String str2;
        C6670on0 c6670on0;
        String str3;
        C6670on0 c6670on1;
        String str4;
        F42 f42;
        C6670on0 c6670on2;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C5866ln0) {
            c5866ln0 = (C5866ln0) interfaceC4174fU;
            int i = c5866ln0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5866ln0.X = i - Integer.MIN_VALUE;
            } else {
                c5866ln0 = new C5866ln0(this, interfaceC4174fU);
            }
        } else {
            c5866ln0 = new C5866ln0(this, interfaceC4174fU);
        }
        Object objH = c5866ln0.V;
        XU xu = XU.O;
        int i2 = c5866ln0.X;
        if (i2 != 0) {
            if (i2 == 1) {
                String str5 = c5866ln0.U;
                String str6 = c5866ln0.T;
                jSONObject2 = (JSONObject) c5866ln0.S;
                c6670on0 = c5866ln0.R;
                Gg3.i(objH);
                str2 = str5;
                str = str6;
            } else if (i2 == 2) {
                str4 = c5866ln0.U;
                str2 = c5866ln0.T;
                str3 = (String) c5866ln0.S;
                c6670on2 = c5866ln0.R;
                Gg3.i(objH);
                f42 = (F42) objH;
                c6670on1 = c6670on2;
                if (f42 != F42.O) {
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str3, str4), true);
                    }
                    if (f42 != F42.Q) {
                        K42.o(K42.a, str3, str4, false, 12);
                    }
                    String strP0 = AbstractC5868ln2.p0(600, str4);
                    K42 k42 = K42.a;
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str2, ") aur data padh ke sunao; saaf 'haan' mile tabhi confirmed=true ke saath dobara call karo - bilkul isi URL aur data ke saath.", K42.l(f42), AbstractC0094Ax.n("CONFIRM_REQUIRED - abhi kuch nahi bheja. Ye jayega:\nURL: ", str3, "\nData: ", strP0, "\nUser ko host (")), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C6134mn0 c6134mn0 = new C6134mn0(str3, str4, c6670on1, str2, null);
                c5866ln0.R = null;
                c5866ln0.S = null;
                c5866ln0.T = null;
                c5866ln0.U = null;
                c5866ln0.X = 3;
                objH = AbstractC5030if3.h(executorC8203uX, c6134mn0, c5866ln0);
                if (objH == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
            return objH;
        }
        String strI = AbstractC7896tN0.i(objH, jSONObject, "url");
        try {
            nu1 = new URI(strI).getHost();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str7 = (String) nu1;
        if (!AbstractC8011tn2.u(strI, "https://", false) || str7 == null || AbstractC8011tn2.o(str7)) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Sirf https:// webhook URL chalega - poora address do.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR2.put("_reason", "needs_input");
            }
            return jSONObjectR2;
        }
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C6402nn0 c6402nn0 = new C6402nn0(strI, null);
        c5866ln0.R = this;
        c5866ln0.S = jSONObject;
        c5866ln0.T = strI;
        c5866ln0.U = str7;
        c5866ln0.X = 1;
        Object objH2 = AbstractC5030if3.h(executorC8203uX2, c6402nn0, c5866ln0);
        if (objH2 == xu) {
            return xu;
        }
        jSONObject2 = jSONObject;
        str = strI;
        str2 = str7;
        objH = objH2;
        c6670on0 = this;
        AbstractC6958ps0 abstractC6958ps0 = (AbstractC6958ps0) objH;
        if (abstractC6958ps0 instanceof C6154ms0) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Local/private address pe webhook nahi bhejti (", ((C6154ms0) abstractC6958ps0).a, ")."), false);
            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                jSONObjectR3.put("_reason", "blocked_by_policy");
            }
            return jSONObjectR3;
        }
        if (abstractC6958ps0 instanceof C5618ks0) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye URL samajh nahi aaya (", ((C5618ks0) abstractC6958ps0).a, ") - poora https:// address do."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR4.put("_reason", "needs_input");
            }
            return jSONObjectR4;
        }
        if (abstractC6958ps0 instanceof C6690os0) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str2, " ka address nahi mila - spelling aur internet check karo."), false);
            if (!AbstractC8011tn2.o("unreachable")) {
                jSONObjectR5.put("_reason", "unreachable");
            }
            return jSONObjectR5;
        }
        String strJ = AbstractC0094Ax.j("json", jSONObject2);
        try {
            String string = AbstractC8011tn2.u(strJ, "[", false) ? new JSONArray(strJ).toString() : new JSONObject(strJ).toString();
            if (string.length() > 8000) {
                JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.g("Payload bahut bada hai (", string.length(), " chars)."), false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR6.put("_reason", "blocked_by_policy");
                }
                return jSONObjectR6;
            }
            List list = g;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC5868ln2.x(string.toLowerCase(Locale.ROOT), (String) it.next(), false)) {
                        JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Isme password / OTP / key jaisa kuch lag raha hai - wo webhook pe nahi bhejti.", false);
                        if (!AbstractC8011tn2.o("blocked_by_policy")) {
                            jSONObjectR7.put("_reason", "blocked_by_policy");
                        }
                        return jSONObjectR7;
                    }
                }
            }
            if (jSONObject2.has("confirmed") && jSONObject2.optBoolean("confirmed", false)) {
                K42 k43 = K42.a;
                c5866ln0.R = c6670on0;
                c5866ln0.S = str;
                c5866ln0.T = str2;
                c5866ln0.U = string;
                c5866ln0.X = 2;
                Enum enumC = K42.a.c(str, string, "send_webhook", 1500L, (24 & 16) != 0, c5866ln0);
                if (enumC == xu) {
                    return xu;
                }
                str3 = str;
                c6670on2 = c6670on0;
                str4 = string;
                objH = enumC;
                f42 = (F42) objH;
                c6670on1 = c6670on2;
            } else {
                str3 = str;
                c6670on1 = c6670on0;
                str4 = string;
                f42 = null;
            }
            if (f42 != F42.O) {
                if (f42 == F42.P) {
                    return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str3, str4), true);
                }
                if (f42 != F42.Q) {
                    K42.o(K42.a, str3, str4, false, 12);
                }
                String strP1 = AbstractC5868ln2.p0(600, str4);
                K42 k44 = K42.a;
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str2, ") aur data padh ke sunao; saaf 'haan' mile tabhi confirmed=true ke saath dobara call karo - bilkul isi URL aur data ke saath.", K42.l(f42), AbstractC0094Ax.n("CONFIRM_REQUIRED - abhi kuch nahi bheja. Ye jayega:\nURL: ", str3, "\nData: ", strP1, "\nUser ko host (")), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
            C6134mn0 c6134mn1 = new C6134mn0(str3, str4, c6670on1, str2, null);
            c5866ln0.R = null;
            c5866ln0.S = null;
            c5866ln0.T = null;
            c5866ln0.U = null;
            c5866ln0.X = 3;
            objH = AbstractC5030if3.h(executorC8203uX3, c6134mn1, c5866ln0);
            if (objH == xu) {
                return xu;
            }
            return objH;
        } catch (Exception e) {
            String message = e.getMessage();
            JSONObject jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye valid JSON nahi hai (", message != null ? AbstractC5868ln2.p0(60, message) : null, ")."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR8.put("_reason", "needs_input");
            }
            return jSONObjectR8;
        }
    }
}
