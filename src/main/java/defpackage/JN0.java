package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class JN0 implements InterfaceC3035bC2 {
    public static final C0432Ed1 d;
    public final Context a;
    public final C4273fq1 b;
    public final List c;

    static {
        Pattern pattern = C0432Ed1.d;
        d = AbstractC2983b13.b("application/json");
    }

    public JN0(Context context) {
        this.a = context;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(15L, timeUnit);
        this.b = AbstractC0094Ax.c(c4005eq1, 20L, timeUnit, c4005eq1);
        this.c = AbstractC6820pM.i("linear_my_issues", "linear_create_issue", "linear_list_teams");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        HN0 hn0;
        JN0 jn0;
        String str2;
        JSONObject jSONObject2;
        if (interfaceC4174fU instanceof HN0) {
            hn0 = (HN0) interfaceC4174fU;
            int i = hn0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                hn0.W = i - Integer.MIN_VALUE;
            } else {
                hn0 = new HN0(this, interfaceC4174fU);
            }
        } else {
            hn0 = new HN0(this, interfaceC4174fU);
        }
        Object objA = hn0.U;
        XU xu = XU.O;
        int i2 = hn0.W;
        if (i2 != 0) {
            if (i2 == 1) {
                JSONObject jSONObject3 = hn0.T;
                String str3 = hn0.S;
                JN0 jn1 = hn0.R;
                Gg3.i(objA);
                str2 = str3;
                jSONObject2 = jSONObject3;
                jn0 = jn1;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        C8179uR c8179uRI = C8179uR.c.I(this.a);
        hn0.R = this;
        hn0.S = str;
        hn0.T = jSONObject;
        hn0.W = 1;
        objA = c8179uRI.a("linear", hn0);
        if (objA == xu) {
            return xu;
        }
        jn0 = this;
        str2 = str;
        jSONObject2 = jSONObject;
        String str4 = (String) objA;
        if (str4 == null) {
            return AbstractC0094Ax.r("success", "message", "Linear connect nahi hai. Settings → Connectors se API key daal do.", false);
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        IN0 in0 = new IN0(str2, jn0, str4, jSONObject2, null);
        hn0.R = null;
        hn0.S = null;
        hn0.T = null;
        hn0.W = 2;
        objA = AbstractC5030if3.h(executorC8203uX, in0, hn0);
        return objA == xu ? xu : objA;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("linear_my_issues"), C7854tC2.a("linear_list_teams"), C7854tC2.a("linear_create_issue"));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0084  */
    public final JSONObject d(String str, String str2, JSONObject jSONObject) {
        Object nu1;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("query", str2);
            if (jSONObject != null) {
                jSONObject2.put("variables", jSONObject);
            }
            KT1 kt1 = new KT1();
            kt1.f("https://api.linear.app/graphql");
            kt1.c.g("Authorization", str);
            String string = jSONObject2.toString();
            C0432Ed1 c0432Ed1D = d;
            Charset charset = SD.a;
            if (c0432Ed1D != null) {
                Charset charsetA = c0432Ed1D.a(null);
                if (charsetA == null) {
                    Pattern pattern = C0432Ed1.d;
                    c0432Ed1D = AbstractC2983b13.d(c0432Ed1D + "; charset=utf-8");
                } else {
                    charset = charsetA;
                }
            }
            byte[] bytes = string.getBytes(charset);
            int length = bytes.length;
            AbstractC5471kJ2.c(bytes.length, 0, length);
            kt1.d("POST", new NT1(c0432Ed1D, length, bytes, 0));
            GU1 gu1F = this.b.b(kt1.a()).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                if (c6026mO1 != null) {
                    String strY = c6026mO1.y();
                    if (gu1F.c()) {
                        JSONObject jSONObject3 = new JSONObject(strY);
                        if (jSONObject3.optJSONArray("errors") != null) {
                            nu1 = null;
                        } else {
                            nu1 = jSONObject3.optJSONObject("data");
                        }
                    } else {
                        nu1 = null;
                    }
                } else {
                    nu1 = null;
                }
                AbstractC8254uh3.a(gu1F, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        return (JSONObject) (nu1 instanceof NU1 ? null : nu1);
    }
}
