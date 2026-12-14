package defpackage;

import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ka3 {
    public static C9570zd a(float f, int i) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        return new C9570zd(VJ2.a, Float.valueOf(0.0f), new C0014Ad(f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static C9570zd b(C9570zd c9570zd, float f) {
        float f2 = ((C0014Ad) c9570zd.Q).a;
        return new C9570zd(c9570zd.O, Float.valueOf(f), new C0014Ad(f2), c9570zd.R, c9570zd.S, c9570zd.T);
    }

    public static long c(long j, ZoneId zoneId) {
        return Instant.ofEpochMilli(j).atZone(zoneId).toLocalDate().toEpochDay();
    }

    public static C5055il0 d(String str) {
        Object nu1;
        JSONObject jSONObjectOptJSONObject;
        if (str == null || AbstractC8011tn2.o(str)) {
            return C5055il0.b;
        }
        try {
            nu1 = new JSONObject(str).optJSONObject("days");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null) {
            return C5055il0.b;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Long lK = AbstractC7743sn2.k(next);
            if (lK != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(next)) != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("k", -1);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("t", -1);
                long jOptLong = jSONObjectOptJSONObject.optLong("ms", -1L);
                if (iOptInt >= 0 && iOptInt2 >= 0 && jOptLong >= 0 && iOptInt <= iOptInt2) {
                    map.put(lK, new C5322jl0(jOptLong, iOptInt, iOptInt2));
                }
            }
        }
        return new C5055il0(map);
    }

    public static final NA2 e(C7639sQ c7639sQ) {
        InterfaceC7175qg0 interfaceC7175qg0 = (InterfaceC7175qg0) c7639sQ.l(CQ.i);
        GY gy = (GY) c7639sQ.l(CQ.f);
        EnumC8144uI0 enumC8144uI0 = (EnumC8144uI0) c7639sQ.l(CQ.l);
        boolean zG = c7639sQ.g(interfaceC7175qg0) | c7639sQ.g(gy) | c7639sQ.g(enumC8144uI0) | c7639sQ.e(8);
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            objQ = new NA2(interfaceC7175qg0, gy, enumC8144uI0, 8);
            c7639sQ.l0(objQ);
        }
        return (NA2) objQ;
    }

    public static String f(InputStream inputStream, InterfaceC0035Ai0 interfaceC0035Ai0) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        try {
            byte[] bArr = new byte[262144];
            while (!((Boolean) interfaceC0035Ai0.a()).booleanValue()) {
                int i = inputStream.read(bArr);
                int iE = 0;
                if (i < 0) {
                    AbstractC8254uh3.a(inputStream, null);
                    StringBuilder sb = new StringBuilder(64);
                    byte[] bArrDigest = messageDigest.digest();
                    int length = bArrDigest.length;
                    while (iE < length) {
                        byte b = bArrDigest[iE];
                        sb.append("0123456789abcdef".charAt((b & 255) >>> 4));
                        iE = AbstractC3708dj.e("0123456789abcdef", b & 15, sb, iE, 1);
                    }
                    return sb.toString();
                }
                messageDigest.update(bArr, 0, i);
            }
            AbstractC8254uh3.a(inputStream, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(inputStream, th);
                throw th2;
            }
        }
    }
}
