package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Yh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2528Yh2 {
    public static final C7592sE0 b = new C7592sE0();
    public static volatile C2528Yh2 c;
    public final SharedPreferences a;

    public C2528Yh2(Context context) {
        this.a = context.getApplicationContext().getSharedPreferences("maya_social", 0);
    }

    public final List a() {
        try {
            String string = this.a.getString("daily_lines_json", "[]");
            if (string == null) {
                string = "";
            }
            JSONArray jSONArray = new JSONArray(string);
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
            Iterator it = zb0O.iterator();
            while (it.hasNext()) {
                arrayList.add(jSONArray.optString(((TB0) it).a()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!AbstractC8011tn2.o((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        } catch (Exception unused) {
            return Q50.O;
        }
    }

    public final C2632Zh2 b() {
        SharedPreferences sharedPreferences = this.a;
        return new C2632Zh2(sharedPreferences.getInt("daily_hour", 8), sharedPreferences.getInt("daily_min", 0));
    }

    public final List c() {
        try {
            String string = this.a.getString("queue_json", "[]");
            if (string == null) {
                string = "";
            }
            JSONArray jSONArray = new JSONArray(string);
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
            Iterator it = zb0O.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = jSONArray.getJSONObject(((TB0) it).a());
                arrayList.add(new C2424Xh2(jSONObject.optLong("id"), jSONObject.optLong("dueAt"), jSONObject.optString("platform"), jSONObject.optString("destination"), jSONObject.optString("imageUri"), jSONObject.optString("prompt"), jSONObject.optString("caption")));
            }
            return AbstractC6552oM.k0(arrayList, new O92(4));
        } catch (Exception unused) {
            return Q50.O;
        }
    }

    public final void d(long j) throws JSONException {
        List listC = c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (((C2424Xh2) obj).a != j) {
                arrayList.add(obj);
            }
        }
        e(arrayList);
    }

    public final void e(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2424Xh2 c2424Xh2 = (C2424Xh2) it.next();
            c2424Xh2.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c2424Xh2.a);
            jSONObject.put("dueAt", c2424Xh2.b);
            jSONObject.put("platform", c2424Xh2.c);
            jSONObject.put("destination", c2424Xh2.d);
            jSONObject.put("imageUri", c2424Xh2.e);
            jSONObject.put("prompt", c2424Xh2.f);
            jSONObject.put("caption", c2424Xh2.g);
            jSONArray.put(jSONObject);
        }
        this.a.edit().putString("queue_json", jSONArray.toString()).apply();
    }
}
