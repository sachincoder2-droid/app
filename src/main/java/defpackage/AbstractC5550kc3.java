package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: kc3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5550kc3 {
    public static AbstractC5016ic3 a(String str, boolean z) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isISOControl(cCharAt) || cCharAt == 8232 || cCharAt == 8233) {
                return NH1.a;
            }
        }
        String strG = AbstractC2951au1.g(" {2,}", AbstractC5868ln2.s0(str).toString(), " ");
        if (strG.length() < 2) {
            return NH1.d;
        }
        if (strG.length() > 20) {
            return NH1.c;
        }
        ZI2 zi2A = AbstractC2795aJ2.a(strG, z);
        if (zi2A instanceof XI2) {
            return new OH1(((XI2) zi2A).a);
        }
        if (zi2A.equals(YI2.a)) {
            return NH1.b;
        }
        throw new C6288nN();
    }

    public static String b(HF2 hf2, String str) {
        return "early_end=" + hf2.a + " sure=" + String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(hf2.b)}, 1)) + " early_ms=" + hf2.c + " quiet_ms=" + hf2.d + " hold_ms=" + hf2.e + " whole_turn=" + hf2.f + " from=" + str;
    }

    public static JSONObject c(HF2 hf2) {
        return new JSONObject().put("earlyEnd", hf2.a).put("sure", hf2.b).put("earlyMs", hf2.c).put("quietMs", hf2.d).put("holdMs", hf2.e).put("wholeTurn", hf2.f);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    public static HF2 d(JSONObject jSONObject) {
        float f;
        HF2 hf2 = new HF2();
        if (jSONObject == null) {
            return hf2;
        }
        double dOptDouble = jSONObject.optDouble("sure", Double.NaN);
        long jOptLong = jSONObject.optLong("earlyMs", -1L);
        long jOptLong2 = jSONObject.optLong("quietMs", -1L);
        long jOptLong3 = jSONObject.optLong("holdMs", -1L);
        boolean zOptBoolean = jSONObject.has("earlyEnd") ? jSONObject.optBoolean("earlyEnd", true) : true;
        if (Double.isNaN(dOptDouble)) {
            f = 0.92f;
        } else {
            f = (float) dOptDouble;
            if (f < 0.8f || f > 0.99f) {
                f = 0.92f;
            }
        }
        if (250 > jOptLong || jOptLong >= 801) {
            jOptLong = 400;
        }
        long j = jOptLong;
        if (200 > jOptLong2 || jOptLong2 >= 701) {
            jOptLong2 = 300;
        }
        long j2 = jOptLong2;
        if (1500 > jOptLong3 || jOptLong3 >= 8001) {
            jOptLong3 = 3000;
        }
        return new HF2(zOptBoolean, f, j, j2, jOptLong3, jSONObject.has("wholeTurn") && jSONObject.optBoolean("wholeTurn", false));
    }

    public static ArrayList e(String str) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean z2 = false;
            for (String string : AbstractC5868ln2.d0(AbstractC5868ln2.s0(str).toString(), new char[]{' '}, 0, 6)) {
                if (string.length() != 0) {
                    if (AbstractC8011tn2.u(string, "*", false)) {
                        string = string.substring(1);
                        z = true;
                    } else {
                        z = false;
                    }
                    int iK = AbstractC5868ln2.K(string, '*', 0, false, 6);
                    boolean z3 = iK >= 0;
                    if (z3) {
                        string = AbstractC5868ln2.Y(iK, string, iK + 1).toString();
                    }
                    z2 = z2 || z;
                    if (string.length() > 0) {
                        arrayList.add(new C3469cq0(string, z2));
                    }
                    if (z3) {
                    }
                }
            }
            return arrayList;
        }
    }

    public static String f(String str) {
        return AbstractC6552oM.Q(e(str), " ", null, null, C3461co0.s0, 30);
    }
}
