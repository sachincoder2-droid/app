package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class LM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C5412k6 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LM2(String str, C5412k6 c5412k6, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c5412k6;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((LM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new LM2(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        int i;
        T7 t7;
        Gg3.i(obj);
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        ArrayList arrayList = AbstractC6827pN2.a;
        String str = (String) interfaceC6123mk1.getValue();
        String str2 = this.S;
        String str3 = (String) this.V.getValue();
        C5412k6 c5412k6 = this.T;
        boolean z = c5412k6.e;
        String str4 = c5412k6.m;
        int[] iArrD = AbstractC0094Ax.D(2);
        int length = iArrD.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i = 0;
                break;
            }
            i = iArrD[i2];
            if (PU1.a(i).equals(str4)) {
                break;
            }
            i2++;
        }
        int i3 = i == 0 ? 1 : i;
        String str5 = (String) this.V.getValue();
        X7 x7 = new X7(str, str2, str3, z, i3, AbstractC8011tn2.l(str5, ":free", false) || str5.equals("openrouter/free"), null, null, 0L, null, 960);
        S72.g.getClass();
        if (!C3809e62.f(str2)) {
            return new T7(false, "The API key is empty or has spaces in it.");
        }
        JSONObject jSONObjectPut = AbstractC0094Ax.p("type", "function").put("function", AbstractC0094Ax.A("name", "ping", "description", "Does nothing.").put("parameters", AbstractC0094Ax.p("type", "object").put("properties", new JSONObject())));
        for (int i4 = 0; i4 < 3; i4++) {
            List list = XW1.a;
            JSONObject jSONObjectB = XW1.b(x7.p, x7.o.d, x7.k, x7.d);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("model", x7.b);
            jSONObject.put(x7.o.b, 32);
            jSONObject.put("messages", new JSONArray().put(new JSONObject().put("role", "system").put("content", "Reply with the single word: OK")).put(new JSONObject().put("role", "user").put("content", "ping")));
            jSONObject.put("tools", new JSONArray().put(jSONObjectPut));
            JSONObject jSONObjectF = x7.f();
            if (jSONObjectF != null) {
                jSONObject.put("reasoning", jSONObjectF);
            }
            String str6 = (!x7.l || x7.c || x7.o.a) ? null : "low";
            if (str6 != null) {
                jSONObject.put("reasoning_effort", str6);
            }
            JSONObject jSONObjectG = x7.g();
            if (jSONObjectG != null) {
                jSONObject.put("thinking", jSONObjectG);
            }
            if (jSONObjectB != null) {
                jSONObject.put("provider", jSONObjectB);
            }
            try {
                List list2 = X7.q;
                GU1 gu1F = AbstractC6235n93.c().b(x7.h(jSONObject.toString().getBytes(SD.a), false, x7.a, false)).f();
                try {
                    C6026mO1 c6026mO1 = gu1F.U;
                    String strY = c6026mO1 != null ? c6026mO1.y() : null;
                    if (strY == null) {
                        strY = "";
                    }
                    if (gu1F.c()) {
                        t7 = new T7(true, x7.b + " answered and accepts tools.");
                        AbstractC8254uh3.a(gu1F, null);
                    } else {
                        int iA = XW1.a(gu1F.R, strY, jSONObjectB);
                        if (iA != 0) {
                            x7.o.d = iA;
                            AbstractC8254uh3.a(gu1F, null);
                        } else {
                            LQ1 lq1 = EnumC6297nP0.O;
                            t7 = new T7(false, X7.c(AbstractC2734a52.a(gu1F.R, strY)) + " (HTTP " + gu1F.R + ": " + AbstractC5868ln2.p0(140, X7.d(strY)) + ")");
                            AbstractC8254uh3.a(gu1F, null);
                        }
                    }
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
                    message = e.getClass().getSimpleName();
                }
                t7 = new T7(false, "Could not reach the server: ".concat(message));
            }
            return t7;
        }
        return new T7(false, "The server kept rejecting the request.");
    }
}
