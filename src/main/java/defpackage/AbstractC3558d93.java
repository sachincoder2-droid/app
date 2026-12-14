package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: d93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3558d93 {
    public static volatile boolean a = false;
    public static volatile long b = 0;
    public static volatile String c = "";

    public static C6586oU1 a(int i, C1794Rg0 c1794Rg0) {
        return new C6586oU1(i, c1794Rg0, 0, new C1690Qg0(new C1586Pg0[0]), 0);
    }

    public static final void b(ArrayList arrayList, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObjectPut;
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                if (arrayList.isEmpty()) {
                    jSONObjectPut = AbstractC0094Ax.p("role", "user").put("content", AbstractC6552oM.Q(arrayList, "\n\n", null, null, G1.d0, 30));
                    break;
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        jSONObjectPut = AbstractC0094Ax.p("role", "user").put("content", AbstractC6552oM.Q(arrayList, "\n\n", null, null, G1.d0, 30));
                        break;
                    }
                    if (!(((JSONObject) it.next()).opt("content") instanceof String)) {
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Object objOpt = ((JSONObject) it2.next()).opt("content");
                            if (objOpt instanceof JSONArray) {
                                JSONArray jSONArray3 = (JSONArray) objOpt;
                                int length = jSONArray3.length();
                                for (int i = 0; i < length; i++) {
                                    jSONArray2.put(jSONArray3.get(i));
                                }
                            } else if (objOpt instanceof String) {
                                jSONArray2.put(new JSONObject().put("type", "text").put("text", objOpt));
                            }
                        }
                        jSONObjectPut = new JSONObject().put("role", "user").put("content", jSONArray2);
                        break;
                    }
                }
                jSONArray.put(jSONObjectPut);
            } else {
                jSONArray.put(arrayList.get(0));
            }
        }
        arrayList.clear();
    }

    public static boolean c(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() < 2 || string.charAt(0) != '{') {
            return false;
        }
        int length = string.length();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = string.charAt(i2);
            if (z) {
                if (z2) {
                    z2 = false;
                } else if (cCharAt == '\\') {
                    z2 = true;
                } else if (cCharAt == '\"') {
                    z = false;
                }
            } else if (cCharAt == '\"') {
                z = true;
            } else if (cCharAt == '{' || cCharAt == '[') {
                i++;
            } else if (cCharAt == '}' || cCharAt == ']') {
                i--;
                if (i < 0) {
                    return false;
                }
                if (i == 0 && i2 != string.length() - 1) {
                    return false;
                }
            }
        }
        return i == 0 && !z;
    }
}
