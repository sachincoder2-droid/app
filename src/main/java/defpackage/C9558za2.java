package defpackage;

import java.io.File;
import java.security.SecureRandom;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: za2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9558za2 {
    public static final C4273fq1 a;
    public static final N7 b;
    public static final ConcurrentHashMap c;

    static {
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(60L, timeUnit);
        c4005eq1.e(90L, timeUnit);
        c4005eq1.f(120L, timeUnit);
        c4005eq1.h = false;
        c4005eq1.i = false;
        C4106fD c4106fDL = AbstractC8492vb3.l();
        if (!c4106fDL.equals(c4005eq1.u)) {
            c4005eq1.C = null;
        }
        c4005eq1.u = c4106fDL;
        a = new C4273fq1(c4005eq1);
        b = new N7(1800000L);
        c = new ConcurrentHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d9  */
    public static final AbstractC2093Ud a(JSONObject jSONObject, String str, String str2, String str3, List list) {
        Object nu1;
        char c2;
        String strOptString = jSONObject.optString("payload");
        String strOptString2 = jSONObject.optString("sig");
        if (strOptString.length() == 0 || strOptString2.length() == 0) {
            return new C1989Td(1);
        }
        byte[] bArrB = YM0.b(strOptString, strOptString2, list);
        if (bArrB == null) {
            return new C1989Td(1);
        }
        try {
            nu1 = new JSONObject(new String(bArrB, SD.a));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject2 = (JSONObject) nu1;
        if (jSONObject2 == null) {
            return new C1989Td(1);
        }
        SecureRandom secureRandom = YM0.a;
        int iOptInt = jSONObject2.optInt("v", -1);
        String strOptString3 = jSONObject2.optString("nonce");
        String strOptString4 = jSONObject2.optString("device_id");
        long jOptLong = jSONObject2.optLong("iat", 0L);
        long jOptLong2 = jSONObject2.optLong("exp", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iOptInt != 1) {
            c2 = 2;
        } else if (str2.length() != 0 && strOptString3.length() == str2.length()) {
            int length = strOptString3.length();
            int iCharAt = 0;
            for (int i = 0; i < length; i++) {
                iCharAt |= strOptString3.charAt(i) ^ str2.charAt(i);
            }
            if (iCharAt != 0) {
                c2 = 3;
            } else if (str3.length() == 0 || !strOptString4.equals(str3)) {
                c2 = 4;
            } else if (jOptLong2 <= 0) {
                c2 = 5;
            } else if (jCurrentTimeMillis >= jOptLong2 + 600000) {
                c2 = 6;
            } else {
                c2 = jOptLong > jCurrentTimeMillis + 600000 ? (char) 7 : (char) 1;
            }
        } else {
            c2 = 3;
        }
        if (c2 == 1) {
            return new C1781Rd(str, jSONObject2);
        }
        return (c2 == 6 || c2 == 7) ? new C1989Td(2) : new C1989Td(1);
    }

    public static final void b(String str) {
        int iIntValue;
        Integer num = (Integer) c.remove(str);
        if (num != null && (iIntValue = num.intValue()) > 0) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("NET ok path=" + str + " after_fails=" + iIntValue);
        }
    }

    public static final C1885Sd c(int i, long j, String str, String str2) {
        long jNanoTime = (System.nanoTime() - j) / 1000000;
        c.merge(str, 1, new C9666zz1(1));
        StringBuilder sbN = AbstractC0094Ax.n("NET fail path=", str, " kind=", str2, " ms=");
        sbN.append(jNanoTime);
        String strB = b.b(str + " " + str2, sbN.toString());
        if (strB != null) {
            AbstractC3806e6.c(strB);
        }
        return new C1885Sd(i, str2);
    }

    public static Object d(String str, JSONObject jSONObject, String str2, long j, AbstractC4710hU abstractC4710hU, int i) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C9290ya2(WM0.x, str, true, jSONObject, (i & 128) != 0 ? 0L : j, null, str2, AbstractC7534s13.j(), null), abstractC4710hU);
    }

    public static JSONObject e(String str, String str2) {
        Object nu1;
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
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("payload");
        String strOptString2 = jSONObject.optString("sig");
        if (strOptString.length() == 0 || strOptString2.length() == 0) {
            return null;
        }
        SecureRandom secureRandom = YM0.a;
        byte[] bArrB = YM0.b(strOptString, strOptString2, AbstractC7534s13.j());
        if (bArrB == null) {
            return null;
        }
        try {
            nu2 = new JSONObject(new String(bArrB, SD.a));
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        JSONObject jSONObject2 = (JSONObject) nu2;
        if (jSONObject2 != null && jSONObject2.optInt("v", -1) == 1 && AbstractC2894ag3.b(jSONObject2.optString("device_id"), str2) && str2.length() != 0) {
            return jSONObject2;
        }
        return null;
    }
}
