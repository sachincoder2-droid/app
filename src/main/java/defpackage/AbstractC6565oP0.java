package defpackage;

import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: oP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6565oP0 {
    public volatile String a;
    public final C4273fq1 b;

    public AbstractC6565oP0() {
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(15L, timeUnit);
        this.b = AbstractC0094Ax.c(c4005eq1, 60L, timeUnit, c4005eq1);
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v7, types: [Ed1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8, types: [Ed1] */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String, java.nio.charset.Charset] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static String b(AbstractC6565oP0 abstractC6565oP0, JSONArray jSONArray) throws JSONException {
        ?? r2;
        String message;
        ?? r3;
        ?? D;
        Throwable th;
        String strY;
        int i;
        AbstractC6565oP0 abstractC6565oP1 = abstractC6565oP0;
        String str = "application/json";
        ?? r4 = 0;
        if (!abstractC6565oP0.i()) {
            abstractC6565oP1.a = "no key";
            return null;
        }
        abstractC6565oP1.a = null;
        boolean zH = abstractC6565oP0.h();
        int i2 = 0;
        int i3 = 0;
        boolean z = true;
        while (i3 < 3) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("model", abstractC6565oP0.g());
            if (z) {
                jSONObject.put("temperature", 0.6d);
            }
            Integer numF = abstractC6565oP0.f();
            if (numF != null) {
                jSONObject.put("max_tokens", numF.intValue());
            }
            if (zH) {
                jSONObject.put("reasoning_effort", "medium");
            }
            jSONObject.put("messages", jSONArray);
            String string = jSONObject.toString();
            try {
                KT1 kt1 = new KT1();
                kt1.f(abstractC6565oP0.d());
                kt1.c.g("Authorization", "Bearer " + abstractC6565oP0.c());
                kt1.c.g("Content-Type", "application/json");
                for (Map.Entry entry : abstractC6565oP0.e().entrySet()) {
                    kt1.c((String) entry.getKey(), (String) entry.getValue());
                }
                Pattern pattern = C0432Ed1.d;
                ?? B = AbstractC2983b13.b("application/json");
                Charset charset = SD.a;
                Charset charsetA = B.a(r4);
                if (charsetA == null) {
                    D = AbstractC2983b13.d(B + "; charset=utf-8");
                } else {
                    charset = charsetA;
                    D = B;
                }
                byte[] bytes = string.getBytes(charset);
                int length = bytes.length;
                try {
                    AbstractC5471kJ2.c(bytes.length, i2, length);
                    kt1.d("POST", new NT1(D, length, bytes, 0));
                    abstractC6565oP1 = abstractC6565oP0;
                    try {
                        try {
                            GU1 gu1F = abstractC6565oP1.b.b(kt1.a()).f();
                            try {
                                C6026mO1 c6026mO1 = gu1F.U;
                                if (c6026mO1 != null) {
                                    try {
                                        strY = c6026mO1.y();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str = null;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            AbstractC8254uh3.a(gu1F, th);
                                            throw th3;
                                        }
                                    }
                                } else {
                                    strY = null;
                                }
                                if (strY == null) {
                                    strY = "";
                                }
                                if (gu1F.c()) {
                                    String string2 = AbstractC5868ln2.s0(new JSONObject(strY).getJSONArray("choices").getJSONObject(0).getJSONObject("message").optString("content")).toString();
                                    if (AbstractC8011tn2.o(string2)) {
                                        string2 = null;
                                    }
                                    if (string2 != null) {
                                        AbstractC8254uh3.a(gu1F, null);
                                        return string2;
                                    }
                                    abstractC6565oP1.a = "empty content";
                                    r3 = 0;
                                    AbstractC8254uh3.a(gu1F, null);
                                    return r3;
                                    throw th;
                                }
                                if (gu1F.R != 400 || !z || !AbstractC5868ln2.x(strY, "temperature", true)) {
                                    if (gu1F.R == 400 && zH) {
                                        i = 1;
                                        if (AbstractC5868ln2.x(strY, "reasoning", true)) {
                                            abstractC6565oP1.a = "HTTP 400 on reasoning_effort — retried without it";
                                            zH = false;
                                        }
                                    }
                                    abstractC6565oP1.a = "HTTP " + gu1F.R + ": " + AbstractC5868ln2.p0(120, strY);
                                    AbstractC5868ln2.p0(200, strY);
                                    AbstractC8254uh3.a(gu1F, null);
                                    return null;
                                }
                                abstractC6565oP1.a = "HTTP 400 on temperature — retried without it";
                                i = 1;
                                z = false;
                                AbstractC8254uh3.a(gu1F, null);
                                i3 += i;
                                r4 = 0;
                                i2 = 0;
                            } catch (Throwable th4) {
                                str = null;
                                th = th4;
                            }
                        } catch (Exception e) {
                            e = e;
                            r2 = 0;
                            message = e.getMessage();
                            if (message == null) {
                                message = e.getClass().getSimpleName();
                            }
                            abstractC6565oP1.a = "exception: ".concat(message);
                            r3 = r2;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        r2 = str;
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        abstractC6565oP1.a = "exception: ".concat(message);
                        r3 = r2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    abstractC6565oP1 = abstractC6565oP0;
                }
            } catch (Exception e4) {
                e = e4;
                r2 = r4;
            }
        }
        return r4;
    }

    public final String a(String str, String str2) {
        if (!i()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(j(str));
        jSONArray.put(new JSONObject().put("role", "user").put("content", str2));
        return b(this, jSONArray);
    }

    public abstract String c();

    public abstract String d();

    public Map e() {
        return R50.O;
    }

    public Integer f() {
        return null;
    }

    public abstract String g();

    public boolean h() {
        return false;
    }

    public final boolean i() {
        return !AbstractC8011tn2.o(c());
    }

    public final JSONObject j(String str) {
        JSONObject jSONObjectP = AbstractC0094Ax.p("role", "system");
        return (!AbstractC5868ln2.x(d(), "openrouter.ai", true) || str.length() < 4000) ? jSONObjectP.put("content", str) : jSONObjectP.put("content", new JSONArray().put(AbstractC0094Ax.A("type", "text", "text", str).put("cache_control", new JSONObject().put("type", "ephemeral"))));
    }
}
