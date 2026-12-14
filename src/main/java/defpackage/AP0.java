package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AP0 {
    public static final AP0 a = new AP0();
    public static final C0432Ed1 b;
    public static final C3208br2 c;
    public static final C3208br2 d;
    public static final Set e;

    static {
        Pattern pattern = C0432Ed1.d;
        b = AbstractC2983b13.b("application/json");
        c = new C3208br2(C4643hD0.f0);
        d = new C3208br2(C4643hD0.e0);
        e = Collections.synchronizedSet(new HashSet());
    }

    public static AbstractC7904tP0 b(LT1 lt1, SD0 sd0, C8440vP0 c8440vP0, InterfaceC0139Bi0 interfaceC0139Bi0) {
        AbstractC7904tP0 c7368rP0;
        C4420gO1 c4420gO1B = ((C4273fq1) c.getValue()).b(lt1);
        InterfaceC8062u00 interfaceC8062u00U = sd0 != null ? sd0.U(new V7(c4420gO1B, 1)) : null;
        if (c8440vP0 != null) {
            c8440vP0.a(new C9512zP0(c4420gO1B, 0));
        }
        try {
            try {
                GU1 gu1F = c4420gO1B.f();
                try {
                    Object objK = interfaceC0139Bi0.k(gu1F);
                    AbstractC8254uh3.a(gu1F, null);
                    c7368rP0 = (AbstractC7904tP0) objK;
                    if (c8440vP0 != null) {
                        c8440vP0.b();
                    }
                    if (interfaceC8062u00U != null) {
                        interfaceC8062u00U.a();
                    }
                    return c7368rP0;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(gu1F, th);
                        throw th2;
                    }
                }
            } catch (Exception e2) {
                if (sd0 == null || sd0.c()) {
                    String message = e2.getMessage();
                    if (message == null) {
                        message = e2.getClass().getSimpleName();
                    }
                    c7368rP0 = new C7368rP0("exception: ".concat(message), true, false, false, c8440vP0 != null ? new C2534Yj0(e2.getClass().getSimpleName()) : null, null, 44);
                } else {
                    c7368rP0 = new C7368rP0("cancelled", false, false, false, null, null, 60);
                }
                if (c8440vP0 != null) {
                    c8440vP0.b();
                }
                if (interfaceC8062u00U != null) {
                }
            }
        } catch (Throwable th3) {
            if (c8440vP0 != null) {
                c8440vP0.b();
            }
            if (interfaceC8062u00U != null) {
                interfaceC8062u00U.a();
            }
            throw th3;
        }
    }

    public static AbstractC7904tP0 c(String str, String str2, boolean z, boolean z2, boolean z3) {
        if (AbstractC8011tn2.o(str2)) {
            return new C7368rP0(AbstractC3708dj.j(str, ": empty content"), true, false, false, null, null, 60);
        }
        if (z2 || z3) {
            return new C7101qP0(str2, 0, z || !z2);
        }
        return new C7368rP0(AbstractC3708dj.j(str, ": stream cut mid-answer"), true, false, false, null, null, 60);
    }

    public static AbstractC7904tP0 d(int i, String str, String str2, String str3) {
        C7636sP0 c7636sP0;
        List list = AbstractC4248fk0.b;
        AbstractC4248fk0 abstractC4248fk0E = AbstractC7148qa3.e(i, str3);
        if (abstractC4248fk0E == null) {
            abstractC4248fk0E = new C2638Zj0(i, "");
        }
        AbstractC4248fk0 abstractC4248fk0 = abstractC4248fk0E;
        String strE = e(str3);
        if (abstractC4248fk0 instanceof C2430Xj0) {
            return new C7368rP0(AbstractC1258Mc0.i(str, i, " unavailable (", ((C2430Xj0) abstractC4248fk0).g ? ", not on this key's tier" : "", ")"), false, true, false, abstractC4248fk0, null, 40);
        }
        if (abstractC4248fk0 instanceof C2118Uj0) {
            return new C7636sP0(new RN1((Long) null, true, 4), NK.g(str, " 429 (day): ", AbstractC5868ln2.p0(160, strE)), abstractC4248fk0, null, null, 24);
        }
        if (abstractC4248fk0 instanceof C2326Wj0) {
            Long l = ((C2326Wj0) abstractC4248fk0).f;
            if (l == null) {
                l = SN1.a(str2, str3).a;
            }
            c7636sP0 = new C7636sP0(new RN1(l, false, 6), NK.g(str, " 429: ", AbstractC5868ln2.p0(160, strE)), abstractC4248fk0, null, null, 24);
        } else if (abstractC4248fk0 instanceof C3713dk0) {
            Long l2 = ((C3713dk0) abstractC4248fk0).f;
            if (l2 == null) {
                l2 = SN1.a(str2, str3).a;
            }
            c7636sP0 = new C7636sP0(new RN1(l2, false, 6), NK.g(str, " 429 (tokens): ", AbstractC5868ln2.p0(160, strE)), abstractC4248fk0, null, null, 24);
        } else {
            if (!(abstractC4248fk0 instanceof C3980ek0)) {
                if (abstractC4248fk0 instanceof C2222Vj0) {
                    return new C7368rP0(AbstractC1258Mc0.i(str, i, " HTTP ", ": ", AbstractC5868ln2.p0(120, strE)), false, false, true, abstractC4248fk0, null, 36);
                }
                return abstractC4248fk0 instanceof C2910ak0 ? true : abstractC4248fk0 instanceof C3445ck0 ? true : abstractC4248fk0 instanceof C2534Yj0 ? new C7368rP0(AbstractC6494o8.k(str, i, " HTTP "), true, false, false, abstractC4248fk0, null, 44) : new C7368rP0(AbstractC1258Mc0.i(str, i, " HTTP ", ": ", AbstractC5868ln2.p0(160, strE)), false, false, false, abstractC4248fk0, null, 44);
            }
            c7636sP0 = new C7636sP0(SN1.a(str2, str3), NK.g(str, " 429: ", AbstractC5868ln2.p0(160, strE)), abstractC4248fk0, null, null, 24);
        }
        return c7636sP0;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    public static String e(String str) {
        Object nu1;
        Object obj;
        String strOptString;
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
            if (jSONObjectOptJSONObject != null) {
                String strOptString2 = jSONObjectOptJSONObject.optString("message");
                strOptString = strOptString2;
                if (strOptString2 == null) {
                    strOptString = jSONObject.optString("message");
                }
                obj = str;
                if (!(nu1 instanceof NU1)) {
                    obj = nu1;
                }
                return ((String) obj).replace('\n', ' ');
            }
            strOptString = jSONObject.optString("message");
            boolean zO = AbstractC8011tn2.o(strOptString);
            nu1 = strOptString;
            if (zO) {
                nu1 = str;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        obj = str;
        if (!(nu1 instanceof NU1)) {
            obj = nu1;
        }
        return ((String) obj).replace('\n', ' ');
    }

    public static boolean f(InterfaceC2469Xt interfaceC2469Xt, SD0 sd0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0555Fi0 interfaceC0555Fi0) {
        String strR;
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        while (true) {
            String string = "";
            while (true) {
                if (sd0 != null && !sd0.c()) {
                    return false;
                }
                try {
                    strR = interfaceC2469Xt.R();
                } catch (Exception unused) {
                    strR = null;
                    z = false;
                }
                if (strR == null) {
                    if (sb.length() > 0) {
                        interfaceC0555Fi0.j(string, sb.toString());
                    }
                    return z;
                }
                if (strR.length() == 0) {
                    break;
                }
                if (AbstractC8011tn2.u(strR, "event:", false)) {
                    string = AbstractC5868ln2.s0(strR.substring(6)).toString();
                } else if (AbstractC8011tn2.u(strR, "data:", false)) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(AbstractC5868ln2.w0(strR.substring(5)).toString());
                } else if (AbstractC8011tn2.u(strR, ":", false) && interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k(strR);
                }
            }
            if (sb.length() > 0) {
                interfaceC0555Fi0.j(string, sb.toString());
            }
            sb.setLength(0);
        }
    }

    public final AbstractC7904tP0 a(String str, InterfaceC2469Xt interfaceC2469Xt, C1799Rh1 c1799Rh1, SD0 sd0, C8440vP0 c8440vP0) {
        int i;
        StringBuilder sb = new StringBuilder();
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        c5766lQ1.O = "";
        C5766lQ1 c5766lQ2 = new C5766lQ1();
        C5230jQ1 c5230jQ1 = new C5230jQ1();
        C5766lQ1 c5766lQ3 = new C5766lQ1();
        c5766lQ3.O = "";
        C5766lQ1 c5766lQ4 = new C5766lQ1();
        C5230jQ1 c5230jQ2 = new C5230jQ1();
        boolean zF = f(interfaceC2469Xt, sd0, null, new C9244yP0(c8440vP0, c1799Rh1, sb, c5766lQ2, str, c5230jQ1, c5766lQ3, c5766lQ4, c5230jQ2, c5766lQ1));
        String str2 = (String) c5766lQ4.O;
        if (str2 != null) {
            return new C7368rP0("blocked: ".concat(str2), false, false, false, new C3178bk0(str2), null, 44);
        }
        String str3 = (String) c5766lQ2.O;
        if (str3 != null) {
            int i2 = c5230jQ1.O;
            return i2 >= 400 ? d(i2, str, null, (String) c5766lQ3.O) : new C7368rP0(str3, false, false, false, null, null, 60);
        }
        if (AbstractC8011tn2.o(sb)) {
            List list = AbstractC4248fk0.b;
            if (AbstractC4248fk0.d.contains(((String) c5766lQ1.O).toUpperCase(Locale.ROOT))) {
                return new C7368rP0("blocked: " + c5766lQ1.O, false, false, false, new C3178bk0((String) c5766lQ1.O), null, 44);
            }
        }
        AbstractC7904tP0 abstractC7904tP0C = c(str, sb.toString(), AbstractC2894ag3.b(c5766lQ1.O, "MAX_TOKENS"), !AbstractC8011tn2.o((CharSequence) c5766lQ1.O), zF);
        if (!(abstractC7904tP0C instanceof C7101qP0) || (i = c5230jQ2.O) <= 0) {
            return abstractC7904tP0C;
        }
        C7101qP0 c7101qP0 = (C7101qP0) abstractC7904tP0C;
        return new C7101qP0(c7101qP0.a, i, c7101qP0.b);
    }
}
