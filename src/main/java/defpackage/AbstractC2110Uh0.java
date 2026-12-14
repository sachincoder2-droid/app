package defpackage;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: Uh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2110Uh0 {
    public static final List a = AbstractC6820pM.i("google/", "deepseek/", "qwen/", "meta-llama/", "mistralai/", "openai/", "anthropic/", "x-ai/", "nvidia/", "z-ai/", "moonshotai/", "minimax/");
    public static final List b = AbstractC6820pM.i("-code", "coder", "codestral", "devstral");

    public static Long a(String str, String str2) {
        if (str.length() == 0 || str2.length() == 0) {
            return null;
        }
        try {
            return Long.valueOf(LocalDate.parse(AbstractC5868ln2.p0(10, str)).toEpochDay() - LocalDate.parse(AbstractC5868ln2.p0(10, str2)).toEpochDay());
        } catch (Exception unused) {
            return null;
        }
    }

    public static Double b(String str, JSONObject jSONObject) {
        Object objOpt;
        String string;
        String string2;
        if (jSONObject == null || jSONObject.isNull(str) || (objOpt = jSONObject.opt(str)) == null || (string = objOpt.toString()) == null || (string2 = AbstractC5868ln2.s0(string).toString()) == null) {
            return null;
        }
        return AbstractC7475rn2.i(string2);
    }

    public static boolean c(String str) {
        return AbstractC5868ln2.x(str, "openrouter.ai", true);
    }

    public static Set d(JSONArray jSONArray) {
        if (jSONArray == null) {
            return V50.O;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String lowerCase = AbstractC5868ln2.s0(jSONArray.optString(i)).toString().toLowerCase(Locale.ROOT);
            if (lowerCase.length() <= 0) {
                lowerCase = null;
            }
            if (lowerCase != null) {
                linkedHashSet.add(lowerCase);
            }
        }
        return linkedHashSet;
    }
}
