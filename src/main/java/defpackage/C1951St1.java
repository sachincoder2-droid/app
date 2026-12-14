package defpackage;

import java.io.InterruptedIOException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: St1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1951St1 implements InterfaceC2526Yh0 {
    public static final C0432Ed1 e;
    public final String a;
    public final String b;
    public final C4273fq1 c;
    public final C4273fq1 d;

    static {
        Pattern pattern = C0432Ed1.d;
        e = AbstractC2983b13.b("application/json");
    }

    public C1951St1(String str, String str2, C4273fq1 c4273fq1) {
        this.a = str2;
        this.b = AbstractC5868ln2.Z(AbstractC5868ln2.v0(AbstractC5868ln2.s0(str).toString(), '/'), "/chat/completions");
        C4005eq1 c4005eq1A = c4273fq1.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c4005eq1A.a(10000L, timeUnit);
        this.c = new C4273fq1(c4005eq1A);
        C4005eq1 c4005eq1A2 = c4273fq1.a();
        c4005eq1A2.a(8000L, timeUnit);
        this.d = new C4273fq1(c4005eq1A2);
    }

    public final String a() {
        C6026mO1 c6026mO1;
        KT1 kt1 = new KT1();
        kt1.f(this.b + "/models?max_price=0&supported_parameters=tools");
        S72.g.getClass();
        String str = this.a;
        if (C3809e62.f(str)) {
            kt1.c.g("Authorization", "Bearer ".concat(str));
        }
        try {
            GU1 gu1F = this.c.b(kt1.a()).f();
            try {
                String strY = (!gu1F.c() || (c6026mO1 = gu1F.U) == null) ? null : c6026mO1.y();
                AbstractC8254uh3.a(gu1F, null);
                return strY;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final EnumC2901ai0 b(String str) throws JSONException {
        C1951St1 c1951St1 = this;
        S72.g.getClass();
        String str2 = c1951St1.a;
        if (!C3809e62.f(str2)) {
            return EnumC2901ai0.V;
        }
        ?? r3 = 0;
        int i = 0;
        boolean z = true;
        while (i < 2) {
            KT1 kt1 = new KT1();
            kt1.f(c1951St1.b + "/chat/completions");
            kt1.c.g("Authorization", "Bearer ".concat(str2));
            kt1.c.g("Content-Type", "application/json");
            kt1.c.g("HTTP-Referer", "https://getmaya.online");
            kt1.c.g("X-Title", "Maya Android");
            JSONObject jSONObjectPut = new JSONObject().put("type", "function").put("function", AbstractC0094Ax.A("name", "set_torch", "description", "Turn the phone's torch (flashlight) on or off.").put("parameters", AbstractC0094Ax.p("type", "object").put("properties", new JSONObject().put("on", AbstractC0094Ax.A("type", "boolean", "description", "true = on, false = off"))).put("required", new JSONArray().put("on"))));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("model", str);
            jSONObject.put("max_tokens", 200);
            jSONObject.put("temperature", (int) r3);
            jSONObject.put("messages", new JSONArray().put(new JSONObject().put("role", "system").put("content", "You control a phone through tools. When the user asks for something a tool does, call that tool. Do not answer in words instead.")).put(new JSONObject().put("role", "user").put("content", "Torch on kar do.")));
            jSONObject.put("tools", new JSONArray().put(jSONObjectPut));
            if (z) {
                jSONObject.put("reasoning", new JSONObject().put("enabled", (boolean) r3));
            }
            String string = jSONObject.toString();
            Charset charset = SD.a;
            C0432Ed1 c0432Ed1D = e;
            if (c0432Ed1D != null) {
                Charset charsetA = c0432Ed1D.a(null);
                if (charsetA == null) {
                    Pattern pattern = C0432Ed1.d;
                    c0432Ed1D = AbstractC6494o8.d(c0432Ed1D, "; charset=utf-8");
                } else {
                    charset = charsetA;
                }
            }
            byte[] bytes = string.getBytes(charset);
            int length = bytes.length;
            int i2 = i;
            AbstractC5471kJ2.c(bytes.length, (long) r3, length);
            kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
            try {
                GU1 gu1F = this.d.b(kt1.a()).f();
                try {
                    int i3 = gu1F.R;
                    C6026mO1 c6026mO1 = gu1F.U;
                    String strY = c6026mO1 != null ? c6026mO1.y() : null;
                    if (strY == null) {
                        strY = "";
                    }
                    String strP0 = AbstractC5868ln2.p0(8000, strY);
                    AbstractC8254uh3.a(gu1F, null);
                    if (!z || ((i3 != 400 && i3 != 422) || !AbstractC5868ln2.x(strP0, "reasoning", true))) {
                        return O93.b(i3, strP0);
                    }
                    i = i2 + 1;
                    z = false;
                    c1951St1 = this;
                    r3 = 0;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(gu1F, th);
                        throw th2;
                    }
                }
            } catch (InterruptedIOException unused) {
                return EnumC2901ai0.R;
            } catch (Exception unused2) {
                return EnumC2901ai0.W;
            }
        }
        return EnumC2901ai0.Q;
    }
}
