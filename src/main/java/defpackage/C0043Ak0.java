package defpackage;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ak0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0043Ak0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C0147Bk0 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0043Ak0(C0147Bk0 c0147Bk0, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c0147Bk0;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0043Ak0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0043Ak0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object c3982ek2;
        Object c3715dk2;
        Gg3.i(obj);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", "gemini-3.1-flash-tts-preview");
        jSONObject.put("input", this.T);
        jSONObject.put("response_format", new JSONObject().put("type", "audio"));
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        C0147Bk0 c0147Bk0 = this.S;
        jSONObject.put("generation_config", jSONObject2.put("speech_config", jSONArray.put(jSONObject3.put("voice", c0147Bk0.b))));
        String string = jSONObject.toString();
        KT1 kt1F = AbstractC6494o8.f("https://generativelanguage.googleapis.com/v1beta/interactions");
        kt1F.c.a("x-goog-api-key", c0147Bk0.a);
        C0432Ed1 c0432Ed1D = C0147Bk0.c;
        Charset charset = SD.a;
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
        kt1F.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
        try {
            GU1 gu1F = C4516gk0.b.b(kt1F.a()).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                if (!gu1F.c()) {
                    int i = gu1F.R;
                    if (i == 429 || i == 402) {
                        c3715dk2 = new C3715dk2("http " + i, strY);
                    } else {
                        c3715dk2 = new C3982ek2("http " + i);
                    }
                    AbstractC8254uh3.a(gu1F, null);
                    return c3715dk2;
                }
                JSONObject jSONObject4 = new JSONObject(strY);
                String strA = Aa3.a(jSONObject4);
                if (strA == null) {
                    C3982ek2 c3982ek3 = new C3982ek2("no audio in reply");
                    AbstractC8254uh3.a(gu1F, null);
                    return c3982ek3;
                }
                byte[] bArrDecode = Base64.decode(strA, 0);
                if (bArrDecode.length == 0) {
                    C3982ek2 c3982ek4 = new C3982ek2("empty audio");
                    AbstractC8254uh3.a(gu1F, null);
                    return c3982ek4;
                }
                c3982ek2 = new C3447ck2(bArrDecode, Aa3.c(jSONObject4));
                AbstractC8254uh3.a(gu1F, null);
                return c3982ek2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "request failed";
            }
            c3982ek2 = new C3982ek2(message);
        }
    }
}
