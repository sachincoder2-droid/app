package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: hP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4691hP0 {
    public static volatile C4423gP0 a = new C4423gP0(2, 2, 900000, XO0.LIVE_38, null, R50.O, true, true);
    public static final ConcurrentHashMap.KeySetView b = ConcurrentHashMap.newKeySet();
    public static final LQ1 c = new LQ1("^models/[a-z0-9][a-z0-9.\\-]{2,79}$");

    public static void a(Context context, JSONObject jSONObject) {
        Object nu1;
        String strName;
        if (jSONObject == null) {
            return;
        }
        try {
            nu1 = f(jSONObject);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C4423gP0 c4423gP0 = (C4423gP0) nu1;
        if (c4423gP0 == null) {
            return;
        }
        boolean z = !c4423gP0.equals(a);
        a = c4423gP0;
        try {
            context.getApplicationContext().getSharedPreferences("maya_live_remote", 0).edit().putString("config", jSONObject.toString()).apply();
        } catch (Throwable unused) {
        }
        if (z) {
            try {
                File file = AbstractC3806e6.a;
                int i = c4423gP0.a;
                int i2 = c4423gP0.b;
                long j = c4423gP0.c / 60000;
                String strName2 = c4423gP0.d.name();
                XO0 xo0 = c4423gP0.e;
                if (xo0 == null || (strName = xo0.name()) == null) {
                    strName = "-";
                }
                AbstractC3806e6.c("LIVE remote fallback=" + AbstractC7896tN0.p(i) + " after=" + i2 + " hold_min=" + j + " backup=" + strName2 + " primary=" + strName + " models=" + c4423gP0.f.size() + " blocking=" + c4423gP0.h);
            } catch (Throwable unused2) {
            }
        }
    }

    public static C5911ly1 b(Context context) {
        Object nu1;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_live_remote", 0);
            nu1 = new C5911ly1(Long.valueOf(sharedPreferences.getLong("hold_until", 0L)), Long.valueOf(sharedPreferences.getLong("accepted_at", 0L)));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object c5911ly1 = new C5911ly1(0L, 0L);
        if (nu1 instanceof NU1) {
            nu1 = c5911ly1;
        }
        return (C5911ly1) nu1;
    }

    public static C5911ly1 c(Context context) {
        Object nu1;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_live_remote", 0);
            Long lValueOf = Long.valueOf(sharedPreferences.getLong("quota_hold_until", 0L));
            String string = sharedPreferences.getString("quota_hold_to", null);
            if (string == null) {
                string = "";
            }
            nu1 = new C5911ly1(lValueOf, g(string));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object c5911ly1 = new C5911ly1(0L, null);
        if (nu1 instanceof NU1) {
            nu1 = c5911ly1;
        }
        return (C5911ly1) nu1;
    }

    public static String d(XO0 xo0) {
        String str;
        return (b.contains(xo0) || (str = (String) a.f.get(xo0)) == null) ? xo0.O : str;
    }

    public static boolean e(XO0 xo0) {
        String str;
        return (b.contains(xo0) || (str = (String) a.f.get(xo0)) == null || str.equals(xo0.O)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[SYNTHETIC] */
    public static C4423gP0 f(JSONObject jSONObject) {
        int i;
        XO0 xo0G;
        XO0 xo0;
        XO0 xo0G2;
        XO0 xo1;
        HashMap map;
        JSONObject jSONObjectOptJSONObject;
        boolean zOptBoolean;
        Iterator<String> itKeys;
        String next;
        XO0 xo0G3;
        String strJ;
        XO0 xo2 = XO0.LIVE_38;
        String lowerCase = AbstractC0094Ax.j("fallback", jSONObject).toLowerCase(Locale.ROOT);
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 96889) {
            if (iHashCode != 109935) {
                if (iHashCode == 3005871 && lowerCase.equals("auto")) {
                    i = 3;
                }
            } else if (lowerCase.equals("off")) {
                i = 1;
            }
            int i2 = AbstractC9316yf3.i(jSONObject.optInt("after", 2), 2, 10);
            long j = AbstractC9316yf3.j(jSONObject.optLong("holdMin", 15L), 1L, 240L);
            xo0G = g(jSONObject.optString("backup"));
            if (xo0G != null || !(!xo0G.a())) {
                xo0G = null;
            }
            if (xo0G == null) {
                xo0 = xo2;
            } else {
                xo0 = xo0G;
            }
            xo0G2 = g(jSONObject.optString("primary"));
            if (xo0G2 == null && (!xo0G2.a())) {
                xo1 = xo0G2;
            } else {
                xo1 = null;
            }
            map = new HashMap();
            jSONObjectOptJSONObject = jSONObject.optJSONObject("models");
            if (jSONObjectOptJSONObject != null) {
                itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    next = itKeys.next();
                    xo0G3 = g(next);
                    if (xo0G3 == null) {
                        strJ = AbstractC0094Ax.j(next, jSONObjectOptJSONObject);
                        if (c.e(strJ)) {
                            map.put(xo0G3, strJ);
                        }
                    }
                }
            }
            if (jSONObject.has("quotaSwitch")) {
                zOptBoolean = jSONObject.optBoolean("quotaSwitch", true);
            } else {
                zOptBoolean = true;
            }
            return new C4423gP0(i, i2, j * 60000, xo0, xo1, map, zOptBoolean, jSONObject.has("blocking") ? jSONObject.optBoolean("blocking", true) : true);
        }
        lowerCase.equals("ask");
        i = 2;
        int i3 = AbstractC9316yf3.i(jSONObject.optInt("after", 2), 2, 10);
        long j2 = AbstractC9316yf3.j(jSONObject.optLong("holdMin", 15L), 1L, 240L);
        xo0G = g(jSONObject.optString("backup"));
        if (xo0G != null) {
            xo0G = null;
        } else {
            xo0G = null;
        }
        if (xo0G == null) {
            xo0 = xo2;
        } else {
            xo0 = xo0G;
        }
        xo0G2 = g(jSONObject.optString("primary"));
        if (xo0G2 == null) {
            xo1 = null;
        } else {
            xo1 = null;
        }
        map = new HashMap();
        jSONObjectOptJSONObject = jSONObject.optJSONObject("models");
        if (jSONObjectOptJSONObject != null) {
            itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                next = itKeys.next();
                xo0G3 = g(next);
                if (xo0G3 == null) {
                    strJ = AbstractC0094Ax.j(next, jSONObjectOptJSONObject);
                    if (c.e(strJ)) {
                        map.put(xo0G3, strJ);
                    }
                }
            }
        }
        if (jSONObject.has("quotaSwitch")) {
            zOptBoolean = jSONObject.optBoolean("quotaSwitch", true);
        } else {
            zOptBoolean = true;
        }
        return new C4423gP0(i, i3, j2 * 60000, xo0, xo1, map, zOptBoolean, jSONObject.has("blocking") ? jSONObject.optBoolean("blocking", true) : true);
    }

    public static XO0 g(String str) {
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -1102435247) {
            if (iHashCode != 3135580) {
                if (iHashCode == 740154499 && lowerCase.equals("conversation")) {
                    return XO0.CONVERSATION;
                }
            } else if (lowerCase.equals("fast")) {
                return XO0.FAST;
            }
        } else if (lowerCase.equals("live38")) {
            return XO0.LIVE_38;
        }
        return null;
    }
}
