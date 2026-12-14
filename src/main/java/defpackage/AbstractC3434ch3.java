package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ch3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3434ch3 {
    public static volatile boolean a;
    public static volatile boolean b;

    public static HE a(String str) {
        PX1 px1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("profile")) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("profile");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("rating", 200);
            int i = iOptInt >= 100 ? iOptInt : 100;
            int i2 = 0;
            int iOptInt2 = jSONObjectOptJSONObject.optInt("games", 0);
            int i3 = iOptInt2 < 0 ? 0 : iOptInt2;
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("auto", true);
            List list = O60.k;
            C9471zF c9471zF = new C9471zF(i, i3, zOptBoolean, F63.d(jSONObjectOptJSONObject.optInt("manualElo", 200)), jSONObjectOptJSONObject.optBoolean("coach", false), AbstractC6552oM.t0(e(jSONObjectOptJSONObject.optJSONArray("steps"))), AbstractC6552oM.t0(e(jSONObjectOptJSONObject.optJSONArray("puzzles"))), jSONObjectOptJSONObject.optString("lessonStep", ""));
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("current");
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString = jSONObjectOptJSONObject2.optString("fen", "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1");
                px1 = new PX1(AbstractC8011tn2.o(strOptString) ? "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1" : strOptString, e(jSONObjectOptJSONObject2.optJSONArray("moves")), AbstractC9316yf3.i(jSONObjectOptJSONObject2.optInt("userColour", 0), 0, 1), F63.d(jSONObjectOptJSONObject2.optInt("herElo", 200)), jSONObjectOptJSONObject2.optInt("resignedBy", -1), jSONObjectOptJSONObject2.optLong("startedAt", 0L), jSONObjectOptJSONObject2.optInt("sinceComment", 0));
            } else {
                px1 = null;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("finished");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i4);
                    if (jSONObjectOptJSONObject3 != null) {
                        long jOptLong = jSONObjectOptJSONObject3.optLong("id");
                        String strOptString2 = jSONObjectOptJSONObject3.optString("pgn");
                        List listE = e(jSONObjectOptJSONObject3.optJSONArray("moves"));
                        String strOptString3 = jSONObjectOptJSONObject3.optString("fen", "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1");
                        arrayList.add(new C1159Ld0(jOptLong, strOptString2, listE, AbstractC8011tn2.o(strOptString3) ? "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1" : strOptString3, jSONObjectOptJSONObject3.optString("result"), jSONObjectOptJSONObject3.optString("status"), jSONObjectOptJSONObject3.optLong("endedAt"), jSONObjectOptJSONObject3.optInt("userColour"), jSONObjectOptJSONObject3.optInt("herElo"), jSONObjectOptJSONObject3.optInt("ratingBefore"), jSONObjectOptJSONObject3.optInt("ratingAfter")));
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((C1159Ld0) it.next()).a));
            }
            Long l = (Long) AbstractC6552oM.T(arrayList2);
            ArrayList arrayListG = WW.g(Math.max(1L, (l != null ? l.longValue() : 0L) + 1), arrayList2);
            ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            for (Iterator it2 = arrayList.iterator(); it2.hasNext(); it2 = it2) {
                Object next = it2.next();
                int i5 = i2 + 1;
                if (i2 < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                C1159Ld0 c1159Ld0 = (C1159Ld0) next;
                if (c1159Ld0.a != ((Number) arrayListG.get(i2)).longValue()) {
                    c1159Ld0 = new C1159Ld0(((Number) arrayListG.get(i2)).longValue(), c1159Ld0.b, c1159Ld0.c, c1159Ld0.d, c1159Ld0.e, c1159Ld0.f, c1159Ld0.g, c1159Ld0.h, c1159Ld0.i, c1159Ld0.j, c1159Ld0.k);
                }
                arrayList3.add(c1159Ld0);
                arrayListG = arrayListG;
                i2 = i5;
                px1 = px1;
            }
            return new HE(c9471zF, px1, AbstractC6552oM.m0(50, arrayList3));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(HE he) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        JSONObject jSONObject2 = new JSONObject();
        C9471zF c9471zF = he.a;
        jSONObject2.put("rating", c9471zF.a);
        jSONObject2.put("games", c9471zF.b);
        jSONObject2.put("auto", c9471zF.c);
        jSONObject2.put("manualElo", c9471zF.d);
        jSONObject2.put("coach", c9471zF.e);
        jSONObject2.put("steps", new JSONArray((Collection) AbstractC6552oM.j0(c9471zF.f)));
        jSONObject2.put("puzzles", new JSONArray((Collection) AbstractC6552oM.j0(c9471zF.g)));
        jSONObject2.put("lessonStep", c9471zF.h);
        jSONObject.put("profile", jSONObject2);
        PX1 px1 = he.b;
        if (px1 != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("fen", px1.a);
            jSONObject3.put("moves", new JSONArray((Collection) px1.b));
            jSONObject3.put("userColour", px1.c);
            jSONObject3.put("herElo", px1.d);
            jSONObject3.put("resignedBy", px1.e);
            jSONObject3.put("startedAt", px1.f);
            jSONObject3.put("sinceComment", px1.g);
            jSONObject.put("current", jSONObject3);
        }
        JSONArray jSONArray = new JSONArray();
        for (C1159Ld0 c1159Ld0 : AbstractC6552oM.m0(50, he.c)) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("id", c1159Ld0.a);
            jSONObject4.put("pgn", c1159Ld0.b);
            jSONObject4.put("moves", new JSONArray((Collection) c1159Ld0.c));
            jSONObject4.put("fen", c1159Ld0.d);
            jSONObject4.put("result", c1159Ld0.e);
            jSONObject4.put("status", c1159Ld0.f);
            jSONObject4.put("endedAt", c1159Ld0.g);
            jSONObject4.put("userColour", c1159Ld0.h);
            jSONObject4.put("herElo", c1159Ld0.i);
            jSONObject4.put("ratingBefore", c1159Ld0.j);
            jSONObject4.put("ratingAfter", c1159Ld0.k);
            jSONArray.put(jSONObject4);
        }
        jSONObject.put("finished", jSONArray);
        return jSONObject.toString();
    }

    public static List c(Context context) {
        int i = Build.VERSION.SDK_INT;
        Q50 q50 = Q50.O;
        if (i < 30) {
            return q50;
        }
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return q50;
        }
        String packageName = context.getPackageName();
        List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(packageName, 0, 8);
        ArrayList arrayList = new ArrayList();
        for (Object obj : historicalProcessExitReasons) {
            if (AbstractC2894ag3.b(AbstractC4311g.d(obj).getProcessName(), packageName)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoD = AbstractC4311g.d(it.next());
            arrayList2.add(new C5784lV(applicationExitInfoD.getTimestamp(), applicationExitInfoD.getReason() == 5));
        }
        return arrayList2;
    }

    public static final int d(C7612sJ0 c7612sJ0, EnumC1855Rv1 enumC1855Rv1) {
        return (int) (enumC1855Rv1 == EnumC1855Rv1.O ? c7612sJ0.q & 4294967295L : c7612sJ0.q >> 32);
    }

    public static List e(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Q50.O;
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0O.iterator();
        while (it.Q) {
            String strOptString = jSONArray.optString(it.a());
            if (!(!AbstractC8011tn2.o(strOptString))) {
                strOptString = null;
            }
            if (strOptString != null) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    public static int f(Object obj) {
        return (int) (((long) Integer.rotateLeft((int) (((long) (obj == null ? 0 : obj.hashCode())) * (-862048943)), 15)) * 461845907);
    }
}
