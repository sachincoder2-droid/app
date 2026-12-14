package defpackage;

import android.content.Context;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: nm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6398nm0 implements InterfaceC3035bC2 {
    public static final C0432Ed1 d;
    public final Context a;
    public final C4273fq1 b;
    public final List c;

    static {
        Pattern pattern = C0432Ed1.d;
        d = AbstractC2983b13.b("application/json");
    }

    public C6398nm0(Context context) {
        this.a = context;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(15L, timeUnit);
        this.b = AbstractC0094Ax.c(c4005eq1, 25L, timeUnit, c4005eq1);
        this.c = AbstractC6820pM.i("gitlab_list_projects", "gitlab_read_file", "gitlab_write_file", "gitlab_list_issues", "gitlab_create_issue");
    }

    public static KT1 d(String str, String str2) {
        KT1 kt1F = AbstractC6494o8.f(str);
        kt1F.c.g("Authorization", "Bearer ".concat(str2));
        return kt1F;
    }

    public static String f(String str) {
        return AbstractC8011tn2.r(URLEncoder.encode(str, "UTF-8"), "+", "%20", false);
    }

    public static String i(String str) {
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '/');
        return AbstractC7743sn2.k(strT0) != null ? strT0 : f(strT0);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C5862lm0 c5862lm0;
        C6398nm0 c6398nm0;
        String str2;
        JSONObject jSONObject2;
        if (interfaceC4174fU instanceof C5862lm0) {
            c5862lm0 = (C5862lm0) interfaceC4174fU;
            int i = c5862lm0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5862lm0.W = i - Integer.MIN_VALUE;
            } else {
                c5862lm0 = new C5862lm0(this, interfaceC4174fU);
            }
        } else {
            c5862lm0 = new C5862lm0(this, interfaceC4174fU);
        }
        Object objA = c5862lm0.U;
        XU xu = XU.O;
        int i2 = c5862lm0.W;
        if (i2 != 0) {
            if (i2 == 1) {
                JSONObject jSONObject3 = c5862lm0.T;
                String str3 = c5862lm0.S;
                C6398nm0 c6398nm1 = c5862lm0.R;
                Gg3.i(objA);
                str2 = str3;
                jSONObject2 = jSONObject3;
                c6398nm0 = c6398nm1;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        C8179uR c8179uRI = C8179uR.c.I(this.a);
        c5862lm0.R = this;
        c5862lm0.S = str;
        c5862lm0.T = jSONObject;
        c5862lm0.W = 1;
        objA = c8179uRI.a("gitlab", c5862lm0);
        if (objA == xu) {
            return xu;
        }
        c6398nm0 = this;
        str2 = str;
        jSONObject2 = jSONObject;
        String str4 = (String) objA;
        if (str4 == null) {
            return AbstractC0094Ax.r("success", "message", "GitLab connect nahi hai. Settings → Connectors se token daal do.", false);
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C6130mm0 c6130mm0 = new C6130mm0(str2, c6398nm0, str4, jSONObject2, null);
        c5862lm0.R = null;
        c5862lm0.S = null;
        c5862lm0.T = null;
        c5862lm0.W = 2;
        objA = AbstractC5030if3.h(executorC8203uX, c6130mm0, c5862lm0);
        return objA == xu ? xu : objA;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("gitlab_list_projects"), C7854tC2.a("gitlab_read_file"), C7854tC2.a("gitlab_write_file"), C7854tC2.a("gitlab_list_issues"), C7854tC2.a("gitlab_create_issue"));
    }

    public final String e(String str, String str2) {
        String strOptString;
        JSONObject jSONObjectG = g("https://gitlab.com/api/v4/projects/".concat(i(str2)), str);
        if (jSONObjectG == null || (strOptString = jSONObjectG.optString("default_branch")) == null || !(!AbstractC8011tn2.o(strOptString))) {
            return null;
        }
        return strOptString;
    }

    public final JSONObject g(String str, String str2) {
        Object nu1;
        C6026mO1 c6026mO1;
        try {
            GU1 gu1F = this.b.b(d(str, str2).a()).f();
            try {
                nu1 = (gu1F.c() && (c6026mO1 = gu1F.U) != null) ? new JSONObject(c6026mO1.y()) : null;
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

    public final JSONArray h(String str, String str2) {
        Object nu1;
        C6026mO1 c6026mO1;
        try {
            GU1 gu1F = this.b.b(d(str, str2).a()).f();
            try {
                nu1 = (gu1F.c() && (c6026mO1 = gu1F.U) != null) ? new JSONArray(c6026mO1.y()) : null;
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
        return (JSONArray) (nu1 instanceof NU1 ? null : nu1);
    }

    public final JSONObject j(String str, String str2, String str3, JSONObject jSONObject) {
        Object nu1;
        C6026mO1 c6026mO1;
        try {
            KT1 kt1D = d(str2, str3);
            String string = jSONObject.toString();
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
            kt1D.d(str, new NT1(c0432Ed1D, length, bytes, 0));
            GU1 gu1F = this.b.b(kt1D.a()).f();
            try {
                nu1 = (gu1F.c() && (c6026mO1 = gu1F.U) != null) ? new JSONObject(c6026mO1.y()) : null;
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
