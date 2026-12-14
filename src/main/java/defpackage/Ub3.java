package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ub3 {
    public static final long a(float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = BE2.c;
        return jFloatToRawIntBits;
    }

    public static JSONObject b(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, String str6, long j, int i) throws JSONException {
        JSONObject jSONObjectPut = AbstractC0094Ax.A("step", "answer", "device_id", str).put("app_version", str2).put("signature_hash", str3).put("challenge", str4);
        if (!str5.equals("ok") || arrayList == null || arrayList.isEmpty()) {
            jSONObjectPut.put("result", str5.equals("ok") ? "no_chain" : str5);
            if (str6 == null) {
                str6 = str5.equals("ok") ? "chain empty" : "";
            }
            jSONObjectPut.put("detail", e(str6));
        } else {
            jSONObjectPut.put("result", "ok");
            Base64.Encoder encoder = Base64.getEncoder();
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(encoder.encodeToString((byte[]) it.next()));
            }
            jSONObjectPut.put("chain", new JSONArray((Collection) arrayList2));
        }
        jSONObjectPut.put("ms", AbstractC9316yf3.c(j, 0L));
        jSONObjectPut.put("sdk", i);
        return jSONObjectPut;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0159  */
    /* JADX WARN: Code duplicated, block: B:101:0x015c  */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0169, code lost:
    
        r6 = new defpackage.XE1(defpackage.EnumC6297nP0.e0, h(r5, r2, r7), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:?, code lost:
    
        return defpackage.WE1.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0043, code lost:
    
        if (r5.equals("bad_json") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004d, code lost:
    
        if (r5.equals("plan_none") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0071, code lost:
    
        if (r5.equals("upstream") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0090, code lost:
    
        if (r5.equals("budget_weekly") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009a, code lost:
    
        if (r5.equals("bad_request") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a4, code lost:
    
        if (r5.equals("plan_not_configured") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ae, code lost:
    
        if (r5.equals("internal") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b2, code lost:
    
        r6 = new defpackage.XE1(defpackage.EnumC6297nP0.X, null, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e3, code lost:
    
        if (r5.equals("token_expired") != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00ec, code lost:
    
        if (r5.equals("not_licensed") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00f5, code lost:
    
        if (r5.equals("body_too_large") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00f8, code lost:
    
        r6 = new defpackage.XE1(defpackage.EnumC6297nP0.a0, null, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0106, code lost:
    
        if (r5.equals("plan_expired") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0109, code lost:
    
        r6 = new defpackage.XE1(defpackage.EnumC6297nP0.d0, h(r5, r2, r7), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x011c, code lost:
    
        if (r5.equals("budget_daily") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x011f, code lost:
    
        r6 = new defpackage.XE1(defpackage.EnumC6297nP0.b0, h(r5, r2, r7), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0132, code lost:
    
        if (r5.equals("banned") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x013b, code lost:
    
        if (r5.equals("suspended") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0145, code lost:
    
        if (r5.equals("unauthenticated") == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0151, code lost:
    
        if (r5.equals("plan_testers_only") == false) goto L98;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.Sb3 c(java.lang.String r5, int r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Ub3.c(java.lang.String, int, boolean):Sb3");
    }

    public static Handler d(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return LX.b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static String e(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isISOControl(cCharAt)) {
                cCharAt = ' ';
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        if (string.length() <= 120) {
            return string;
        }
        return string.substring(0, Character.isHighSurrogate(string.charAt(119)) ? 119 : 120);
    }

    public static String f(Throwable th) {
        String simpleName = th.getClass().getSimpleName();
        if (simpleName.length() == 0) {
            String name = th.getClass().getName();
            simpleName = AbstractC5868ln2.j0(name, '.', name);
        }
        String message = th.getMessage();
        if (message != null && message.length() != 0) {
            simpleName = NK.g(simpleName, ": ", message);
        }
        return e(simpleName);
    }

    public static Bb3 g(OE1 oe1, long j) {
        double d = oe1.b;
        boolean z = false;
        long j2 = oe1.d;
        boolean z2 = d >= 100.0d && j2 > j;
        double d2 = oe1.c;
        long j3 = oe1.e;
        if (d2 >= 100.0d && j3 > j) {
            z = true;
        }
        if (z2 && z) {
            return j3 >= j2 ? new EE1(j3) : new DE1(j2);
        }
        if (z) {
            return new EE1(j3);
        }
        if (z2) {
            return new DE1(j2);
        }
        long j4 = oe1.a;
        return (1 > j4 || j4 > j) ? AE1.c : new CE1(j4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r4.equals("plan_busy") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r4.equals("upstream") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0074, code lost:
    
        if (r4.equals("internal") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
    
        if (r4.equals("busy") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
    
        if (r6 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008f, code lost:
    
        r4 = r6.optInt("retry_after_s", 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e4, code lost:
    
        if (r4.equals("banned") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ed, code lost:
    
        if (r4.equals("suspended") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:?, code lost:
    
        return new defpackage.IE1(3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:?, code lost:
    
        return new defpackage.BE1(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:?, code lost:
    
        return new defpackage.HE1(r5);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.Bb3 h(java.lang.String r4, java.lang.String r5, org.json.JSONObject r6) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Ub3.h(java.lang.String, java.lang.String, org.json.JSONObject):Bb3");
    }

    public static Qb3 i(String str, int i, boolean z) {
        Object nu1;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (i != 200) {
            return l(i, jSONObject, z);
        }
        if (!z || jSONObject == null || !jSONObject.optBoolean("ok")) {
            return new UE1(new IE1(1, "a 200 that is not the relay's"));
        }
        String strOptString = jSONObject.optString("token");
        return strOptString.length() == 0 ? new UE1(new IE1(3, "no token")) : new TE1(strOptString, jSONObject.optLong("expires_in", 0L), m(jSONObject.optJSONObject("plan")));
    }

    public static Qb3 j(String str, int i, boolean z) {
        Object nu1;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (i != 200) {
            return l(i, jSONObject, z);
        }
        if (!z || jSONObject == null || !jSONObject.optBoolean("ok")) {
            return new UE1(new IE1(1, "a 200 that is not the relay's"));
        }
        OE1 oe1M = m(jSONObject.optJSONObject("plan"));
        return oe1M == null ? new UE1(new IE1(3, "no plan in the reply")) : new VE1(oe1M);
    }

    public static Double k(Object obj) {
        Double dI;
        if (obj instanceof Number) {
            dI = Double.valueOf(((Number) obj).doubleValue());
        } else {
            dI = obj instanceof String ? AbstractC7475rn2.i(AbstractC5868ln2.s0((String) obj).toString()) : null;
        }
        if (dI == null) {
            return null;
        }
        double dDoubleValue = dI.doubleValue();
        if (Double.isNaN(dDoubleValue)) {
            return null;
        }
        return Double.valueOf(AbstractC9316yf3.g(dDoubleValue, 0.0d, 100.0d));
    }

    public static UE1 l(int i, JSONObject jSONObject, boolean z) {
        Bb3 ie1;
        if (!z) {
            if (i == 429) {
                ie1 = new BE1(0);
            } else {
                ie1 = i >= 500 ? new IE1(3, AbstractC6494o8.j("http ", i)) : new IE1(1, AbstractC1329Mu.g("http ", i, ", not the relay"));
            }
            return new UE1(ie1);
        }
        String strOptString = jSONObject != null ? jSONObject.optString("error") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        String strOptString2 = jSONObject != null ? jSONObject.optString("reason") : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        if (strOptString.equals("clock_skew")) {
            return new UE1(AE1.d, jSONObject != null ? jSONObject.optLong("server_time", 0L) : 0L);
        }
        if (strOptString.equals("")) {
            return new UE1(i == 429 ? new BE1(0) : new IE1(3, AbstractC6494o8.j("http ", i)));
        }
        return new UE1(h(strOptString, strOptString2, jSONObject));
    }

    public static OE1 m(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        if (!jSONObject.has("daily_pct") && !jSONObject.has("weekly_pct")) {
            return null;
        }
        long jO = o(jSONObject.opt("until"));
        Double dK = k(jSONObject.opt("daily_pct"));
        double dDoubleValue = dK != null ? dK.doubleValue() : 0.0d;
        Double dK2 = k(jSONObject.opt("weekly_pct"));
        double dDoubleValue2 = dK2 != null ? dK2.doubleValue() : 0.0d;
        long jO2 = o(jSONObject.opt("daily_resets_at"));
        long jO3 = o(jSONObject.opt("weekly_resets_at"));
        boolean zB = AbstractC2894ag3.b(jSONObject.optString("kind"), "gift");
        long jO4 = o(jSONObject.opt("since"));
        long jO5 = o(jSONObject.opt("paid_until"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ultra");
        boolean z = jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean("on");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ultra");
        return new OE1(jO, dDoubleValue, dDoubleValue2, jO2, jO3, zB, jO4, jO5, z, jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("chars_left", -1) : -1);
    }

    public static String n(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '.' || cCharAt == '_' || cCharAt == ':' || cCharAt == '-'))) {
                sb.append(cCharAt);
            }
        }
        String strP0 = AbstractC5868ln2.p0(64, sb.toString());
        if (strP0.length() == 0) {
            return null;
        }
        return strP0;
    }

    public static long o(Object obj) {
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
