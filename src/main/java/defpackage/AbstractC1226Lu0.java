package defpackage;

import java.time.Instant;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: Lu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1226Lu0 {
    public static final LQ1 a = new LQ1("\\[[A-Za-z_]+\\]");
    public static final LQ1 b = new LQ1("[A-Za-z][A-Za-z']*");
    public static final LQ1 c = new LQ1("[ \\t]+");

    public static String a(String str, String str2) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (str2.length() == 0 || string.length() == 0) {
            return string;
        }
        C6869pY0 c6869pY0B = LQ1.b(a, string);
        return (c6869pY0B == null || c6869pY0B.b().O != 0) ? NK.g(str2, " ", string) : string;
    }

    public static boolean b(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (2304 <= cCharAt && cCharAt < 2432) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(String str) {
        return b.a(a.g(str, " "));
    }

    public static C7095qN2 d(long j, int i, String str) {
        Object nu1;
        String strOptString;
        Object nu2;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        String strOptString2 = jSONObject != null ? jSONObject.optString("error") : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        if (strOptString2.length() == 0) {
            strOptString2 = AbstractC6494o8.j("http_", i);
        }
        String strOptString3 = jSONObject != null ? jSONObject.optString("message") : null;
        String str2 = strOptString3 != null ? strOptString3 : "";
        if (AbstractC2894ag3.b(strOptString2, "unauthorized") || AbstractC2894ag3.b(strOptString2, "key_disabled") || i == 401 || i == 403) {
            return new C7095qN2(600000L, 1, strOptString2);
        }
        if (AbstractC2894ag3.b(strOptString2, "quota_exceeded")) {
            if (jSONObject != null) {
                try {
                    strOptString = jSONObject.optString("resets_at");
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
            } else {
                strOptString = null;
            }
            nu2 = Long.valueOf(Instant.parse(strOptString).toEpochMilli());
            Long l = (Long) (nu2 instanceof NU1 ? null : nu2);
            return new C7095qN2(l != null ? AbstractC9316yf3.c(l.longValue() - j, 30000L) : 600000L, 2, strOptString2);
        }
        if (AbstractC2894ag3.b(strOptString2, "busy") || AbstractC2894ag3.b(strOptString2, "too_many_streams") || i == 503) {
            return new C7095qN2(3, strOptString2);
        }
        if (AbstractC2894ag3.b(strOptString2, "needs_devanagari") || i == 422) {
            String strP0 = AbstractC5868ln2.p0(160, str2);
            if (strP0.length() != 0) {
                strOptString2 = strP0;
            }
            return new C7095qN2(4, strOptString2);
        }
        if (i == 429) {
            return new C7095qN2(600000L, 2, strOptString2);
        }
        if (i >= 500) {
            return new C7095qN2(60000L, 6, strOptString2);
        }
        return new C7095qN2(5, AbstractC5868ln2.s0(strOptString2 + " " + AbstractC5868ln2.p0(120, str2)).toString());
    }

    public static List e(String str) {
        return Z42.n(new HE2(LQ1.c(b, a.g(str, " ")), C0283Cs0.U));
    }

    public static String f(String str) {
        return AbstractC5868ln2.s0(c.g(a.g(str, " "), " ")).toString();
    }
}
