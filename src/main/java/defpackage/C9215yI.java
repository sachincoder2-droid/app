package defpackage;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: yI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9215yI extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9483zI S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9215yI(C9483zI c9483zI, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9483zI;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9215yI) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9215yI(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object c3982ek2;
        Object c3715dk2;
        Gg3.i(obj);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("input", new JSONObject().put("text", this.T));
        JSONObject jSONObjectPut = new JSONObject().put("languageCode", "hi-IN");
        C9483zI c9483zI = this.S;
        jSONObject.put("voice", jSONObjectPut.put("name", c9483zI.b));
        jSONObject.put("audioConfig", new JSONObject().put("audioEncoding", "LINEAR16").put("sampleRateHertz", 24000));
        String string = jSONObject.toString();
        KT1 kt1 = new KT1();
        kt1.f("https://texttospeech.googleapis.com/v1/text:synthesize?key=" + c9483zI.a);
        C0432Ed1 c0432Ed1D = C9483zI.c;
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
        kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
        try {
            GU1 gu1F = C4516gk0.b.b(kt1.a()).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                if (gu1F.c()) {
                    String strOptString = new JSONObject(strY).optString("audioContent");
                    if (strOptString.length() == 0) {
                        C3982ek2 c3982ek3 = new C3982ek2("no audioContent");
                        AbstractC8254uh3.a(gu1F, null);
                        return c3982ek3;
                    }
                    byte[] bArrC = AbstractC8790wh3.c(Base64.decode(strOptString, 0));
                    c3982ek2 = bArrC.length == 0 ? new C3982ek2("empty audio") : new C3447ck2(bArrC, 24000);
                    AbstractC8254uh3.a(gu1F, null);
                    return c3982ek2;
                }
                int i = gu1F.R;
                if (i == 429 || i == 402) {
                    c3715dk2 = new C3715dk2("http " + i, strY);
                } else {
                    c3715dk2 = new C3982ek2("http " + i);
                }
                AbstractC8254uh3.a(gu1F, null);
                return c3715dk2;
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
