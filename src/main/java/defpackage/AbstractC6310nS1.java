package defpackage;

import java.time.Instant;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: nS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6310nS1 {
    public static final List a = AbstractC6820pM.i(new C5911ly1("1:1", Double.valueOf(1.0d)), new C5911ly1("4:5", Double.valueOf(0.8d)), new C5911ly1("5:4", Double.valueOf(1.25d)), new C5911ly1("3:4", Double.valueOf(0.75d)), new C5911ly1("4:3", Double.valueOf(1.3333333333333333d)), new C5911ly1("2:3", Double.valueOf(0.6666666666666666d)), new C5911ly1("3:2", Double.valueOf(1.5d)), new C5911ly1("9:16", Double.valueOf(0.5625d)), new C5911ly1("16:9", Double.valueOf(1.7777777777777777d)), new C5911ly1("21:9", Double.valueOf(2.3333333333333335d)));
    public static final LQ1 b = new LQ1("^[0-9a-f]{16}$");
    public static final LQ1 c = new LQ1("^[a-z0-9]{8,40}$");

    public static String a(C2296Wb2 c2296Wb2) {
        Object obj;
        Iterator it = a.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                double dAbs = Math.abs(Math.log(((Number) ((C5911ly1) next).P).doubleValue()) - Math.log(c2296Wb2.b()));
                do {
                    Object next2 = it.next();
                    double dAbs2 = Math.abs(Math.log(((Number) ((C5911ly1) next2).P).doubleValue()) - Math.log(c2296Wb2.b()));
                    if (Double.compare(dAbs, dAbs2) > 0) {
                        next = next2;
                        dAbs = dAbs2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (String) ((C5911ly1) obj).O;
    }

    public static String b(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() <= 2000) {
            return string;
        }
        return AbstractC5868ln2.u0(string.substring(0, Character.isHighSurrogate(string.charAt(1999)) ? 1999 : 2000)).toString();
    }

    public static int c(String str, JSONObject jSONObject) {
        int iIntValue;
        Integer numJ;
        Object objOpt = jSONObject != null ? jSONObject.opt(str) : null;
        if (objOpt instanceof Number) {
            iIntValue = ((Number) objOpt).intValue();
        } else {
            iIntValue = (!(objOpt instanceof String) || (numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0((String) objOpt).toString())) == null) ? 0 : numJ.intValue();
        }
        if (iIntValue < 0) {
            return 0;
        }
        return iIntValue;
    }

    public static String d(JSONObject jSONObject) {
        String strOptString = jSONObject != null ? jSONObject.optString("more_url") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        String string = AbstractC5868ln2.s0(strOptString).toString();
        if (!AbstractC8011tn2.u(string, "https://", false) || string.length() > 208 || string.length() < 12) {
            return "";
        }
        for (int i = 0; i < string.length(); i++) {
            char cCharAt = string.charAt(i);
            if (Qg3.j(cCharAt) || cCharAt == '\"' || cCharAt == '\'' || cCharAt == '<' || cCharAt == '>') {
                return "";
            }
        }
        return string;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.String] */
    public static AbstractC5506kS1 e(int i, String str) {
        Object nu1;
        Object objOptString;
        ?? r9;
        C5774lS1 c5774lS1;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        int iC = 0;
        if (200 <= i && i < 300) {
            if (jSONObject == null) {
                return new C2830aS1("reply not JSON");
            }
            if (jSONObject.has("ok") && !jSONObject.optBoolean("ok")) {
                return new C2830aS1("ok=false");
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("image");
            if (jSONObjectOptJSONObject == null) {
                return new C2830aS1("no image in reply");
            }
            String strJ = AbstractC0094Ax.j("b64", jSONObjectOptJSONObject);
            if (strJ.length() == 0) {
                return new C2830aS1("empty image");
            }
            if (AbstractC8011tn2.u(strJ, "data:", false)) {
                strJ = AbstractC5868ln2.i0(strJ, "base64,", "");
            }
            try {
                byte[] bArrDecode = Base64.getMimeDecoder().decode(strJ);
                if (bArrDecode.length < 2048) {
                    return new C2830aS1(AbstractC1329Mu.g("image too small (", bArrDecode.length, " bytes)"));
                }
                List listI = AbstractC6820pM.i("day_used", "day_limit", "week_used", "week_limit");
                if (!listI.isEmpty()) {
                    Iterator it = listI.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            c5774lS1 = null;
                            break;
                        }
                        if (jSONObject.has((String) it.next())) {
                            c5774lS1 = new C5774lS1(c("day_used", jSONObject), c("day_limit", jSONObject), c("week_used", jSONObject), c("week_limit", jSONObject));
                            break;
                        }
                    }
                } else {
                    c5774lS1 = null;
                    break;
                }
                AbstractC8011tn2.o(jSONObjectOptJSONObject.optString("mime"));
                String strOptString = jSONObject.optString("aspect");
                String strJ2 = AbstractC0094Ax.j("id", jSONObject);
                objOptString = b.e(strJ2) ? strJ2 : null;
                ?? r15 = objOptString == null ? "" : objOptString;
                long jF = f(jSONObject.opt("expires_at"));
                boolean zOptBoolean = jSONObject.optBoolean("again", false);
                jSONObject.optBoolean("premium", false);
                return new C4168fS1(bArrDecode, strOptString, c5774lS1, r15, jF, zOptBoolean);
            } catch (IllegalArgumentException unused) {
                return new C2830aS1("bad base64");
            }
        }
        String strOptString2 = jSONObject != null ? jSONObject.optString("error") : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        String string = AbstractC5868ln2.s0(strOptString2).toString();
        int iHashCode = string.hashCode();
        ZR1 zr1 = ZR1.a;
        switch (iHashCode) {
            case -1340012196:
                if (string.equals("tier_required")) {
                    String strOptString3 = jSONObject != null ? jSONObject.optString("tier") : null;
                    if (strOptString3 == null) {
                        strOptString3 = "";
                    }
                    objOptString = jSONObject != null ? jSONObject.optString("need") : null;
                    return new C4972iS1(strOptString3, objOptString != null ? objOptString : "", d(jSONObject));
                }
                break;
            case -1138122189:
                if (string.equals("body_too_large")) {
                    return new XR1("too_large");
                }
                break;
            case -877830005:
                if (string.equals("image_off")) {
                    return C3900eS1.a;
                }
                break;
            case -550263319:
                if (string.equals("image_limit_weekly")) {
                    return new C3365cS1(c("week_used", jSONObject), c("week_limit", jSONObject), f(jSONObject != null ? jSONObject.opt("resets_at") : null), d(jSONObject));
                }
                break;
            case 0:
                if (string.equals("")) {
                    if (i != 413) {
                        return i != 429 ? new C5238jS1(AbstractC6494o8.j("http ", i), i) : zr1;
                    }
                    return new XR1("too_large");
                }
                break;
            case 3035641:
                if (string.equals("busy")) {
                    return zr1;
                }
                break;
            case 263902889:
                if (string.equals("image_budget")) {
                    return YR1.a;
                }
                break;
            case 360102817:
                if (string.equals("image_failed")) {
                    return new C2830aS1("image_failed");
                }
                break;
            case 450422764:
                if (string.equals("image_refused")) {
                    objOptString = jSONObject != null ? jSONObject.optString("why") : null;
                    r9 = objOptString != null ? objOptString : "";
                    boolean zO = AbstractC8011tn2.o(r9);
                    ?? r10 = r9;
                    if (zO) {
                        r10 = "provider";
                    }
                    if (jSONObject != null && jSONObject.optBoolean("premium_ok", false)) {
                        iC = c("premium_left", jSONObject);
                    }
                    return new C4436gS1(r10, iC, c("premium_week_limit", jSONObject));
                }
                break;
            case 1615526678:
                if (string.equals("not_found")) {
                    return new C3633dS1("no_route");
                }
                break;
            case 1627155377:
                if (string.equals("image_limit_daily")) {
                    return new C3098bS1(c("day_used", jSONObject), c("day_limit", jSONObject), f(jSONObject != null ? jSONObject.opt("resets_at") : null), d(jSONObject));
                }
                break;
            case 1888137377:
                if (string.equals("bad_image")) {
                    objOptString = jSONObject != null ? jSONObject.optString("why") : null;
                    r9 = objOptString != null ? objOptString : "";
                    boolean zO2 = AbstractC8011tn2.o(r9);
                    ?? r11 = r9;
                    if (zO2) {
                        r11 = "not_image";
                    }
                    return new XR1(r11);
                }
                break;
        }
        return new C4704hS1(AbstractC5868ln2.p0(40, string), i);
    }

    public static long f(Object obj) {
        Object nu1;
        long jLongValue;
        if (obj instanceof Number) {
            return AbstractC9316yf3.c(((Number) obj).longValue(), 0L);
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        String string = AbstractC5868ln2.s0((String) obj).toString();
        Long lK = AbstractC7743sn2.k(string);
        if (lK != null) {
            jLongValue = AbstractC9316yf3.c(lK.longValue(), 0L);
        } else {
            try {
                nu1 = Long.valueOf(Instant.parse(string).toEpochMilli());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = 0L;
            }
            jLongValue = ((Number) nu1).longValue();
        }
        return jLongValue;
    }
}
