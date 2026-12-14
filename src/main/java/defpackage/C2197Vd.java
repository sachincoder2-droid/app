package defpackage;

import java.io.File;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Vd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2197Vd {
    public final String a;
    public final int b;
    public final boolean c;
    public final String d;
    public volatile String e;
    public final C4273fq1 f;

    public /* synthetic */ C2197Vd(int i, int i2, String str, String str2) {
        this((i2 & 4) != 0 ? 2048 : i, str, str2, false);
    }

    public final String a(String str, String str2) {
        return c(str, new JSONArray().put(new JSONObject().put("type", "text").put("text", str2)), this.c);
    }

    public final String b(String str) {
        String str2;
        try {
            d(str);
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("content");
            StringBuilder sb = new StringBuilder();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && AbstractC2894ag3.b(jSONObjectOptJSONObject.optString("type"), "text")) {
                        sb.append(jSONObjectOptJSONObject.optString("text"));
                    }
                }
            }
            String string = AbstractC5868ln2.s0(sb.toString()).toString();
            if (string.length() != 0) {
                return string;
            }
            String strOptString = new JSONObject(str).optString("stop_reason");
            if (AbstractC2894ag3.b(strOptString, "refusal")) {
                str2 = "refused by safety filter";
            } else if (AbstractC8011tn2.o(strOptString)) {
                str2 = "empty content";
            } else {
                str2 = "empty content (stop=" + strOptString + ")";
            }
            this.e = str2;
            return null;
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            this.e = "parse failed: ".concat(message);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0192  */
    /* JADX WARN: Multi-variable type inference failed */
    public final String c(String str, JSONArray jSONArray, boolean z) throws JSONException {
        String message;
        Throwable th;
        String strY;
        JSONArray jSONArray2 = jSONArray;
        if (!(!AbstractC8011tn2.o(this.a))) {
            this.e = "no key";
            return null;
        }
        this.e = null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", this.d);
        jSONObject.put("max_tokens", this.b);
        if (z) {
            JSONObject jSONObjectP = AbstractC0094Ax.p("type", "enabled");
            int i = this.b / 2;
            if (i < 1024) {
                i = 1024;
            }
            jSONObject.put("thinking", jSONObjectP.put("budget_tokens", i));
        }
        if (!AbstractC8011tn2.o(str)) {
            JSONArray jSONArray3 = new JSONArray();
            JSONObject jSONObjectQ = AbstractC0094Ax.q("type", "text", "text", str);
            if (str.length() >= 4000) {
                jSONObjectQ.put("cache_control", new JSONObject().put("type", "ephemeral"));
            }
            jSONObject.put("system", jSONArray3.put(jSONObjectQ));
        }
        jSONObject.put("messages", new JSONArray().put(new JSONObject().put("role", "user").put("content", jSONArray2)));
        String string = jSONObject.toString();
        try {
            KT1 kt1 = new KT1();
            kt1.f("https://api.anthropic.com/v1/messages");
            kt1.c.g("x-api-key", this.a);
            kt1.c.g("anthropic-version", "2023-06-01");
            kt1.c.g("content-type", "application/json");
            Pattern pattern = C0432Ed1.d;
            C0432Ed1 c0432Ed1B = AbstractC2983b13.b("application/json");
            Charset charset = SD.a;
            Charset charsetA = c0432Ed1B.a(null);
            if (charsetA == null) {
                c0432Ed1B = AbstractC2983b13.d(c0432Ed1B + "; charset=utf-8");
            } else {
                charset = charsetA;
            }
            byte[] bytes = string.getBytes(charset);
            int length = bytes.length;
            try {
                try {
                    AbstractC5471kJ2.c(bytes.length, 0, length);
                    kt1.d("POST", new NT1(c0432Ed1B, length, bytes, 0));
                    GU1 gu1F = this.f.b(kt1.a()).f();
                    try {
                        C6026mO1 c6026mO1 = gu1F.U;
                        if (c6026mO1 != null) {
                            try {
                                strY = c6026mO1.y();
                            } catch (Throwable th2) {
                                th = th2;
                                jSONArray2 = null;
                            }
                        } else {
                            strY = null;
                        }
                        if (strY == null) {
                            strY = "";
                        }
                        if (gu1F.c()) {
                            String strB = b(strY);
                            AbstractC8254uh3.a(gu1F, null);
                            return strB;
                        }
                        if (gu1F.R == 400 && z && AbstractC5868ln2.x(strY, "thinking", true)) {
                            String strC = c(str, jSONArray2, false);
                            AbstractC8254uh3.a(gu1F, null);
                            return strC;
                        }
                        this.e = "HTTP " + gu1F.R + ": " + AbstractC5868ln2.p0(160, strY);
                        AbstractC5868ln2.p0(200, strY);
                        AbstractC8254uh3.a(gu1F, null);
                        return null;
                    } catch (Throwable th3) {
                        jSONArray2 = null;
                        th = th3;
                    }
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        AbstractC8254uh3.a(gu1F, th);
                        throw th4;
                    }
                } catch (Exception e) {
                    e = e;
                    jSONArray2 = null;
                    message = e.getMessage();
                    if (message == null) {
                        message = e.getClass().getSimpleName();
                    }
                    this.e = "exception: ".concat(message);
                    return jSONArray2;
                }
            } catch (Exception e2) {
                e = e2;
                message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                this.e = "exception: ".concat(message);
                return jSONArray2;
            }
        } catch (Exception e3) {
            e = e3;
            jSONArray2 = null;
        }
    }

    public final void d(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("usage");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("cache_read_input_tokens", 0);
            int iOptInt2 = jSONObjectOptJSONObject.optInt("cache_creation_input_tokens", 0);
            int iOptInt3 = jSONObjectOptJSONObject.optInt("input_tokens", 0);
            if (iOptInt == 0 && iOptInt2 == 0) {
                return;
            }
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("  CACHE " + this.d + ": read=" + iOptInt + " written=" + iOptInt2 + " uncached=" + iOptInt3);
        } catch (Throwable unused) {
        }
    }

    public C2197Vd(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = AbstractC8011tn2.o(str2) ? "claude-haiku-4-5" : str2;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(15L, timeUnit);
        this.f = AbstractC0094Ax.c(c4005eq1, 90L, timeUnit, c4005eq1);
    }
}
