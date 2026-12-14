package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Wn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2342Wn0 {
    public static final C2342Wn0 a = new C2342Wn0();

    public static ArrayList a(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("models");
        int length = jSONArray.length();
        if (1 > length || length >= 21) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("manifest lists ", jSONArray.length(), " models").toString());
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length2 = jSONArray.length();
        for (int i = 0; i < length2; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string = AbstractC5868ln2.s0(jSONObject.getString("id")).toString();
            if (!Pattern.compile("[a-z0-9_]{2,32}").matcher(string).matches()) {
                throw new IllegalArgumentException(AbstractC6079mb1.e("bad model id '", string, "'").toString());
            }
            String string2 = AbstractC5868ln2.s0(jSONObject.getString("label")).toString();
            String str2 = string2.length() == 0 ? string : string2;
            String string3 = AbstractC5868ln2.s0(jSONObject.getString("file")).toString();
            String string4 = AbstractC5868ln2.s0(jSONObject.getString("cohort")).toString();
            long j = jSONObject.getLong("bytes");
            long jOptLong = jSONObject.optLong("cohort_bytes", 0L);
            String string5 = AbstractC5868ln2.s0(jSONObject.getString("sha256")).toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string5.toLowerCase(locale);
            C1199Ln0 c1199Ln0 = new C1199Ln0(string, str2, string3, string4, j, jOptLong, lowerCase, AbstractC5868ln2.s0(jSONObject.optString("cohort_sha256", "")).toString().toLowerCase(locale), (float) jSONObject.getDouble("logisticA"), (float) jSONObject.getDouble("logisticB"), jSONObject.optInt("window_sec", 0), AbstractC5868ln2.s0(jSONObject.optString("note", "")).toString());
            if (string3.length() <= 0 || AbstractC5868ln2.y(string3, '/') || AbstractC5868ln2.x(string3, "..", false)) {
                throw new IllegalArgumentException("bad file for ".concat(string).toString());
            }
            if (string4.length() <= 0 || AbstractC5868ln2.y(string4, '/') || AbstractC5868ln2.x(string4, "..", false)) {
                throw new IllegalArgumentException("bad cohort for ".concat(string).toString());
            }
            if (j <= 0) {
                throw new IllegalArgumentException("bad size for ".concat(string).toString());
            }
            if (!Pattern.compile("[0-9a-f]{64}").matcher(lowerCase).matches()) {
                throw new IllegalArgumentException("bad sha256 for ".concat(string).toString());
            }
            arrayList.add(c1199Ln0);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C1199Ln0) it.next()).a);
        }
        if (AbstractC6552oM.t0(arrayList2).size() == arrayList.size()) {
            return arrayList;
        }
        throw new IllegalArgumentException("duplicate model ids".toString());
    }
}
