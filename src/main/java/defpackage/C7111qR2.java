package defpackage;

import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: qR2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7111qR2 implements InterfaceC3035bC2 {
    public final C5503kR2 a;
    public final List b = AbstractC6820pM.i("watch_for", "list_watches", "cancel_watch");

    public C7111qR2(C5503kR2 c5503kR2) {
        this.a = c5503kR2;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1473310006) {
            if (iHashCode != -280329895) {
                if (iHashCode == 208384796 && str.equals("list_watches")) {
                    return f(interfaceC4174fU);
                }
            } else if (str.equals("watch_for")) {
                return d(jSONObject, interfaceC4174fU);
            }
        } else if (str.equals("cancel_watch")) {
            return e(jSONObject.optString("keyword"), interfaceC4174fU);
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("watch_for"), C7854tC2.a("list_watches"), C7854tC2.a("cancel_watch"));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public final Object d(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C6307nR2 c6307nR2;
        String str;
        ?? r1;
        double d;
        String strE;
        if (interfaceC4174fU instanceof C6307nR2) {
            c6307nR2 = (C6307nR2) interfaceC4174fU;
            int i = c6307nR2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6307nR2.U = i - Integer.MIN_VALUE;
            } else {
                c6307nR2 = new C6307nR2(this, interfaceC4174fU);
            }
        } else {
            c6307nR2 = new C6307nR2(this, interfaceC4174fU);
        }
        C6307nR2 c6307nR3 = c6307nR2;
        Object objB = c6307nR3.S;
        XU xu = XU.O;
        int i2 = c6307nR3.U;
        if (i2 == 0) {
            Gg3.i(objB);
            C7057qE0 c7057qE0 = YQ2.P;
            String strOptString = jSONObject.optString("kind");
            c7057qE0.getClass();
            YQ2 yq2U = C7057qE0.u(strOptString);
            if (yq2U == null) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "kind samajh nahi aaya — 'screen_text', 'app_opens', 'notification' ya 'screen_change' bhejo.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            String strJ = AbstractC0094Ax.j("what", jSONObject);
            String strJ2 = AbstractC0094Ax.j("needle", jSONObject);
            if (yq2U != YQ2.SCREEN_CHANGE && AbstractC8011tn2.o(strJ2) && (yq2U != YQ2.NOTIFICATION || !(!AbstractC8011tn2.o(jSONObject.optString("app"))))) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Kya dhoondhna hai wo 'needle' me bhejo (screen ke shabd, app ka naam, ya notification ke shabd).", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            double dG = AbstractC9316yf3.g(jSONObject.optDouble("hours", 12.0d), 0.1d, 48.0d);
            if (AbstractC8011tn2.o(strJ)) {
                str = AbstractC8011tn2.o(strJ2) ? yq2U.O : strJ2;
            } else {
                str = strJ;
            }
            c6307nR3.R = dG;
            c6307nR3.U = 1;
            r1 = 1;
            objB = this.a.b(yq2U, str, strJ2, jSONObject.optString("app"), jSONObject.optString("say"), !jSONObject.optBoolean("repeat", false), (long) (3600000 * dG), c6307nR3);
            if (objB == xu) {
                return xu;
            }
            d = dG;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d = c6307nR3.R;
            Gg3.i(objB);
            r1 = 1;
        }
        ZQ2 zq2 = (ZQ2) objB;
        int iOrdinal = zq2.b.ordinal();
        String str2 = zq2.d;
        if (iOrdinal == 0) {
            strE = AbstractC6079mb1.e("screen pe '", str2, "' dikhte hi");
        } else if (iOrdinal == r1) {
            strE = AbstractC6079mb1.e("'", str2, "' khulte hi");
        } else if (iOrdinal == 2) {
            String str3 = zq2.e;
            strE = AbstractC6079mb1.e("notification aate hi", ((AbstractC8011tn2.o(str3) ? 1 : 0) ^ r1) != 0 ? AbstractC6079mb1.e(" (", str3, ")") : "", ((AbstractC8011tn2.o(str2) ? 1 : 0) ^ r1) != 0 ? AbstractC6079mb1.e(" jisme '", str2, "' ho") : "");
        } else {
            if (iOrdinal != 3) {
                throw new C6288nN();
            }
            strE = "screen badalte hi";
        }
        String str4 = zq2.i ? "Ek baar batane ke baad watch khatam." : "Har baar batati rahungi.";
        String str5 = String.format("%.0f", Arrays.copyOf(new Object[]{new Double(d)}, (int) r1));
        StringBuilder sb = new StringBuilder("Watch laga diya (#");
        sb.append(zq2.a);
        sb.append("): ");
        sb.append(strE);
        sb.append(" main tumhe jaga dungi, tum user ko bata dena. Ab user ko ek line me confirm karo — 'theek hai, ");
        AbstractC0707Gu0.p(sb, zq2.c, " — bata dungi' jaisa — aur normal baat pe wapas aa jao. Baar-baar iska zikr mat karo. ", str4, " ");
        return AbstractC0094Ax.r("success", "message", NK.h(sb, str5, " ghante tak dekhungi."), r1);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C6575oR2 c6575oR2;
        C7111qR2 c7111qR2;
        List list;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        if (interfaceC4174fU instanceof C6575oR2) {
            c6575oR2 = (C6575oR2) interfaceC4174fU;
            int i = c6575oR2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6575oR2.V = i - Integer.MIN_VALUE;
            } else {
                c6575oR2 = new C6575oR2(this, interfaceC4174fU);
            }
        } else {
            c6575oR2 = new C6575oR2(this, interfaceC4174fU);
        }
        Object objC = c6575oR2.T;
        XU xu = XU.O;
        int i2 = c6575oR2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c6575oR2.S;
                c7111qR2 = (C7111qR2) c6575oR2.R;
                Gg3.i(objC);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c6575oR2.R;
                Gg3.i(objC);
            }
            list = (List) objC;
            if (list.isEmpty()) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Koi watch lagi hi nahi thi — hatane ko kuch nahi.", true);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR2.put("_reason", "nothing_to_do");
                }
                return jSONObjectR2;
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.i(((ZQ2) AbstractC6552oM.I(list)).a, "'), ya 'all'.", AbstractC0094Ax.n("'", str, "' se milti koi watch nahi mili. Lagi hui: ", AbstractC6552oM.Q(list, "; ", null, null, C7091qM2.m0, 30), ". Inme se hatani ho to cancel_watch me uska number bhejo (jaise '#")), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR.put("_reason", "not_found");
            }
            return jSONObjectR;
        }
        Gg3.i(objC);
        c6575oR2.R = this;
        c6575oR2.S = str;
        c6575oR2.V = 1;
        objC = this.a.c(str, c6575oR2);
        if (objC == xu) {
            return xu;
        }
        c7111qR2 = this;
        int iIntValue = ((Number) objC).intValue();
        if (iIntValue > 0) {
            return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.e(iIntValue, " watch hata di."), true);
        }
        C5503kR2 c5503kR2 = c7111qR2.a;
        c6575oR2.R = str;
        c6575oR2.S = null;
        c6575oR2.V = 2;
        c5503kR2.getClass();
        objC = AbstractC5030if3.h(AbstractC5651l00.b, new C4165fR2(c5503kR2, null), c6575oR2);
        if (objC == xu) {
            return xu;
        }
        list = (List) objC;
        if (list.isEmpty()) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Koi watch lagi hi nahi thi — hatane ko kuch nahi.", true);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR2.put("_reason", "nothing_to_do");
            }
            return jSONObjectR2;
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.i(((ZQ2) AbstractC6552oM.I(list)).a, "'), ya 'all'.", AbstractC0094Ax.n("'", str, "' se milti koi watch nahi mili. Lagi hui: ", AbstractC6552oM.Q(list, "; ", null, null, C7091qM2.m0, 30), ". Inme se hatani ho to cancel_watch me uska number bhejo (jaise '#")), false);
        if (!AbstractC8011tn2.o("not_found")) {
            jSONObjectR.put("_reason", "not_found");
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C6843pR2 c6843pR2;
        if (interfaceC4174fU instanceof C6843pR2) {
            c6843pR2 = (C6843pR2) interfaceC4174fU;
            int i = c6843pR2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6843pR2.T = i - Integer.MIN_VALUE;
            } else {
                c6843pR2 = new C6843pR2(this, interfaceC4174fU);
            }
        } else {
            c6843pR2 = new C6843pR2(this, interfaceC4174fU);
        }
        Object objH = c6843pR2.R;
        XU xu = XU.O;
        int i2 = c6843pR2.T;
        if (i2 == 0) {
            Gg3.i(objH);
            c6843pR2.T = 1;
            C5503kR2 c5503kR2 = this.a;
            c5503kR2.getClass();
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C4165fR2(c5503kR2, null), c6843pR2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        List list = (List) objH;
        if (!list.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", "Lagi hui watches:\n".concat(AbstractC6552oM.Q(list, "\n", null, null, C7091qM2.n0, 30)), true);
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi koi watch nahi lagi hai.", true);
        if (!AbstractC8011tn2.o("nothing_to_do")) {
            jSONObjectR.put("_reason", "nothing_to_do");
        }
        return jSONObjectR;
    }
}
