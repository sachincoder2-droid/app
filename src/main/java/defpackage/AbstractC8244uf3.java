package defpackage;

import android.view.View;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: uf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8244uf3 {
    public static final InterfaceC6289nN0 a(View view) {
        return (InterfaceC6289nN0) Z42.g(Z42.k(Z42.h(view, IF2.s0), IF2.t0));
    }

    public static CN1 b(String str) {
        Double dI;
        long j = 60000;
        if (AbstractC8011tn2.o(str)) {
            return new CN1(60000L, false);
        }
        C6869pY0 c6869pY0A = AbstractC3697dg3.a(Pattern.compile("retryDelay\"\\s*:\\s*\"(\\d+(?:\\.\\d+)?)s").matcher(str), 0, str);
        Long lValueOf = null;
        if (c6869pY0A != null && (dI = AbstractC7475rn2.i((String) ((C6333nY0) c6869pY0A.a()).get(1))) != null) {
            lValueOf = Long.valueOf((long) (dI.doubleValue() * ((double) 1000)));
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        boolean z = AbstractC5868ln2.x(lowerCase, "perday", false) || AbstractC5868ln2.x(lowerCase, "per day", false) || AbstractC5868ln2.x(lowerCase, "daily", false);
        if (lValueOf != null && !z) {
            j = AbstractC9316yf3.j(lValueOf.longValue(), 5000L, 300000L);
        } else if (z) {
            j = 3600000;
        }
        return new CN1(j, z);
    }

    public static String c(String str) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("error");
            nu1 = null;
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("details")) != null) {
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                ArrayList<JSONArray> arrayList = new ArrayList();
                Iterator it = zb0O.iterator();
                while (((YB0) it).Q) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(((TB0) it).a());
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONArray("violations") : null;
                    if (jSONArrayOptJSONArray2 != null) {
                        arrayList.add(jSONArrayOptJSONArray2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (JSONArray jSONArray : arrayList) {
                    ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArray.length());
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = zb0O2.iterator();
                    while (((YB0) it2).Q) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(((TB0) it2).a());
                        if (jSONObjectOptJSONObject3 != null) {
                            arrayList3.add(jSONObjectOptJSONObject3);
                        }
                    }
                    AbstractC8159uM.u(arrayList3, arrayList2);
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    String strOptString = ((JSONObject) it3.next()).optString("quotaId");
                    if (strOptString.length() == 0) {
                        strOptString = null;
                    }
                    if (strOptString != null) {
                        nu1 = strOptString;
                        break;
                    }
                }
            }
            if (nu1 == null) {
                nu1 = "";
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (String) (nu1 instanceof NU1 ? "" : nu1);
    }

    public static final void d(View view, InterfaceC6289nN0 interfaceC6289nN0) {
        view.setTag(R.id.view_tree_lifecycle_owner, interfaceC6289nN0);
    }

    public abstract void e(byte[] bArr, int i, int i2);
}
