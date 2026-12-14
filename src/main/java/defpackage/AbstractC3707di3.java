package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: di3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3707di3 {
    public static C6986pz0 a = null;
    public static volatile int b = -1;

    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    public static C2739a62 a(String str) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        C3007b62 c3007b62;
        JSONArray jSONArrayOptJSONArray2;
        Double dI;
        C3007b62 c3007b63;
        Float fValueOf;
        Long lK;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("v", 0) != 1 || (jSONArrayOptJSONArray = jSONObject.optJSONArray("e")) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("k");
                    if (strOptString.length() != 0 && jSONObjectOptJSONObject.has("v")) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("t");
                        if (strOptString2 == null) {
                            c3007b62 = null;
                        } else {
                            int iHashCode = strOptString2.hashCode();
                            if (iHashCode != 83) {
                                if (iHashCode != 98) {
                                    if (iHashCode != 100) {
                                        if (iHashCode == 102) {
                                            if (strOptString2.equals("f")) {
                                                String string = jSONObjectOptJSONObject.getString("v");
                                                try {
                                                    fValueOf = RZ1.a.e(string) ? Float.valueOf(Float.parseFloat(string)) : null;
                                                } catch (NumberFormatException unused) {
                                                }
                                                if (fValueOf != null) {
                                                    c3007b62 = new C3007b62(strOptString, 'f', Float.valueOf(fValueOf.floatValue()));
                                                }
                                            }
                                            c3007b62 = null;
                                        } else if (iHashCode != 105) {
                                            if (iHashCode != 108) {
                                                if (iHashCode == 115 && strOptString2.equals("s")) {
                                                    c3007b62 = new C3007b62(strOptString, 's', jSONObjectOptJSONObject.getString("v"));
                                                }
                                            } else if (strOptString2.equals("l") && (lK = AbstractC7743sn2.k(jSONObjectOptJSONObject.getString("v"))) != null) {
                                                c3007b63 = new C3007b62(strOptString, 'l', Long.valueOf(lK.longValue()));
                                                c3007b62 = c3007b63;
                                            }
                                            c3007b62 = null;
                                        } else if (strOptString2.equals("i")) {
                                            c3007b62 = new C3007b62(strOptString, 'i', Integer.valueOf(jSONObjectOptJSONObject.getInt("v")));
                                        } else {
                                            c3007b62 = null;
                                        }
                                    } else if (strOptString2.equals("d") && (dI = AbstractC7475rn2.i(jSONObjectOptJSONObject.getString("v"))) != null) {
                                        c3007b63 = new C3007b62(strOptString, 'd', Double.valueOf(dI.doubleValue()));
                                        c3007b62 = c3007b63;
                                    } else {
                                        c3007b62 = null;
                                    }
                                } else if (strOptString2.equals("b")) {
                                    c3007b62 = new C3007b62(strOptString, 'b', Boolean.valueOf(jSONObjectOptJSONObject.getBoolean("v")));
                                } else {
                                    c3007b62 = null;
                                }
                            } else if (strOptString2.equals("S") && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("v")) != null) {
                                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
                                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                                YB0 it = zb0O.iterator();
                                while (it.Q) {
                                    arrayList2.add(jSONArrayOptJSONArray2.getString(it.a()));
                                }
                                c3007b62 = new C3007b62(strOptString, 'S', AbstractC6552oM.t0(arrayList2));
                            } else {
                                c3007b62 = null;
                            }
                        }
                        if (c3007b62 != null) {
                            arrayList.add(c3007b62);
                        }
                    }
                }
            }
            nu1 = new C2739a62(jSONObject.optLong("at", 0L), arrayList);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (C2739a62) (nu1 instanceof NU1 ? null : nu1);
    }

    public static String b(LinkedHashMap linkedHashMap, long j) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : new TreeMap(linkedHashMap).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            JSONObject jSONObjectP = AbstractC0094Ax.p("k", str);
            if (value instanceof Boolean) {
                jSONObjectP.put("t", "b").put("v", ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                jSONObjectP.put("t", "i").put("v", ((Number) value).intValue());
            } else if (value instanceof Long) {
                jSONObjectP.put("t", "l").put("v", String.valueOf(((Number) value).longValue()));
            } else if (value instanceof Float) {
                jSONObjectP.put("t", "f").put("v", String.valueOf(((Number) value).floatValue()));
            } else if (value instanceof Double) {
                jSONObjectP.put("t", "d").put("v", String.valueOf(((Number) value).doubleValue()));
            } else if (value instanceof String) {
                jSONObjectP.put("t", "s").put("v", value);
            } else if (value instanceof Set) {
                JSONObject jSONObjectPut = jSONObjectP.put("t", "S");
                ArrayList arrayList = new ArrayList();
                for (Object obj : (Iterable) value) {
                    if (obj instanceof String) {
                        arrayList.add(obj);
                    }
                }
                jSONObjectPut.put("v", new JSONArray((Collection) AbstractC6552oM.j0(arrayList)));
            }
            jSONArray.put(jSONObjectP);
        }
        return new JSONObject().put("v", 1).put("at", j).put("n", jSONArray.length()).put("e", jSONArray).toString();
    }

    public static final boolean c(int i, int i2) {
        return i == i2;
    }

    public static final C6986pz0 d() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(18.0f, 8.0f);
        c0724Gy1.f(-1.0f);
        c0724Gy1.g(17.0f, 6.0f);
        c0724Gy1.d(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        c0724Gy1.j(7.0f, 3.24f, 7.0f, 6.0f);
        c0724Gy1.m(2.0f);
        c0724Gy1.g(6.0f, 8.0f);
        c0724Gy1.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c0724Gy1.m(10.0f);
        c0724Gy1.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c0724Gy1.f(12.0f);
        c0724Gy1.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c0724Gy1.g(20.0f, 10.0f);
        c0724Gy1.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c0724Gy1.b();
        c0724Gy1.i(12.0f, 17.0f);
        c0724Gy1.d(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        c0724Gy1.k(0.9f, -2.0f, 2.0f, -2.0f);
        c0724Gy1.k(2.0f, 0.9f, 2.0f, 2.0f);
        c0724Gy1.k(-0.9f, 2.0f, -2.0f, 2.0f);
        AbstractC7896tN0.k(c0724Gy1, 9.0f, 8.0f, 9.0f, 6.0f);
        c0724Gy1.d(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
        c0724Gy1.k(3.0f, 1.34f, 3.0f, 3.0f);
        c0724Gy1.m(2.0f);
        c0724Gy1.g(9.0f, 8.0f);
        c0724Gy1.b();
        C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    public static String e(Throwable th) {
        String message;
        Throwable cause = th.getCause();
        if (cause == null || (message = cause.getMessage()) == null) {
            message = th.getMessage();
        }
        if (message == null) {
            message = "";
        }
        StringBuilder sb = new StringBuilder();
        int length = message.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = message.charAt(i);
            if (Character.isLetter(cCharAt) || cCharAt == ' ') {
                sb.append(cCharAt);
            } else if (sb.length() > 0 && AbstractC5868ln2.N(sb) != ' ') {
                sb.append(' ');
            }
        }
        String strReplace = AbstractC5868ln2.p0(70, AbstractC5868ln2.s0(sb.toString()).toString()).replace(' ', '_');
        return strReplace.length() == 0 ? "-" : strReplace;
    }

    public static C3179bk1 f(Context context) {
        Object nu1;
        if (context == null) {
            return null;
        }
        try {
            String str = X53.b(new File(context.getApplicationContext().getFilesDir(), "settings_mirror.json"), C5395k22.d0).a;
            nu1 = str != null ? a(str) : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C2739a62 c2739a62 = (C2739a62) nu1;
        if (c2739a62 == null) {
            return null;
        }
        List<C3007b62> list = c2739a62.a;
        if (list.isEmpty()) {
            return null;
        }
        C3179bk1 c3179bk1B = Te3.b(new AbstractC3333cK1[0]);
        for (C3007b62 c3007b62 : list) {
            try {
                char c = c3007b62.b;
                Object obj = c3007b62.c;
                String str2 = c3007b62.a;
                if (c == 'b') {
                    c3179bk1B.e(new C3066bK1(str2), (Boolean) obj);
                } else if (c == 'i') {
                    c3179bk1B.e(new C3066bK1(str2), (Integer) obj);
                } else if (c == 'l') {
                    c3179bk1B.e(new C3066bK1(str2), (Long) obj);
                } else if (c == 'f') {
                    c3179bk1B.e(new C3066bK1(str2), (Float) obj);
                } else if (c == 'd') {
                    c3179bk1B.e(new C3066bK1(str2), (Double) obj);
                } else if (c == 's') {
                    c3179bk1B.e(new C3066bK1(str2), (String) obj);
                } else if (c == 'S') {
                    c3179bk1B.e(new C3066bK1(str2), (Set) obj);
                }
            } catch (Throwable unused) {
            }
        }
        try {
            C3179bk1 c3179bk1B2 = K82.b(context);
            c3179bk1B.b();
            c3179bk1B.a.putAll(c3179bk1B2.a());
        } catch (Throwable unused2) {
        }
        return c3179bk1B;
    }
}
