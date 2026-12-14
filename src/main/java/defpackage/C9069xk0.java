package defpackage;

import java.nio.charset.Charset;
import java.util.Base64;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: xk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9069xk0 implements InterfaceC6031mP2 {
    public static final C0432Ed1 i;
    public final String a;
    public final String b;
    public final String c;
    public final C4273fq1 d;
    public final String e;
    public final int f;
    public String g;
    public String h;

    static {
        Pattern pattern = C0432Ed1.d;
        i = AbstractC2983b13.b("application/json; charset=utf-8");
    }

    public C9069xk0(String str, String str2, String str3, String str4) {
        EnumC9337yk0 enumC9337yk0;
        C4273fq1 c4273fq1 = C4516gk0.b;
        this.a = str;
        this.b = str2;
        this.c = "Aoede";
        this.d = c4273fq1;
        this.e = "gemini-tts";
        EnumC9337yk0[] enumC9337yk0ArrValues = EnumC9337yk0.values();
        int length = enumC9337yk0ArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                enumC9337yk0 = null;
                break;
            }
            enumC9337yk0 = enumC9337yk0ArrValues[i2];
            if (AbstractC2894ag3.b(enumC9337yk0.O, str2)) {
                break;
            } else {
                i2++;
            }
        }
        this.f = enumC9337yk0 != null ? enumC9337yk0.Q : false ? 0 : 240;
        Set set = AbstractC9605zk0.a;
        this.g = AbstractC9605zk0.a.contains(str3) ? this.c : str3;
        this.h = str4;
    }

    @Override // defpackage.InterfaceC6031mP2
    public final void a() {
    }

    @Override // defpackage.InterfaceC6031mP2
    public final C7095qN2 b(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) throws JSONException {
        C7095qN2 c7095qN2D = d(str, interfaceC0139Bi0, interfaceC0139Bi1);
        if (c7095qN2D != null && c7095qN2D.a == 5 && AbstractC8011tn2.u(c7095qN2D.b, "http 400", false) && this.h.length() > 0) {
            this.h = "";
            c7095qN2D = d(str, interfaceC0139Bi0, interfaceC0139Bi1);
        }
        if (c7095qN2D == null || c7095qN2D.a != 5 || !AbstractC8011tn2.u(c7095qN2D.b, "http 400", false)) {
            return c7095qN2D;
        }
        String str2 = this.g;
        String str3 = this.c;
        if (AbstractC2894ag3.b(str2, str3)) {
            return c7095qN2D;
        }
        this.g = str3;
        return d(str, interfaceC0139Bi0, interfaceC0139Bi1);
    }

    @Override // defpackage.InterfaceC6031mP2
    public final int c() {
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x013f  */
    public final C7095qN2 d(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) throws JSONException {
        InterfaceC2469Xt interfaceC2469XtW;
        Object nu1;
        JSONObject jSONObject;
        Object nu2;
        KT1 kt1 = new KT1();
        Set set = AbstractC9605zk0.a;
        kt1.f("https://generativelanguage.googleapis.com/v1beta/models/" + this.b + ":streamGenerateContent?alt=sse");
        kt1.c.g("x-goog-api-key", this.a);
        String str2 = this.g;
        String str3 = this.h;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("contents", new JSONArray().put(new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", str)))));
        JSONObject jSONObjectPut = new JSONObject().put("voiceConfig", new JSONObject().put("prebuiltVoiceConfig", new JSONObject().put("voiceName", str2)));
        if (!AbstractC8011tn2.o(str3)) {
            jSONObjectPut.put("languageCode", str3);
        }
        jSONObject2.put("generationConfig", new JSONObject().put("responseModalities", new JSONArray().put("AUDIO")).put("speechConfig", jSONObjectPut));
        String string = jSONObject2.toString();
        Charset charset = SD.a;
        C0432Ed1 c0432Ed1D = i;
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
                C7095qN2 c7095qN2C = AbstractC9605zk0.c(i2, strY);
                AbstractC8254uh3.a(gu1F, null);
                return c7095qN2C;
            }
            if (c6026mO1 != null && (interfaceC2469XtW = c6026mO1.w()) != null) {
                C4368gB1 c4368gB1 = new C4368gB1(interfaceC0139Bi1);
                Base64.Decoder decoder = Base64.getDecoder();
                while (true) {
                    String strR = interfaceC2469XtW.R();
                    if (strR == null) {
                        c4368gB1.e();
                        AbstractC8254uh3.a(gu1F, null);
                        return null;
                    }
                    Set set2 = AbstractC9605zk0.a;
                    if (AbstractC8011tn2.u(strR, "data:", false)) {
                        String string2 = AbstractC5868ln2.s0(strR.substring(5)).toString();
                        if (string2.length() == 0 || string2.equals("[DONE]")) {
                            jSONObject = null;
                        } else {
                            try {
                                nu1 = new JSONObject(string2);
                            } catch (Throwable th) {
                                nu1 = new NU1(th);
                            }
                            if (nu1 instanceof NU1) {
                                nu1 = null;
                            }
                            jSONObject = (JSONObject) nu1;
                        }
                    } else {
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        Iterator it = AbstractC9605zk0.a(jSONObject).iterator();
                        while (it.hasNext()) {
                            try {
                                nu2 = decoder.decode((String) it.next());
                            } catch (Throwable th2) {
                                nu2 = new NU1(th2);
                            }
                            if (nu2 instanceof NU1) {
                                nu2 = null;
                            }
                            byte[] bArr = (byte[]) nu2;
                            if (bArr != null) {
                                c4368gB1.d(bArr.length, bArr);
                            }
                        }
                    }
                }
            }
            C7095qN2 c7095qN2 = new C7095qN2(6, "no body");
            AbstractC8254uh3.a(gu1F, null);
            return c7095qN2;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC8254uh3.a(gu1F, th3);
                throw th4;
            }
        }
    }

    @Override // defpackage.InterfaceC6031mP2
    public final String getName() {
        return this.e;
    }
}
