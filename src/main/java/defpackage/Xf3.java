package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Xf3 {
    public static ZQ2 a(JSONObject jSONObject) {
        C7057qE0 c7057qE0 = YQ2.P;
        String strOptString = jSONObject.optString("kind");
        c7057qE0.getClass();
        YQ2 yq2U = C7057qE0.u(strOptString);
        if (yq2U == null) {
            return null;
        }
        long jOptLong = jSONObject.optLong("id", 0L);
        if (jOptLong <= 0) {
            return null;
        }
        return new ZQ2(jOptLong, yq2U, jSONObject.optString("what"), jSONObject.optString("needle"), jSONObject.optString("app"), jSONObject.optString("say"), jSONObject.optLong("createdAt", 0L), jSONObject.optLong("expiresAt", Long.MAX_VALUE), jSONObject.optBoolean("once", true), jSONObject.optLong("firedAt", 0L));
    }

    public static int b(int i, int i2, boolean z) {
        int i3 = z ? ((i2 - i) + 360) % 360 : (i2 + i) % 360;
        if (AbstractC5045ii3.a(3, "CameraOrientationUtil")) {
            StringBuilder sbK = AbstractC1329Mu.k(i, i2, "getRelativeImageRotation: destRotationDegrees=", ", sourceRotationDegrees=", ", isOppositeFacing=");
            sbK.append(z);
            sbK.append(", result=");
            sbK.append(i3);
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [NU1] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7 */
    public static List c(String str) {
        ?? nu1;
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("watches");
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
            nu1 = new ArrayList();
            YB0 it = zb0O.iterator();
            while (it.Q) {
                ZQ2 zq2A = a(jSONArray.getJSONObject(it.a()));
                if (zq2A != null) {
                    nu1.add(zq2A);
                }
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        boolean z = nu1 instanceof NU1;
        ?? r1 = nu1;
        if (z) {
            r1 = 0;
        }
        return (List) r1;
    }

    public static int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 90;
        }
        if (i == 2) {
            return 180;
        }
        if (i == 3) {
            return 270;
        }
        throw new IllegalArgumentException(AbstractC6494o8.j("Unsupported surface rotation: ", i));
    }
}
