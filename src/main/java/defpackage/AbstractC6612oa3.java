package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: oa3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6612oa3 {
    public static final boolean a(ZA2 za2) {
        C5454kF1 c5454kF1;
        C8669wF1 c8669wF1 = za2.c;
        E50 e50 = (c8669wF1 == null || (c5454kF1 = c8669wF1.b) == null) ? null : new E50(c5454kF1.b);
        boolean z = false;
        if (e50 != null && e50.a == 1) {
            z = true;
        }
        return !z;
    }

    public static String b(double d) {
        return String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static String c(InterfaceC1551Ox1 interfaceC1551Ox1) {
        if (interfaceC1551Ox1.equals(C1239Lx1.a)) {
            return "tone=owner";
        }
        if (!(interfaceC1551Ox1 instanceof C1343Mx1)) {
            if (interfaceC1551Ox1 instanceof C1447Nx1) {
                return "tone=owner refused=".concat(AbstractC5868ln2.p0(80, ((C1447Nx1) interfaceC1551Ox1).a).replace(' ', '_'));
            }
            throw new C6288nN();
        }
        C6835pP2 c6835pP2 = ((C1343Mx1) interfaceC1551Ox1).a;
        String strB = b(c6835pP2.b);
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(c6835pP2.c)}, 1));
        return AbstractC1329Mu.h("tone=pack ", NK.h(AbstractC0094Ax.n("gain_db=", strB, " ceiling=", str, " bands=["), AbstractC6552oM.Q(c6835pP2.a, " ", null, null, C2683Zu1.c0, 30), "]"));
    }

    public static Double d(String str, JSONObject jSONObject) {
        Object objOpt = jSONObject.opt(str);
        Number number = objOpt instanceof Number ? (Number) objOpt : null;
        if (number == null) {
            return null;
        }
        double dDoubleValue = number.doubleValue();
        Double dValueOf = Double.valueOf(dDoubleValue);
        if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) {
            return null;
        }
        return dValueOf;
    }

    public static InterfaceC1551Ox1 e(Object obj) {
        double dDoubleValue;
        int i;
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject == null) {
            return new C1447Nx1("not an object");
        }
        Object objOpt = jSONObject.opt("bands");
        JSONArray jSONArray = objOpt instanceof JSONArray ? (JSONArray) objOpt : null;
        if (jSONArray == null) {
            return new C1447Nx1("no bands list");
        }
        if (jSONArray.length() > 8) {
            return new C1447Nx1(AbstractC0094Ax.e(jSONArray.length(), " bands, at most 8"));
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Object objOpt2 = jSONArray.opt(i2);
            JSONObject jSONObject2 = objOpt2 instanceof JSONObject ? (JSONObject) objOpt2 : null;
            if (jSONObject2 == null) {
                return new C1447Nx1(AbstractC1329Mu.g("band ", i2, " is not an object"));
            }
            Object objOpt3 = jSONObject2.opt("kind");
            String str = objOpt3 instanceof String ? (String) objOpt3 : null;
            if (AbstractC2894ag3.b(str, "peak")) {
                i = 1;
            } else {
                if (!AbstractC2894ag3.b(str, "high_shelf")) {
                    return new C1447Nx1(AbstractC1329Mu.g("band ", i2, ": kind is not peak or high_shelf"));
                }
                i = 2;
            }
            int i3 = i;
            Double d = d("hz", jSONObject2);
            if (d == null) {
                return new C1447Nx1(AbstractC1329Mu.g("band ", i2, ": hz is not a number"));
            }
            double dDoubleValue2 = d.doubleValue();
            Double d2 = d("db", jSONObject2);
            if (d2 == null) {
                return new C1447Nx1(AbstractC1329Mu.g("band ", i2, ": db is not a number"));
            }
            double dDoubleValue3 = d2.doubleValue();
            Double d3 = d("q", jSONObject2);
            if (d3 == null) {
                return new C1447Nx1(AbstractC1329Mu.g("band ", i2, ": q is not a number"));
            }
            double dDoubleValue4 = d3.doubleValue();
            if (dDoubleValue2 < 40.0d || dDoubleValue2 > 11500.0d) {
                return new C1447Nx1(AbstractC1329Mu.i(b(40.0d), "..", b(11500.0d), AbstractC0094Ax.k("band ", i2, ": hz ", b(dDoubleValue2), " outside ")));
            }
            if (dDoubleValue3 < -18.0d || dDoubleValue3 > 18.0d) {
                return new C1447Nx1(AbstractC1329Mu.i(b(18.0d), "..", b(18.0d), AbstractC0094Ax.k("band ", i2, ": db ", b(dDoubleValue3), " outside -")));
            }
            if (dDoubleValue4 < 0.2d || dDoubleValue4 > 6.0d) {
                return new C1447Nx1(AbstractC1329Mu.i(b(0.2d), "..", b(6.0d), AbstractC0094Ax.k("band ", i2, ": q ", b(dDoubleValue4), " outside ")));
            }
            arrayList.add(new C6567oP2(i3, dDoubleValue2, dDoubleValue3, dDoubleValue4));
        }
        Double d4 = d("gain_db", jSONObject);
        if (d4 == null) {
            return new C1447Nx1("gain_db is not a number");
        }
        double dDoubleValue5 = d4.doubleValue();
        if (dDoubleValue5 < -6.0d || dDoubleValue5 > 12.0d) {
            String strB = b(dDoubleValue5);
            String strB2 = b(-6.0d);
            String strB3 = b(12.0d);
            StringBuilder sbN = AbstractC0094Ax.n("gain_db ", strB, " outside ", strB2, "..");
            sbN.append(strB3);
            return new C1447Nx1(sbN.toString());
        }
        if (jSONObject.has("ceiling")) {
            Double d5 = d("ceiling", jSONObject);
            if (d5 == null) {
                return new C1447Nx1("ceiling is not a number");
            }
            dDoubleValue = d5.doubleValue();
        } else {
            dDoubleValue = C6835pP2.f.c;
        }
        if (dDoubleValue >= 0.5d && dDoubleValue <= 0.95d) {
            double d6 = C6835pP2.f.d;
            return new C1343Mx1(new C6835pP2(arrayList, dDoubleValue5, dDoubleValue));
        }
        String strB4 = b(dDoubleValue);
        String strB5 = b(0.5d);
        String strB6 = b(0.95d);
        StringBuilder sbN2 = AbstractC0094Ax.n("ceiling ", strB4, " outside ", strB5, "..");
        sbN2.append(strB6);
        return new C1447Nx1(sbN2.toString());
    }

    public static C6835pP2 f(InterfaceC1551Ox1 interfaceC1551Ox1) {
        C6835pP2 c6835pP2;
        C1343Mx1 c1343Mx1 = interfaceC1551Ox1 instanceof C1343Mx1 ? (C1343Mx1) interfaceC1551Ox1 : null;
        return (c1343Mx1 == null || (c6835pP2 = c1343Mx1.a) == null) ? C6835pP2.f : c6835pP2;
    }
}
