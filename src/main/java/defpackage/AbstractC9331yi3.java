package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: yi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9331yi3 {
    public static final Integer a(String str, JSONObject jSONObject) {
        Object objOpt = jSONObject.opt(str);
        if (objOpt instanceof Integer) {
            return (Integer) objOpt;
        }
        if (objOpt instanceof Long) {
            Number number = (Number) objOpt;
            long jLongValue = number.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) number.longValue());
            }
        }
        return null;
    }
}
