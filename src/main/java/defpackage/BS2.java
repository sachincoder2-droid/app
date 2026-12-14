package defpackage;

import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class BS2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BS2(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
    }

    public static final String x(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("displayValue") : null;
        return strOptString == null ? "" : strOptString;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BS2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BS2(this.S, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Double d;
        JSONObject jSONObjectOptJSONObject;
        Gg3.i(obj);
        String strH = AbstractC1329Mu.h("https://www.googleapis.com/pagespeedonline/v5/runPagespeed?strategy=mobile&category=performance&url=", URLEncoder.encode(this.S, "UTF-8"));
        try {
            C4273fq1 c4273fq1 = (C4273fq1) FS2.c.getValue();
            KT1 kt1 = new KT1();
            kt1.f(strH);
            GU1 gu1F = c4273fq1.b(kt1.a()).f();
            try {
                if (!gu1F.c()) {
                    AbstractC8254uh3.a(gu1F, null);
                    return null;
                }
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                JSONObject jSONObjectOptJSONObject2 = new JSONObject(strY).optJSONObject("lighthouseResult");
                if (jSONObjectOptJSONObject2 == null) {
                    AbstractC8254uh3.a(gu1F, null);
                    return null;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("audits");
                if (jSONObjectOptJSONObject3 == null) {
                    AbstractC8254uh3.a(gu1F, null);
                    return null;
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("categories");
                if (jSONObjectOptJSONObject4 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("performance")) == null) {
                    d = null;
                } else {
                    if (!jSONObjectOptJSONObject.has("score") || jSONObjectOptJSONObject.isNull("score")) {
                        jSONObjectOptJSONObject = null;
                    }
                    if (jSONObjectOptJSONObject != null) {
                        d = new Double(jSONObjectOptJSONObject.optDouble("score"));
                    } else {
                        d = null;
                    }
                }
                Integer num = d != null ? new Integer((int) (d.doubleValue() * ((double) 100))) : null;
                String strX = x("largest-contentful-paint", jSONObjectOptJSONObject3);
                C5320jk2 c5320jk2 = new C5320jk2(num, strX, x("cumulative-layout-shift", jSONObjectOptJSONObject3), x("total-blocking-time", jSONObjectOptJSONObject3));
                if (num == null && !(!AbstractC8011tn2.o(strX))) {
                    c5320jk2 = null;
                }
                AbstractC8254uh3.a(gu1F, null);
                return c5320jk2;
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
        return null;
    }
}
