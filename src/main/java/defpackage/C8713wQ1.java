package defpackage;

import android.provider.Settings;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: wQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8713wQ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8981xQ1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8713wQ1(C8981xQ1 c8981xQ1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8981xQ1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8713wQ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8713wQ1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C8981xQ1 c8981xQ1 = this.S;
        Gg3.i(obj);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("license_key", this.T);
            String string = Settings.Secure.getString(c8981xQ1.a.getContentResolver(), "android_id");
            if (string == null) {
                string = "unknown";
            }
            jSONObject.put("device_id", string);
            KT1 kt1 = new KT1();
            kt1.f(WM0.x + "/api/android/referral");
            String string2 = jSONObject.toString();
            Pattern pattern = C0432Ed1.d;
            C0432Ed1 c0432Ed1B = AbstractC2983b13.b("application/json");
            Charset charset = SD.a;
            Charset charsetA = c0432Ed1B.a(null);
            if (charsetA == null) {
                c0432Ed1B = AbstractC2983b13.d(c0432Ed1B + "; charset=utf-8");
            } else {
                charset = charsetA;
            }
            byte[] bytes = string2.getBytes(charset);
            int length = bytes.length;
            AbstractC5471kJ2.c(bytes.length, 0, length);
            kt1.d("POST", new NT1(c0432Ed1B, length, bytes, 0));
            GU1 gu1F = c8981xQ1.e.b(kt1.a()).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                JSONObject jSONObject2 = new JSONObject(strY);
                if (!jSONObject2.optBoolean("success", false)) {
                    AbstractC8254uh3.a(gu1F, null);
                    return null;
                }
                C8177uQ1 c8177uQ1A = C8981xQ1.a(c8981xQ1, jSONObject2);
                AbstractC8254uh3.a(gu1F, null);
                return c8177uQ1A;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
        e.getMessage();
        return null;
    }
}
