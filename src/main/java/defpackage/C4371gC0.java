package defpackage;

import android.content.Context;
import android.provider.Settings;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: gC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4371gC0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4371gC0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C4371gC0 c4371gC0 = (C4371gC0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c4371gC0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4371gC0 c4371gC0 = new C4371gC0(this.T, interfaceC4174fU);
        c4371gC0.S = obj;
        return c4371gC0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        Context context = this.T;
        try {
            JSONObject jSONObject = new JSONObject();
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string == null) {
                string = "unknown";
            }
            jSONObject.put("device_id", string);
            jSONObject.put("app_version", "5.2.73");
            int[] iArr = C4103fC0.a;
            String strD = C4103fC0.d(context);
            Object obj2 = "";
            if (strD == null) {
                strD = "";
            }
            jSONObject.put("signature_hash", strD);
            jSONObject.put("tamper", C4103fC0.c);
            C3639dU c3639dU = AbstractC4639hC0.a;
            try {
                nu1 = new URI(WM0.x).getHost();
                if (nu1 == null) {
                    nu1 = "";
                }
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (!(nu1 instanceof NU1)) {
                obj2 = nu1;
            }
            jSONObject.put("license_host", (String) obj2);
            KT1 kt1 = new KT1();
            kt1.f(AbstractC7291r63.d("V+VWCrcycZxirgL5borwc0v0UBO3ZDfFdPkD9CyL63g=").concat("/telemetry/integrity"));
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
            ((C4273fq1) AbstractC4639hC0.b.getValue()).b(kt1.a()).f().close();
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
