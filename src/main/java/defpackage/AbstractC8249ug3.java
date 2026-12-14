package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ug3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8249ug3 {
    public static C6986pz0 a;

    public static IA a(String str) {
        Object nu1;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        C8387vC c8387vC = null;
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || !jSONObject.has("v")) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("game");
        if (jSONObjectOptJSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("xs");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("ys");
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("on");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray.length() == 19 && jSONArrayOptJSONArray2.length() == 19 && jSONArrayOptJSONArray3.length() == 19) {
                List list = C4906iC.a;
                int[] iArr = new int[19];
                for (int i = 0; i < 19; i++) {
                    iArr[i] = jSONArrayOptJSONArray.optInt(i);
                }
                int[] iArr2 = new int[19];
                for (int i2 = 0; i2 < 19; i2++) {
                    iArr2[i2] = jSONArrayOptJSONArray2.optInt(i2);
                }
                boolean[] zArr = new boolean[19];
                for (int i3 = 0; i3 < 19; i3++) {
                    zArr[i3] = jSONArrayOptJSONArray3.optBoolean(i3);
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("queenSeat", -1);
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("queenCovered", false);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("turn", 0);
                int iOptInt3 = jSONObjectOptJSONObject.optInt("winner", -1);
                int iOptInt4 = jSONObjectOptJSONObject.optInt("shots", 0);
                if (iOptInt2 >= 0 && iOptInt2 < 2 && -1 <= iOptInt3 && iOptInt3 < 2 && -1 <= iOptInt && iOptInt < 2) {
                    c8387vC = new C8387vC(Arrays.copyOf(iArr, 19), Arrays.copyOf(iArr2, 19), Arrays.copyOf(zArr, 19), iOptInt, zOptBoolean, iOptInt2, iOptInt3, iOptInt4 < 0 ? 0 : iOptInt4);
                }
            }
        }
        C8387vC c8387vC2 = c8387vC;
        C8289uq0 c8289uq0 = EnumC4366gB.T;
        String strOptString = jSONObject.optString("level");
        c8289uq0.getClass();
        EnumC4366gB enumC4366gBY = C8289uq0.y(strOptString);
        if (enumC4366gBY == null) {
            enumC4366gBY = EnumC4366gB.MEDIUM;
        }
        EnumC4366gB enumC4366gB = enumC4366gBY;
        int i4 = AbstractC9316yf3.i(jSONObject.optInt("mySeat", 0), 0, 1);
        int iOptInt5 = jSONObject.optInt("wins", 0);
        int i5 = iOptInt5 < 0 ? 0 : iOptInt5;
        int iOptInt6 = jSONObject.optInt("losses", 0);
        return new IA(enumC4366gB, i4, c8387vC2, i5, iOptInt6 < 0 ? 0 : iOptInt6, jSONObject.optLong("startedAt", 0L));
    }

    public static String b(IA ia) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        jSONObject.put("level", ia.a.O);
        jSONObject.put("mySeat", ia.b);
        jSONObject.put("wins", ia.d);
        jSONObject.put("losses", ia.e);
        jSONObject.put("startedAt", ia.f);
        C8387vC c8387vC = ia.c;
        if (c8387vC != null) {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            for (int i = 0; i < 19; i++) {
                jSONArray.put(c8387vC.a[i]);
                jSONArray2.put(c8387vC.b[i]);
                jSONArray3.put(c8387vC.c[i]);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("xs", jSONArray);
            jSONObject2.put("ys", jSONArray2);
            jSONObject2.put("on", jSONArray3);
            jSONObject2.put("queenSeat", c8387vC.d);
            jSONObject2.put("queenCovered", c8387vC.e);
            jSONObject2.put("turn", c8387vC.f);
            jSONObject2.put("winner", c8387vC.g);
            jSONObject2.put("shots", c8387vC.h);
            jSONObject.put("game", jSONObject2);
        }
        return jSONObject.toString();
    }

    public static C5449kE0 c(JSONObject jSONObject) {
        List list;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("last");
        String strJ = AbstractC0094Ax.j("job_id", jSONObject);
        double dOptDouble = jSONObject.optDouble("seq", 0.0d);
        int i = Double.isNaN(dOptDouble) ? 0 : (int) dOptDouble;
        String strJ2 = AbstractC0094Ax.j("state", jSONObject);
        int iOptInt = jSONObject.optInt("steps", 0);
        String str = null;
        if (jSONArrayOptJSONArray == null) {
            list = Q50.O;
        } else {
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator it = zb0O.iterator();
            while (((YB0) it).Q) {
                String strOptString = jSONArrayOptJSONArray.optString(((TB0) it).a());
                if (!(!AbstractC8011tn2.o(strOptString))) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    arrayList.add(strOptString);
                }
            }
            list = arrayList;
        }
        String strOptString2 = jSONObject.isNull("text") ? "" : jSONObject.optString("text");
        double dOptDouble2 = jSONObject.optDouble("took_sec", 0.0d);
        if (Double.isNaN(dOptDouble2)) {
            dOptDouble2 = 0.0d;
        }
        boolean zOptBoolean = jSONObject.optBoolean("told", false);
        String strOptString3 = jSONObject.isNull("task") ? "" : jSONObject.optString("task");
        if (jSONObject.has("told_req") && !jSONObject.isNull("told_req")) {
            String strJ3 = AbstractC0094Ax.j("told_req", jSONObject);
            if (strJ3.length() != 0) {
                str = strJ3;
            }
        }
        return new C5449kE0(strJ, i, strJ2, iOptInt, list, strOptString2, dOptDouble2, zOptBoolean, strOptString3, str);
    }

    public static boolean d(ArrayList arrayList, ArrayList arrayList2) {
        int i;
        if (arrayList.equals(arrayList2)) {
            return true;
        }
        ArrayList arrayList3 = arrayList.size() <= arrayList2.size() ? arrayList : arrayList2;
        if (arrayList.size() <= arrayList2.size()) {
            arrayList = arrayList2;
        }
        if (arrayList.size() > ((arrayList3.size() * 3) / 2) + 1) {
            return false;
        }
        HashSet hashSetO0 = AbstractC6552oM.o0(arrayList);
        if (arrayList3.isEmpty()) {
            i = 0;
        } else {
            Iterator it = arrayList3.iterator();
            i = 0;
            while (it.hasNext()) {
                if (hashSetO0.contains((String) it.next()) && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        return i * 100 >= arrayList3.size() * 80;
    }
}
