package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: kz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5648kz2 implements InterfaceC3035bC2 {
    public static volatile String d;
    public static volatile String e;
    public final Context a;
    public final List b = AbstractC6820pM.i("termux_run", "termux_run_in_ubuntu", "termux_read_more", "termux_find_in_output", "termux_open_session", "termux_status", "termux_install_package", "termux_write_file", "termux_read_file", "termux_setup_recipe", "termux_list_recipes", "termux_get_app");
    public static final Set c = B52.i("termux_read_more", "termux_find_in_output", "termux_list_recipes", "termux_get_app");
    public static final ConcurrentHashMap f = new ConcurrentHashMap();

    public C5648kz2(Context context) {
        this.a = context;
    }

    public static JSONObject e(String str, String str2, C9395yy2 c9395yy2, boolean z) throws JSONException {
        LQ1 lq1 = AbstractC5644ky2.a;
        List listI = AbstractC6820pM.i(AbstractC5644ky2.d(c9395yy2.a), AbstractC5644ky2.d(c9395yy2.b));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strQ = AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62);
        d = strQ;
        e = str;
        String strJ = AbstractC3708dj.j(z ? "(Ye usi run ka nateeja hai jo pehle se chal raha tha — maine ise dobara nahi chalaya.) " : "", c9395yy2.a() ? AbstractC3708dj.j(str2, " me chal gaya (exit 0)") : AbstractC6494o8.k(str2, c9395yy2.c, " me fail hua — exit code "));
        String str3 = c9395yy2.a() ? null : "error";
        if (AbstractC8011tn2.o(strQ)) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", NK.g(strJ, ". Kuch print nahi hua.", c9395yy2.a() ? "" : " Exit code hi ekmatra clue hai.\n\nAB KYA KARNA HAI: upar ka output padh kar wajah samjho aur command theek karo (galat path, missing package, permission, typo). Nayi command chalane se PEHLE user ko ek chhote vaakya me batao ki kya gadbad thi aur ab kya chala rahi ho, phir usi jawab me use chalao. Wahi command bina badle dobara mat chalao. Do-teen koshish me bhi na bane to ruk kar user ko batao kahan atki ho."), c9395yy2.a());
            if (str3 != null && !AbstractC8011tn2.o(str3)) {
                jSONObjectR.put("_reason", str3);
            }
            return jSONObjectR;
        }
        String strB = AbstractC5644ky2.b(1600, strQ);
        List listA = c9395yy2.a() ? Q50.O : AbstractC5644ky2.a(strQ);
        String strConcat = listA.isEmpty() ? "" : "\n\nDhyaan dene layak lines:\n".concat(AbstractC6552oM.Q(listA, "\n", null, null, null, 62));
        String str4 = c9395yy2.d ? "\n\n(Termux ne output ko 100 KB pe kaat diya — shuruaat ka hissa gaya.)" : "";
        String str5 = c9395yy2.a() ? "" : "\n\nAB KYA KARNA HAI: upar ka output padh kar wajah samjho aur command theek karo (galat path, missing package, permission, typo). Nayi command chalane se PEHLE user ko ek chhote vaakya me batao ki kya gadbad thi aur ab kya chala rahi ho, phir usi jawab me use chalao. Wahi command bina badle dobara mat chalao. Do-teen koshish me bhi na bane to ruk kar user ko batao kahan atki ho.";
        boolean zA = c9395yy2.a();
        StringBuilder sbC = AbstractC2868ab2.c(strJ, ".\n\n", strB, strConcat, str4);
        sbC.append(str5);
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", sbC.toString(), zA);
        if (str3 != null && !AbstractC8011tn2.o(str3)) {
            jSONObjectR2.put("_reason", str3);
        }
        return jSONObjectR2;
    }

    public static String f(AbstractC0517Ey2 abstractC0517Ey2, String str) {
        int i;
        String str2;
        if (abstractC0517Ey2 instanceof C8859wy2) {
            return C0675Gm0.a0(C1137Kx2.f, false);
        }
        if (abstractC0517Ey2 instanceof C9127xy2) {
            return "Termux install hai aur permission bhi mili hui hai — dikkat sirf ye hai ki Termux abhi band pada hai aur Android ne mujhe use background me chalu nahi karne diya. User ko bolo ek baar Termux khol le aur use band na kare, phir wahi baat dobara bole. Baar-baar ho to Termux ki battery setting 'Unrestricted' kar de. 'Termux install nahi hai' ya 'permission do' MAT bolna — wo dono theek hain.";
        }
        if (abstractC0517Ey2 instanceof C0101Ay2) {
            return AbstractC6079mb1.e("Termux ko command de hi nahi payi. System ne ye kaha: ", AbstractC5868ln2.p0(200, ((C0101Ay2) abstractC0517Ey2).a), ". Termux install hai aur permission bhi mili hui hai, to baat un dono ki nahi hai. User se kaho ek baar Termux khol ke dekhe, phir dobara bole. Kya kharab hai iska andaza mat lagao — jo system ne kaha wahi batao.");
        }
        if (abstractC0517Ey2 instanceof C8591vy2) {
            return "Mujhe Termux me command chalane ki permission nahi mili. Android Settings → Apps → Maya → Permissions me 'Run commands in Termux' allow kar do.";
        }
        if (abstractC0517Ey2 instanceof C8055ty2) {
            return "Termux me external apps abhi band hain — ye ek baar ka setup hai jo tumhe khud Termux khol ke type karna padega, koi app ise apne aap nahi kar sakta. Ye line chalao:\n\nmkdir -p ~/.termux && echo 'allow-external-apps = true' >> ~/.termux/termux.properties && termux-reload-settings\n\nUske baad main sab kuch chala sakungi.";
        }
        if (abstractC0517Ey2 instanceof C9663zy2) {
            C9663zy2 c9663zy2 = (C9663zy2) abstractC0517Ey2;
            int i2 = c9663zy2.a;
            String str3 = c9663zy2.b;
            return AbstractC6079mb1.c(i2, "Termux ne command lene se mana kar diya (error ", ")", AbstractC8011tn2.o(str3) ^ true ? ": ".concat(AbstractC5868ln2.p0(300, str3)) : ".");
        }
        if (abstractC0517Ey2 instanceof C0205By2) {
            C0205By2 c0205By2 = (C0205By2) abstractC0517Ey2;
            return E93.a(c0205By2.a, str, "Termux", c0205By2.b, false);
        }
        if (abstractC0517Ey2 instanceof C0413Dy2) {
            i = ((C0413Dy2) abstractC0517Ey2).a;
            str2 = " second me koi nateeja nahi aaya, aur maine dekha: Termux me iska koi process bhi nahi chal raha. Yaani ye ya to chali hi nahi, ya beech me maar di gayi (Android kabhi-kabhi Termux ke process maar deta hai). Ek baar dobara chalao; phir bhi yahi ho to termux_status chalao.";
        } else {
            if (!(abstractC0517Ey2 instanceof C0309Cy2)) {
                if (abstractC0517Ey2 instanceof C8323uy2) {
                    return "Session khul gaya.";
                }
                if (abstractC0517Ey2 instanceof C9395yy2) {
                    return "";
                }
                throw new C6288nN();
            }
            i = ((C0309Cy2) abstractC0517Ey2).a;
            str2 = " second me koi nateeja nahi aaya, aur Termux ne mere check ka bhi theek jawab nahi diya — to mujhe sach me nahi pata ki ye chal rahi hai, atki hai ya chali hi nahi. Andaza mat lagao aur 'ho gaya' mat bolo. termux_status chalao, aur user se kaho Termux khol ke dekh le.";
        }
        return AbstractC0094Ax.i("'", str, "' ka ", i, str2);
    }

    public static /* synthetic */ Serializable p(C5648kz2 c5648kz2, String str, String str2, int i, int i2, IO0 io0, C1003Jq0 c1003Jq0, AbstractC4710hU abstractC4710hU, int i3) {
        return c5648kz2.o(str, str2, i, i2, (i3 & 16) != 0 ? IO0.TERMUX : io0, (i3 & 32) != 0 ? null : c1003Jq0, abstractC4710hU);
    }

    public static JSONObject t(String str, String str2, C9395yy2 c9395yy2, C7787sy2 c7787sy2) throws JSONException {
        Sh3 sh3T;
        if (c7787sy2 != null) {
            C2276Vw2 c2276Vw2 = C2276Vw2.a;
            sh3T = C2276Vw2.t(c7787sy2);
        } else {
            sh3T = null;
        }
        C5761lP0 c5761lP0 = sh3T instanceof C5761lP0 ? (C5761lP0) sh3T : null;
        if (c5761lP0 == null) {
            return null;
        }
        LQ1 lq1 = AbstractC5644ky2.a;
        List listI = AbstractC6820pM.i(AbstractC5644ky2.d(c9395yy2.a), AbstractC5644ky2.d(c9395yy2.b));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strQ = AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62);
        d = strQ;
        e = str;
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", E93.b(str, str2, AbstractC8011tn2.o(strQ) ? "" : AbstractC5644ky2.b(900, strQ), c9395yy2.c, c5761lP0.a), true);
        if (!AbstractC8011tn2.o("user_stopped")) {
            jSONObjectR.put("_reason", "user_stopped");
        }
        return jSONObjectR;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x0270  */
    /* JADX WARN: Code duplicated, block: B:108:0x027f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0284  */
    /* JADX WARN: Code duplicated, block: B:112:0x028f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0295  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:119:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:120:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:130:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:131:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:134:0x0305  */
    /* JADX WARN: Code duplicated, block: B:136:0x0317  */
    /* JADX WARN: Code duplicated, block: B:139:0x0322  */
    /* JADX WARN: Code duplicated, block: B:140:0x0334  */
    /* JADX WARN: Code duplicated, block: B:143:0x033f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0352  */
    /* JADX WARN: Code duplicated, block: B:147:0x035d  */
    /* JADX WARN: Code duplicated, block: B:164:0x03db  */
    /* JADX WARN: Code duplicated, block: B:167:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:168:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:170:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:171:0x0405  */
    /* JADX WARN: Code duplicated, block: B:173:0x0413 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:174:0x0414 A[PHI: r2
  0x0414: PHI (r2v46 java.lang.Object) = (r2v48 java.lang.Object), (r2v49 java.lang.Object) binds: [B:172:0x0411, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:58:0x0109  */
    /* JADX WARN: Code duplicated, block: B:61:0x0120  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135 A[LOOP:1: B:62:0x012f->B:64:0x0135, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0187  */
    /* JADX WARN: Code duplicated, block: B:70:0x0192  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C1972Sy2 c1972Sy2;
        JSONObject jSONObject2;
        C5648kz2 c5648kz2;
        C5648kz2 c5648kz3;
        String str2;
        JSONObject jSONObjectR;
        Integer num;
        String strOptString;
        boolean z;
        int iIntValue;
        int iOptInt;
        Integer numValueOf;
        String strJ;
        String str3;
        JSONObject jSONObjectR2;
        List list;
        ArrayList arrayList;
        Iterator it;
        int i;
        boolean z2;
        Integer numValueOf2;
        int iIntValue2;
        int iOptInt2;
        Object objR;
        Object obj;
        Object obj2;
        Object obj3;
        String str4 = str;
        if (interfaceC4174fU instanceof C1972Sy2) {
            c1972Sy2 = (C1972Sy2) interfaceC4174fU;
            int i2 = c1972Sy2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1972Sy2.W = i2 - Integer.MIN_VALUE;
            } else {
                c1972Sy2 = new C1972Sy2(this, interfaceC4174fU);
            }
        } else {
            c1972Sy2 = new C1972Sy2(this, interfaceC4174fU);
        }
        C1972Sy2 c1972Sy3 = c1972Sy2;
        Object obj4 = c1972Sy3.U;
        XU xu = XU.O;
        int i3 = c1972Sy3.W;
        if (i3 != 0) {
            if (i3 == 1) {
                JSONObject jSONObject3 = c1972Sy3.T;
                String str5 = c1972Sy3.S;
                c5648kz3 = c1972Sy3.R;
                Gg3.i(obj4);
                jSONObject2 = jSONObject3;
                str4 = str5;
                obj2 = obj4;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj4);
                obj3 = obj4;
            }
            return obj3;
        }
        Gg3.i(obj4);
        if (c.contains(str4)) {
            jSONObject2 = jSONObject;
            c5648kz2 = this;
        } else {
            c1972Sy3.R = this;
            c1972Sy3.S = str4;
            jSONObject2 = jSONObject;
            c1972Sy3.T = jSONObject2;
            c1972Sy3.W = 1;
            Object objD = d(c1972Sy3);
            if (objD == xu) {
                return xu;
            }
            c5648kz3 = this;
            obj2 = objD;
        }
        c1972Sy3.R = null;
        c1972Sy3.S = null;
        c1972Sy3.T = null;
        c1972Sy3.W = 2;
        c5648kz2.getClass();
        switch (str4.hashCode()) {
            case -2139603371:
                if (str4.equals("termux_read_file")) {
                    objR = c5648kz2.k(jSONObject2.optString("path"), c1972Sy3);
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -2139388882:
                if (str4.equals("termux_read_more")) {
                    int iOptInt3 = jSONObject2.optInt("page", 2);
                    str2 = d;
                    if (str2 != null || AbstractC8011tn2.o(str2)) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi tak koi Termux command ka output nahi hai jise aage padh sakun.", false);
                        objR = jSONObjectR;
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR.put("_reason", "nothing_to_do");
                            objR = jSONObjectR;
                        }
                    } else {
                        LQ1 lq1 = AbstractC5644ky2.a;
                        C5376jy2 c5376jy2 = (C5376jy2) AbstractC6552oM.L((iOptInt3 < 1 ? 1 : iOptInt3) - 1, AbstractC5644ky2.c(1600, str2));
                        if (c5376jy2 == null) {
                            objR = AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("Itne page hain hi nahi — '", e, "' ka output ", AbstractC5644ky2.c(1600, str2).size(), " page ka tha, bas."), false);
                        } else {
                            int i4 = c5376jy2.b;
                            String strG = i4 < c5376jy2.c ? AbstractC1329Mu.g("\n\n(Aur peeche jaana ho to page ", i4 + 1, " bolo.)") : "\n\n(Yahi shuruaat hai, isse peeche kuch nahi.)";
                            String str6 = e;
                            int i5 = c5376jy2.d;
                            int i6 = c5376jy2.e;
                            int i7 = c5376jy2.f;
                            String str7 = c5376jy2.a;
                            StringBuilder sbL = AbstractC1329Mu.l("'", i5, str6, "' — line ", " se ");
                            AbstractC0094Ax.x(sbL, i6, " (kul ", i7, "):\n\n");
                            objR = AbstractC0094Ax.r("success", "message", NK.h(sbL, str7, strG), true);
                        }
                    }
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -1389358144:
                if (str4.equals("termux_setup_recipe")) {
                    objR = c5648kz2.r(jSONObject2.optInt("start_at", 1), c1972Sy3, jSONObject2.optString("name"));
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -1128876079:
                if (str4.equals("termux_open_session")) {
                    objR = c5648kz2.j(AbstractC5868ln2.s0(jSONObject2.optString("command")).toString(), c1972Sy3);
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -956091813:
                num = null;
                if (str4.equals("termux_run")) {
                    String strOptString2 = jSONObject2.optString("command");
                    strOptString = jSONObject2.optString("workdir");
                    if (AbstractC8011tn2.o(strOptString)) {
                        strOptString = "/data/data/com.termux/files/home";
                    }
                    if (jSONObject2.has("timeout_sec")) {
                        z = false;
                        iOptInt = jSONObject2.optInt("timeout_sec", 0);
                        numValueOf = Integer.valueOf(iOptInt);
                        if (iOptInt > 0) {
                            num = numValueOf;
                        }
                    } else {
                        z = false;
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 30;
                    }
                    objR = c5648kz2.n(strOptString2, strOptString, iIntValue, jSONObject2.optBoolean("confirmed", z), false, jSONObject2.optBoolean("background", z), c1972Sy3);
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -325487246:
                if (str4.equals("termux_install_package")) {
                    strJ = AbstractC0094Ax.j("packages", jSONObject2);
                    if (strJ.length() == 0) {
                        objR = AbstractC0094Ax.r("success", "message", "Kaunsa package install karna hai?", false);
                    } else {
                        objR = c5648kz2.n("pkg install -y ".concat(strJ), "/data/data/com.termux/files/home", 600, false, false, false, c1972Sy3);
                    }
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -227824248:
                if (str4.equals("termux_get_app")) {
                    objR = c5648kz2.h(c1972Sy3);
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case 468732037:
                if (str4.equals("termux_find_in_output")) {
                    String strOptString3 = jSONObject2.optString("text");
                    str3 = d;
                    if (str3 != null || AbstractC8011tn2.o(str3)) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Koi pichhla output hai hi nahi.", false);
                        objR = jSONObjectR2;
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR2.put("_reason", "nothing_to_do");
                            objR = jSONObjectR2;
                        }
                    } else if (AbstractC8011tn2.o(strOptString3)) {
                        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Dhoondhna kya hai wo batao.", false);
                        objR = jSONObjectR3;
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR3.put("_reason", "needs_input");
                            objR = jSONObjectR3;
                        }
                    } else {
                        LQ1 lq2 = AbstractC5644ky2.a;
                        if (AbstractC8011tn2.o(strOptString3)) {
                            list = Q50.O;
                        } else {
                            ArrayList arrayList2 = new ArrayList(30);
                            int i8 = 0;
                            for (Object obj5 : AbstractC5868ln2.e0(str3, new String[]{"\n"})) {
                                int i9 = i8 + 1;
                                if (i8 < 0) {
                                    AbstractC6820pM.q();
                                    throw null;
                                }
                                String str8 = (String) obj5;
                                if (arrayList2.size() < 30 && AbstractC5868ln2.x(str8, strOptString3, true)) {
                                    arrayList2.add(i9 + ": " + AbstractC5868ln2.s0(str8).toString());
                                }
                                i8 = i9;
                            }
                            list = arrayList2;
                        }
                        if (list.isEmpty()) {
                            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString3, "' pichhle output me kahin nahi mila."), false);
                            objR = jSONObjectR4;
                            if (!AbstractC8011tn2.o("not_found")) {
                                jSONObjectR4.put("_reason", "not_found");
                                objR = jSONObjectR4;
                            }
                        } else {
                            int size = list.size();
                            String strQ = AbstractC6552oM.Q(list, "\n", null, null, null, 62);
                            StringBuilder sbL2 = AbstractC1329Mu.l("'", size, strOptString3, "' — ", " jagah:\n");
                            sbL2.append(strQ);
                            objR = AbstractC0094Ax.r("success", "message", sbL2.toString(), true);
                        }
                    }
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case 859015220:
                if (str4.equals("termux_list_recipes")) {
                    List<C5912ly2> list2 = AbstractC7252qy2.a;
                    arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
                    for (C5912ly2 c5912ly2 : list2) {
                        String str9 = c5912ly2.a;
                        List list3 = c5912ly2.d;
                        it = list3.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            i += ((C6180my2) it.next()).c;
                        }
                        int size2 = list3.size();
                        StringBuilder sbI = AbstractC6079mb1.i(str9, " — ");
                        sbI.append(c5912ly2.b);
                        sbI.append(": ");
                        NK.i(i, c5912ly2.c, " (~", " min, ", sbI);
                        sbI.append(size2);
                        sbI.append(" step)");
                        arrayList.add(sbI.toString());
                    }
                    objR = AbstractC0094Ax.r("success", "message", "Termux me main ye cheezein khud install kar sakti hoon:\n".concat(AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62)), true);
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case 1077861981:
                if (str4.equals("termux_run_in_ubuntu")) {
                    String strOptString4 = jSONObject2.optString("command");
                    if (jSONObject2.has("timeout_sec")) {
                        z2 = false;
                        iOptInt2 = jSONObject2.optInt("timeout_sec", 0);
                        numValueOf2 = Integer.valueOf(iOptInt2);
                        if (iOptInt2 <= 0) {
                        }
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        } else {
                            iIntValue2 = 45;
                        }
                        objR = c5648kz2.n(strOptString4, "/data/data/com.termux/files/home", iIntValue2, jSONObject2.optBoolean("confirmed", z2), true, jSONObject2.optBoolean("background", z2), c1972Sy3);
                    } else {
                        z2 = false;
                    }
                    numValueOf2 = null;
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        iIntValue2 = 45;
                    }
                    objR = c5648kz2.n(strOptString4, "/data/data/com.termux/files/home", iIntValue2, jSONObject2.optBoolean("confirmed", z2), true, jSONObject2.optBoolean("background", z2), c1972Sy3);
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case 1319339554:
                if (str4.equals("termux_status")) {
                    objR = c5648kz2.s(c1972Sy3);
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case 1925089292:
                if (str4.equals("termux_write_file")) {
                    objR = c5648kz2.u(jSONObject2, c1972Sy3);
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            default:
                objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
        }
        JSONObject jSONObject4 = (JSONObject) obj2;
        if (jSONObject4 != null) {
            return jSONObject4;
        }
        c5648kz2 = c5648kz3;
        c1972Sy3.R = null;
        c1972Sy3.S = null;
        c1972Sy3.T = null;
        c1972Sy3.W = 2;
        c5648kz2.getClass();
        switch (str4.hashCode()) {
            case -2139603371:
                if (str4.equals("termux_read_file")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    objR = c5648kz2.k(jSONObject2.optString("path"), c1972Sy3);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -2139388882:
                if (str4.equals("termux_read_more")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    int iOptInt4 = jSONObject2.optInt("page", 2);
                    str2 = d;
                    if (str2 != null) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi tak koi Termux command ka output nahi hai jise aage padh sakun.", false);
                        objR = jSONObjectR;
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR.put("_reason", "nothing_to_do");
                            objR = jSONObjectR;
                        }
                    } else {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi tak koi Termux command ka output nahi hai jise aage padh sakun.", false);
                        objR = jSONObjectR;
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR.put("_reason", "nothing_to_do");
                            objR = jSONObjectR;
                        }
                    }
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -1389358144:
                if (str4.equals("termux_setup_recipe")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    objR = c5648kz2.r(jSONObject2.optInt("start_at", 1), c1972Sy3, jSONObject2.optString("name"));
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -1128876079:
                if (str4.equals("termux_open_session")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    objR = c5648kz2.j(AbstractC5868ln2.s0(jSONObject2.optString("command")).toString(), c1972Sy3);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -956091813:
                num = null;
                if (str4.equals("termux_run")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    String strOptString5 = jSONObject2.optString("command");
                    strOptString = jSONObject2.optString("workdir");
                    if (AbstractC8011tn2.o(strOptString)) {
                        strOptString = "/data/data/com.termux/files/home";
                    }
                    if (jSONObject2.has("timeout_sec")) {
                        z = false;
                        iOptInt = jSONObject2.optInt("timeout_sec", 0);
                        numValueOf = Integer.valueOf(iOptInt);
                        if (iOptInt > 0) {
                            num = numValueOf;
                        }
                    } else {
                        z = false;
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 30;
                    }
                    objR = c5648kz2.n(strOptString5, strOptString, iIntValue, jSONObject2.optBoolean("confirmed", z), false, jSONObject2.optBoolean("background", z), c1972Sy3);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -325487246:
                if (str4.equals("termux_install_package")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    strJ = AbstractC0094Ax.j("packages", jSONObject2);
                    if (strJ.length() == 0) {
                        objR = AbstractC0094Ax.r("success", "message", "Kaunsa package install karna hai?", false);
                    } else {
                        objR = c5648kz2.n("pkg install -y ".concat(strJ), "/data/data/com.termux/files/home", 600, false, false, false, c1972Sy3);
                    }
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case -227824248:
                if (str4.equals("termux_get_app")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    objR = c5648kz2.h(c1972Sy3);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case 468732037:
                if (str4.equals("termux_find_in_output")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    String strOptString6 = jSONObject2.optString("text");
                    str3 = d;
                    if (str3 != null) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Koi pichhla output hai hi nahi.", false);
                        objR = jSONObjectR2;
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR2.put("_reason", "nothing_to_do");
                            objR = jSONObjectR2;
                        }
                    } else {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Koi pichhla output hai hi nahi.", false);
                        objR = jSONObjectR2;
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR2.put("_reason", "nothing_to_do");
                            objR = jSONObjectR2;
                        }
                    }
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case 859015220:
                if (str4.equals("termux_list_recipes")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    List<C5912ly2> list4 = AbstractC7252qy2.a;
                    arrayList = new ArrayList(AbstractC7088qM.r(list4, 10));
                    while (r1.hasNext()) {
                        String str10 = c5912ly2.a;
                        List list5 = c5912ly2.d;
                        it = list5.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            i += ((C6180my2) it.next()).c;
                        }
                        int size3 = list5.size();
                        StringBuilder sbI2 = AbstractC6079mb1.i(str10, " — ");
                        sbI2.append(c5912ly2.b);
                        sbI2.append(": ");
                        NK.i(i, c5912ly2.c, " (~", " min, ", sbI2);
                        sbI2.append(size3);
                        sbI2.append(" step)");
                        arrayList.add(sbI2.toString());
                    }
                    objR = AbstractC0094Ax.r("success", "message", "Termux me main ye cheezein khud install kar sakti hoon:\n".concat(AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62)), true);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case 1077861981:
                if (str4.equals("termux_run_in_ubuntu")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    String strOptString7 = jSONObject2.optString("command");
                    if (jSONObject2.has("timeout_sec")) {
                        z2 = false;
                        iOptInt2 = jSONObject2.optInt("timeout_sec", 0);
                        numValueOf2 = Integer.valueOf(iOptInt2);
                        if (iOptInt2 <= 0) {
                        }
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        } else {
                            iIntValue2 = 45;
                        }
                        objR = c5648kz2.n(strOptString7, "/data/data/com.termux/files/home", iIntValue2, jSONObject2.optBoolean("confirmed", z2), true, jSONObject2.optBoolean("background", z2), c1972Sy3);
                    } else {
                        z2 = false;
                    }
                    numValueOf2 = null;
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        iIntValue2 = 45;
                    }
                    objR = c5648kz2.n(strOptString7, "/data/data/com.termux/files/home", iIntValue2, jSONObject2.optBoolean("confirmed", z2), true, jSONObject2.optBoolean("background", z2), c1972Sy3);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case 1319339554:
                if (str4.equals("termux_status")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    objR = c5648kz2.s(c1972Sy3);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            case 1925089292:
                if (str4.equals("termux_write_file")) {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                } else {
                    objR = c5648kz2.u(jSONObject2, c1972Sy3);
                }
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
            default:
                objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                obj = objR;
                obj3 = obj;
                if (obj == xu) {
                    return xu;
                }
                return obj3;
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("termux_run"), C7854tC2.a("termux_run_in_ubuntu"), C7854tC2.a("termux_read_more"), C7854tC2.a("termux_find_in_output"), C7854tC2.a("termux_open_session"), C7854tC2.a("termux_status"), C7854tC2.a("termux_install_package"), C7854tC2.a("termux_write_file"), C7854tC2.a("termux_read_file"), C7854tC2.a("termux_setup_recipe"), C7854tC2.a("termux_list_recipes"), C7854tC2.a("termux_get_app"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C1868Ry2 c1868Ry2;
        C5648kz2 c5648kz2;
        if (interfaceC4174fU instanceof C1868Ry2) {
            c1868Ry2 = (C1868Ry2) interfaceC4174fU;
            int i = c1868Ry2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1868Ry2.U = i - Integer.MIN_VALUE;
            } else {
                c1868Ry2 = new C1868Ry2(this, interfaceC4174fU);
            }
        } else {
            c1868Ry2 = new C1868Ry2(this, interfaceC4174fU);
        }
        Object objF = c1868Ry2.S;
        XU xu = XU.O;
        int i2 = c1868Ry2.U;
        if (i2 == 0) {
            Gg3.i(objF);
            C0409Dx2 c0409Dx2 = C0409Dx2.a;
            c1868Ry2.R = this;
            c1868Ry2.U = 1;
            objF = c0409Dx2.f(this.a, c1868Ry2);
            if (objF == xu) {
                return xu;
            }
            c5648kz2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5648kz2 = c1868Ry2.R;
            Gg3.i(objF);
        }
        AbstractC1344Mx2 abstractC1344Mx2 = (AbstractC1344Mx2) objF;
        JSONObject jSONObjectR = null;
        if (!AbstractC2894ag3.b(abstractC1344Mx2, C1137Kx2.e)) {
            if (AbstractC2894ag3.b(abstractC1344Mx2, C1137Kx2.f)) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", C0675Gm0.a0(abstractC1344Mx2, false), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put("_reason", "not_found");
                }
            } else if (abstractC1344Mx2 instanceof C1240Lx2) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", C0675Gm0.a0(abstractC1344Mx2, false), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put("_reason", "not_found");
                }
            } else if (AbstractC2894ag3.b(abstractC1344Mx2, C1137Kx2.b)) {
                C0409Dx2 c0409Dx3 = C0409Dx2.a;
                Context context = c5648kz2.a;
                jSONObjectR = AbstractC0094Ax.r("success", "message", C0675Gm0.a0(abstractC1344Mx2, C0409Dx2.d(context, new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null)))), false);
                if (!AbstractC8011tn2.o("needs_permission")) {
                    jSONObjectR.put("_reason", "needs_permission");
                }
            } else {
                if (!(AbstractC2894ag3.b(abstractC1344Mx2, C1137Kx2.d) ? true : AbstractC2894ag3.b(abstractC1344Mx2, C1137Kx2.c))) {
                    throw new C6288nN();
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", C0675Gm0.a0(abstractC1344Mx2, false), false);
                if (!AbstractC8011tn2.o("needs_permission")) {
                    jSONObjectR.put("_reason", "needs_permission");
                }
            }
        }
        return jSONObjectR;
    }

    public final JSONObject g(AbstractC0517Ey2 abstractC0517Ey2, String str, int i) throws JSONException {
        JSONObject jSONObjectR;
        if (abstractC0517Ey2 instanceof C8859wy2) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", f(abstractC0517Ey2, str), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR.put("_reason", "not_found");
            }
        } else if (abstractC0517Ey2 instanceof C8591vy2) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", f(abstractC0517Ey2, str), false);
            if (!AbstractC8011tn2.o("needs_permission")) {
                jSONObjectR.put("_reason", "needs_permission");
            }
        } else {
            boolean z = abstractC0517Ey2 instanceof C8055ty2;
            Context context = this.a;
            if (z) {
                C0409Dx2 c0409Dx2 = C0409Dx2.a;
                jSONObjectR = AbstractC0094Ax.r("success", "message", C0409Dx2.g(context) ? "Termux me ek baar ka setup baaki hai jo sirf Termux ke andar se hota hai. Maine Termux khol diya hai aur line clipboard me daal di hai. User ko bolo: Termux ki screen pe ungli dabaye rakho, Paste dabao, phir Enter. Uske baad dobara bole — tab main sab kuch chala sakungi." : f(abstractC0517Ey2, str), false);
                if (!AbstractC8011tn2.o("needs_permission")) {
                    jSONObjectR.put("_reason", "needs_permission");
                }
            } else if (abstractC0517Ey2 instanceof C9127xy2) {
                C1556Oy2 c1556Oy2 = C1556Oy2.a;
                boolean zK = C1556Oy2.k(context);
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("TERMUX not running, open tried=" + zK);
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(f(abstractC0517Ey2, str), zK ? " Maine Termux kholne ki koshish ki hai — screen pe Termux na dikhe to user khud khol le." : ""), false);
                if (!AbstractC8011tn2.o("needs_permission")) {
                    jSONObjectR.put("_reason", "needs_permission");
                }
            } else {
                jSONObjectR = AbstractC0094Ax.r("success", "message", f(abstractC0517Ey2, str), false);
                if (!AbstractC8011tn2.o("error")) {
                    jSONObjectR.put("_reason", "error");
                }
            }
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:102:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:56:0x0103  */
    /* JADX WARN: Code duplicated, block: B:59:0x0124  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127  */
    /* JADX WARN: Code duplicated, block: B:62:0x012f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0132  */
    /* JADX WARN: Code duplicated, block: B:65:0x0136  */
    /* JADX WARN: Code duplicated, block: B:66:0x0138  */
    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0143  */
    /* JADX WARN: Code duplicated, block: B:72:0x0146  */
    /* JADX WARN: Code duplicated, block: B:74:0x014c  */
    /* JADX WARN: Code duplicated, block: B:75:0x014f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0153  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0171  */
    /* JADX WARN: Code duplicated, block: B:82:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0181  */
    /* JADX WARN: Code duplicated, block: B:85:0x0184  */
    /* JADX WARN: Code duplicated, block: B:87:0x0188  */
    /* JADX WARN: Code duplicated, block: B:88:0x018b  */
    /* JADX WARN: Code duplicated, block: B:92:0x019a  */
    /* JADX WARN: Code duplicated, block: B:93:0x019e  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a8  */
    public final Object h(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C2076Ty2 c2076Ty2;
        C5648kz2 c5648kz2;
        AbstractC2176Ux2 abstractC2176Ux2;
        boolean z;
        boolean zEquals;
        C1864Rx2 c1864Rx2;
        String strConcat;
        boolean z2;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        int iC;
        JSONObject jSONObjectR3;
        if (interfaceC4174fU instanceof C2076Ty2) {
            c2076Ty2 = (C2076Ty2) interfaceC4174fU;
            int i = c2076Ty2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2076Ty2.U = i - Integer.MIN_VALUE;
            } else {
                c2076Ty2 = new C2076Ty2(this, interfaceC4174fU);
            }
        } else {
            c2076Ty2 = new C2076Ty2(this, interfaceC4174fU);
        }
        Object objH = c2076Ty2.S;
        XU xu = XU.O;
        int i2 = c2076Ty2.U;
        C1864Rx2 c1864Rx3 = C1864Rx2.b;
        String str = "needs_input";
        if (i2 != 0) {
            if (i2 == 1) {
                c5648kz2 = c2076Ty2.R;
                Gg3.i(objH);
            } else {
                if (i2 == 2) {
                    c5648kz2 = c2076Ty2.R;
                    Gg3.i(objH);
                    abstractC2176Ux2 = (AbstractC2176Ux2) objH;
                    if (AbstractC2894ag3.b(abstractC2176Ux2, c1864Rx3)) {
                        z = true;
                    } else {
                        z = abstractC2176Ux2 instanceof C1760Qx2;
                    }
                    if (z) {
                        C3770dy2 c3770dy2 = C3770dy2.a;
                        C3770dy2.j(c5648kz2.a, null);
                        C2284Vy2 c2284Vy2 = new C2284Vy2(2, null);
                        c2076Ty2.R = null;
                        c2076Ty2.U = 3;
                        objH = AbstractC6885pb3.q(8000L, c2284Vy2, c2076Ty2);
                        if (objH == xu) {
                            return xu;
                        }
                    } else if (abstractC2176Ux2 instanceof C2072Tx2) {
                        C3770dy2 c3770dy3 = C3770dy2.a;
                        C3770dy2.f(c5648kz2.a.getApplicationContext());
                        abstractC2176Ux2 = (AbstractC2176Ux2) C3770dy2.d.getValue();
                    }
                    File file = AbstractC3806e6.a;
                    Set set = AbstractC2280Vx2.a;
                    zEquals = abstractC2176Ux2.equals(c1864Rx3);
                    c1864Rx2 = C1864Rx2.c;
                    if (zEquals) {
                        strConcat = "idle";
                    } else if (abstractC2176Ux2.equals(C1864Rx2.a)) {
                        strConcat = "finding";
                    } else if (abstractC2176Ux2 instanceof C1656Px2) {
                        strConcat = "downloading";
                    } else if (abstractC2176Ux2 instanceof C2072Tx2) {
                        strConcat = "ready";
                    } else if (abstractC2176Ux2 instanceof C1968Sx2) {
                        strConcat = "installing";
                    } else if (abstractC2176Ux2.equals(c1864Rx2)) {
                        strConcat = "installed";
                    } else {
                        if (!(abstractC2176Ux2 instanceof C1760Qx2)) {
                            throw new C6288nN();
                        }
                        strConcat = "failed_".concat(AbstractC9355yo2.p(((C1760Qx2) abstractC2176Ux2).a).toLowerCase(Locale.ROOT));
                    }
                    PU1.f("TERMUX get tool -> ", strConcat);
                    if (abstractC2176Ux2 instanceof C1760Qx2) {
                        String strD = AbstractC2280Vx2.d(abstractC2176Ux2);
                        iC = AbstractC0094Ax.C(((C1760Qx2) abstractC2176Ux2).a);
                        if (iC == 0) {
                            str = "unreachable";
                        } else if (iC == 1) {
                            str = "not_found";
                        } else if (iC != 6) {
                            str = "error";
                        }
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", strD, false);
                        if (AbstractC8011tn2.o(str)) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put("_reason", str);
                        return jSONObjectR3;
                    }
                    if (abstractC2176Ux2 instanceof C2072Tx2) {
                        z2 = true;
                    } else {
                        z2 = abstractC2176Ux2 instanceof C1968Sx2;
                    }
                    if (z2) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC2280Vx2.d(abstractC2176Ux2), true);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR2;
                        }
                        jSONObjectR2.put("_reason", "needs_input");
                        return jSONObjectR2;
                    }
                    if (abstractC2176Ux2.equals(c1864Rx2)) {
                        return AbstractC0094Ax.r("success", "message", AbstractC2280Vx2.d(abstractC2176Ux2), true);
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC2280Vx2.d(abstractC2176Ux2), true);
                    if (AbstractC8011tn2.o("downloading")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "downloading");
                    return jSONObjectR;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
            abstractC2176Ux2 = (AbstractC2176Ux2) objH;
            if (abstractC2176Ux2 == null) {
                abstractC2176Ux2 = (AbstractC2176Ux2) C3770dy2.d.getValue();
            }
            File file2 = AbstractC3806e6.a;
            Set set2 = AbstractC2280Vx2.a;
            zEquals = abstractC2176Ux2.equals(c1864Rx3);
            c1864Rx2 = C1864Rx2.c;
            if (zEquals) {
                strConcat = "idle";
            } else if (abstractC2176Ux2.equals(C1864Rx2.a)) {
                strConcat = "finding";
            } else if (abstractC2176Ux2 instanceof C1656Px2) {
                strConcat = "downloading";
            } else if (abstractC2176Ux2 instanceof C2072Tx2) {
                strConcat = "ready";
            } else if (abstractC2176Ux2 instanceof C1968Sx2) {
                strConcat = "installing";
            } else if (abstractC2176Ux2.equals(c1864Rx2)) {
                strConcat = "installed";
            } else {
                if (!(abstractC2176Ux2 instanceof C1760Qx2)) {
                    throw new C6288nN();
                }
                strConcat = "failed_".concat(AbstractC9355yo2.p(((C1760Qx2) abstractC2176Ux2).a).toLowerCase(Locale.ROOT));
            }
            PU1.f("TERMUX get tool -> ", strConcat);
            if (abstractC2176Ux2 instanceof C1760Qx2) {
                String strD2 = AbstractC2280Vx2.d(abstractC2176Ux2);
                iC = AbstractC0094Ax.C(((C1760Qx2) abstractC2176Ux2).a);
                if (iC == 0) {
                    str = "unreachable";
                } else if (iC == 1) {
                    str = "not_found";
                } else if (iC != 6) {
                    str = "error";
                }
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", strD2, false);
                if (AbstractC8011tn2.o(str)) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", str);
                return jSONObjectR3;
            }
            if (abstractC2176Ux2 instanceof C2072Tx2) {
                z2 = true;
            } else {
                z2 = abstractC2176Ux2 instanceof C1968Sx2;
            }
            if (z2) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC2280Vx2.d(abstractC2176Ux2), true);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "needs_input");
                return jSONObjectR2;
            }
            if (abstractC2176Ux2.equals(c1864Rx2)) {
                return AbstractC0094Ax.r("success", "message", AbstractC2280Vx2.d(abstractC2176Ux2), true);
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC2280Vx2.d(abstractC2176Ux2), true);
            if (AbstractC8011tn2.o("downloading")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "downloading");
            return jSONObjectR;
        }
        Gg3.i(objH);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C2388Wy2 c2388Wy2 = new C2388Wy2(this, null);
        c2076Ty2.R = this;
        c2076Ty2.U = 1;
        objH = AbstractC5030if3.h(executorC8203uX, c2388Wy2, c2076Ty2);
        if (objH == xu) {
            return xu;
        }
        c5648kz2 = this;
        C1033Jx2 c1033Jx2 = (C1033Jx2) objH;
        AbstractC1344Mx2 abstractC1344Mx2T = C0675Gm0.t(c1033Jx2);
        if (!AbstractC2894ag3.b(abstractC1344Mx2T, C1137Kx2.f)) {
            if (abstractC1344Mx2T instanceof C1240Lx2) {
                JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", C0675Gm0.a0(abstractC1344Mx2T, false), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR4.put("_reason", "needs_input");
                }
                return jSONObjectR4;
            }
            String str2 = c1033Jx2.b;
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Termux pehle se is phone pe install hai", AbstractC8011tn2.o(str2) ^ true ? AbstractC6079mb1.e(" (version ", str2, ")") : "", " — download ki zarurat nahi. Koi Termux command chalani ho to seedha chalao."), true);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR5.put("_reason", "nothing_to_do");
            }
            return jSONObjectR5;
        }
        C3770dy2 c3770dy4 = C3770dy2.a;
        Context context = c5648kz2.a;
        c2076Ty2.R = c5648kz2;
        c2076Ty2.U = 2;
        objH = c3770dy4.c(context, c2076Ty2);
        if (objH == xu) {
            return xu;
        }
        abstractC2176Ux2 = (AbstractC2176Ux2) objH;
        if (AbstractC2894ag3.b(abstractC2176Ux2, c1864Rx3)) {
            z = true;
        } else {
            z = abstractC2176Ux2 instanceof C1760Qx2;
        }
        if (z) {
            C3770dy2 c3770dy5 = C3770dy2.a;
            C3770dy2.j(c5648kz2.a, null);
            C2284Vy2 c2284Vy3 = new C2284Vy2(2, null);
            c2076Ty2.R = null;
            c2076Ty2.U = 3;
            objH = AbstractC6885pb3.q(8000L, c2284Vy3, c2076Ty2);
            if (objH == xu) {
                return xu;
            }
            abstractC2176Ux2 = (AbstractC2176Ux2) objH;
            if (abstractC2176Ux2 == null) {
                abstractC2176Ux2 = (AbstractC2176Ux2) C3770dy2.d.getValue();
            }
        } else if (abstractC2176Ux2 instanceof C2072Tx2) {
            C3770dy2 c3770dy6 = C3770dy2.a;
            C3770dy2.f(c5648kz2.a.getApplicationContext());
            abstractC2176Ux2 = (AbstractC2176Ux2) C3770dy2.d.getValue();
        }
        File file3 = AbstractC3806e6.a;
        Set set3 = AbstractC2280Vx2.a;
        zEquals = abstractC2176Ux2.equals(c1864Rx3);
        c1864Rx2 = C1864Rx2.c;
        if (zEquals) {
            strConcat = "idle";
        } else if (abstractC2176Ux2.equals(C1864Rx2.a)) {
            strConcat = "finding";
        } else if (abstractC2176Ux2 instanceof C1656Px2) {
            strConcat = "downloading";
        } else if (abstractC2176Ux2 instanceof C2072Tx2) {
            strConcat = "ready";
        } else if (abstractC2176Ux2 instanceof C1968Sx2) {
            strConcat = "installing";
        } else if (abstractC2176Ux2.equals(c1864Rx2)) {
            strConcat = "installed";
        } else {
            if (!(abstractC2176Ux2 instanceof C1760Qx2)) {
                throw new C6288nN();
            }
            strConcat = "failed_".concat(AbstractC9355yo2.p(((C1760Qx2) abstractC2176Ux2).a).toLowerCase(Locale.ROOT));
        }
        PU1.f("TERMUX get tool -> ", strConcat);
        if (abstractC2176Ux2 instanceof C1760Qx2) {
            String strD3 = AbstractC2280Vx2.d(abstractC2176Ux2);
            iC = AbstractC0094Ax.C(((C1760Qx2) abstractC2176Ux2).a);
            if (iC == 0) {
                str = "unreachable";
            } else if (iC == 1) {
                str = "not_found";
            } else if (iC != 6) {
                str = "error";
            }
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", strD3, false);
            if (AbstractC8011tn2.o(str)) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", str);
            return jSONObjectR3;
        }
        if (abstractC2176Ux2 instanceof C2072Tx2) {
            z2 = true;
        } else {
            z2 = abstractC2176Ux2 instanceof C1968Sx2;
        }
        if (z2) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC2280Vx2.d(abstractC2176Ux2), true);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "needs_input");
            return jSONObjectR2;
        }
        if (abstractC2176Ux2.equals(c1864Rx2)) {
            return AbstractC0094Ax.r("success", "message", AbstractC2280Vx2.d(abstractC2176Ux2), true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC2280Vx2.d(abstractC2176Ux2), true);
        if (AbstractC8011tn2.o("downloading")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "downloading");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object i(C5912ly2 c5912ly2, int i, C6180my2 c6180my2, C7787sy2 c7787sy2, Integer num, int i2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C2492Xy2 c2492Xy2;
        Integer num2;
        C5912ly2 c5912ly3;
        C6180my2 c6180my3;
        int i3;
        C7787sy2 c7787sy3;
        int i4;
        Object obj;
        Object c6984py2;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C2492Xy2) {
            c2492Xy2 = (C2492Xy2) interfaceC4174fU;
            int i5 = c2492Xy2.Z;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c2492Xy2.Z = i5 - Integer.MIN_VALUE;
            } else {
                c2492Xy2 = new C2492Xy2(this, interfaceC4174fU);
            }
        } else {
            c2492Xy2 = new C2492Xy2(this, interfaceC4174fU);
        }
        C2492Xy2 c2492Xy3 = c2492Xy2;
        Object obj2 = c2492Xy3.X;
        XU xu = XU.O;
        int i6 = c2492Xy3.Z;
        if (i6 == 0) {
            Gg3.i(obj2);
            f.remove(c5912ly2.a);
            C1556Oy2 c1556Oy2 = C1556Oy2.a;
            Context context = this.a;
            String str = c7787sy2.b;
            String strK = AbstractC7055qD2.k("/data/data/com.termux/files/home", "/.maya/jobs/", str, ".log");
            c2492Xy3.R = c5912ly2;
            c2492Xy3.S = c6180my2;
            c2492Xy3.T = c7787sy2;
            c2492Xy3.U = num;
            c2492Xy3.V = i;
            c2492Xy3.W = i2;
            c2492Xy3.Z = 1;
            Object objQ = c1556Oy2.q(context, str, (24 & 4) != 0 ? 1 : 1, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? false : false, (24 & 32) != 0 ? null : strK, c2492Xy3);
            if (objQ == xu) {
                return xu;
            }
            num2 = num;
            c5912ly3 = c5912ly2;
            c6180my3 = c6180my2;
            obj2 = objQ;
            i3 = i2;
            c7787sy3 = c7787sy2;
            i4 = i;
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = c2492Xy3.W;
            i4 = c2492Xy3.V;
            Integer num3 = c2492Xy3.U;
            c7787sy3 = c2492Xy3.T;
            c6180my3 = c2492Xy3.S;
            c5912ly3 = c2492Xy3.R;
            Gg3.i(obj2);
            num2 = num3;
        }
        C7523rz2 c7523rz2 = (C7523rz2) obj2;
        C1556Oy2 c1556Oy3 = C1556Oy2.a;
        C1556Oy2.e(c7787sy3);
        LQ1 lq1 = AbstractC5644ky2.a;
        String str2 = c7523rz2 != null ? c7523rz2.g : null;
        if (str2 == null) {
            str2 = "";
        }
        String strD = AbstractC5644ky2.d(str2);
        if (!AbstractC8011tn2.o(strD)) {
            d = strD;
            e = c6180my3.b;
        }
        C2276Vw2 c2276Vw2 = C2276Vw2.a;
        if (C2276Vw2.t(c7787sy3) instanceof C5761lP0) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", c5912ly3.b + ": step " + i4 + "/" + c5912ly3.d.size() + " '" + c6180my3.a + "' ko user ne Terminal page pe STOP daba ke rok diya. Ye galti nahi hai — baaki steps maine nahi chalaye aur dobara apne aap MAT chalana. Pehle ke " + i3 + " step ho chuke hain. User baad me kahe to start_at=" + i4 + " se wahin se aage chala sakti hoon.", true);
            if (!AbstractC8011tn2.o("user_stopped")) {
                jSONObjectR2.put("_reason", "user_stopped");
            }
            return jSONObjectR2;
        }
        if (c7523rz2 == null) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(c5912ly3.b, " ka nateeja padh nahi payi — Termux ne mere check ka jawab nahi diya. 'Ho gaya' mat bolna. Thodi der baad dobara poochho, ya Termux khol ke dekho."), false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR3.put("_reason", "error");
            }
            return jSONObjectR3;
        }
        String strH = AbstractC8011tn2.o(strD) ? "" : AbstractC1329Mu.h("\n\n", AbstractC5644ky2.b(700, strD));
        List list = AbstractC7252qy2.a;
        List listD0 = AbstractC5868ln2.d0(AbstractC8011tn2.r(strD, "\r", "", false), new char[]{'\n'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            Object objPrevious = listIterator.previous();
            if (((String) objPrevious).length() > 0) {
                obj = objPrevious;
                break;
            }
        }
        String str3 = (String) obj;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = c6180my3.g;
        C6716oy2 c6716oy2 = C6716oy2.a;
        if (str4 == null || !str3.equals(str4)) {
            String str5 = c6180my3.h;
            if (str5 == null || !AbstractC8011tn2.u(str3, str5, false)) {
                c6984py2 = new C6984py2(str3, num2);
            } else {
                String string = AbstractC5868ln2.s0(AbstractC5868ln2.X(str5, str3)).toString();
                if (string.length() == 0) {
                    string = "?";
                }
                c6984py2 = new C6448ny2(string);
            }
        } else {
            c6984py2 = (num2 == null || num2.intValue() == 0) ? c6716oy2 : new C6984py2(str3, num2);
        }
        if (c6984py2.equals(c6716oy2)) {
            return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.k(c5912ly3.b, " ho gaya — script ki aakhri line ", c6180my3.g, " hai.\n\n", c5912ly3.e), true);
        }
        if (c6984py2 instanceof C6448ny2) {
            StringBuilder sbC = AbstractC2868ab2.c(c5912ly3.b, " fail hua — script ne bataya: ", AbstractC5868ln2.p0(200, ((C6448ny2) c6984py2).a), ".", strH);
            sbC.append("\n\nWajah user ko ek vaakya me batao; theek karke yahi recipe dobara chalao.");
            jSONObjectR = AbstractC0094Ax.r("success", "message", sbC.toString(), false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR.put("_reason", "error");
            }
        } else {
            if (!(c6984py2 instanceof C6984py2)) {
                throw new C6288nN();
            }
            String str6 = c5912ly3.b;
            Object obj3 = num2;
            if (num2 == null) {
                obj3 = "?";
            }
            String str7 = c6180my3.g;
            C6984py2 c6984py3 = (C6984py2) c6984py2;
            String strE = true ^ AbstractC8011tn2.o(c6984py3.a) ? AbstractC6079mb1.e(" ('", AbstractC5868ln2.p0(160, c6984py3.a), "')") : "";
            StringBuilder sb = new StringBuilder();
            sb.append(str6);
            sb.append(" khatam ho gaya (exit ");
            sb.append(obj3);
            sb.append("), par aakhri line ");
            sb.append(str7);
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(sb, " nahi thi", strE, " — isliye main 'ho gaya' nahi keh sakti.", strH), false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR.put("_reason", "error");
            }
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public final Object j(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C2596Yy2 c2596Yy2;
        NY ny;
        C4574gy2 c4574gy2;
        Object objQ;
        Object c8327uz2;
        String strE;
        String str2;
        EnumC7256qz2 enumC7256qz2;
        String str3 = str;
        int i = 18;
        if (interfaceC4174fU instanceof C2596Yy2) {
            c2596Yy2 = (C2596Yy2) interfaceC4174fU;
            int i2 = c2596Yy2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2596Yy2.V = i2 - Integer.MIN_VALUE;
            } else {
                c2596Yy2 = new C2596Yy2(this, interfaceC4174fU);
            }
        } else {
            c2596Yy2 = new C2596Yy2(this, interfaceC4174fU);
        }
        C2596Yy2 c2596Yy3 = c2596Yy2;
        Object obj = c2596Yy3.T;
        XU xu = XU.O;
        int i3 = c2596Yy3.V;
        String str4 = "";
        if (i3 == 0) {
            Gg3.i(obj);
            boolean zO = AbstractC8011tn2.o(str);
            Context context = this.a;
            if (zO) {
                C1556Oy2 c1556Oy2 = C1556Oy2.a;
                return C1556Oy2.k(context) ? AbstractC0094Ax.r("success", "message", "Termux khol diya.", true) : AbstractC0094Ax.r("success", "message", "Termux khul nahi paya — installed hai?", false);
            }
            C1660Py2 c1660Py2A = AbstractC1764Qy2.a(str);
            if (c1660Py2A.a == 2) {
                return AbstractC0094Ax.r("success", "message", NK.h(AbstractC2868ab2.b("Ye command visible session me bhi utni hi khatarnak hai:\n\n", str3, "\n\n"), c1660Py2A.b, "\n\nPehle user se poochho."), false);
            }
            C1556Oy2 c1556Oy3 = C1556Oy2.a;
            AbstractC0517Ey2 abstractC0517Ey2L = C1556Oy2.l(context);
            if (abstractC0517Ey2L != null) {
                ny = new NY(i, abstractC0517Ey2L, str4);
            } else {
                int iIncrementAndGet = C1556Oy2.b.incrementAndGet();
                long j = C1556Oy2.c;
                if (j < 0) {
                    j = -(j + 1);
                }
                String string = Long.toString(j, 36);
                if (iIncrementAndGet < 0) {
                    iIncrementAndGet = -(iIncrementAndGet + 1);
                }
                String strK = AbstractC6494o8.k(string, iIncrementAndGet, "x");
                Intent intent = new Intent("com.termux.RUN_COMMAND");
                intent.setClassName("com.termux", "com.termux.app.RunCommandService");
                intent.putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash");
                intent.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{"-lc", AbstractC3708dj.j(AbstractC6079mb1.f("export MAYA_RUN=", strK, "; { echo $$ > \"", AbstractC6079mb1.e("${TMPDIR:-/data/data/com.termux/files/usr/tmp}/maya-run-", strK, ".pid"), "\"; } 2>/dev/null\n"), str3)});
                intent.putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home");
                intent.putExtra("com.termux.RUN_COMMAND_BACKGROUND", false);
                intent.putExtra("com.termux.RUN_COMMAND_SESSION_ACTION", "0");
                intent.putExtra("com.termux.RUN_COMMAND_COMMAND_LABEL", "Maya");
                AbstractC0517Ey2 abstractC0517Ey2F = C1556Oy2.f(context, intent);
                ny = abstractC0517Ey2F != null ? new NY(18, abstractC0517Ey2F, str4) : new NY(18, C8323uy2.a, strK);
            }
            AbstractC0517Ey2 abstractC0517Ey2 = (AbstractC0517Ey2) ny.P;
            if (!(abstractC0517Ey2 instanceof C8323uy2)) {
                return g(abstractC0517Ey2, str3, 0);
            }
            c4574gy2 = C5108iy2.a.a(str3).b;
            boolean z = c4574gy2 == null;
            c2596Yy3.R = str3;
            c2596Yy3.S = c4574gy2;
            c2596Yy3.V = 1;
            objQ = c1556Oy3.q(this.a, (String) ny.Q, (24 & 4) != 0 ? 1 : 10, (24 & 8) != 0 ? null : c4574gy2, (24 & 16) != 0 ? false : z, (24 & 32) != 0 ? null : null, c2596Yy3);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C4574gy2 c4574gy3 = c2596Yy3.S;
            String str5 = c2596Yy3.R;
            Gg3.i(obj);
            c4574gy2 = c4574gy3;
            objQ = obj;
            str3 = str5;
        }
        C7523rz2 c7523rz2 = (C7523rz2) objQ;
        C7791sz2 c7791sz2 = C7791sz2.a;
        C8059tz2 c8059tz2 = C8059tz2.a;
        C8595vz2 c8595vz2 = C8595vz2.a;
        if (c7523rz2 == null) {
            c8327uz2 = c8595vz2;
        } else if (!c7523rz2.a().isEmpty()) {
            c8327uz2 = new C8327uz2(c7523rz2.a(), c7523rz2.e);
        } else {
            c8327uz2 = (c7523rz2.b || c7523rz2.c) ? c7791sz2 : c8059tz2;
        }
        File file = AbstractC3806e6.a;
        String simpleName = c8327uz2.getClass().getSimpleName();
        String strQ = c7523rz2 != null ? AbstractC6552oM.Q(c7523rz2.a(), ",", null, null, null, 62) : null;
        str4 = strQ != null ? strQ : "";
        Object obj2 = "-";
        if (str4.length() == 0) {
            str4 = "-";
        }
        Object num = c4574gy2 != null ? new Integer(c4574gy2.a) : "-";
        if (c7523rz2 != null && (enumC7256qz2 = c7523rz2.e) != null) {
            obj2 = enumC7256qz2;
        }
        String strP0 = AbstractC5868ln2.p0(60, str3);
        StringBuilder sb = new StringBuilder("TERMUX session state=");
        sb.append(simpleName);
        sb.append(" pids=");
        sb.append((Object) str4);
        sb.append(" port=");
        sb.append(num);
        sb.append("/");
        sb.append(obj2);
        sb.append(": ");
        AbstractC0094Ax.y(sb, strP0);
        boolean z2 = c8327uz2 instanceof C8327uz2;
        boolean z3 = z2 || (c8327uz2 instanceof C7791sz2);
        if (z2) {
            C8327uz2 c8327uz3 = (C8327uz2) c8327uz2;
            String strConcat = "PID ".concat(AbstractC6552oM.Q(c8327uz3.a, ", ", null, null, null, 62));
            EnumC7256qz2 enumC7256qz3 = c8327uz3.b;
            if (c4574gy2 != null && enumC7256qz3 == EnumC7256qz2.P) {
                strE = AbstractC3708dj.l(AbstractC0094Ax.n("Termux ke naye session me '", str3, "' chal rahi hai (", strConcat, "), aur port "), c4574gy2.a, " pe connection lag raha hai — maine check kiya. Session user ke saamne hai; uska output main padh nahi sakti.");
            } else if (c4574gy2 == null || enumC7256qz3 != EnumC7256qz2.Q) {
                strE = AbstractC6079mb1.f("Termux ke naye session me '", str3, "' shuru ho gayi hai (", strConcat, ") — itna maine dekha. Uska output main padh nahi sakti, wo screen pe hai; kuch type karna ho to user wahin kare.");
            } else {
                StringBuilder sb2 = new StringBuilder("curl -sI -m 3 http://");
                sb2.append(c4574gy2.b);
                sb2.append(":");
                int i4 = c4574gy2.a;
                String strL = AbstractC3708dj.l(sb2, i4, "/ | head -n 1");
                StringBuilder sbN = AbstractC0094Ax.n("Termux ke naye session me '", str3, "' shuru ho gayi hai (", strConcat, "), par port ");
                sbN.append(i4);
                sbN.append(" pe abhi koi nahi sun raha. 'Server chal gaya' abhi mat bolo; do-teen second baad port dobara dekho: `");
                sbN.append(strL);
                sbN.append("`.");
                strE = sbN.toString();
            }
        } else if (c8327uz2.equals(c7791sz2)) {
            strE = AbstractC6079mb1.e("'", str3, "' Termux ke session me chali aur khatam bhi ho gayi — wo window shayad band ho chuki hai. Uska output main padh nahi sakti. Nateeja chahiye to yahi command termux_run se chalao.");
        } else if (c8327uz2.equals(c8059tz2)) {
            strE = AbstractC6079mb1.e("Maine Termux ko '", str3, "' naye session me chalane ko kaha, par kai second baad bhi wo shuru NAHI hui. Iski wajah lagbhag hamesha ek hi hoti hai: Termux apni window khud saamne nahi la paya (use 'Display over other apps' ki permission nahi mili hai), aur session ki command tab tak nahi chalti jab tak Termux screen pe na aaye. 'Chal padi' mat bolo. Do raaste hain: (1) user se kaho Termux ki notification pe tap kare — command tabhi chal padegi; (2) agar ise kisi sawaal ka jawab nahi chahiye (jaise server), to ise termux_run me background=true ke saath chalao — uske liye window nahi chahiye.");
        } else {
            if (!c8327uz2.equals(c8595vz2)) {
                throw new C6288nN();
            }
            strE = AbstractC6079mb1.e("Maine Termux ko '", str3, "' naye session me chalane ko keh diya, par wo shuru hui ya nahi ye main check nahi kar payi. 'Chal padi' mat bolo — user se kaho Termux ki screen dekh le.");
        }
        if (c8327uz2 instanceof C8059tz2) {
            str2 = "needs_permission";
        } else {
            str2 = z3 ? null : "error";
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strE, z3);
        if (str2 != null && !AbstractC8011tn2.o(str2)) {
            jSONObjectR.put("_reason", str2);
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object k(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C2700Zy2 c2700Zy2;
        String strF;
        C5648kz2 c5648kz2;
        if (interfaceC4174fU instanceof C2700Zy2) {
            c2700Zy2 = (C2700Zy2) interfaceC4174fU;
            int i = c2700Zy2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2700Zy2.V = i - Integer.MIN_VALUE;
            } else {
                c2700Zy2 = new C2700Zy2(this, interfaceC4174fU);
            }
        } else {
            c2700Zy2 = new C2700Zy2(this, interfaceC4174fU);
        }
        C2700Zy2 c2700Zy3 = c2700Zy2;
        Object objP = c2700Zy3.T;
        Object obj = XU.O;
        int i2 = c2700Zy3.V;
        if (i2 == 0) {
            Gg3.i(objP);
            if (AbstractC8011tn2.o(str)) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaun si file padhni hai, path batao.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            strF = G93.f(str);
            String strH = AbstractC1329Mu.h("cat -- ", AbstractC7252qy2.b(strF));
            String strConcat = "cat ".concat(strF);
            c2700Zy3.R = this;
            c2700Zy3.S = strF;
            c2700Zy3.V = 1;
            objP = p(this, strH, strConcat, 4, 30, null, null, c2700Zy3, 48);
            if (objP == obj) {
                return obj;
            }
            c5648kz2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strF = c2700Zy3.S;
            c5648kz2 = c2700Zy3.R;
            Gg3.i(objP);
        }
        C5911ly1 c5911ly1 = (C5911ly1) objP;
        AbstractC0517Ey2 abstractC0517Ey2 = (AbstractC0517Ey2) c5911ly1.O;
        C7787sy2 c7787sy2 = (C7787sy2) c5911ly1.P;
        if (!(abstractC0517Ey2 instanceof C9395yy2)) {
            return c5648kz2.g(abstractC0517Ey2, "cat " + strF, 30);
        }
        String strH2 = AbstractC1329Mu.h("cat ", strF);
        C9395yy2 c9395yy2 = (C9395yy2) abstractC0517Ey2;
        c5648kz2.getClass();
        JSONObject jSONObjectT = t(strH2, "Termux", c9395yy2, c7787sy2);
        if (jSONObjectT != null) {
            return jSONObjectT;
        }
        return e("cat " + strF, "Termux", c9395yy2, false);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0116  */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0158  */
    /* JADX WARN: Code duplicated, block: B:59:0x015e  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public final Object l(String str, String str2, String str3, String str4, int i, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C2972az2 c2972az2;
        C5648kz2 c5648kz2;
        String str5;
        C0621Fy2 c0621Fy2;
        AbstractC0517Ey2 abstractC0517Ey2;
        String str6;
        int i2;
        JSONObject jSONObjectR;
        C9395yy2 c9395yy2;
        JSONObject jSONObjectT;
        String str7 = str;
        int i3 = i;
        if (interfaceC4174fU instanceof C2972az2) {
            c2972az2 = (C2972az2) interfaceC4174fU;
            int i4 = c2972az2.Y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2972az2.Y = i4 - Integer.MIN_VALUE;
            } else {
                c2972az2 = new C2972az2(this, interfaceC4174fU);
            }
        } else {
            c2972az2 = new C2972az2(this, interfaceC4174fU);
        }
        C2972az2 c2972az3 = c2972az2;
        Object objD = c2972az3.W;
        XU xu = XU.O;
        int i5 = c2972az3.Y;
        if (i5 != 0) {
            if (i5 == 1) {
                int i6 = c2972az3.V;
                c0621Fy2 = c2972az3.U;
                str5 = c2972az3.T;
                String str8 = c2972az3.S;
                c5648kz2 = c2972az3.R;
                Gg3.i(objD);
                i3 = i6;
                str7 = str8;
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = c2972az3.V;
                c0621Fy2 = c2972az3.U;
                str5 = c2972az3.T;
                str6 = c2972az3.S;
                c5648kz2 = c2972az3.R;
                Gg3.i(objD);
            }
            abstractC0517Ey2 = (AbstractC0517Ey2) objD;
            i3 = i2;
            str7 = str6;
            if ((abstractC0517Ey2 instanceof C0413Dy2) || (abstractC0517Ey2 instanceof C0309Cy2)) {
                C2276Vw2 c2276Vw2 = C2276Vw2.a;
                C2276Vw2.j(c0621Fy2.b.b);
            }
            if (abstractC0517Ey2 instanceof C9395yy2) {
                c9395yy2 = (C9395yy2) abstractC0517Ey2;
                C7787sy2 c7787sy2 = c0621Fy2.b;
                c5648kz2.getClass();
                jSONObjectT = t(str7, str5, c9395yy2, c7787sy2);
                if (jSONObjectT == null) {
                    return e(str7, str5, c9395yy2, c0621Fy2.c);
                }
                return jSONObjectT;
            }
            if (abstractC0517Ey2 instanceof C0205By2) {
                return c5648kz2.g(abstractC0517Ey2, str7, i3);
            }
            C0205By2 c0205By2 = (C0205By2) abstractC0517Ey2;
            jSONObjectR = AbstractC0094Ax.r("success", "message", E93.a(c0205By2.a, str7, str5, c0205By2.b, c0621Fy2.c), true);
            if (AbstractC8011tn2.o("still_running")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "still_running");
            return jSONObjectR;
        }
        Gg3.i(objD);
        HO0 ho0 = new HO0(AbstractC2894ag3.b(str4, "Ubuntu") ? IO0.UBUNTU : IO0.TERMUX, str3, str7);
        C2276Vw2 c2276Vw3 = C2276Vw2.a;
        boolean zP = C2276Vw2.p(str2);
        C1556Oy2 c1556Oy2 = C1556Oy2.a;
        StringBuilder sbN = AbstractC0094Ax.n("run\n", str4, "\n", str3, "\n");
        sbN.append(str7);
        L93 l93I = C1556Oy2.i(c1556Oy2, this.a, str3, sbN.toString(), new C3239bz2(str2, ho0, zP, 0), 8);
        if (l93I instanceof C0725Gy2) {
            return g(((C0725Gy2) l93I).b, str7, i3);
        }
        if (!(l93I instanceof C0621Fy2)) {
            throw new C6288nN();
        }
        C0621Fy2 c0621Fy3 = (C0621Fy2) l93I;
        if (zP && !c0621Fy3.c) {
            C2276Vw2.d(this.a, c0621Fy3.b, ho0, 1, true, null, 96);
        }
        c2972az3.R = this;
        c2972az3.S = str7;
        c2972az3.T = str4;
        c2972az3.U = c0621Fy3;
        c2972az3.V = i3;
        c2972az3.Y = 1;
        Object objA = c1556Oy2.a(c0621Fy3.b, ((long) i3) * 1000, c2972az3);
        if (objA == xu) {
            return xu;
        }
        c5648kz2 = this;
        str5 = str4;
        c0621Fy2 = c0621Fy3;
        objD = objA;
        abstractC0517Ey2 = (AbstractC0517Ey2) objD;
        if (abstractC0517Ey2 == null) {
            C1556Oy2 c1556Oy3 = C1556Oy2.a;
            Context context = c5648kz2.a;
            C7787sy2 c7787sy3 = c0621Fy2.b;
            c2972az3.R = c5648kz2;
            c2972az3.S = str7;
            c2972az3.T = str5;
            c2972az3.U = c0621Fy2;
            c2972az3.V = i3;
            c2972az3.Y = 2;
            objD = c1556Oy3.d(context, c7787sy3, str7, c2972az3);
            if (objD == xu) {
                return xu;
            }
            str6 = str7;
            i2 = i3;
            abstractC0517Ey2 = (AbstractC0517Ey2) objD;
            i3 = i2;
            str7 = str6;
        }
        if (abstractC0517Ey2 instanceof C0413Dy2) {
            C2276Vw2 c2276Vw4 = C2276Vw2.a;
            C2276Vw2.j(c0621Fy2.b.b);
        } else {
            C2276Vw2 c2276Vw5 = C2276Vw2.a;
            C2276Vw2.j(c0621Fy2.b.b);
        }
        if (abstractC0517Ey2 instanceof C9395yy2) {
            c9395yy2 = (C9395yy2) abstractC0517Ey2;
            C7787sy2 c7787sy4 = c0621Fy2.b;
            c5648kz2.getClass();
            jSONObjectT = t(str7, str5, c9395yy2, c7787sy4);
            if (jSONObjectT == null) {
                return e(str7, str5, c9395yy2, c0621Fy2.c);
            }
            return jSONObjectT;
        }
        if (abstractC0517Ey2 instanceof C0205By2) {
            return c5648kz2.g(abstractC0517Ey2, str7, i3);
        }
        C0205By2 c0205By3 = (C0205By2) abstractC0517Ey2;
        jSONObjectR = AbstractC0094Ax.r("success", "message", E93.a(c0205By3.a, str7, str5, c0205By3.b, c0621Fy2.c), true);
        if (AbstractC8011tn2.o("still_running")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "still_running");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0101  */
    /* JADX WARN: Code duplicated, block: B:35:0x010e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0116  */
    /* JADX WARN: Code duplicated, block: B:39:0x011b  */
    /* JADX WARN: Code duplicated, block: B:40:0x011e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0123  */
    /* JADX WARN: Code duplicated, block: B:47:0x013a  */
    /* JADX WARN: Code duplicated, block: B:53:0x014e  */
    /* JADX WARN: Code duplicated, block: B:56:0x016a  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0293  */
    /* JADX WARN: Code duplicated, block: B:93:0x02b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:96:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:99:0x031a  */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x02b6, please report this as an issue */
    public final Object m(C5912ly2 c5912ly2, int i, C6180my2 c6180my2, int i2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3507cz2 c3507cz2;
        XU xu;
        String str;
        Object objA;
        int i3;
        C7787sy2 c7787sy2;
        C5648kz2 c5648kz2;
        XU xu2;
        int i4;
        C5648kz2 c5648kz3;
        C5912ly2 c5912ly3;
        int i5;
        C6180my2 c6180my3;
        C7787sy2 c7787sy3;
        C5648kz2 c5648kz4;
        Object obj;
        C7787sy2 c7787sy4;
        int i6;
        C7523rz2 c7523rz2;
        boolean z;
        String str2;
        ListIterator listIterator;
        Object objPrevious;
        String str3;
        JSONObject jSONObjectR;
        AbstractC0517Ey2 abstractC0517Ey2;
        JSONObject jSONObjectR2;
        Object objI;
        C5912ly2 c5912ly4 = c5912ly2;
        int i7 = i;
        C6180my2 c6180my4 = c6180my2;
        if (interfaceC4174fU instanceof C3507cz2) {
            c3507cz2 = (C3507cz2) interfaceC4174fU;
            int i8 = c3507cz2.Z;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c3507cz2.Z = i8 - Integer.MIN_VALUE;
            } else {
                c3507cz2 = new C3507cz2(this, interfaceC4174fU);
            }
        } else {
            c3507cz2 = new C3507cz2(this, interfaceC4174fU);
        }
        Object obj2 = c3507cz2.X;
        XU xu3 = XU.O;
        int i9 = c3507cz2.Z;
        ConcurrentHashMap concurrentHashMap = f;
        int i10 = 2;
        if (i9 != 0) {
            if (i9 != 1) {
                if (i9 == 2) {
                    Gg3.i(obj2);
                    return obj2;
                }
                if (i9 != 3) {
                    if (i9 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj2);
                    return obj2;
                }
                int i11 = c3507cz2.W;
                i7 = c3507cz2.V;
                C7787sy2 c7787sy5 = c3507cz2.U;
                C6180my2 c6180my5 = c3507cz2.T;
                C5912ly2 c5912ly5 = c3507cz2.S;
                c5648kz2 = c3507cz2.R;
                Gg3.i(obj2);
                objA = obj2;
                str = "_reason";
                xu = xu3;
                i3 = i11;
                c5912ly4 = c5912ly5;
                c7787sy2 = c7787sy5;
                c6180my4 = c6180my5;
                abstractC0517Ey2 = (AbstractC0517Ey2) objA;
                if (abstractC0517Ey2 == null && !(abstractC0517Ey2 instanceof C9395yy2)) {
                    concurrentHashMap.remove(c5912ly4.a);
                    return c5648kz2.g(abstractC0517Ey2, c6180my4.b, 0);
                }
                if (abstractC0517Ey2 instanceof C9395yy2) {
                    Integer num = new Integer(((C9395yy2) abstractC0517Ey2).c);
                    c3507cz2.R = null;
                    c3507cz2.S = null;
                    c3507cz2.T = null;
                    c3507cz2.U = null;
                    c3507cz2.Z = 4;
                    objI = c5648kz2.i(c5912ly4, i7, c6180my4, c7787sy2, num, i3, c3507cz2);
                    if (objI == xu) {
                        return xu;
                    }
                    return objI;
                }
                C2276Vw2 c2276Vw2 = C2276Vw2.a;
                C2276Vw2.h(c7787sy2.b, true, true);
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("TERMUX recipe " + c5912ly4.a + " step " + i7 + " started in the background");
                int i12 = c6180my4.c;
                StringBuilder sb = new StringBuilder();
                NK.i(i12, c5912ly4.b, " background me shuru ho gaya (~", " minute). ", sb);
                sb.append(c5912ly4.f);
                sb.append(" Ye beech me kuch nahi poochta. Khatam hone pe iski aakhri line '");
                sb.append(c6180my4.g);
                sb.append("' hogi — wahi dekh ke main bataungi ki ho gaya. Abhi 'ho gaya' MAT bolna. User puchhe 'ho gaya?' to termux_setup_recipe name=");
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(sb, c5912ly4.a, " dobara chalao. Terminal page pe ye live dikh raha hai."), true);
                if (!AbstractC8011tn2.o("started_background")) {
                    jSONObjectR2.put(str, "started_background");
                }
                return jSONObjectR2;
            }
            int i13 = c3507cz2.W;
            i7 = c3507cz2.V;
            C7787sy2 c7787sy6 = c3507cz2.U;
            C6180my2 c6180my6 = c3507cz2.T;
            C5912ly2 c5912ly6 = c3507cz2.S;
            C5648kz2 c5648kz5 = c3507cz2.R;
            Gg3.i(obj2);
            obj = obj2;
            c5648kz4 = c5648kz5;
            xu2 = xu3;
            c7787sy4 = c7787sy6;
            c6180my4 = c6180my6;
            i6 = i13;
            c5912ly4 = c5912ly6;
            c7523rz2 = (C7523rz2) obj;
            if (c7523rz2 != null) {
                z = true;
                if (!(!c7523rz2.a().isEmpty())) {
                    i5 = i7;
                    i4 = i6;
                    c7787sy3 = c7787sy4;
                    c5648kz3 = c5648kz4;
                    c5912ly3 = c5912ly4;
                    c6180my3 = c6180my4;
                }
            } else {
                z = true;
            }
            LQ1 lq1 = AbstractC5644ky2.a;
            if (c7523rz2 != null) {
                str2 = c7523rz2.g;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            List listS = AbstractC5868ln2.S(AbstractC5644ky2.d(str2));
            listIterator = listS.listIterator(listS.size());
            do {
                if (listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!(AbstractC8011tn2.o((String) objPrevious) ^ z));
            str3 = (String) objPrevious;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = c5912ly4.b;
            c7787sy4.getClass();
            int iElapsedRealtime = ((int) ((SystemClock.elapsedRealtime() - c7787sy4.d) / 1000)) / 60;
            int i14 = c6180my4.c;
            String strE = AbstractC8011tn2.o(str3) ^ z ? AbstractC6079mb1.e("Aakhri line: '", AbstractC5868ln2.p0(160, str3), "'. ") : "";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str4);
            sb2.append(" abhi background me chal raha hai (");
            sb2.append(iElapsedRealtime);
            sb2.append(" minute ho gaye, kul ~");
            sb2.append(i14);
            sb2.append(" minute ka anuman). ");
            sb2.append(strE);
            sb2.append("'Ho gaya' tab tak MAT bolna jab tak iski aakhri line ");
            jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(sb2, c6180my4.g, " na ho. Thodi der baad yahi recipe dobara chalao to bata dungi. Terminal page pe ye live dikh raha hai."), z);
            if (!AbstractC8011tn2.o("still_running")) {
                jSONObjectR.put("_reason", "still_running");
            }
            return jSONObjectR;
        }
        Gg3.i(obj2);
        C7787sy2 c7787sy7 = (C7787sy2) concurrentHashMap.get(c5912ly4.a);
        if (c7787sy7 == null) {
            xu = xu3;
            C1556Oy2 c1556Oy2 = C1556Oy2.a;
            StringBuilder sb3 = new StringBuilder("recipe\n");
            String str5 = c5912ly4.a;
            sb3.append(str5);
            sb3.append("\n");
            sb3.append(i7);
            str = "_reason";
            L93 l93H = C1556Oy2.h(this.a, "/data/data/com.termux/files/home", sb3.toString(), false, new C2316Wg2(c6180my4, 8));
            if (l93H instanceof C0725Gy2) {
                return g(((C0725Gy2) l93H).b, c6180my4.b, 0);
            }
            if (!(l93H instanceof C0621Fy2)) {
                throw new C6288nN();
            }
            C0621Fy2 c0621Fy2 = (C0621Fy2) l93H;
            boolean zA = AbstractC8319ux2.a();
            C7787sy2 c7787sy8 = c0621Fy2.b;
            if (zA && !c0621Fy2.c) {
                C2276Vw2 c2276Vw3 = C2276Vw2.a;
                C2276Vw2.d(this.a, c7787sy8, new HO0(IO0.TERMUX, "/data/data/com.termux/files/home", c6180my4.b), 2, false, null, 96);
            }
            concurrentHashMap.put(str5, c7787sy8);
            c3507cz2.R = this;
            c3507cz2.S = c5912ly4;
            c3507cz2.T = c6180my4;
            c3507cz2.U = c7787sy8;
            c3507cz2.V = i7;
            c3507cz2.W = i2;
            c3507cz2.Z = 3;
            objA = c1556Oy2.a(c7787sy8, 800L, c3507cz2);
            if (objA == xu) {
                return xu;
            }
            i3 = i2;
            c7787sy2 = c7787sy8;
            c5648kz2 = this;
            abstractC0517Ey2 = (AbstractC0517Ey2) objA;
            if (abstractC0517Ey2 == null) {
            }
            if (abstractC0517Ey2 instanceof C9395yy2) {
                Integer num2 = new Integer(((C9395yy2) abstractC0517Ey2).c);
                c3507cz2.R = null;
                c3507cz2.S = null;
                c3507cz2.T = null;
                c3507cz2.U = null;
                c3507cz2.Z = 4;
                objI = c5648kz2.i(c5912ly4, i7, c6180my4, c7787sy2, num2, i3, c3507cz2);
                if (objI == xu) {
                    return xu;
                }
                return objI;
            }
            C2276Vw2 c2276Vw4 = C2276Vw2.a;
            C2276Vw2.h(c7787sy2.b, true, true);
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("TERMUX recipe " + c5912ly4.a + " step " + i7 + " started in the background");
            int i15 = c6180my4.c;
            StringBuilder sb4 = new StringBuilder();
            NK.i(i15, c5912ly4.b, " background me shuru ho gaya (~", " minute). ", sb4);
            sb4.append(c5912ly4.f);
            sb4.append(" Ye beech me kuch nahi poochta. Khatam hone pe iski aakhri line '");
            sb4.append(c6180my4.g);
            sb4.append("' hogi — wahi dekh ke main bataungi ki ho gaya. Abhi 'ho gaya' MAT bolna. User puchhe 'ho gaya?' to termux_setup_recipe name=");
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(sb4, c5912ly4.a, " dobara chalao. Terminal page pe ye live dikh raha hai."), true);
            if (!AbstractC8011tn2.o("started_background")) {
                jSONObjectR2.put(str, "started_background");
            }
            return jSONObjectR2;
        }
        if (!c7787sy7.e.h0()) {
            C1556Oy2 c1556Oy3 = C1556Oy2.a;
            if (C1556Oy2.g(c7787sy7)) {
                String strH = NK.h(new StringBuilder("/data/data/com.termux/files/home/.maya/jobs/"), c7787sy7.b, ".log");
                c3507cz2.R = this;
                c3507cz2.S = c5912ly4;
                c3507cz2.T = c6180my4;
                c3507cz2.U = c7787sy7;
                c3507cz2.V = i7;
                c3507cz2.W = i2;
                c3507cz2.Z = 1;
                xu2 = xu3;
                Object objQ = c1556Oy3.q(this.a, c7787sy7.b, (24 & 4) != 0 ? 1 : 1, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? false : false, (24 & 32) != 0 ? null : strH, c3507cz2);
                if (objQ == xu2) {
                    return xu2;
                }
                c5648kz4 = this;
                obj = objQ;
                c7787sy4 = c7787sy7;
                i6 = i2;
                c7523rz2 = (C7523rz2) obj;
                if (c7523rz2 != null) {
                    z = true;
                    if (!(!c7523rz2.a().isEmpty())) {
                        i5 = i7;
                        i4 = i6;
                        c7787sy3 = c7787sy4;
                        c5648kz3 = c5648kz4;
                        c5912ly3 = c5912ly4;
                        c6180my3 = c6180my4;
                    }
                } else {
                    z = true;
                }
                LQ1 lq2 = AbstractC5644ky2.a;
                if (c7523rz2 != null) {
                    str2 = c7523rz2.g;
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "";
                }
                List listS2 = AbstractC5868ln2.S(AbstractC5644ky2.d(str2));
                listIterator = listS2.listIterator(listS2.size());
                do {
                    if (listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!(AbstractC8011tn2.o((String) objPrevious) ^ z));
                str3 = (String) objPrevious;
                if (str3 == null) {
                    str3 = "";
                }
                String str6 = c5912ly4.b;
                c7787sy4.getClass();
                int iElapsedRealtime2 = ((int) ((SystemClock.elapsedRealtime() - c7787sy4.d) / 1000)) / 60;
                int i16 = c6180my4.c;
                if (AbstractC8011tn2.o(str3) ^ z) {
                }
                StringBuilder sb5 = new StringBuilder();
                sb5.append(str6);
                sb5.append(" abhi background me chal raha hai (");
                sb5.append(iElapsedRealtime2);
                sb5.append(" minute ho gaye, kul ~");
                sb5.append(i16);
                sb5.append(" minute ka anuman). ");
                sb5.append(strE);
                sb5.append("'Ho gaya' tab tak MAT bolna jab tak iski aakhri line ");
                jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(sb5, c6180my4.g, " na ho. Thodi der baad yahi recipe dobara chalao to bata dungi. Terminal page pe ye live dikh raha hai."), z);
                if (!AbstractC8011tn2.o("still_running")) {
                    jSONObjectR.put("_reason", "still_running");
                }
                return jSONObjectR;
            }
        }
        i10 = 2;
        xu2 = xu3;
        i4 = i2;
        c5648kz3 = this;
        c5912ly3 = c5912ly4;
        i5 = i7;
        c6180my3 = c6180my4;
        c7787sy3 = c7787sy7;
        C1556Oy2 c1556Oy4 = C1556Oy2.a;
        Integer numC = C1556Oy2.c(c7787sy3);
        c3507cz2.R = null;
        c3507cz2.S = null;
        c3507cz2.T = null;
        c3507cz2.U = null;
        c3507cz2.Z = i10;
        Object objI2 = c5648kz3.i(c5912ly3, i5, c6180my3, c7787sy3, numC, i4, c3507cz2);
        return objI2 == xu2 ? xu2 : objI2;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x0122  */
    /* JADX WARN: Code duplicated, block: B:58:0x0131  */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:74:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x01a5 A[PHI: r2
  0x01a5: PHI (r2v26 java.lang.Object) = (r2v18 java.lang.Object), (r2v1 java.lang.Object) binds: [B:76:0x01a2, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object n(String str, String str2, int i, boolean z, boolean z2, boolean z3, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3774dz2 c3774dz2;
        String string;
        C1660Py2 c1660Py2A;
        String str3;
        boolean z4;
        int i2;
        C5648kz2 c5648kz2;
        String strConcat;
        F42 f42;
        String str4;
        C4842hy2 c4842hy2A;
        String strB;
        JSONObject jSONObjectR;
        boolean z5 = z2;
        if (interfaceC4174fU instanceof C3774dz2) {
            c3774dz2 = (C3774dz2) interfaceC4174fU;
            int i3 = c3774dz2.b0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3774dz2.b0 = i3 - Integer.MIN_VALUE;
            } else {
                c3774dz2 = new C3774dz2(this, interfaceC4174fU);
            }
        } else {
            c3774dz2 = new C3774dz2(this, interfaceC4174fU);
        }
        Object objC = c3774dz2.Z;
        XU xu = XU.O;
        int i4 = c3774dz2.b0;
        if (i4 == 0) {
            Gg3.i(objC);
            string = AbstractC5868ln2.s0(str).toString();
            if (string.length() == 0) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Command to batao — khali command nahi chala sakti.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            c1660Py2A = AbstractC1764Qy2.a(string);
            if (c1660Py2A.a == 2) {
                strConcat = "termux:".concat(z5 ? "ubuntu" : "termux");
                if (z) {
                    K42 k42 = K42.a;
                    String str5 = z5 ? "termux_run_in_ubuntu" : "termux_run";
                    c3774dz2.R = this;
                    str3 = str2;
                    c3774dz2.S = str3;
                    c3774dz2.T = string;
                    c3774dz2.U = c1660Py2A;
                    c3774dz2.V = strConcat;
                    c3774dz2.W = i;
                    c3774dz2.X = z5;
                    z4 = z3;
                    c3774dz2.Y = z4;
                    c3774dz2.b0 = 1;
                    objC = K42.a.c(strConcat, string, str5, 1500L, (24 & 16) != 0, c3774dz2);
                    if (objC == xu) {
                        return xu;
                    }
                    i2 = i;
                    c5648kz2 = this;
                } else {
                    str3 = str2;
                    z4 = z3;
                    i2 = i;
                    f42 = null;
                    c5648kz2 = this;
                }
                if (f42 != F42.O) {
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r("success", "message", K42.q(K42.a, strConcat, string), true);
                    }
                    if (f42 != F42.Q) {
                        K42.o(K42.a, strConcat, string, false, 12);
                    }
                    String str6 = c1660Py2A.b;
                    K42 k43 = K42.a;
                    String strL = K42.l(f42);
                    StringBuilder sbN = AbstractC0094Ax.n("CONFIRM_REQUIRED — ye command chalane wali thi:\n\n", string, "\n\n", str6, "\n\nUser ko ye poori command padh ke sunao aur poochho. Haan bole tabhi wahi command confirmed=true ke saath dobara bhejo.");
                    sbN.append(strL);
                    jSONObjectR = AbstractC0094Ax.r("success", "message", sbN.toString(), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
            } else {
                str3 = str2;
                z4 = z3;
                i2 = i;
                c5648kz2 = this;
            }
            if (z5) {
                str4 = "Ubuntu";
            } else {
                str4 = "Termux";
            }
            c4842hy2A = C5108iy2.a.a(string);
            if (z4 && c4842hy2A.a == 1) {
                String strA = z5 ? AbstractC7252qy2.a(string) : string;
                int i5 = AbstractC9316yf3.i(i2, 5, 1800);
                c3774dz2.R = null;
                c3774dz2.S = null;
                c3774dz2.T = null;
                c3774dz2.U = null;
                c3774dz2.V = null;
                c3774dz2.b0 = 3;
                objC = c5648kz2.l(string, strA, str3, str4, i5, c3774dz2);
                return objC == xu ? xu : objC;
            }
            strB = C5108iy2.b(string);
            if (z5) {
                strB = AbstractC7252qy2.a(strB);
            }
            c3774dz2.R = null;
            c3774dz2.S = null;
            c3774dz2.T = null;
            c3774dz2.U = null;
            c3774dz2.V = null;
            c3774dz2.b0 = 2;
            objC = c5648kz2.q(string, strB, str3, str4, c4842hy2A, c3774dz2);
            if (objC == xu) {
                return xu;
            }
            return objC;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                Gg3.i(objC);
                return objC;
            }
            if (i4 == 3) {
                Gg3.i(objC);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z6 = c3774dz2.Y;
        boolean z7 = c3774dz2.X;
        i2 = c3774dz2.W;
        strConcat = c3774dz2.V;
        c1660Py2A = c3774dz2.U;
        string = c3774dz2.T;
        String str7 = c3774dz2.S;
        C5648kz2 c5648kz3 = c3774dz2.R;
        Gg3.i(objC);
        z4 = z6;
        z5 = z7;
        str3 = str7;
        c5648kz2 = c5648kz3;
        f42 = (F42) objC;
        if (f42 != F42.O) {
            if (f42 == F42.P) {
                return AbstractC0094Ax.r("success", "message", K42.q(K42.a, strConcat, string), true);
            }
            if (f42 != F42.Q) {
                K42.o(K42.a, strConcat, string, false, 12);
            }
            String str8 = c1660Py2A.b;
            K42 k44 = K42.a;
            String strL2 = K42.l(f42);
            StringBuilder sbN2 = AbstractC0094Ax.n("CONFIRM_REQUIRED — ye command chalane wali thi:\n\n", string, "\n\n", str8, "\n\nUser ko ye poori command padh ke sunao aur poochho. Haan bole tabhi wahi command confirmed=true ke saath dobara bhejo.");
            sbN2.append(strL2);
            jSONObjectR = AbstractC0094Ax.r("success", "message", sbN2.toString(), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        if (z5) {
            str4 = "Ubuntu";
        } else {
            str4 = "Termux";
        }
        c4842hy2A = C5108iy2.a.a(string);
        if (z4) {
        }
        strB = C5108iy2.b(string);
        if (z5) {
            strB = AbstractC7252qy2.a(strB);
        }
        c3774dz2.R = null;
        c3774dz2.S = null;
        c3774dz2.T = null;
        c3774dz2.U = null;
        c3774dz2.V = null;
        c3774dz2.b0 = 2;
        objC = c5648kz2.q(string, strB, str3, str4, c4842hy2A, c3774dz2);
        if (objC == xu) {
            return xu;
        }
        return objC;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public final Serializable o(String str, String str2, int i, int i2, IO0 io0, C1003Jq0 c1003Jq0, InterfaceC4174fU interfaceC4174fU) {
        C4042ez2 c4042ez2;
        C5766lQ1 c5766lQ1;
        C7787sy2 c7787sy2;
        int i3 = 1;
        if (interfaceC4174fU instanceof C4042ez2) {
            c4042ez2 = (C4042ez2) interfaceC4174fU;
            int i4 = c4042ez2.U;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c4042ez2.U = i4 - Integer.MIN_VALUE;
            } else {
                c4042ez2 = new C4042ez2(this, interfaceC4174fU);
            }
        } else {
            c4042ez2 = new C4042ez2(this, interfaceC4174fU);
        }
        C4042ez2 c4042ez3 = c4042ez2;
        Object objP = c4042ez3.S;
        XU xu = XU.O;
        int i5 = c4042ez3.U;
        if (i5 == 0) {
            Gg3.i(objP);
            HO0 ho0 = new HO0(io0, "/data/data/com.termux/files/home", str2);
            C2276Vw2 c2276Vw2 = C2276Vw2.a;
            boolean zP = C2276Vw2.p(str);
            C5766lQ1 c5766lQ2 = new C5766lQ1();
            C1556Oy2 c1556Oy2 = C1556Oy2.a;
            C4310fz2 c4310fz2 = new C4310fz2(c5766lQ2, zP, this, ho0, i, c1003Jq0);
            C3239bz2 c3239bz2 = new C3239bz2(str, ho0, zP, i3);
            c4042ez3.R = c5766lQ2;
            c4042ez3.U = 1;
            objP = c1556Oy2.p(this.a, "/data/data/com.termux/files/home", i2, str, c4310fz2, c3239bz2, c4042ez3);
            if (objP == xu) {
                return xu;
            }
            c5766lQ1 = c5766lQ2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5766lQ1 = c4042ez3.R;
            Gg3.i(objP);
        }
        AbstractC0517Ey2 abstractC0517Ey2 = (AbstractC0517Ey2) objP;
        if ((abstractC0517Ey2 instanceof C0309Cy2) && (c7787sy2 = (C7787sy2) c5766lQ1.O) != null) {
            C2276Vw2 c2276Vw3 = C2276Vw2.a;
            C2276Vw2.j(c7787sy2.b);
        }
        return new C5911ly1(abstractC0517Ey2, c5766lQ1.O);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:103:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:109:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:112:0x02da  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:122:0x035e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0361  */
    /* JADX WARN: Code duplicated, block: B:125:0x0365  */
    /* JADX WARN: Code duplicated, block: B:127:0x0369  */
    /* JADX WARN: Code duplicated, block: B:128:0x038a  */
    /* JADX WARN: Code duplicated, block: B:130:0x038e  */
    /* JADX WARN: Code duplicated, block: B:134:0x03ad A[LOOP:0: B:132:0x03a7->B:134:0x03ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:143:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:147:0x0402  */
    /* JADX WARN: Code duplicated, block: B:150:0x041d  */
    /* JADX WARN: Code duplicated, block: B:152:0x0425  */
    /* JADX WARN: Code duplicated, block: B:155:0x0442  */
    /* JADX WARN: Code duplicated, block: B:159:0x0450  */
    /* JADX WARN: Code duplicated, block: B:161:0x0472 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:163:0x0497  */
    /* JADX WARN: Code duplicated, block: B:165:0x04a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:171:0x04e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:175:0x0528  */
    /* JADX WARN: Code duplicated, block: B:178:0x0532  */
    /* JADX WARN: Code duplicated, block: B:180:0x0540  */
    /* JADX WARN: Code duplicated, block: B:181:0x0543  */
    /* JADX WARN: Code duplicated, block: B:183:0x0547  */
    /* JADX WARN: Code duplicated, block: B:184:0x054a  */
    /* JADX WARN: Code duplicated, block: B:187:0x0552  */
    /* JADX WARN: Code duplicated, block: B:188:0x0555  */
    /* JADX WARN: Code duplicated, block: B:192:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:193:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:195:0x05be  */
    /* JADX WARN: Code duplicated, block: B:197:0x05c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:199:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:201:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:202:0x05da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:206:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:207:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:209:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:211:0x0602  */
    /* JADX WARN: Code duplicated, block: B:212:0x0605  */
    /* JADX WARN: Code duplicated, block: B:216:0x0632  */
    /* JADX WARN: Code duplicated, block: B:217:0x0636  */
    /* JADX WARN: Code duplicated, block: B:219:0x063f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x0641  */
    /* JADX WARN: Code duplicated, block: B:221:0x0643  */
    /* JADX WARN: Code duplicated, block: B:224:0x064a  */
    /* JADX WARN: Code duplicated, block: B:226:0x0652  */
    /* JADX WARN: Code duplicated, block: B:230:0x0664  */
    /* JADX WARN: Code duplicated, block: B:232:0x0668  */
    /* JADX WARN: Code duplicated, block: B:238:0x03d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x03c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:58:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0200 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x022d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x022e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0242  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Code duplicated, block: B:82:0x0250  */
    /* JADX WARN: Code duplicated, block: B:83:0x0253  */
    /* JADX WARN: Code duplicated, block: B:85:0x0257  */
    /* JADX WARN: Code duplicated, block: B:86:0x025f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0265  */
    /* JADX WARN: Code duplicated, block: B:92:0x027d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x027f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0287  */
    /* JADX WARN: Code duplicated, block: B:97:0x028b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0291  */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x0369, please report this as an issue */
    public final Object q(String str, String str2, String str3, String str4, C4842hy2 c4842hy2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4578gz2 c4578gz2;
        C5648kz2 c5648kz2;
        String str5;
        C4574gy2 c4574gy2;
        C7787sy2 c7787sy2;
        C0621Fy2 c0621Fy2;
        Object obj;
        AbstractC0517Ey2 abstractC0517Ey2;
        int i;
        String str6;
        XU xu;
        Object objQ;
        C5648kz2 c5648kz3;
        C7787sy2 c7787sy3;
        String str7;
        C0621Fy2 c0621Fy3;
        String str8;
        C4842hy2 c4842hy3;
        C7523rz2 c7523rz2;
        String str9;
        C7787sy2 c7787sy4;
        C1556Oy2 c1556Oy2;
        Object objA;
        C7523rz2 c7523rz3;
        C0621Fy2 c0621Fy4;
        C4842hy2 c4842hy4;
        C5648kz2 c5648kz4;
        String str10;
        String str11;
        AbstractC0517Ey2 abstractC0517Ey3;
        C9395yy2 c9395yy2;
        Integer num;
        C6988pz2 c6988pz2;
        Object c6720oz2;
        EnumC7256qz2 enumC7256qz2;
        String strQ;
        Object num2;
        Object obj2;
        String str12;
        String str13;
        C9395yy2 c9395yy3;
        C4574gy2 c4574gy3;
        C0621Fy2 c0621Fy5;
        String str14;
        String str15;
        String strD;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        String strQ2;
        String strB;
        boolean z;
        boolean z2;
        EnumC7256qz2 enumC7256qz3;
        EnumC7256qz2 enumC7256qz4;
        boolean z3;
        String strF;
        JSONObject jSONObjectR;
        C6720oz2 c6720oz3;
        String strConcat;
        JSONObject jSONObjectR2;
        int i2;
        EnumC7256qz2 enumC7256qz5;
        String strG;
        String strConcat2;
        boolean z4;
        String strConcat3;
        String str16;
        String strK;
        String strG2;
        String str17;
        String str18;
        String strConcat4;
        JSONObject jSONObjectR3;
        Sh3 sh3T;
        JSONObject jSONObjectR4;
        String str19 = str;
        String str20 = str4;
        C4842hy2 c4842hy5 = c4842hy2;
        if (interfaceC4174fU instanceof C4578gz2) {
            c4578gz2 = (C4578gz2) interfaceC4174fU;
            int i3 = c4578gz2.c0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4578gz2.c0 = i3 - Integer.MIN_VALUE;
            } else {
                c4578gz2 = new C4578gz2(this, interfaceC4174fU);
            }
        } else {
            c4578gz2 = new C4578gz2(this, interfaceC4174fU);
        }
        Object objA2 = c4578gz2.a0;
        XU xu2 = XU.O;
        int i4 = c4578gz2.c0;
        if (i4 != 0) {
            if (i4 == 1) {
                C4574gy2 c4574gy4 = c4578gz2.Y;
                String str21 = c4578gz2.X;
                C7787sy2 c7787sy5 = c4578gz2.W;
                C0621Fy2 c0621Fy6 = c4578gz2.V;
                C4842hy2 c4842hy6 = c4578gz2.U;
                String str22 = c4578gz2.T;
                String str23 = c4578gz2.S;
                C5648kz2 c5648kz5 = c4578gz2.R;
                Gg3.i(objA2);
                c5648kz2 = c5648kz5;
                c4574gy2 = c4574gy4;
                str19 = str23;
                c7787sy2 = c7787sy5;
                str20 = str22;
                c0621Fy2 = c0621Fy6;
                c4842hy5 = c4842hy6;
                obj = objA2;
                str5 = str21;
            } else {
                if (i4 == 2) {
                    AbstractC0517Ey2 abstractC0517Ey4 = (AbstractC0517Ey2) c4578gz2.Z;
                    c4574gy2 = c4578gz2.Y;
                    String str24 = c4578gz2.X;
                    C7787sy2 c7787sy6 = c4578gz2.W;
                    C0621Fy2 c0621Fy7 = c4578gz2.V;
                    C4842hy2 c4842hy7 = c4578gz2.U;
                    str8 = c4578gz2.T;
                    str7 = c4578gz2.S;
                    c5648kz3 = c4578gz2.R;
                    Gg3.i(objA2);
                    abstractC0517Ey2 = abstractC0517Ey4;
                    c7787sy3 = c7787sy6;
                    str6 = "\n";
                    xu = xu2;
                    i = 3;
                    c4842hy3 = c4842hy7;
                    c0621Fy3 = c0621Fy7;
                    objQ = objA2;
                    str5 = str24;
                    c7523rz2 = (C7523rz2) objQ;
                    if (abstractC0517Ey2 == null) {
                        c1556Oy2 = C1556Oy2.a;
                        c4578gz2.R = c5648kz3;
                        c4578gz2.S = str7;
                        c4578gz2.T = str8;
                        c4578gz2.U = c4842hy3;
                        c4578gz2.V = c0621Fy3;
                        c4578gz2.W = c7787sy3;
                        c4578gz2.X = str5;
                        c4578gz2.Y = c4574gy2;
                        c4578gz2.Z = c7523rz2;
                        c4578gz2.c0 = i;
                        if (c7787sy3.e.h0()) {
                            objA = c1556Oy2.a(c7787sy3, 0L, c4578gz2);
                        } else {
                            objA = null;
                        }
                        if (objA == xu) {
                            return xu;
                        }
                        c7787sy4 = c7787sy3;
                        String str25 = str5;
                        objA2 = objA;
                        str9 = str25;
                        abstractC0517Ey2 = (AbstractC0517Ey2) objA2;
                    } else {
                        str6 = str6;
                        str9 = str5;
                        c7787sy4 = c7787sy3;
                    }
                    if (abstractC0517Ey2 == null) {
                        C1556Oy2 c1556Oy3 = C1556Oy2.a;
                        c4578gz2.R = c5648kz3;
                        c4578gz2.S = str7;
                        c4578gz2.T = str8;
                        c4578gz2.U = c4842hy3;
                        c4578gz2.V = c0621Fy3;
                        c4578gz2.W = c7787sy4;
                        c4578gz2.X = str9;
                        c4578gz2.Y = c4574gy2;
                        c4578gz2.Z = c7523rz2;
                        c4578gz2.c0 = 4;
                        objA2 = c1556Oy3.a(c7787sy4, 800L, c4578gz2);
                        if (objA2 == xu) {
                            return xu;
                        }
                        c7523rz3 = c7523rz2;
                        c0621Fy4 = c0621Fy3;
                        c4842hy4 = c4842hy3;
                        c5648kz4 = c5648kz3;
                        str10 = str8;
                        str11 = str7;
                    }
                    abstractC0517Ey3 = abstractC0517Ey2;
                    if (abstractC0517Ey3 == null) {
                    }
                    if (abstractC0517Ey3 instanceof C9395yy2) {
                        c9395yy2 = (C9395yy2) abstractC0517Ey3;
                    } else {
                        c9395yy2 = null;
                    }
                    if (c9395yy2 != null) {
                        num = new Integer(c9395yy2.c);
                    } else {
                        num = null;
                    }
                    c6988pz2 = C6988pz2.a;
                    if (c7523rz2 == null) {
                        if (num != null) {
                            int iIntValue = num.intValue();
                            if (c7523rz2 != null) {
                                enumC7256qz2 = EnumC7256qz2.O;
                            } else {
                                enumC7256qz2 = EnumC7256qz2.O;
                            }
                            c6720oz2 = new C6720oz2(iIntValue, enumC7256qz2);
                        } else {
                            c6720oz2 = c6988pz2;
                        }
                    } else if (num != null) {
                        int iIntValue2 = num.intValue();
                        if (c7523rz2 != null) {
                            enumC7256qz2 = EnumC7256qz2.O;
                        } else {
                            enumC7256qz2 = EnumC7256qz2.O;
                        }
                        c6720oz2 = new C6720oz2(iIntValue2, enumC7256qz2);
                    } else {
                        c6720oz2 = c6988pz2;
                    }
                    File file = AbstractC3806e6.a;
                    int i5 = c4842hy3.a;
                    String simpleName = c6720oz2.getClass().getSimpleName();
                    if (c7523rz2 != null) {
                        strQ = AbstractC6552oM.Q(c7523rz2.a(), ",", null, null, null, 62);
                    } else {
                        strQ = null;
                    }
                    if (strQ == null) {
                        strQ = "";
                    }
                    if (strQ.length() == 0) {
                        strQ = "-";
                    }
                    if (c4574gy2 != null) {
                        num2 = new Integer(c4574gy2.a);
                    } else {
                        num2 = "-";
                    }
                    if (c7523rz2 != null) {
                        obj2 = "-";
                    } else {
                        obj2 = "-";
                    }
                    Object objValueOf = c7523rz2 != null ? Boolean.valueOf(c7523rz2.f) : "-";
                    str12 = str9;
                    boolean z5 = c0621Fy3.c;
                    c7787sy4.getClass();
                    str13 = str6;
                    c9395yy3 = c9395yy2;
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - c7787sy4.d;
                    c4574gy3 = c4574gy2;
                    String strP0 = AbstractC5868ln2.p0(60, str7);
                    c0621Fy5 = c0621Fy3;
                    str14 = str8;
                    StringBuilder sb = new StringBuilder("TERMUX job why=");
                    sb.append(AbstractC9355yo2.t(i5));
                    sb.append(" state=");
                    sb.append(simpleName);
                    sb.append(" pids=");
                    sb.append((Object) strQ);
                    sb.append(" port=");
                    sb.append(num2);
                    sb.append("/");
                    sb.append(obj2);
                    sb.append(" scan=");
                    sb.append(objValueOf);
                    sb.append(" attached=");
                    sb.append(z5);
                    sb.append(" ms=");
                    sb.append(jElapsedRealtime);
                    AbstractC0094Ax.z(sb, ": ", strP0);
                    if (c7523rz2 != null) {
                        str15 = c7523rz2.g;
                    } else {
                        str15 = null;
                    }
                    if (str15 == null) {
                        str15 = "";
                    }
                    if (c9395yy3 != null) {
                        LQ1 lq1 = AbstractC5644ky2.a;
                        strD = AbstractC5644ky2.d(c9395yy3.a + str13 + c9395yy3.b);
                    } else {
                        strD = null;
                    }
                    if (strD == null) {
                        strD = r14;
                    }
                    List listI = AbstractC6820pM.i(str15, strD);
                    arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
                    it = listI.iterator();
                    while (it.hasNext()) {
                        arrayList.add(AbstractC5644ky2.d((String) it.next()));
                    }
                    arrayList2 = new ArrayList();
                    for (Object obj3 : arrayList) {
                        if (!AbstractC8011tn2.o((String) obj3)) {
                            arrayList2.add(obj3);
                        }
                    }
                    strQ2 = AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62);
                    if (!AbstractC8011tn2.o(strQ2)) {
                        d = strQ2;
                        e = str7;
                    }
                    if (AbstractC8011tn2.o(strQ2)) {
                        strB = r14;
                    } else {
                        strB = AbstractC5644ky2.b(900, strQ2);
                    }
                    C2276Vw2 c2276Vw2 = C2276Vw2.a;
                    z = c6720oz2 instanceof C6720oz2;
                    C2276Vw2.h(c7787sy4.b, !z, false);
                    if (z) {
                        sh3T = C2276Vw2.t(c7787sy4);
                        if (sh3T instanceof C5761lP0) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", E93.b(str7, str14, strB, ((C6720oz2) c6720oz2).a, ((C5761lP0) sh3T).a), true);
                            if (!AbstractC8011tn2.o("user_stopped")) {
                                jSONObjectR4.put("_reason", "user_stopped");
                            }
                            return jSONObjectR4;
                        }
                    }
                    z2 = c6720oz2 instanceof C6452nz2;
                    enumC7256qz3 = EnumC7256qz2.Q;
                    enumC7256qz4 = EnumC7256qz2.P;
                    if (z2) {
                        if (z) {
                            if (c6720oz2.equals(c6988pz2)) {
                                throw new C6288nN();
                            }
                            if (c7523rz2 != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                strF = AbstractC6079mb1.f("'", str7, "' ", str14, " ko de di, par na iska koi process dikha, na Termux ne iske khatam hone ki khabar di. To mujhe nahi pata ye chali ya nahi — 'chal gaya' mat bolo. termux_status chala ke dekho, phir dobara koshish karo.");
                            } else {
                                strF = AbstractC6079mb1.f("'", str7, "' ", str14, " ko de di, par uske baad Termux ne mere check ka jawab nahi diya. Mujhe nahi pata ye chali ya nahi — 'chal gaya' mat bolo. User se kaho Termux khol ke dekhe, ya termux_status chalao.");
                            }
                            jSONObjectR = AbstractC0094Ax.r("success", "message", strF, false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR;
                            }
                            jSONObjectR.put("_reason", "error");
                            return jSONObjectR;
                        }
                        c6720oz3 = (C6720oz2) c6720oz2;
                        if (c6720oz3.a == 0) {
                            if (AbstractC8011tn2.o(strB)) {
                                strConcat = " Kuch print nahi hua; exit code hi ekmatra clue hai.";
                            } else {
                                strConcat = "\n\n".concat(strB);
                            }
                            StringBuilder sbI = AbstractC6079mb1.i(str14, " me ye shuru hote hi band ho gayi — exit code ");
                            sbI.append(c6720oz3.a);
                            sbI.append(". Background me kuch nahi chal raha.");
                            sbI.append(strConcat);
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(sbI.toString(), "\n\nAB KYA KARNA HAI: upar ka output padh kar wajah samjho aur command theek karo (galat path, missing package, permission, typo). Nayi command chalane se PEHLE user ko ek chhote vaakya me batao ki kya gadbad thi aur ab kya chala rahi ho, phir usi jawab me use chalao. Wahi command bina badle dobara mat chalao. Do-teen koshish me bhi na bane to ruk kar user ko batao kahan atki ho."), false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR2;
                            }
                            jSONObjectR2.put("_reason", "error");
                            return jSONObjectR2;
                        }
                        if (c4574gy3 == null) {
                            strG = r14;
                        } else {
                            i2 = c4574gy3.a;
                            enumC7256qz5 = c6720oz3.b;
                            if (enumC7256qz5 == enumC7256qz4) {
                                strG = AbstractC1329Mu.g(" Port ", i2, " phir bhi khula hai — yaani wahan koi aur sun raha hai, ya isne apna daemon peeche chhoda hai.");
                            } else if (enumC7256qz5 == enumC7256qz3) {
                                strG = AbstractC1329Mu.g(" Port ", i2, " pe koi nahi sun raha.");
                            } else {
                                strG = r14;
                            }
                        }
                        if (AbstractC8011tn2.o(strB)) {
                            strConcat2 = " Kuch print nahi hua.";
                        } else {
                            strConcat2 = "\n\n".concat(strB);
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str14, " me ye command chal ke khatam ho gayi (exit 0) — background me iska kuch chalta nahi raha.", strG, strConcat2), true);
                    }
                    C6452nz2 c6452nz2 = (C6452nz2) c6720oz2;
                    z4 = c0621Fy5.c;
                    List list = c6452nz2.a;
                    strConcat3 = "PID ".concat(AbstractC6552oM.Q(list, ", ", null, null, null, 62));
                    EnumC7256qz2 enumC7256qz6 = c6452nz2.b;
                    if (c4574gy3 == null) {
                        str16 = "_reason";
                        if (c4574gy3 == null) {
                            if (c4574gy3 == null) {
                                strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                            } else {
                                strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                            }
                        } else if (c4574gy3 == null) {
                            strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                        } else {
                            strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                        }
                    } else {
                        str16 = "_reason";
                        if (c4574gy3 == null) {
                            if (c4574gy3 == null) {
                                strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                            } else {
                                strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                            }
                        } else if (c4574gy3 == null) {
                            strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                        } else {
                            strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                        }
                    }
                    Integer num3 = c6452nz2.c;
                    if (num3 != null) {
                    }
                    if (strG2 == null) {
                        str17 = r14;
                    } else {
                        str17 = strG2;
                    }
                    if (z4) {
                        str18 = "\n(Ye pehle se chal raha tha — maine ise dobara shuru nahi kiya.)";
                    } else {
                        str18 = r14;
                    }
                    if (AbstractC8011tn2.o(strB)) {
                        strConcat4 = "Ab tak kuch print nahi hua (ya command apna output khud kisi file me bhej rahi hai).";
                    } else {
                        strConcat4 = "Ab tak ka output:\n".concat(strB);
                    }
                    String strG3 = AbstractC1329Mu.g("kill -0 ", ((Number) AbstractC6552oM.I(list)).intValue(), " 2>/dev/null && echo zinda || echo band");
                    String strConcat5 = "tail -n 40 ".concat(str12);
                    String strConcat6 = "kill ".concat(AbstractC6552oM.Q(list, " ", null, null, null, 62));
                    StringBuilder sbC = AbstractC2868ab2.c(strK, str17, str18, "\nYe command khud khatam nahi hoti, isliye main iske khatam hone ka intezaar nahi kar rahi.\n\n", strConcat4);
                    AbstractC0707Gu0.p(sbC, "\n\nAage ke liye — ye lines termux_run me jaisi hain waisi chalao:\n- zinda hai ya nahi: `", strG3, "`\n- poora output: `", strConcat5);
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i("`\n- band karna: `", strConcat6, "`\nYe Termux ka ek background task hai: Termux band hua, ya uski notification se Exit dabaya, to ye bhi band ho jayega.\nIske liye Termux se wake lock maanga gaya hai, taaki screen band hone par bhi ye chalta rahe; ye task band hote hi wo chhod diya jata hai. Jab tak ye chal raha hai battery zyada kharch hogi, isliye kaam ho jaye to ise band kar dena.", sbC), true);
                    if (AbstractC8011tn2.o("started_background")) {
                        return jSONObjectR3;
                    }
                    jSONObjectR3.put(str16, "started_background");
                    return jSONObjectR3;
                }
                if (i4 == 3) {
                    C7523rz2 c7523rz4 = (C7523rz2) c4578gz2.Z;
                    c4574gy2 = c4578gz2.Y;
                    str9 = c4578gz2.X;
                    c7787sy4 = c4578gz2.W;
                    C0621Fy2 c0621Fy8 = c4578gz2.V;
                    C4842hy2 c4842hy8 = c4578gz2.U;
                    str8 = c4578gz2.T;
                    str7 = c4578gz2.S;
                    C5648kz2 c5648kz6 = c4578gz2.R;
                    Gg3.i(objA2);
                    str6 = "\n";
                    c4842hy3 = c4842hy8;
                    c5648kz3 = c5648kz6;
                    c0621Fy3 = c0621Fy8;
                    c7523rz2 = c7523rz4;
                    xu = xu2;
                    abstractC0517Ey2 = (AbstractC0517Ey2) objA2;
                    if (abstractC0517Ey2 == null && c7523rz2 != null && !(!c7523rz2.a().isEmpty())) {
                        C1556Oy2 c1556Oy4 = C1556Oy2.a;
                        c4578gz2.R = c5648kz3;
                        c4578gz2.S = str7;
                        c4578gz2.T = str8;
                        c4578gz2.U = c4842hy3;
                        c4578gz2.V = c0621Fy3;
                        c4578gz2.W = c7787sy4;
                        c4578gz2.X = str9;
                        c4578gz2.Y = c4574gy2;
                        c4578gz2.Z = c7523rz2;
                        c4578gz2.c0 = 4;
                        objA2 = c1556Oy4.a(c7787sy4, 800L, c4578gz2);
                        if (objA2 == xu) {
                            return xu;
                        }
                        c7523rz3 = c7523rz2;
                        c0621Fy4 = c0621Fy3;
                        c4842hy4 = c4842hy3;
                        c5648kz4 = c5648kz3;
                        str10 = str8;
                        str11 = str7;
                    }
                    abstractC0517Ey3 = abstractC0517Ey2;
                    if (abstractC0517Ey3 == null && !(abstractC0517Ey3 instanceof C9395yy2)) {
                        return c5648kz3.g(abstractC0517Ey3, str7, 0);
                    }
                    if (abstractC0517Ey3 instanceof C9395yy2) {
                        c9395yy2 = (C9395yy2) abstractC0517Ey3;
                    } else {
                        c9395yy2 = null;
                    }
                    if (c9395yy2 != null) {
                        num = new Integer(c9395yy2.c);
                    } else {
                        num = null;
                    }
                    c6988pz2 = C6988pz2.a;
                    if (c7523rz2 == null && (!c7523rz2.a().isEmpty())) {
                        c6720oz2 = new C6452nz2(c7523rz2.a(), c7523rz2.e, num);
                    } else if (num != null) {
                        int iIntValue3 = num.intValue();
                        if (c7523rz2 != null || (enumC7256qz2 = c7523rz2.e) == null) {
                            enumC7256qz2 = EnumC7256qz2.O;
                        }
                        c6720oz2 = new C6720oz2(iIntValue3, enumC7256qz2);
                    } else {
                        c6720oz2 = c6988pz2;
                    }
                    File file2 = AbstractC3806e6.a;
                    int i6 = c4842hy3.a;
                    String simpleName2 = c6720oz2.getClass().getSimpleName();
                    if (c7523rz2 != null) {
                        strQ = AbstractC6552oM.Q(c7523rz2.a(), ",", null, null, null, 62);
                    } else {
                        strQ = null;
                    }
                    if (strQ == null) {
                        strQ = "";
                    }
                    if (strQ.length() == 0) {
                        strQ = "-";
                    }
                    if (c4574gy2 != null) {
                        num2 = new Integer(c4574gy2.a);
                    } else {
                        num2 = "-";
                    }
                    if (c7523rz2 != null || (obj2 = c7523rz2.e) == null) {
                        obj2 = "-";
                    }
                    Object objValueOf2 = c7523rz2 != null ? Boolean.valueOf(c7523rz2.f) : "-";
                    str12 = str9;
                    boolean z6 = c0621Fy3.c;
                    c7787sy4.getClass();
                    str13 = str6;
                    c9395yy3 = c9395yy2;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - c7787sy4.d;
                    c4574gy3 = c4574gy2;
                    String strP1 = AbstractC5868ln2.p0(60, str7);
                    c0621Fy5 = c0621Fy3;
                    str14 = str8;
                    StringBuilder sb2 = new StringBuilder("TERMUX job why=");
                    sb2.append(AbstractC9355yo2.t(i6));
                    sb2.append(" state=");
                    sb2.append(simpleName2);
                    sb2.append(" pids=");
                    sb2.append((Object) strQ);
                    sb2.append(" port=");
                    sb2.append(num2);
                    sb2.append("/");
                    sb2.append(obj2);
                    sb2.append(" scan=");
                    sb2.append(objValueOf2);
                    sb2.append(" attached=");
                    sb2.append(z6);
                    sb2.append(" ms=");
                    sb2.append(jElapsedRealtime2);
                    AbstractC0094Ax.z(sb2, ": ", strP1);
                    if (c7523rz2 != null) {
                        str15 = c7523rz2.g;
                    } else {
                        str15 = null;
                    }
                    if (str15 == null) {
                        str15 = "";
                    }
                    if (c9395yy3 != null) {
                        LQ1 lq2 = AbstractC5644ky2.a;
                        strD = AbstractC5644ky2.d(c9395yy3.a + str13 + c9395yy3.b);
                    } else {
                        strD = null;
                    }
                    if (strD == null) {
                        strD = r14;
                    }
                    List listI2 = AbstractC6820pM.i(str15, strD);
                    arrayList = new ArrayList(AbstractC7088qM.r(listI2, 10));
                    it = listI2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(AbstractC5644ky2.d((String) it.next()));
                    }
                    arrayList2 = new ArrayList();
                    while (r1.hasNext()) {
                        if (!AbstractC8011tn2.o((String) obj3)) {
                            arrayList2.add(obj3);
                        }
                    }
                    strQ2 = AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62);
                    if (!AbstractC8011tn2.o(strQ2)) {
                        d = strQ2;
                        e = str7;
                    }
                    if (AbstractC8011tn2.o(strQ2)) {
                        strB = r14;
                    } else {
                        strB = AbstractC5644ky2.b(900, strQ2);
                    }
                    C2276Vw2 c2276Vw3 = C2276Vw2.a;
                    z = c6720oz2 instanceof C6720oz2;
                    C2276Vw2.h(c7787sy4.b, !z, false);
                    if (z) {
                        sh3T = C2276Vw2.t(c7787sy4);
                        if (sh3T instanceof C5761lP0) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", E93.b(str7, str14, strB, ((C6720oz2) c6720oz2).a, ((C5761lP0) sh3T).a), true);
                            if (!AbstractC8011tn2.o("user_stopped")) {
                                jSONObjectR4.put("_reason", "user_stopped");
                            }
                            return jSONObjectR4;
                        }
                    }
                    z2 = c6720oz2 instanceof C6452nz2;
                    enumC7256qz3 = EnumC7256qz2.Q;
                    enumC7256qz4 = EnumC7256qz2.P;
                    if (z2) {
                        if (z) {
                            if (c6720oz2.equals(c6988pz2)) {
                                throw new C6288nN();
                            }
                            if (c7523rz2 != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                strF = AbstractC6079mb1.f("'", str7, "' ", str14, " ko de di, par na iska koi process dikha, na Termux ne iske khatam hone ki khabar di. To mujhe nahi pata ye chali ya nahi — 'chal gaya' mat bolo. termux_status chala ke dekho, phir dobara koshish karo.");
                            } else {
                                strF = AbstractC6079mb1.f("'", str7, "' ", str14, " ko de di, par uske baad Termux ne mere check ka jawab nahi diya. Mujhe nahi pata ye chali ya nahi — 'chal gaya' mat bolo. User se kaho Termux khol ke dekhe, ya termux_status chalao.");
                            }
                            jSONObjectR = AbstractC0094Ax.r("success", "message", strF, false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR;
                            }
                            jSONObjectR.put("_reason", "error");
                            return jSONObjectR;
                        }
                        c6720oz3 = (C6720oz2) c6720oz2;
                        if (c6720oz3.a == 0) {
                            if (AbstractC8011tn2.o(strB)) {
                                strConcat = " Kuch print nahi hua; exit code hi ekmatra clue hai.";
                            } else {
                                strConcat = "\n\n".concat(strB);
                            }
                            StringBuilder sbI2 = AbstractC6079mb1.i(str14, " me ye shuru hote hi band ho gayi — exit code ");
                            sbI2.append(c6720oz3.a);
                            sbI2.append(". Background me kuch nahi chal raha.");
                            sbI2.append(strConcat);
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(sbI2.toString(), "\n\nAB KYA KARNA HAI: upar ka output padh kar wajah samjho aur command theek karo (galat path, missing package, permission, typo). Nayi command chalane se PEHLE user ko ek chhote vaakya me batao ki kya gadbad thi aur ab kya chala rahi ho, phir usi jawab me use chalao. Wahi command bina badle dobara mat chalao. Do-teen koshish me bhi na bane to ruk kar user ko batao kahan atki ho."), false);
                            if (AbstractC8011tn2.o("error")) {
                                return jSONObjectR2;
                            }
                            jSONObjectR2.put("_reason", "error");
                            return jSONObjectR2;
                        }
                        if (c4574gy3 == null) {
                            strG = r14;
                        } else {
                            i2 = c4574gy3.a;
                            enumC7256qz5 = c6720oz3.b;
                            if (enumC7256qz5 == enumC7256qz4) {
                                strG = AbstractC1329Mu.g(" Port ", i2, " phir bhi khula hai — yaani wahan koi aur sun raha hai, ya isne apna daemon peeche chhoda hai.");
                            } else if (enumC7256qz5 == enumC7256qz3) {
                                strG = AbstractC1329Mu.g(" Port ", i2, " pe koi nahi sun raha.");
                            } else {
                                strG = r14;
                            }
                        }
                        if (AbstractC8011tn2.o(strB)) {
                            strConcat2 = " Kuch print nahi hua.";
                        } else {
                            strConcat2 = "\n\n".concat(strB);
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str14, " me ye command chal ke khatam ho gayi (exit 0) — background me iska kuch chalta nahi raha.", strG, strConcat2), true);
                    }
                    C6452nz2 c6452nz3 = (C6452nz2) c6720oz2;
                    z4 = c0621Fy5.c;
                    List list2 = c6452nz3.a;
                    strConcat3 = "PID ".concat(AbstractC6552oM.Q(list2, ", ", null, null, null, 62));
                    EnumC7256qz2 enumC7256qz7 = c6452nz3.b;
                    if (c4574gy3 == null && enumC7256qz7 == enumC7256qz4) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str14);
                        sb3.append(" me background me chal raha hai, aur maine check kiya: process zinda hai (");
                        sb3.append(strConcat3);
                        sb3.append(") aur port ");
                        strK = AbstractC3708dj.l(sb3, c4574gy3.a, " pe connection lag raha hai. Server chalu hai — ye ab bol sakti ho.");
                        str16 = "_reason";
                    } else {
                        str16 = "_reason";
                        if (c4574gy3 == null && enumC7256qz7 == enumC7256qz3) {
                            String str26 = c4574gy3.c ? " (is program ka default — command me port likha nahi tha)" : r14;
                            StringBuilder sb4 = new StringBuilder("curl -sI -m 3 http://");
                            sb4.append(c4574gy3.b);
                            sb4.append(":");
                            String strL = AbstractC3708dj.l(sb4, c4574gy3.a, "/ | head -n 1");
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(str14);
                            sb5.append(" me background me process chal raha hai (");
                            sb5.append(strConcat3);
                            sb5.append("), PAR port ");
                            AbstractC0094Ax.s(c4574gy3.a, str26, " pe abhi koi nahi sun raha; maine kai baar khatkhataya. 'Server chal gaya' abhi MAT bolo. Neeche ka output padho — ho sakta hai wo abhi shuru ho raha ho, kisi aur port pe ho, ya error de raha ho — aur port dobara dekho: `", strL, sb5);
                            sb5.append("`.");
                            strK = sb5.toString();
                        } else if (c4574gy3 == null && enumC7256qz7 == EnumC7256qz2.R) {
                            StringBuilder sb6 = new StringBuilder("curl -sI -m 3 http://");
                            sb6.append(c4574gy3.b);
                            sb6.append(":");
                            strK = str14 + " me background me process chal raha hai (" + strConcat3 + ") — itna maine dekha. Port " + c4574gy3.a + " ka check is phone pe ho nahi paya, isliye server ready hai ya nahi ye maine NAHI dekha. 'Server chal gaya' bolne se pehle ye chalao: `" + AbstractC3708dj.l(sb6, c4574gy3.a, "/ | head -n 1") + "`.";
                        } else {
                            strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                        }
                    }
                    Integer num4 = c6452nz3.c;
                    strG2 = num4 != null ? AbstractC1329Mu.g(" Command ka apna shell khatam ho chuka hai (exit ", num4.intValue(), "); ye process usne peeche chalte chhode hain.") : null;
                    if (strG2 == null) {
                        str17 = r14;
                    } else {
                        str17 = strG2;
                    }
                    if (z4) {
                        str18 = "\n(Ye pehle se chal raha tha — maine ise dobara shuru nahi kiya.)";
                    } else {
                        str18 = r14;
                    }
                    if (AbstractC8011tn2.o(strB)) {
                        strConcat4 = "Ab tak kuch print nahi hua (ya command apna output khud kisi file me bhej rahi hai).";
                    } else {
                        strConcat4 = "Ab tak ka output:\n".concat(strB);
                    }
                    String strG4 = AbstractC1329Mu.g("kill -0 ", ((Number) AbstractC6552oM.I(list2)).intValue(), " 2>/dev/null && echo zinda || echo band");
                    String strConcat7 = "tail -n 40 ".concat(str12);
                    String strConcat8 = "kill ".concat(AbstractC6552oM.Q(list2, " ", null, null, null, 62));
                    StringBuilder sbC2 = AbstractC2868ab2.c(strK, str17, str18, "\nYe command khud khatam nahi hoti, isliye main iske khatam hone ka intezaar nahi kar rahi.\n\n", strConcat4);
                    AbstractC0707Gu0.p(sbC2, "\n\nAage ke liye — ye lines termux_run me jaisi hain waisi chalao:\n- zinda hai ya nahi: `", strG4, "`\n- poora output: `", strConcat7);
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i("`\n- band karna: `", strConcat8, "`\nYe Termux ka ek background task hai: Termux band hua, ya uski notification se Exit dabaya, to ye bhi band ho jayega.\nIske liye Termux se wake lock maanga gaya hai, taaki screen band hone par bhi ye chalta rahe; ye task band hote hi wo chhod diya jata hai. Jab tak ye chal raha hai battery zyada kharch hogi, isliye kaam ho jaye to ise band kar dena.", sbC2), true);
                    if (AbstractC8011tn2.o("started_background")) {
                        return jSONObjectR3;
                    }
                    jSONObjectR3.put(str16, "started_background");
                    return jSONObjectR3;
                }
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c7523rz3 = (C7523rz2) c4578gz2.Z;
                c4574gy2 = c4578gz2.Y;
                str9 = c4578gz2.X;
                c7787sy4 = c4578gz2.W;
                c0621Fy4 = c4578gz2.V;
                c4842hy4 = c4578gz2.U;
                str10 = c4578gz2.T;
                str11 = c4578gz2.S;
                c5648kz4 = c4578gz2.R;
                Gg3.i(objA2);
                str6 = "\n";
            }
            abstractC0517Ey2 = (AbstractC0517Ey2) objA2;
            c4842hy3 = c4842hy4;
            str7 = str11;
            c0621Fy3 = c0621Fy4;
            str8 = str10;
            c7523rz2 = c7523rz3;
            c5648kz3 = c5648kz4;
            abstractC0517Ey3 = abstractC0517Ey2;
            if (abstractC0517Ey3 == null) {
            }
            if (abstractC0517Ey3 instanceof C9395yy2) {
                c9395yy2 = (C9395yy2) abstractC0517Ey3;
            } else {
                c9395yy2 = null;
            }
            if (c9395yy2 != null) {
                num = new Integer(c9395yy2.c);
            } else {
                num = null;
            }
            c6988pz2 = C6988pz2.a;
            if (c7523rz2 == null) {
                if (num != null) {
                    int iIntValue4 = num.intValue();
                    if (c7523rz2 != null) {
                        enumC7256qz2 = EnumC7256qz2.O;
                    } else {
                        enumC7256qz2 = EnumC7256qz2.O;
                    }
                    c6720oz2 = new C6720oz2(iIntValue4, enumC7256qz2);
                } else {
                    c6720oz2 = c6988pz2;
                }
            } else if (num != null) {
                int iIntValue5 = num.intValue();
                if (c7523rz2 != null) {
                    enumC7256qz2 = EnumC7256qz2.O;
                } else {
                    enumC7256qz2 = EnumC7256qz2.O;
                }
                c6720oz2 = new C6720oz2(iIntValue5, enumC7256qz2);
            } else {
                c6720oz2 = c6988pz2;
            }
            File file3 = AbstractC3806e6.a;
            int i7 = c4842hy3.a;
            String simpleName3 = c6720oz2.getClass().getSimpleName();
            if (c7523rz2 != null) {
                strQ = AbstractC6552oM.Q(c7523rz2.a(), ",", null, null, null, 62);
            } else {
                strQ = null;
            }
            if (strQ == null) {
                strQ = "";
            }
            if (strQ.length() == 0) {
                strQ = "-";
            }
            if (c4574gy2 != null) {
                num2 = new Integer(c4574gy2.a);
            } else {
                num2 = "-";
            }
            if (c7523rz2 != null) {
                obj2 = "-";
            } else {
                obj2 = "-";
            }
            Object objValueOf3 = c7523rz2 != null ? Boolean.valueOf(c7523rz2.f) : "-";
            str12 = str9;
            boolean z7 = c0621Fy3.c;
            c7787sy4.getClass();
            str13 = str6;
            c9395yy3 = c9395yy2;
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - c7787sy4.d;
            c4574gy3 = c4574gy2;
            String strP2 = AbstractC5868ln2.p0(60, str7);
            c0621Fy5 = c0621Fy3;
            str14 = str8;
            StringBuilder sb7 = new StringBuilder("TERMUX job why=");
            sb7.append(AbstractC9355yo2.t(i7));
            sb7.append(" state=");
            sb7.append(simpleName3);
            sb7.append(" pids=");
            sb7.append((Object) strQ);
            sb7.append(" port=");
            sb7.append(num2);
            sb7.append("/");
            sb7.append(obj2);
            sb7.append(" scan=");
            sb7.append(objValueOf3);
            sb7.append(" attached=");
            sb7.append(z7);
            sb7.append(" ms=");
            sb7.append(jElapsedRealtime3);
            AbstractC0094Ax.z(sb7, ": ", strP2);
            if (c7523rz2 != null) {
                str15 = c7523rz2.g;
            } else {
                str15 = null;
            }
            if (str15 == null) {
                str15 = "";
            }
            if (c9395yy3 != null) {
                LQ1 lq3 = AbstractC5644ky2.a;
                strD = AbstractC5644ky2.d(c9395yy3.a + str13 + c9395yy3.b);
            } else {
                strD = null;
            }
            if (strD == null) {
                strD = r14;
            }
            List listI3 = AbstractC6820pM.i(str15, strD);
            arrayList = new ArrayList(AbstractC7088qM.r(listI3, 10));
            it = listI3.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC5644ky2.d((String) it.next()));
            }
            arrayList2 = new ArrayList();
            while (r1.hasNext()) {
                if (!AbstractC8011tn2.o((String) obj3)) {
                    arrayList2.add(obj3);
                }
            }
            strQ2 = AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62);
            if (!AbstractC8011tn2.o(strQ2)) {
                d = strQ2;
                e = str7;
            }
            if (AbstractC8011tn2.o(strQ2)) {
                strB = r14;
            } else {
                strB = AbstractC5644ky2.b(900, strQ2);
            }
            C2276Vw2 c2276Vw4 = C2276Vw2.a;
            z = c6720oz2 instanceof C6720oz2;
            C2276Vw2.h(c7787sy4.b, !z, false);
            if (z) {
                sh3T = C2276Vw2.t(c7787sy4);
                if (sh3T instanceof C5761lP0) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", E93.b(str7, str14, strB, ((C6720oz2) c6720oz2).a, ((C5761lP0) sh3T).a), true);
                    if (!AbstractC8011tn2.o("user_stopped")) {
                        jSONObjectR4.put("_reason", "user_stopped");
                    }
                    return jSONObjectR4;
                }
            }
            z2 = c6720oz2 instanceof C6452nz2;
            enumC7256qz3 = EnumC7256qz2.Q;
            enumC7256qz4 = EnumC7256qz2.P;
            if (z2) {
                if (z) {
                    if (c6720oz2.equals(c6988pz2)) {
                        throw new C6288nN();
                    }
                    if (c7523rz2 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        strF = AbstractC6079mb1.f("'", str7, "' ", str14, " ko de di, par na iska koi process dikha, na Termux ne iske khatam hone ki khabar di. To mujhe nahi pata ye chali ya nahi — 'chal gaya' mat bolo. termux_status chala ke dekho, phir dobara koshish karo.");
                    } else {
                        strF = AbstractC6079mb1.f("'", str7, "' ", str14, " ko de di, par uske baad Termux ne mere check ka jawab nahi diya. Mujhe nahi pata ye chali ya nahi — 'chal gaya' mat bolo. User se kaho Termux khol ke dekhe, ya termux_status chalao.");
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", strF, false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "error");
                    return jSONObjectR;
                }
                c6720oz3 = (C6720oz2) c6720oz2;
                if (c6720oz3.a == 0) {
                    if (AbstractC8011tn2.o(strB)) {
                        strConcat = " Kuch print nahi hua; exit code hi ekmatra clue hai.";
                    } else {
                        strConcat = "\n\n".concat(strB);
                    }
                    StringBuilder sbI3 = AbstractC6079mb1.i(str14, " me ye shuru hote hi band ho gayi — exit code ");
                    sbI3.append(c6720oz3.a);
                    sbI3.append(". Background me kuch nahi chal raha.");
                    sbI3.append(strConcat);
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(sbI3.toString(), "\n\nAB KYA KARNA HAI: upar ka output padh kar wajah samjho aur command theek karo (galat path, missing package, permission, typo). Nayi command chalane se PEHLE user ko ek chhote vaakya me batao ki kya gadbad thi aur ab kya chala rahi ho, phir usi jawab me use chalao. Wahi command bina badle dobara mat chalao. Do-teen koshish me bhi na bane to ruk kar user ko batao kahan atki ho."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR2;
                    }
                    jSONObjectR2.put("_reason", "error");
                    return jSONObjectR2;
                }
                if (c4574gy3 == null) {
                    strG = r14;
                } else {
                    i2 = c4574gy3.a;
                    enumC7256qz5 = c6720oz3.b;
                    if (enumC7256qz5 == enumC7256qz4) {
                        strG = AbstractC1329Mu.g(" Port ", i2, " phir bhi khula hai — yaani wahan koi aur sun raha hai, ya isne apna daemon peeche chhoda hai.");
                    } else if (enumC7256qz5 == enumC7256qz3) {
                        strG = AbstractC1329Mu.g(" Port ", i2, " pe koi nahi sun raha.");
                    } else {
                        strG = r14;
                    }
                }
                if (AbstractC8011tn2.o(strB)) {
                    strConcat2 = " Kuch print nahi hua.";
                } else {
                    strConcat2 = "\n\n".concat(strB);
                }
                return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str14, " me ye command chal ke khatam ho gayi (exit 0) — background me iska kuch chalta nahi raha.", strG, strConcat2), true);
            }
            C6452nz2 c6452nz4 = (C6452nz2) c6720oz2;
            z4 = c0621Fy5.c;
            List list3 = c6452nz4.a;
            strConcat3 = "PID ".concat(AbstractC6552oM.Q(list3, ", ", null, null, null, 62));
            EnumC7256qz2 enumC7256qz8 = c6452nz4.b;
            if (c4574gy3 == null) {
                str16 = "_reason";
                if (c4574gy3 == null) {
                    if (c4574gy3 == null) {
                        strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                    } else {
                        strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                    }
                } else if (c4574gy3 == null) {
                    strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                } else {
                    strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                }
            } else {
                str16 = "_reason";
                if (c4574gy3 == null) {
                    if (c4574gy3 == null) {
                        strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                    } else {
                        strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                    }
                } else if (c4574gy3 == null) {
                    strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                } else {
                    strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                }
            }
            Integer num5 = c6452nz4.c;
            if (num5 != null) {
            }
            if (strG2 == null) {
                str17 = r14;
            } else {
                str17 = strG2;
            }
            if (z4) {
                str18 = "\n(Ye pehle se chal raha tha — maine ise dobara shuru nahi kiya.)";
            } else {
                str18 = r14;
            }
            if (AbstractC8011tn2.o(strB)) {
                strConcat4 = "Ab tak kuch print nahi hua (ya command apna output khud kisi file me bhej rahi hai).";
            } else {
                strConcat4 = "Ab tak ka output:\n".concat(strB);
            }
            String strG5 = AbstractC1329Mu.g("kill -0 ", ((Number) AbstractC6552oM.I(list3)).intValue(), " 2>/dev/null && echo zinda || echo band");
            String strConcat9 = "tail -n 40 ".concat(str12);
            String strConcat10 = "kill ".concat(AbstractC6552oM.Q(list3, " ", null, null, null, 62));
            StringBuilder sbC3 = AbstractC2868ab2.c(strK, str17, str18, "\nYe command khud khatam nahi hoti, isliye main iske khatam hone ka intezaar nahi kar rahi.\n\n", strConcat4);
            AbstractC0707Gu0.p(sbC3, "\n\nAage ke liye — ye lines termux_run me jaisi hain waisi chalao:\n- zinda hai ya nahi: `", strG5, "`\n- poora output: `", strConcat9);
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i("`\n- band karna: `", strConcat10, "`\nYe Termux ka ek background task hai: Termux band hua, ya uski notification se Exit dabaya, to ye bhi band ho jayega.\nIske liye Termux se wake lock maanga gaya hai, taaki screen band hone par bhi ye chalta rahe; ye task band hote hi wo chhod diya jata hai. Jab tak ye chal raha hai battery zyada kharch hogi, isliye kaam ho jaye to ise band kar dena.", sbC3), true);
            if (AbstractC8011tn2.o("started_background")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put(str16, "started_background");
            return jSONObjectR3;
        }
        Gg3.i(objA2);
        C1556Oy2 c1556Oy5 = C1556Oy2.a;
        Context context = this.a;
        StringBuilder sbN = AbstractC0094Ax.n("job\n", str20, "\n", str3, "\n");
        sbN.append(str19);
        L93 l93H = C1556Oy2.h(context, str3, sbN.toString(), false, new C7419rb2(str2, 15));
        if (l93H instanceof C0725Gy2) {
            return g(((C0725Gy2) l93H).b, str19, 0);
        }
        if (!(l93H instanceof C0621Fy2)) {
            throw new C6288nN();
        }
        C0621Fy2 c0621Fy9 = (C0621Fy2) l93H;
        C7787sy2 c7787sy7 = c0621Fy9.b;
        if (AbstractC8319ux2.a() && !c0621Fy9.c) {
            C2276Vw2 c2276Vw5 = C2276Vw2.a;
            C2276Vw2.d(this.a, c7787sy7, new HO0(AbstractC2894ag3.b(str20, "Ubuntu") ? IO0.UBUNTU : IO0.TERMUX, str3, str19), 2, false, null, 96);
        }
        String strK2 = AbstractC7055qD2.k("/data/data/com.termux/files/home", "/.maya/jobs/", c7787sy7.b, ".log");
        C4574gy2 c4574gy5 = c4842hy5.b;
        c4578gz2.R = this;
        c4578gz2.S = str19;
        c4578gz2.T = str20;
        c4578gz2.U = c4842hy5;
        c4578gz2.V = c0621Fy9;
        c4578gz2.W = c7787sy7;
        c4578gz2.X = strK2;
        c4578gz2.Y = c4574gy5;
        c4578gz2.c0 = 1;
        Object objA3 = c1556Oy5.a(c7787sy7, 800L, c4578gz2);
        if (objA3 == xu2) {
            return xu2;
        }
        c5648kz2 = this;
        str5 = strK2;
        c4574gy2 = c4574gy5;
        c7787sy2 = c7787sy7;
        c0621Fy2 = c0621Fy9;
        obj = objA3;
        AbstractC0517Ey2 abstractC0517Ey5 = (AbstractC0517Ey2) obj;
        if (abstractC0517Ey5 != null && !(abstractC0517Ey5 instanceof C9395yy2)) {
            return c5648kz2.g(abstractC0517Ey5, str19, 0);
        }
        int i8 = abstractC0517Ey5 != null ? 1 : c4574gy2 != null ? 16 : 6;
        C1556Oy2 c1556Oy6 = C1556Oy2.a;
        Context context2 = c5648kz2.a;
        String str27 = c7787sy2.b;
        c4578gz2.R = c5648kz2;
        c4578gz2.S = str19;
        c4578gz2.T = str20;
        c4578gz2.U = c4842hy5;
        c4578gz2.V = c0621Fy2;
        c4578gz2.W = c7787sy2;
        c4578gz2.X = str5;
        c4578gz2.Y = c4574gy2;
        c4578gz2.Z = abstractC0517Ey5;
        String str28 = str19;
        c4578gz2.c0 = 2;
        abstractC0517Ey2 = abstractC0517Ey5;
        C0621Fy2 c0621Fy10 = c0621Fy2;
        C7787sy2 c7787sy8 = c7787sy2;
        i = 3;
        String str29 = str20;
        C4842hy2 c4842hy9 = c4842hy5;
        str6 = "\n";
        xu = xu2;
        objQ = c1556Oy6.q(context2, str27, i8, c4574gy2, false, str5, c4578gz2);
        if (objQ == xu) {
            return xu;
        }
        c5648kz3 = c5648kz2;
        c7787sy3 = c7787sy8;
        str7 = str28;
        c0621Fy3 = c0621Fy10;
        str8 = str29;
        c4842hy3 = c4842hy9;
        c7523rz2 = (C7523rz2) objQ;
        if (abstractC0517Ey2 == null) {
            c1556Oy2 = C1556Oy2.a;
            c4578gz2.R = c5648kz3;
            c4578gz2.S = str7;
            c4578gz2.T = str8;
            c4578gz2.U = c4842hy3;
            c4578gz2.V = c0621Fy3;
            c4578gz2.W = c7787sy3;
            c4578gz2.X = str5;
            c4578gz2.Y = c4574gy2;
            c4578gz2.Z = c7523rz2;
            c4578gz2.c0 = i;
            if (c7787sy3.e.h0()) {
                objA = c1556Oy2.a(c7787sy3, 0L, c4578gz2);
            } else {
                objA = null;
            }
            if (objA == xu) {
                return xu;
            }
            c7787sy4 = c7787sy3;
            String str210 = str5;
            objA2 = objA;
            str9 = str210;
            abstractC0517Ey2 = (AbstractC0517Ey2) objA2;
        } else {
            str6 = str6;
            str9 = str5;
            c7787sy4 = c7787sy3;
        }
        if (abstractC0517Ey2 == null) {
            C1556Oy2 c1556Oy7 = C1556Oy2.a;
            c4578gz2.R = c5648kz3;
            c4578gz2.S = str7;
            c4578gz2.T = str8;
            c4578gz2.U = c4842hy3;
            c4578gz2.V = c0621Fy3;
            c4578gz2.W = c7787sy4;
            c4578gz2.X = str9;
            c4578gz2.Y = c4574gy2;
            c4578gz2.Z = c7523rz2;
            c4578gz2.c0 = 4;
            objA2 = c1556Oy7.a(c7787sy4, 800L, c4578gz2);
            if (objA2 == xu) {
                return xu;
            }
            c7523rz3 = c7523rz2;
            c0621Fy4 = c0621Fy3;
            c4842hy4 = c4842hy3;
            c5648kz4 = c5648kz3;
            str10 = str8;
            str11 = str7;
            abstractC0517Ey2 = (AbstractC0517Ey2) objA2;
            c4842hy3 = c4842hy4;
            str7 = str11;
            c0621Fy3 = c0621Fy4;
            str8 = str10;
            c7523rz2 = c7523rz3;
            c5648kz3 = c5648kz4;
        }
        abstractC0517Ey3 = abstractC0517Ey2;
        if (abstractC0517Ey3 == null) {
        }
        if (abstractC0517Ey3 instanceof C9395yy2) {
            c9395yy2 = (C9395yy2) abstractC0517Ey3;
        } else {
            c9395yy2 = null;
        }
        if (c9395yy2 != null) {
            num = new Integer(c9395yy2.c);
        } else {
            num = null;
        }
        c6988pz2 = C6988pz2.a;
        if (c7523rz2 == null) {
            if (num != null) {
                int iIntValue6 = num.intValue();
                if (c7523rz2 != null) {
                    enumC7256qz2 = EnumC7256qz2.O;
                } else {
                    enumC7256qz2 = EnumC7256qz2.O;
                }
                c6720oz2 = new C6720oz2(iIntValue6, enumC7256qz2);
            } else {
                c6720oz2 = c6988pz2;
            }
        } else if (num != null) {
            int iIntValue7 = num.intValue();
            if (c7523rz2 != null) {
                enumC7256qz2 = EnumC7256qz2.O;
            } else {
                enumC7256qz2 = EnumC7256qz2.O;
            }
            c6720oz2 = new C6720oz2(iIntValue7, enumC7256qz2);
        } else {
            c6720oz2 = c6988pz2;
        }
        File file4 = AbstractC3806e6.a;
        int i9 = c4842hy3.a;
        String simpleName4 = c6720oz2.getClass().getSimpleName();
        if (c7523rz2 != null) {
            strQ = AbstractC6552oM.Q(c7523rz2.a(), ",", null, null, null, 62);
        } else {
            strQ = null;
        }
        if (strQ == null) {
            strQ = "";
        }
        if (strQ.length() == 0) {
            strQ = "-";
        }
        if (c4574gy2 != null) {
            num2 = new Integer(c4574gy2.a);
        } else {
            num2 = "-";
        }
        if (c7523rz2 != null) {
            obj2 = "-";
        } else {
            obj2 = "-";
        }
        Object objValueOf4 = c7523rz2 != null ? Boolean.valueOf(c7523rz2.f) : "-";
        str12 = str9;
        boolean z8 = c0621Fy3.c;
        c7787sy4.getClass();
        str13 = str6;
        c9395yy3 = c9395yy2;
        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - c7787sy4.d;
        c4574gy3 = c4574gy2;
        String strP3 = AbstractC5868ln2.p0(60, str7);
        c0621Fy5 = c0621Fy3;
        str14 = str8;
        StringBuilder sb8 = new StringBuilder("TERMUX job why=");
        sb8.append(AbstractC9355yo2.t(i9));
        sb8.append(" state=");
        sb8.append(simpleName4);
        sb8.append(" pids=");
        sb8.append((Object) strQ);
        sb8.append(" port=");
        sb8.append(num2);
        sb8.append("/");
        sb8.append(obj2);
        sb8.append(" scan=");
        sb8.append(objValueOf4);
        sb8.append(" attached=");
        sb8.append(z8);
        sb8.append(" ms=");
        sb8.append(jElapsedRealtime4);
        AbstractC0094Ax.z(sb8, ": ", strP3);
        if (c7523rz2 != null) {
            str15 = c7523rz2.g;
        } else {
            str15 = null;
        }
        if (str15 == null) {
            str15 = "";
        }
        if (c9395yy3 != null) {
            LQ1 lq4 = AbstractC5644ky2.a;
            strD = AbstractC5644ky2.d(c9395yy3.a + str13 + c9395yy3.b);
        } else {
            strD = null;
        }
        if (strD == null) {
            strD = r14;
        }
        List listI4 = AbstractC6820pM.i(str15, strD);
        arrayList = new ArrayList(AbstractC7088qM.r(listI4, 10));
        it = listI4.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5644ky2.d((String) it.next()));
        }
        arrayList2 = new ArrayList();
        while (r1.hasNext()) {
            if (!AbstractC8011tn2.o((String) obj3)) {
                arrayList2.add(obj3);
            }
        }
        strQ2 = AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62);
        if (!AbstractC8011tn2.o(strQ2)) {
            d = strQ2;
            e = str7;
        }
        if (AbstractC8011tn2.o(strQ2)) {
            strB = r14;
        } else {
            strB = AbstractC5644ky2.b(900, strQ2);
        }
        C2276Vw2 c2276Vw6 = C2276Vw2.a;
        z = c6720oz2 instanceof C6720oz2;
        C2276Vw2.h(c7787sy4.b, !z, false);
        if (z) {
            sh3T = C2276Vw2.t(c7787sy4);
            if (sh3T instanceof C5761lP0) {
                jSONObjectR4 = AbstractC0094Ax.r("success", "message", E93.b(str7, str14, strB, ((C6720oz2) c6720oz2).a, ((C5761lP0) sh3T).a), true);
                if (!AbstractC8011tn2.o("user_stopped")) {
                    jSONObjectR4.put("_reason", "user_stopped");
                }
                return jSONObjectR4;
            }
        }
        z2 = c6720oz2 instanceof C6452nz2;
        enumC7256qz3 = EnumC7256qz2.Q;
        enumC7256qz4 = EnumC7256qz2.P;
        if (z2) {
            if (z) {
                if (c6720oz2.equals(c6988pz2)) {
                    throw new C6288nN();
                }
                if (c7523rz2 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    strF = AbstractC6079mb1.f("'", str7, "' ", str14, " ko de di, par na iska koi process dikha, na Termux ne iske khatam hone ki khabar di. To mujhe nahi pata ye chali ya nahi — 'chal gaya' mat bolo. termux_status chala ke dekho, phir dobara koshish karo.");
                } else {
                    strF = AbstractC6079mb1.f("'", str7, "' ", str14, " ko de di, par uske baad Termux ne mere check ka jawab nahi diya. Mujhe nahi pata ye chali ya nahi — 'chal gaya' mat bolo. User se kaho Termux khol ke dekhe, ya termux_status chalao.");
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", strF, false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "error");
                return jSONObjectR;
            }
            c6720oz3 = (C6720oz2) c6720oz2;
            if (c6720oz3.a == 0) {
                if (AbstractC8011tn2.o(strB)) {
                    strConcat = " Kuch print nahi hua; exit code hi ekmatra clue hai.";
                } else {
                    strConcat = "\n\n".concat(strB);
                }
                StringBuilder sbI4 = AbstractC6079mb1.i(str14, " me ye shuru hote hi band ho gayi — exit code ");
                sbI4.append(c6720oz3.a);
                sbI4.append(". Background me kuch nahi chal raha.");
                sbI4.append(strConcat);
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(sbI4.toString(), "\n\nAB KYA KARNA HAI: upar ka output padh kar wajah samjho aur command theek karo (galat path, missing package, permission, typo). Nayi command chalane se PEHLE user ko ek chhote vaakya me batao ki kya gadbad thi aur ab kya chala rahi ho, phir usi jawab me use chalao. Wahi command bina badle dobara mat chalao. Do-teen koshish me bhi na bane to ruk kar user ko batao kahan atki ho."), false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "error");
                return jSONObjectR2;
            }
            if (c4574gy3 == null) {
                strG = r14;
            } else {
                i2 = c4574gy3.a;
                enumC7256qz5 = c6720oz3.b;
                if (enumC7256qz5 == enumC7256qz4) {
                    strG = AbstractC1329Mu.g(" Port ", i2, " phir bhi khula hai — yaani wahan koi aur sun raha hai, ya isne apna daemon peeche chhoda hai.");
                } else if (enumC7256qz5 == enumC7256qz3) {
                    strG = AbstractC1329Mu.g(" Port ", i2, " pe koi nahi sun raha.");
                } else {
                    strG = r14;
                }
            }
            if (AbstractC8011tn2.o(strB)) {
                strConcat2 = " Kuch print nahi hua.";
            } else {
                strConcat2 = "\n\n".concat(strB);
            }
            return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str14, " me ye command chal ke khatam ho gayi (exit 0) — background me iska kuch chalta nahi raha.", strG, strConcat2), true);
        }
        C6452nz2 c6452nz5 = (C6452nz2) c6720oz2;
        z4 = c0621Fy5.c;
        List list4 = c6452nz5.a;
        strConcat3 = "PID ".concat(AbstractC6552oM.Q(list4, ", ", null, null, null, 62));
        EnumC7256qz2 enumC7256qz9 = c6452nz5.b;
        if (c4574gy3 == null) {
            str16 = "_reason";
            if (c4574gy3 == null) {
                if (c4574gy3 == null) {
                    strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                } else {
                    strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                }
            } else if (c4574gy3 == null) {
                strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
            } else {
                strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
            }
        } else {
            str16 = "_reason";
            if (c4574gy3 == null) {
                if (c4574gy3 == null) {
                    strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                } else {
                    strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
                }
            } else if (c4574gy3 == null) {
                strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
            } else {
                strK = AbstractC7055qD2.k(str14, " me background me process chal raha hai (", strConcat3, ") — itna maine dekha. Ye kis port pe sunta hai (agar sunta hai) ye command se pata nahi chala, isliye 'ready hai' ye maine check NAHI kiya; neeche ke output se dekho.");
            }
        }
        Integer num6 = c6452nz5.c;
        if (num6 != null) {
        }
        if (strG2 == null) {
            str17 = r14;
        } else {
            str17 = strG2;
        }
        if (z4) {
            str18 = "\n(Ye pehle se chal raha tha — maine ise dobara shuru nahi kiya.)";
        } else {
            str18 = r14;
        }
        if (AbstractC8011tn2.o(strB)) {
            strConcat4 = "Ab tak kuch print nahi hua (ya command apna output khud kisi file me bhej rahi hai).";
        } else {
            strConcat4 = "Ab tak ka output:\n".concat(strB);
        }
        String strG6 = AbstractC1329Mu.g("kill -0 ", ((Number) AbstractC6552oM.I(list4)).intValue(), " 2>/dev/null && echo zinda || echo band");
        String strConcat11 = "tail -n 40 ".concat(str12);
        String strConcat12 = "kill ".concat(AbstractC6552oM.Q(list4, " ", null, null, null, 62));
        StringBuilder sbC4 = AbstractC2868ab2.c(strK, str17, str18, "\nYe command khud khatam nahi hoti, isliye main iske khatam hone ka intezaar nahi kar rahi.\n\n", strConcat4);
        AbstractC0707Gu0.p(sbC4, "\n\nAage ke liye — ye lines termux_run me jaisi hain waisi chalao:\n- zinda hai ya nahi: `", strG6, "`\n- poora output: `", strConcat11);
        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i("`\n- band karna: `", strConcat12, "`\nYe Termux ka ek background task hai: Termux band hua, ya uski notification se Exit dabaya, to ye bhi band ho jayega.\nIske liye Termux se wake lock maanga gaya hai, taaki screen band hone par bhi ye chalta rahe; ye task band hote hi wo chhod diya jata hai. Jab tak ye chal raha hai battery zyada kharch hogi, isliye kaam ho jaye to ise band kar dena.", sbC4), true);
        if (AbstractC8011tn2.o("started_background")) {
            return jSONObjectR3;
        }
        jSONObjectR3.put(str16, "started_background");
        return jSONObjectR3;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0454 A[LOOP:0: B:67:0x01bc->B:128:0x0454, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:79:0x0204  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x020f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0228  */
    /* JADX WARN: Code duplicated, block: B:86:0x022d  */
    /* JADX WARN: Code duplicated, block: B:89:0x025d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x025e A[EDGE_INSN: B:90:0x025e->B:91:0x0269 BREAK  A[LOOP:0: B:67:0x01bc->B:128:0x0454]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x025e -> B:91:0x0269). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object r(int r31, defpackage.InterfaceC4174fU r32, java.lang.String r33) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5648kz2.r(int, fU, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object s(InterfaceC4174fU interfaceC4174fU) {
        C5112iz2 c5112iz2;
        Object nu1;
        C5648kz2 c5648kz2;
        Object objPrevious;
        Context context = this.a;
        if (interfaceC4174fU instanceof C5112iz2) {
            c5112iz2 = (C5112iz2) interfaceC4174fU;
            int i = c5112iz2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5112iz2.U = i - Integer.MIN_VALUE;
            } else {
                c5112iz2 = new C5112iz2(this, interfaceC4174fU);
            }
        } else {
            c5112iz2 = new C5112iz2(this, interfaceC4174fU);
        }
        C5112iz2 c5112iz3 = c5112iz2;
        Object objP = c5112iz3.S;
        XU xu = XU.O;
        int i2 = c5112iz3.U;
        if (i2 == 0) {
            Gg3.i(objP);
            try {
                context.getPackageManager().getPackageInfo("com.termux", 0);
                nu1 = Boolean.TRUE;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (!((Boolean) nu1).booleanValue()) {
                return AbstractC0094Ax.r("success", "message", "Termux is phone pe install hi nahi hai. Main khud la sakti hoon: termux_get_app chalao — owner ke Turmux-setup release se Termux.apk (~114 MB) download karke installer kholta hai, user ko sirf Install dabana hai (pehle size bata dena). Play Store wala mat lena — wo purana hai aur chalega nahi.", false);
            }
            if (context.checkSelfPermission("com.termux.permission.RUN_COMMAND") != 0) {
                return AbstractC0094Ax.r("success", "message", "Termux to hai, par mujhe usme command chalane ki permission nahi mili. Ye ek runtime permission hai — Android Settings → Apps → Maya → Permissions me 'Run commands in Termux' allow karna padega.", false);
            }
            C1556Oy2 c1556Oy2 = C1556Oy2.a;
            c5112iz3.R = this;
            c5112iz3.U = 1;
            objP = c1556Oy2.p(this.a, "/data/data/com.termux/files/home", 30, "echo \"termux-ok\"\nfor t in python node npm git rg hermes openclaw proot-distro tmux; do\n  p=$(command -v $t 2>/dev/null) && echo \"have $t\" || echo \"no $t\"\ndone\n[ -d $PREFIX/var/lib/proot-distro/installed-rootfs/ubuntu ] && echo \"have ubuntu\" || echo \"no ubuntu\"\ndf -h $HOME 2>/dev/null | tail -1", C2248Vp2.o0, new C7419rb2("echo \"termux-ok\"\nfor t in python node npm git rg hermes openclaw proot-distro tmux; do\n  p=$(command -v $t 2>/dev/null) && echo \"have $t\" || echo \"no $t\"\ndone\n[ -d $PREFIX/var/lib/proot-distro/installed-rootfs/ubuntu ] && echo \"have ubuntu\" || echo \"no ubuntu\"\ndf -h $HOME 2>/dev/null | tail -1", 14), c5112iz3);
            if (objP == xu) {
                return xu;
            }
            c5648kz2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5648kz2 = c5112iz3.R;
            Gg3.i(objP);
        }
        AbstractC0517Ey2 abstractC0517Ey2 = (AbstractC0517Ey2) objP;
        if (!(abstractC0517Ey2 instanceof C9395yy2)) {
            return c5648kz2.g(abstractC0517Ey2, "status check", 30);
        }
        LQ1 lq1 = AbstractC5644ky2.a;
        String strD = AbstractC5644ky2.d(((C9395yy2) abstractC0517Ey2).a);
        List listS = AbstractC5868ln2.S(strD);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listS) {
            if (AbstractC8011tn2.u((String) obj2, "have ", false)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(AbstractC5868ln2.X("have ", (String) it.next()));
        }
        List listS2 = AbstractC5868ln2.S(strD);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listS2) {
            if (AbstractC8011tn2.u((String) obj3, "no ", false)) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(AbstractC5868ln2.X("no ", (String) it2.next()));
        }
        List listS3 = AbstractC5868ln2.S(strD);
        ListIterator listIterator = listS3.listIterator(listS3.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!AbstractC5868ln2.x((String) objPrevious, "%", false));
        String str = (String) objPrevious;
        if (str == null) {
            str = "";
        }
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Termux chalu hai aur main usme command chala sakti hoon.\nMila: ", arrayList2.isEmpty() ? "kuch khaas nahi" : AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62), "\nNahi hai: ", arrayList4.isEmpty() ? "kuch nahi" : AbstractC6552oM.Q(arrayList4, ", ", null, null, null, 62), AbstractC8011tn2.o(str) ^ true ? "\nJagah: ".concat(str) : ""), true);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0159  */
    /* JADX WARN: Code duplicated, block: B:38:0x015b  */
    /* JADX WARN: Code duplicated, block: B:40:0x015e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0160  */
    /* JADX WARN: Code duplicated, block: B:44:0x01ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:50:0x01d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:58:0x020b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0219  */
    /* JADX WARN: Code duplicated, block: B:65:0x0240  */
    /* JADX WARN: Code duplicated, block: B:67:0x0246  */
    /* JADX WARN: Code duplicated, block: B:69:0x024e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0250  */
    /* JADX WARN: Code duplicated, block: B:71:0x0253  */
    /* JADX WARN: Code duplicated, block: B:73:0x0256  */
    /* JADX WARN: Code duplicated, block: B:75:0x026c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0284  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x01d3, please report this as an issue */
    public final Object u(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5380jz2 c5380jz2;
        String strF;
        boolean zOptBoolean;
        String strB;
        String str;
        String string;
        int i;
        String str2;
        String str3;
        String str4;
        F42 f42;
        C5648kz2 c5648kz2;
        Object objC;
        String str5;
        String str6;
        String str7;
        C5648kz2 c5648kz3;
        int i2;
        String strH;
        int i3;
        C5648kz2 c5648kz4;
        String str8;
        boolean z;
        Serializable serializableP;
        boolean z2;
        F42 f43;
        String str9;
        C5648kz2 c5648kz5;
        String str10;
        AbstractC0517Ey2 abstractC0517Ey2;
        C7787sy2 c7787sy2;
        C9395yy2 c9395yy2;
        JSONObject jSONObjectT;
        String string2;
        String str11;
        String str12;
        String strE;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C5380jz2) {
            c5380jz2 = (C5380jz2) interfaceC4174fU;
            int i4 = c5380jz2.b0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c5380jz2.b0 = i4 - Integer.MIN_VALUE;
            } else {
                c5380jz2 = new C5380jz2(this, interfaceC4174fU);
            }
        } else {
            c5380jz2 = new C5380jz2(this, interfaceC4174fU);
        }
        C5380jz2 c5380jz3 = c5380jz2;
        Object obj = c5380jz3.Z;
        XU xu = XU.O;
        int i5 = c5380jz3.b0;
        if (i5 != 0) {
            if (i5 == 1) {
                boolean z3 = c5380jz3.X;
                string = c5380jz3.W;
                String str13 = c5380jz3.V;
                String str14 = (String) c5380jz3.U;
                String str15 = c5380jz3.T;
                strF = c5380jz3.S;
                C5648kz2 c5648kz6 = c5380jz3.R;
                Gg3.i(obj);
                str = "message";
                zOptBoolean = z3;
                i = 1;
                str5 = str15;
                str6 = str14;
                str7 = str13;
                c5648kz3 = c5648kz6;
                objC = obj;
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = c5380jz3.Y;
                z2 = c5380jz3.X;
                f43 = (F42) c5380jz3.U;
                str9 = c5380jz3.T;
                str10 = c5380jz3.S;
                c5648kz5 = c5380jz3.R;
                Gg3.i(obj);
                z = true;
                str = "message";
            }
            C5911ly1 c5911ly1 = (C5911ly1) obj;
            abstractC0517Ey2 = (AbstractC0517Ey2) c5911ly1.O;
            c7787sy2 = (C7787sy2) c5911ly1.P;
            if (!(abstractC0517Ey2 instanceof C9395yy2)) {
                return c5648kz5.g(abstractC0517Ey2, "file likhna", 30);
            }
            c9395yy2 = (C9395yy2) abstractC0517Ey2;
            c5648kz5.getClass();
            jSONObjectT = t("file likhna", "Termux", c9395yy2, c7787sy2);
            if (jSONObjectT != null) {
                return jSONObjectT;
            }
            LQ1 lq1 = AbstractC5644ky2.a;
            string2 = AbstractC5868ln2.s0(AbstractC5644ky2.d(c9395yy2.a)).toString();
            if (!AbstractC8011tn2.u(string2, "MAYA_FILE_EXISTS", false)) {
                str11 = str;
                if (!c9395yy2.a()) {
                    return AbstractC0094Ax.r("success", str11, "File likhi nahi ja saki: ".concat(AbstractC5868ln2.p0(300, AbstractC5644ky2.d(c9395yy2.b))), false);
                }
                if (z2) {
                    str12 = " Executable bhi kar di.";
                } else {
                    str12 = "";
                }
                strE = i3 != 0 ? " Purana content chala gaya." : "";
                StringBuilder sbC = AbstractC2868ab2.c(str10, " likh di — ", string2, " line.", str12);
                sbC.append(strE);
                return AbstractC0094Ax.r("success", str11, sbC.toString(), z);
            }
            if (f43 != F42.Q) {
                K42.o(K42.a, str9, str10, false, 12);
            }
            String string3 = AbstractC5868ln2.s0(AbstractC5868ln2.X("MAYA_FILE_EXISTS", string2)).toString();
            strE = string3.length() > 0 ? AbstractC6079mb1.e(" (", string3, " line ki file hai)") : "";
            K42 k42 = K42.a;
            if (f43 == F42.P) {
                f43 = F42.R;
            }
            String strL = K42.l(f43);
            StringBuilder sbN = AbstractC0094Ax.n("CONFIRM_REQUIRED — '", str10, "' pehle se maujood hai", strE, ". Likhne se uska poora purana content mit jayega aur wapas nahi aayega. User ko file ka poora path aur yahi baat bata ke poochho. Haan bole tabhi `termux_write_file` ko wahi path aur confirmed=true ke saath dobara bhejo.");
            sbN.append(strL);
            jSONObjectR = AbstractC0094Ax.r("success", str, sbN.toString(), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        String strI = AbstractC7896tN0.i(obj, jSONObject, "path");
        if (strI.length() == 0) {
            return AbstractC0094Ax.r("success", "message", "File ka path batao.", false);
        }
        strF = G93.f(strI);
        String strOptString = jSONObject.optString("content");
        zOptBoolean = jSONObject.optBoolean("executable", false);
        strB = AbstractC7252qy2.b(strF);
        String strConcat = "termux_write:".concat(strF);
        String strD = AbstractC6079mb1.d(System.currentTimeMillis(), "MAYA_EOF_");
        StringBuilder sb = new StringBuilder();
        sb.append("mkdir -p \"$(dirname " + strB + ")\" && ");
        str = "message";
        sb.append(AbstractC1329Mu.j(new StringBuilder("cat > "), strB, " << '", strD, "'\n"));
        sb.append(strOptString);
        if (!AbstractC8011tn2.l(strOptString, "\n", false)) {
            sb.append("\n");
        }
        sb.append(strD + "\n");
        if (zOptBoolean) {
            AbstractC2951au1.i("chmod +x ", strB, "\n", sb);
        }
        sb.append("wc -l < " + strB);
        string = sb.toString();
        if (jSONObject.optBoolean("confirmed", false)) {
            K42 k43 = K42.a;
            c5380jz3.R = this;
            c5380jz3.S = strF;
            c5380jz3.T = strOptString;
            c5380jz3.U = strB;
            c5380jz3.V = strConcat;
            c5380jz3.W = string;
            c5380jz3.X = zOptBoolean;
            i = 1;
            c5380jz3.b0 = 1;
            objC = K42.a.c(strConcat, strF, "termux_write_file", 1500L, (24 & 16) != 0, c5380jz3);
            if (objC == xu) {
                return xu;
            }
            str5 = strOptString;
            str6 = strB;
            str7 = strConcat;
            c5648kz3 = this;
        } else {
            i = 1;
            str2 = strF;
            str3 = strConcat;
            str4 = strOptString;
            f42 = null;
            c5648kz2 = this;
        }
        if (f42 == F42.O) {
            i2 = i;
        } else {
            i2 = 0;
        }
        if (i2 != 0) {
            strH = string;
        } else {
            strH = NK.h(AbstractC0094Ax.n("if [ -e ", strB, " ]; then echo MAYA_FILE_EXISTS; wc -l < ", strB, "; else\n"), string, "\nfi");
        }
        String strH2 = AbstractC1329Mu.h("cat > ", str2);
        C1003Jq0 c1003Jq0 = new C1003Jq0(str2, str4, false);
        c5380jz3.R = c5648kz2;
        c5380jz3.S = str2;
        c5380jz3.T = str3;
        c5380jz3.U = f42;
        c5380jz3.V = null;
        c5380jz3.W = null;
        c5380jz3.X = zOptBoolean;
        c5380jz3.Y = i2;
        c5380jz3.b0 = 2;
        String str16 = strH;
        i3 = i2;
        c5648kz4 = c5648kz2;
        str8 = str2;
        z = true;
        serializableP = p(c5648kz2, str16, strH2, 4, 30, null, c1003Jq0, c5380jz3, 16);
        if (serializableP == xu) {
            return xu;
        }
        z2 = zOptBoolean;
        obj = serializableP;
        f43 = f42;
        str9 = str3;
        c5648kz5 = c5648kz4;
        str10 = str8;
        C5911ly1 c5911ly2 = (C5911ly1) obj;
        abstractC0517Ey2 = (AbstractC0517Ey2) c5911ly2.O;
        c7787sy2 = (C7787sy2) c5911ly2.P;
        if (!(abstractC0517Ey2 instanceof C9395yy2)) {
            return c5648kz5.g(abstractC0517Ey2, "file likhna", 30);
        }
        c9395yy2 = (C9395yy2) abstractC0517Ey2;
        c5648kz5.getClass();
        jSONObjectT = t("file likhna", "Termux", c9395yy2, c7787sy2);
        if (jSONObjectT != null) {
            return jSONObjectT;
        }
        LQ1 lq2 = AbstractC5644ky2.a;
        string2 = AbstractC5868ln2.s0(AbstractC5644ky2.d(c9395yy2.a)).toString();
        if (!AbstractC8011tn2.u(string2, "MAYA_FILE_EXISTS", false)) {
            str11 = str;
            if (!c9395yy2.a()) {
                return AbstractC0094Ax.r("success", str11, "File likhi nahi ja saki: ".concat(AbstractC5868ln2.p0(300, AbstractC5644ky2.d(c9395yy2.b))), false);
            }
            if (z2) {
                str12 = " Executable bhi kar di.";
            } else {
                str12 = "";
            }
            if (i3 != 0) {
            }
            StringBuilder sbC2 = AbstractC2868ab2.c(str10, " likh di — ", string2, " line.", str12);
            sbC2.append(strE);
            return AbstractC0094Ax.r("success", str11, sbC2.toString(), z);
        }
        if (f43 != F42.Q) {
            K42.o(K42.a, str9, str10, false, 12);
        }
        String string4 = AbstractC5868ln2.s0(AbstractC5868ln2.X("MAYA_FILE_EXISTS", string2)).toString();
        if (string4.length() > 0) {
        }
        K42 k44 = K42.a;
        if (f43 == F42.P) {
            f43 = F42.R;
        }
        String strL2 = K42.l(f43);
        StringBuilder sbN2 = AbstractC0094Ax.n("CONFIRM_REQUIRED — '", str10, "' pehle se maujood hai", strE, ". Likhne se uska poora purana content mit jayega aur wapas nahi aayega. User ko file ka poora path aur yahi baat bata ke poochho. Haan bole tabhi `termux_write_file` ko wahi path aur confirmed=true ke saath dobara bhejo.");
        sbN2.append(strL2);
        jSONObjectR = AbstractC0094Ax.r("success", str, sbN2.toString(), false);
        if (!AbstractC8011tn2.o("needs_input")) {
            jSONObjectR.put("_reason", "needs_input");
        }
        return jSONObjectR;
        f42 = (F42) objC;
        str3 = str7;
        strB = str6;
        c5648kz2 = c5648kz3;
        String str17 = str5;
        str2 = strF;
        str4 = str17;
        if (f42 == F42.O) {
            i2 = i;
        } else {
            i2 = 0;
        }
        if (i2 != 0) {
            strH = string;
        } else {
            strH = NK.h(AbstractC0094Ax.n("if [ -e ", strB, " ]; then echo MAYA_FILE_EXISTS; wc -l < ", strB, "; else\n"), string, "\nfi");
        }
        String strH3 = AbstractC1329Mu.h("cat > ", str2);
        C1003Jq0 c1003Jq1 = new C1003Jq0(str2, str4, false);
        c5380jz3.R = c5648kz2;
        c5380jz3.S = str2;
        c5380jz3.T = str3;
        c5380jz3.U = f42;
        c5380jz3.V = null;
        c5380jz3.W = null;
        c5380jz3.X = zOptBoolean;
        c5380jz3.Y = i2;
        c5380jz3.b0 = 2;
        String str18 = strH;
        i3 = i2;
        c5648kz4 = c5648kz2;
        str8 = str2;
        z = true;
        serializableP = p(c5648kz2, str18, strH3, 4, 30, null, c1003Jq1, c5380jz3, 16);
        if (serializableP == xu) {
            return xu;
        }
        z2 = zOptBoolean;
        obj = serializableP;
        f43 = f42;
        str9 = str3;
        c5648kz5 = c5648kz4;
        str10 = str8;
        C5911ly1 c5911ly3 = (C5911ly1) obj;
        abstractC0517Ey2 = (AbstractC0517Ey2) c5911ly3.O;
        c7787sy2 = (C7787sy2) c5911ly3.P;
        if (!(abstractC0517Ey2 instanceof C9395yy2)) {
            return c5648kz5.g(abstractC0517Ey2, "file likhna", 30);
        }
        c9395yy2 = (C9395yy2) abstractC0517Ey2;
        c5648kz5.getClass();
        jSONObjectT = t("file likhna", "Termux", c9395yy2, c7787sy2);
        if (jSONObjectT != null) {
            return jSONObjectT;
        }
        LQ1 lq3 = AbstractC5644ky2.a;
        string2 = AbstractC5868ln2.s0(AbstractC5644ky2.d(c9395yy2.a)).toString();
        if (!AbstractC8011tn2.u(string2, "MAYA_FILE_EXISTS", false)) {
            str11 = str;
            if (!c9395yy2.a()) {
                return AbstractC0094Ax.r("success", str11, "File likhi nahi ja saki: ".concat(AbstractC5868ln2.p0(300, AbstractC5644ky2.d(c9395yy2.b))), false);
            }
            if (z2) {
                str12 = " Executable bhi kar di.";
            } else {
                str12 = "";
            }
            if (i3 != 0) {
            }
            StringBuilder sbC3 = AbstractC2868ab2.c(str10, " likh di — ", string2, " line.", str12);
            sbC3.append(strE);
            return AbstractC0094Ax.r("success", str11, sbC3.toString(), z);
        }
        if (f43 != F42.Q) {
            K42.o(K42.a, str9, str10, false, 12);
        }
        String string5 = AbstractC5868ln2.s0(AbstractC5868ln2.X("MAYA_FILE_EXISTS", string2)).toString();
        if (string5.length() > 0) {
        }
        K42 k45 = K42.a;
        if (f43 == F42.P) {
            f43 = F42.R;
        }
        String strL3 = K42.l(f43);
        StringBuilder sbN3 = AbstractC0094Ax.n("CONFIRM_REQUIRED — '", str10, "' pehle se maujood hai", strE, ". Likhne se uska poora purana content mit jayega aur wapas nahi aayega. User ko file ka poora path aur yahi baat bata ke poochho. Haan bole tabhi `termux_write_file` ko wahi path aur confirmed=true ke saath dobara bhejo.");
        sbN3.append(strL3);
        jSONObjectR = AbstractC0094Ax.r("success", str, sbN3.toString(), false);
        if (!AbstractC8011tn2.o("needs_input")) {
            jSONObjectR.put("_reason", "needs_input");
        }
        return jSONObjectR;
    }
}
