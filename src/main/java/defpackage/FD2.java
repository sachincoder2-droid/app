package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class FD2 {
    public static final GD0 c = new GD0(15);
    public static final Object d = new Object();
    public static volatile FD2 e;
    public final Context a;
    public final SharedPreferences b;

    public FD2(Context context) {
        this.a = context;
        this.b = context.getSharedPreferences("maya_touch_guard", 0);
    }

    public static boolean j() {
        try {
            C9238yN2 c9238yN2 = C9238yN2.a;
            return C9238yN2.F() && C9238yN2.y();
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean a() {
        if (!this.b.getBoolean("god_mode", false)) {
            return false;
        }
        C8930xD2 c8930xD2 = C8930xD2.a;
        return j();
    }

    public final boolean b() {
        return this.b.getBoolean("god_mode", false);
    }

    public final boolean c() {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences.getBoolean("master", false) && sharedPreferences.getBoolean("armed", false);
    }

    public final List d() {
        Object next;
        Object nu1;
        ArrayList arrayList;
        ArrayList arrayList2;
        ED2 ed2;
        Q50 q50 = Q50.O;
        try {
            try {
                String str = Bb3.k(new File(this.a.getFilesDir(), "touch_guard_incidents.json"), C2288Vz2.h0).a;
                if (str == null) {
                    return q50;
                }
                JSONArray jSONArray = new JSONArray(str);
                int i = 0;
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
                ArrayList arrayList3 = new ArrayList();
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(it.a());
                    if (jSONObjectOptJSONObject == null) {
                        q50 = q50;
                        ed2 = null;
                    } else {
                        long jOptLong = jSONObjectOptJSONObject.optLong("at");
                        C6718oz0 c6718oz0 = EnumC8662wD2.P;
                        String strOptString = jSONObjectOptJSONObject.optString("trip");
                        c6718oz0.getClass();
                        Iterator it2 = EnumC8662wD2.W.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!AbstractC2894ag3.b(((EnumC8662wD2) next).O, strOptString));
                        EnumC8662wD2 enumC8662wD2 = (EnumC8662wD2) next;
                        if (enumC8662wD2 == null) {
                            enumC8662wD2 = EnumC8662wD2.MOTION;
                        }
                        int iOptInt = jSONObjectOptJSONObject.optInt("strike", 1);
                        try {
                            nu1 = EnumC8126uD2.valueOf(jSONObjectOptJSONObject.optString("stage"));
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        Object obj = EnumC8126uD2.Q;
                        if (nu1 instanceof NU1) {
                            nu1 = obj;
                        }
                        EnumC8126uD2 enumC8126uD2 = (EnumC8126uD2) nu1;
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("photos");
                        if (jSONArrayOptJSONArray != null) {
                            ZB0 zb0O2 = AbstractC9316yf3.o(i, jSONArrayOptJSONArray.length());
                            arrayList = new ArrayList();
                            YB0 it3 = zb0O2.iterator();
                            while (it3.Q) {
                                String strOptString2 = jSONArrayOptJSONArray.optString(it3.a());
                                if (!(!AbstractC8011tn2.o(strOptString2))) {
                                    strOptString2 = null;
                                }
                                if (strOptString2 != null) {
                                    arrayList.add(strOptString2);
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        List list = arrayList == null ? q50 : arrayList;
                        String strOptString3 = jSONObjectOptJSONObject.optString("place");
                        if (!(!AbstractC8011tn2.o(strOptString3))) {
                            strOptString3 = null;
                        }
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("face_names");
                        if (jSONArrayOptJSONArray2 != null) {
                            ZB0 zb0O3 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
                            ArrayList arrayList4 = new ArrayList();
                            YB0 it4 = zb0O3.iterator();
                            while (it4.Q) {
                                String strOptString4 = jSONArrayOptJSONArray2.optString(it4.a());
                                if (!(!AbstractC8011tn2.o(strOptString4))) {
                                    strOptString4 = null;
                                }
                                if (strOptString4 != null) {
                                    arrayList4.add(strOptString4);
                                }
                            }
                            arrayList2 = arrayList4;
                        } else {
                            arrayList2 = null;
                        }
                        i = 0;
                        ed2 = new ED2(jOptLong, enumC8662wD2, iOptInt, enumC8126uD2, list, strOptString3, arrayList2 == null ? q50 : arrayList2, jSONObjectOptJSONObject.optInt("unknown_faces", 0));
                    }
                    if (ed2 != null) {
                        try {
                            arrayList3.add(ed2);
                        } catch (Exception unused) {
                        }
                    }
                    q50 = q50;
                }
                return arrayList3;
            } catch (Exception unused2) {
                q50 = q50;
            }
        } catch (Exception unused3) {
        }
        return q50;
    }

    public final EnumC7858tD2 e() {
        C7781sx0 c7781sx0 = EnumC7858tD2.Q;
        Object obj = null;
        String string = this.b.getString("sensitivity", null);
        c7781sx0.getClass();
        for (Object obj2 : EnumC7858tD2.T) {
            if (AbstractC2894ag3.b(((EnumC7858tD2) obj2).O, string)) {
                obj = obj2;
                break;
            }
        }
        EnumC7858tD2 enumC7858tD2 = (EnumC7858tD2) obj;
        return enumC7858tD2 == null ? EnumC7858tD2.MEDIUM : enumC7858tD2;
    }

    public final void f(boolean z) {
        SharedPreferences.Editor editorPutBoolean = this.b.edit().putBoolean("armed", z);
        if (z) {
            editorPutBoolean.putLong("armed_at", System.currentTimeMillis()).putInt("strike", 0).putLong("last_trip", 0L).putInt("since_armed", 0);
        } else {
            editorPutBoolean.remove("armed_at");
        }
        editorPutBoolean.apply();
    }

    public final void g(boolean z) {
        AbstractC6494o8.p(this.b, "god_mode", z);
    }

    public final int h() {
        C8930xD2 c8930xD2 = C8930xD2.a;
        return AbstractC9316yf3.i(this.b.getInt("siren_sec", 30), 0, 120);
    }

    public final boolean i() {
        return this.b.getBoolean("stealth", false);
    }

    public final void k(List list) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ED2 ed2 = (ED2) it.next();
                JSONObject jSONObjectPut = new JSONObject().put("at", ed2.a).put("trip", ed2.b.O).put("strike", ed2.c).put("stage", ed2.d.name());
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = ed2.e.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put((String) it2.next());
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("photos", jSONArray2);
                String str = ed2.f;
                if (str == null) {
                    str = "";
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("place", str);
                JSONArray jSONArray3 = new JSONArray();
                Iterator it3 = ed2.g.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put((String) it3.next());
                }
                jSONArray.put(jSONObjectPut3.put("face_names", jSONArray3).put("unknown_faces", ed2.h));
            }
            Bb3.o(new File(this.a.getFilesDir(), "touch_guard_incidents.json"), jSONArray.toString());
        } catch (Exception unused) {
        }
    }
}
