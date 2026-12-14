package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: mc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6085mc2 implements InterfaceC3035bC2 {
    public final InterfaceC0659Gi0 a;
    public final C5281jc2 b;
    public final List c = AbstractC6820pM.i("use_skill", "list_skills", "skill_store", "install_skill", "uninstall_skill", "create_skill");

    public C6085mc2(Context context, C1682Qe0 c1682Qe0) {
        this.a = c1682Qe0;
        this.b = C5281jc2.g.p(context);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:119:0x0300  */
    /* JADX WARN: Code duplicated, block: B:125:0x0316  */
    /* JADX WARN: Code duplicated, block: B:128:0x032b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0330  */
    /* JADX WARN: Code duplicated, block: B:131:0x034a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x034b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0354  */
    /* JADX WARN: Code duplicated, block: B:136:0x0363  */
    /* JADX WARN: Code duplicated, block: B:139:0x0372  */
    /* JADX WARN: Code duplicated, block: B:150:0x03c4 A[LOOP:1: B:148:0x03be->B:150:0x03c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:156:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:157:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:160:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:163:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0112  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0123  */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:50:0x013b  */
    /* JADX WARN: Code duplicated, block: B:51:0x013e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0141  */
    /* JADX WARN: Code duplicated, block: B:57:0x0164  */
    /* JADX WARN: Code duplicated, block: B:58:0x0169  */
    /* JADX WARN: Code duplicated, block: B:60:0x0184  */
    /* JADX WARN: Code duplicated, block: B:61:0x0191  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:92:0x024f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0252 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0254  */
    /* JADX WARN: Code duplicated, block: B:97:0x0267  */
    /* JADX WARN: Code duplicated, block: B:98:0x026c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x026c, please report this as an issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5549kc2 c5549kc2;
        C6085mc2 c6085mc2;
        String strJ;
        C6085mc2 c6085mc3;
        String strJ2;
        C6085mc2 c6085mc4;
        String strJ3;
        String strJ4;
        String strConcat;
        C6085mc2 c6085mc5;
        String str2;
        String str3;
        C2608Zb2 c2608Zb2;
        JSONObject jSONObject2;
        String str4;
        C2608Zb2 c2608Zb3;
        JSONObject jSONObjectR;
        XC xc;
        ArrayList arrayList;
        Iterator it;
        Set setT0;
        JSONObject jSONObjectR2;
        Iterator it2;
        Object next;
        YC yc;
        Object objH;
        YC yc2;
        JSONObject jSONObjectR3;
        String str5;
        JSONObject jSONObjectR4;
        F42 f42;
        F42 f43;
        String str6;
        JSONObject jSONObjectR5;
        JSONObject jSONObject3 = jSONObject;
        if (interfaceC4174fU instanceof C5549kc2) {
            c5549kc2 = (C5549kc2) interfaceC4174fU;
            int i = c5549kc2.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5549kc2.Z = i - Integer.MIN_VALUE;
            } else {
                c5549kc2 = new C5549kc2(this, interfaceC4174fU);
            }
        } else {
            c5549kc2 = new C5549kc2(this, interfaceC4174fU);
        }
        Object objH2 = c5549kc2.X;
        XU xu = XU.O;
        String strL = "";
        switch (c5549kc2.Z) {
            case 0:
                Gg3.i(objH2);
                int iHashCode = str.hashCode();
                C5281jc2 c5281jc2 = this.b;
                switch (iHashCode) {
                    case -1706597005:
                        if (str.equals("skill_store")) {
                            c5549kc2.R = this;
                            c5549kc2.Z = 3;
                            GD0 gd0 = C5281jc2.g;
                            c5281jc2.getClass();
                            objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C3943ec2(false, c5281jc2, null), c5549kc2);
                            if (objH2 == xu) {
                                return xu;
                            }
                            c6085mc2 = this;
                            xc = (XC) objH2;
                            List listA = c6085mc2.b.a();
                            arrayList = new ArrayList(AbstractC7088qM.r(listA, 10));
                            it = listA.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((C2608Zb2) it.next()).a.toLowerCase(Locale.ROOT));
                            }
                            setT0 = AbstractC6552oM.t0(arrayList);
                            if (xc.a.isEmpty()) {
                                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Skill store:\n", AbstractC6552oM.Q(xc.a, "\n", null, null, new C4395gI0(setT0, 3), 30), xc.b != 1 ? "\n(Ye app ke andar wali / saved list hai — GitHub abhi jawab nahi de raha, install phir bhi ho jayega.)" : ""), true);
                            }
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Store abhi nahi khul raha — GitHub thodi der ke liye rate-limit kar raha hai.", false);
                            if (AbstractC8011tn2.o("unreachable")) {
                                return jSONObjectR2;
                            }
                            jSONObjectR2.put("_reason", "unreachable");
                            return jSONObjectR2;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -1329106259:
                        if (str.equals("install_skill")) {
                            strJ = AbstractC0094Ax.j("name", jSONObject3);
                            c5549kc2.R = this;
                            c5549kc2.S = strJ;
                            c5549kc2.Z = 4;
                            GD0 gd1 = C5281jc2.g;
                            c5281jc2.getClass();
                            objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C3943ec2(false, c5281jc2, null), c5549kc2);
                            if (objH2 == xu) {
                                return xu;
                            }
                            c6085mc3 = this;
                            it2 = ((XC) objH2).a.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                } else {
                                    next = null;
                                }
                                yc = (YC) next;
                                if (yc == null) {
                                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Store me '", strJ, "' naam ki skill nahi mili — skill_store se sahi naam dekho."), false);
                                    if (AbstractC8011tn2.o("not_found")) {
                                        return jSONObjectR3;
                                    }
                                    jSONObjectR3.put("_reason", "not_found");
                                    return jSONObjectR3;
                                }
                                C5281jc2 c5281jc3 = c6085mc3.b;
                                c5549kc2.R = yc;
                                c5549kc2.S = null;
                                c5549kc2.Z = 5;
                                c5281jc3.getClass();
                                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C3676dc2(c5281jc3, yc, null), c5549kc2);
                                if (objH == xu) {
                                    return xu;
                                }
                                objH2 = objH;
                                yc2 = yc;
                                str5 = (String) objH2;
                                if (str5 == null) {
                                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Skill '", yc2.a, "' install ho gayi ✨ ab main iska tarika use karungi."), true);
                                }
                                jSONObjectR4 = AbstractC0094Ax.r("success", "message", str5, false);
                                if (AbstractC8011tn2.o("error")) {
                                    return jSONObjectR4;
                                }
                                jSONObjectR4.put("_reason", "error");
                                return jSONObjectR4;
                            } while (!AbstractC8011tn2.n(((YC) next).a, strJ));
                            yc = (YC) next;
                            if (yc == null) {
                                jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Store me '", strJ, "' naam ki skill nahi mili — skill_store se sahi naam dekho."), false);
                                if (AbstractC8011tn2.o("not_found")) {
                                    return jSONObjectR3;
                                }
                                jSONObjectR3.put("_reason", "not_found");
                                return jSONObjectR3;
                            }
                            C5281jc2 c5281jc4 = c6085mc3.b;
                            c5549kc2.R = yc;
                            c5549kc2.S = null;
                            c5549kc2.Z = 5;
                            c5281jc4.getClass();
                            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C3676dc2(c5281jc4, yc, null), c5549kc2);
                            if (objH == xu) {
                                return xu;
                            }
                            objH2 = objH;
                            yc2 = yc;
                            str5 = (String) objH2;
                            if (str5 == null) {
                                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Skill '", yc2.a, "' install ho gayi ✨ ab main iska tarika use karungi."), true);
                            }
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", str5, false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put("_reason", "error");
                            return jSONObjectR4;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -816077644:
                        if (str.equals("uninstall_skill")) {
                            String strJ5 = AbstractC0094Ax.j("name", jSONObject3);
                            if (c5281jc2.o(strJ5)) {
                                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Skill '", strJ5, "' hata di."), true);
                            }
                            JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ5, "' naam ki koi installed skill nahi mili."), false);
                            if (AbstractC8011tn2.o("not_found")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put("_reason", "not_found");
                            return jSONObjectR6;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -186224231:
                        if (str.equals("use_skill")) {
                            strJ2 = AbstractC0094Ax.j("name", jSONObject3);
                            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                            C5817lc2 c5817lc2 = new C5817lc2(this, strJ2, null);
                            c5549kc2.R = this;
                            c5549kc2.S = jSONObject3;
                            c5549kc2.T = strJ2;
                            c5549kc2.Z = 1;
                            objH2 = AbstractC5030if3.h(executorC8203uX, c5817lc2, c5549kc2);
                            if (objH2 == xu) {
                                return xu;
                            }
                            c6085mc4 = this;
                            c2608Zb2 = (C2608Zb2) objH2;
                            if (c2608Zb2 == null && c6085mc4.a != null && AbstractC9361yq0.a.containsKey(AbstractC5868ln2.s0(c2608Zb2.a).toString().toLowerCase(Locale.ROOT))) {
                                String strJ6 = AbstractC0094Ax.j("task", jSONObject3);
                                if (AbstractC8011tn2.o(strJ6)) {
                                    strJ6 = null;
                                }
                                c5549kc2.R = strJ2;
                                c5549kc2.S = c2608Zb2;
                                c5549kc2.T = null;
                                c5549kc2.Z = 2;
                                Object objI = c6085mc4.a.i(c2608Zb2, strJ6, c5549kc2);
                                if (objI == xu) {
                                    return xu;
                                }
                                str4 = strJ2;
                                c2608Zb3 = c2608Zb2;
                                objH2 = objI;
                                JSONObject jSONObject4 = (JSONObject) objH2;
                                c2608Zb2 = c2608Zb3;
                                strJ2 = str4;
                                jSONObject2 = jSONObject4;
                            } else {
                                jSONObject2 = null;
                            }
                            if (jSONObject2 != null) {
                                return jSONObject2;
                            }
                            if (c2608Zb2 == null) {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ2, "' naam ki koi skill installed nahi hai, isliye kuch nahi chala. list_skills se sahi naam dekho."), false);
                                if (AbstractC8011tn2.o("not_found")) {
                                    return jSONObjectR;
                                }
                                jSONObjectR.put("_reason", "not_found");
                                return jSONObjectR;
                            }
                            return AbstractC0094Ax.r("success", "message", "SKILL '" + c2608Zb2.a + "' — ab ye kaam EXACTLY in instructions ke hisaab se karo:\n" + c2608Zb2.c, true);
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 455311107:
                        if (str.equals("list_skills")) {
                            List listA2 = c5281jc2.a();
                            return listA2.isEmpty() ? AbstractC0094Ax.r("success", "message", "Abhi koi skill installed nahi hai. skill_store se nayi skills mil sakti hain.", true) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.c(listA2.size(), "Installed skills (", "/25):\n", AbstractC6552oM.Q(listA2, "\n", null, null, C5395k22.k0, 30)), true);
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1878204750:
                        if (str.equals("create_skill")) {
                            strJ3 = AbstractC0094Ax.j("name", jSONObject3);
                            strJ4 = AbstractC0094Ax.j("description", jSONObject3);
                            String strJ7 = AbstractC0094Ax.j("instructions", jSONObject3);
                            if (strJ3.length() == 0 || strJ4.length() == 0 || strJ7.length() == 0) {
                                JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Skill ke liye name, description aur instructions teeno chahiye.", false);
                                if (AbstractC8011tn2.o("needs_input")) {
                                    return jSONObjectR7;
                                }
                                jSONObjectR7.put("_reason", "needs_input");
                                return jSONObjectR7;
                            }
                            strConcat = "skill:".concat(strJ3);
                            String strG = NK.g(strJ4, "\n", strJ7);
                            K42 k42 = K42.a;
                            c5549kc2.R = this;
                            c5549kc2.S = strJ3;
                            c5549kc2.T = strJ4;
                            c5549kc2.U = strJ7;
                            c5549kc2.V = strConcat;
                            c5549kc2.W = strG;
                            c5549kc2.Z = 6;
                            objH2 = K42.a.c(strConcat, strG, "create_skill", 1500L, (24 & 16) != 0, c5549kc2);
                            if (objH2 == xu) {
                                return xu;
                            }
                            c6085mc5 = this;
                            str2 = strJ7;
                            str3 = strG;
                            f42 = (F42) objH2;
                            if (f42 == F42.P) {
                                return AbstractC0094Ax.r("success", "message", K42.q(K42.a, strConcat, str3), true);
                            }
                            if (f42 != F42.O) {
                                StringBuilder sbN = AbstractC0094Ax.n("---\nname: ", strJ3, "\ndescription: ", strJ4, "\n---\n");
                                sbN.append(str2);
                                String strF = c6085mc5.b.f(sbN.toString(), "custom", "");
                                return strF == null ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Skill '", strJ3, "' ban gayi 💪 (agle session se prompt index me bhi aa jayegi; abhi bhi use_skill se use kar sakti ho)."), true) : AbstractC0094Ax.r("success", "message", strF, false);
                            }
                            f43 = F42.Q;
                            if (f42 != f43) {
                                K42.o(K42.a, strConcat, str3, false, 12);
                            }
                            String strP0 = AbstractC5868ln2.p0(300, str2);
                            if (str2.length() > 300) {
                                str6 = "...";
                            } else {
                                str6 = "";
                            }
                            if (f42 == f43) {
                                K42 k43 = K42.a;
                                strL = K42.l(f42);
                            }
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("Ye skill save karne wali hoon — '", strJ3, "': ", strJ4, "\nSteps: "), strP0, str6, "\nUser ko ye padh ke suna do aur poochho 'save kar doon?'. Unke haan bolne ke BAAD hi yahi create_skill dobara call karna.", strL), false);
                            if (AbstractC8011tn2.o("needs_input")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put("_reason", "needs_input");
                            return jSONObjectR5;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                }
            case 1:
                strJ2 = c5549kc2.T;
                jSONObject3 = (JSONObject) c5549kc2.S;
                c6085mc4 = (C6085mc2) c5549kc2.R;
                Gg3.i(objH2);
                c2608Zb2 = (C2608Zb2) objH2;
                if (c2608Zb2 == null) {
                    break;
                }
                jSONObject2 = null;
                if (jSONObject2 != null) {
                    return jSONObject2;
                }
                if (c2608Zb2 == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ2, "' naam ki koi skill installed nahi hai, isliye kuch nahi chala. list_skills se sahi naam dekho."), false);
                    if (AbstractC8011tn2.o("not_found")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "not_found");
                    return jSONObjectR;
                }
                return AbstractC0094Ax.r("success", "message", "SKILL '" + c2608Zb2.a + "' — ab ye kaam EXACTLY in instructions ke hisaab se karo:\n" + c2608Zb2.c, true);
            case 2:
                c2608Zb3 = (C2608Zb2) c5549kc2.S;
                str4 = (String) c5549kc2.R;
                Gg3.i(objH2);
                JSONObject jSONObject5 = (JSONObject) objH2;
                c2608Zb2 = c2608Zb3;
                strJ2 = str4;
                jSONObject2 = jSONObject5;
                if (jSONObject2 != null) {
                    return jSONObject2;
                }
                if (c2608Zb2 == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ2, "' naam ki koi skill installed nahi hai, isliye kuch nahi chala. list_skills se sahi naam dekho."), false);
                    if (AbstractC8011tn2.o("not_found")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "not_found");
                    return jSONObjectR;
                }
                return AbstractC0094Ax.r("success", "message", "SKILL '" + c2608Zb2.a + "' — ab ye kaam EXACTLY in instructions ke hisaab se karo:\n" + c2608Zb2.c, true);
            case 3:
                c6085mc2 = (C6085mc2) c5549kc2.R;
                Gg3.i(objH2);
                xc = (XC) objH2;
                List listA3 = c6085mc2.b.a();
                arrayList = new ArrayList(AbstractC7088qM.r(listA3, 10));
                it = listA3.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C2608Zb2) it.next()).a.toLowerCase(Locale.ROOT));
                }
                setT0 = AbstractC6552oM.t0(arrayList);
                if (xc.a.isEmpty()) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Skill store:\n", AbstractC6552oM.Q(xc.a, "\n", null, null, new C4395gI0(setT0, 3), 30), xc.b != 1 ? "\n(Ye app ke andar wali / saved list hai — GitHub abhi jawab nahi de raha, install phir bhi ho jayega.)" : ""), true);
                }
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Store abhi nahi khul raha — GitHub thodi der ke liye rate-limit kar raha hai.", false);
                if (AbstractC8011tn2.o("unreachable")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "unreachable");
                return jSONObjectR2;
            case 4:
                strJ = (String) c5549kc2.S;
                c6085mc3 = (C6085mc2) c5549kc2.R;
                Gg3.i(objH2);
                it2 = ((XC) objH2).a.iterator();
                do {
                    if (it2.hasNext()) {
                        next = it2.next();
                    } else {
                        next = null;
                    }
                    yc = (YC) next;
                    if (yc == null) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Store me '", strJ, "' naam ki skill nahi mili — skill_store se sahi naam dekho."), false);
                        if (AbstractC8011tn2.o("not_found")) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put("_reason", "not_found");
                        return jSONObjectR3;
                    }
                    C5281jc2 c5281jc5 = c6085mc3.b;
                    c5549kc2.R = yc;
                    c5549kc2.S = null;
                    c5549kc2.Z = 5;
                    c5281jc5.getClass();
                    objH = AbstractC5030if3.h(AbstractC5651l00.b, new C3676dc2(c5281jc5, yc, null), c5549kc2);
                    if (objH == xu) {
                        return xu;
                    }
                    objH2 = objH;
                    yc2 = yc;
                    str5 = (String) objH2;
                    if (str5 == null) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Skill '", yc2.a, "' install ho gayi ✨ ab main iska tarika use karungi."), true);
                    }
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", str5, false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put("_reason", "error");
                    return jSONObjectR4;
                } while (!AbstractC8011tn2.n(((YC) next).a, strJ));
                yc = (YC) next;
                if (yc == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Store me '", strJ, "' naam ki skill nahi mili — skill_store se sahi naam dekho."), false);
                    if (AbstractC8011tn2.o("not_found")) {
                        return jSONObjectR3;
                    }
                    jSONObjectR3.put("_reason", "not_found");
                    return jSONObjectR3;
                }
                C5281jc2 c5281jc6 = c6085mc3.b;
                c5549kc2.R = yc;
                c5549kc2.S = null;
                c5549kc2.Z = 5;
                c5281jc6.getClass();
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C3676dc2(c5281jc6, yc, null), c5549kc2);
                if (objH == xu) {
                    return xu;
                }
                objH2 = objH;
                yc2 = yc;
                str5 = (String) objH2;
                if (str5 == null) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Skill '", yc2.a, "' install ho gayi ✨ ab main iska tarika use karungi."), true);
                }
                jSONObjectR4 = AbstractC0094Ax.r("success", "message", str5, false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "error");
                return jSONObjectR4;
            case 5:
                yc2 = (YC) c5549kc2.R;
                Gg3.i(objH2);
                str5 = (String) objH2;
                if (str5 == null) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Skill '", yc2.a, "' install ho gayi ✨ ab main iska tarika use karungi."), true);
                }
                jSONObjectR4 = AbstractC0094Ax.r("success", "message", str5, false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "error");
                return jSONObjectR4;
            case 6:
                str3 = c5549kc2.W;
                strConcat = c5549kc2.V;
                str2 = c5549kc2.U;
                strJ4 = c5549kc2.T;
                strJ3 = (String) c5549kc2.S;
                c6085mc5 = (C6085mc2) c5549kc2.R;
                Gg3.i(objH2);
                f42 = (F42) objH2;
                if (f42 == F42.P) {
                    return AbstractC0094Ax.r("success", "message", K42.q(K42.a, strConcat, str3), true);
                }
                if (f42 != F42.O) {
                    StringBuilder sbN2 = AbstractC0094Ax.n("---\nname: ", strJ3, "\ndescription: ", strJ4, "\n---\n");
                    sbN2.append(str2);
                    String strF2 = c6085mc5.b.f(sbN2.toString(), "custom", "");
                    if (strF2 == null) {
                    }
                }
                f43 = F42.Q;
                if (f42 != f43) {
                    K42.o(K42.a, strConcat, str3, false, 12);
                }
                String strP1 = AbstractC5868ln2.p0(300, str2);
                if (str2.length() > 300) {
                    str6 = "...";
                } else {
                    str6 = "";
                }
                if (f42 == f43) {
                    K42 k44 = K42.a;
                    strL = K42.l(f42);
                }
                jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC0094Ax.n("Ye skill save karne wali hoon — '", strJ3, "': ", strJ4, "\nSteps: "), strP1, str6, "\nUser ko ye padh ke suna do aur poochho 'save kar doon?'. Unke haan bolne ke BAAD hi yahi create_skill dobara call karna.", strL), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR5;
                }
                jSONObjectR5.put("_reason", "needs_input");
                return jSONObjectR5;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("use_skill"), C7854tC2.a("list_skills"), C7854tC2.a("skill_store"), C7854tC2.a("install_skill"), C7854tC2.a("uninstall_skill"), C7854tC2.a("create_skill"));
    }
}
