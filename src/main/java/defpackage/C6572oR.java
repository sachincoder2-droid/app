package defpackage;

import java.io.IOException;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: oR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6572oR extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8715wR S;
    public final /* synthetic */ C8179uR T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6572oR(C8715wR c8715wR, C8179uR c8179uR, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c8715wR;
        this.T = c8179uR;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6572oR) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6572oR(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C7750sp1 c7750sp1 = this.S.h;
        if (c7750sp1 != null) {
            String str = c7750sp1.a;
            if (!AbstractC8011tn2.o(str)) {
                String str2 = c7750sp1.d;
                if (!AbstractC8011tn2.o(str2)) {
                    Set set = C8018tp1.a;
                    FU0 fu0 = new FU0();
                    fu0.put("client_id", str);
                    if (!c7750sp1.e.isEmpty()) {
                        fu0.put("scope", AbstractC6552oM.Q(c7750sp1.e, c7750sp1.f, null, null, null, 62));
                    }
                    String strA = C8018tp1.a(fu0.b());
                    C0675Gm0 c0675Gm0 = C8179uR.c;
                    C4966iR c4966iRJ = this.T.j(str2, strA);
                    JSONObject jSONObject = c4966iRJ != null ? c4966iRJ.b : null;
                    if (jSONObject == null) {
                        return new OU1(new NU1(new IOException("network")));
                    }
                    String strOptString = jSONObject.optString("device_code");
                    String strOptString2 = jSONObject.optString("user_code");
                    if (AbstractC8011tn2.o(strOptString) || AbstractC8011tn2.o(strOptString2)) {
                        return new OU1(new NU1(new IllegalStateException(jSONObject.optString("error", "no device code"))));
                    }
                    String strOptString3 = jSONObject.optString("verification_uri");
                    if (AbstractC8011tn2.o(strOptString3)) {
                        strOptString3 = "https://github.com/login/device";
                    }
                    return new OU1(new C4698hR(AbstractC9316yf3.c(jSONObject.optLong("interval", 5L), 1L), jSONObject.optLong("expires_in", 900L), strOptString, strOptString2, strOptString3));
                }
            }
        }
        return new OU1(new NU1(new IllegalStateException("device flow not configured")));
    }
}
