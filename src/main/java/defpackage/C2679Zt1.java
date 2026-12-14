package defpackage;

import java.nio.charset.Charset;
import java.util.Base64;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Zt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2679Zt1 implements InterfaceC6031mP2 {
    public static final C0432Ed1 h;
    public static final C3208br2 i;
    public final String a;
    public final String b;
    public final C1563Pa1 c;
    public final C4273fq1 d;
    public final String e;
    public final String f;
    public String g;

    static {
        Pattern pattern = C0432Ed1.d;
        h = AbstractC2983b13.b("application/json; charset=utf-8");
        i = new C3208br2(EZ0.q0);
    }

    public C2679Zt1(String str, String str2, String str3, String str4, C1563Pa1 c1563Pa1) {
        C4273fq1 c4273fq1 = (C4273fq1) i.getValue();
        this.a = str;
        this.b = str3;
        this.c = c1563Pa1;
        this.d = c4273fq1;
        this.e = "openrouter";
        this.f = AbstractC3708dj.j(AbstractC5868ln2.v0(AbstractC5868ln2.s0(str2).toString(), '/'), "/chat/completions");
        this.g = str4;
    }

    @Override // defpackage.InterfaceC6031mP2
    public final void a() {
    }

    @Override // defpackage.InterfaceC6031mP2
    public final C7095qN2 b(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) throws JSONException {
        S72.g.getClass();
        if (!C3809e62.f(this.a)) {
            return new C7095qN2(600000L, 1, "the key is empty or has whitespace in it");
        }
        C7095qN2 c7095qN2D = d(str, interfaceC0139Bi0, interfaceC0139Bi1);
        if (c7095qN2D == null || c7095qN2D.a != 5 || AbstractC2894ag3.b(this.g, "alloy")) {
            return c7095qN2D;
        }
        this.g = "alloy";
        return d(str, interfaceC0139Bi0, interfaceC0139Bi1);
    }

    @Override // defpackage.InterfaceC6031mP2
    public final int c() {
        return 0;
    }

    public final C7095qN2 d(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) throws JSONException {
        InterfaceC2469Xt interfaceC2469XtW;
        String str2;
        Object nu1;
        KT1 kt1 = new KT1();
        kt1.f(this.f);
        kt1.c.g("Authorization", "Bearer " + this.a);
        String str3 = this.g;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", this.b);
        jSONObject.put("modalities", new JSONArray().put("text").put("audio"));
        jSONObject.put("audio", new JSONObject().put("voice", str3).put("format", "pcm16"));
        jSONObject.put("stream", true);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectP = AbstractC0094Ax.p("role", "system");
        C1563Pa1 c1563Pa1 = this.c;
        jSONObject.put("messages", jSONArray.put(jSONObjectP.put("content", ((C3816e8) c1563Pa1.P).b("actor"))).put(AbstractC0094Ax.p("role", "user").put("content", c1563Pa1.A(str))));
        String string = jSONObject.toString();
        Charset charset = SD.a;
        C0432Ed1 c0432Ed1D = h;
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
        AbstractC5471kJ2.c(bytes.length, 0, length);
        kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
        C4420gO1 c4420gO1B = this.d.b(kt1.a());
        interfaceC0139Bi0.k(c4420gO1B);
        GU1 gu1F = c4420gO1B.f();
        try {
            boolean zC = gu1F.c();
            C6026mO1 c6026mO1 = gu1F.U;
            if (!zC) {
                int i2 = gu1F.R;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                C7095qN2 c7095qN2F = AbstractC7837t83.f(i2, strY);
                AbstractC8254uh3.a(gu1F, null);
                return c7095qN2F;
            }
            if (c6026mO1 != null && (interfaceC2469XtW = c6026mO1.w()) != null) {
                C4368gB1 c4368gB1 = new C4368gB1(interfaceC0139Bi1);
                Base64.Decoder decoder = Base64.getDecoder();
                while (true) {
                    String strR = interfaceC2469XtW.R();
                    if (strR == null) {
                        str2 = null;
                        break;
                    }
                    C3219bu1 c3219bu1B = AbstractC7837t83.b(strR);
                    if (c3219bu1B != null) {
                        str2 = c3219bu1B.b;
                        if (str2 != null) {
                            break;
                        }
                        try {
                            nu1 = decoder.decode(c3219bu1B.a);
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        byte[] bArr = (byte[]) nu1;
                        if (bArr != null) {
                            c4368gB1.d(bArr.length, bArr);
                        }
                    }
                }
                c4368gB1.e();
                if (str2 == null) {
                    AbstractC8254uh3.a(gu1F, null);
                    return null;
                }
                C7095qN2 c7095qN2 = new C7095qN2(6, AbstractC5868ln2.p0(120, str2));
                AbstractC8254uh3.a(gu1F, null);
                return c7095qN2;
            }
            C7095qN2 c7095qN3 = new C7095qN2(6, "no body");
            AbstractC8254uh3.a(gu1F, null);
            return c7095qN3;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC8254uh3.a(gu1F, th2);
                throw th3;
            }
        }
    }

    @Override // defpackage.InterfaceC6031mP2
    public final String getName() {
        return this.e;
    }
}
