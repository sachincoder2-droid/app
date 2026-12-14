package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5124j2 {
    public static final C8289uq0 f = new C8289uq0();
    public static final C0432Ed1 g;
    public static final String h;
    public static volatile C5124j2 i;
    public final Context a;
    public final C3208br2 b = new C3208br2(new Z1(this));
    public final C4273fq1 c;
    public volatile boolean d;
    public volatile InterfaceC0035Ai0 e;

    static {
        Pattern pattern = C0432Ed1.d;
        g = AbstractC2983b13.b("application/json");
        h = AbstractC7291r63.d("V+VWCrcycZxirgL5borwc0v0UBO3ZDfFdPkD9CyL63g=");
    }

    public C5124j2(Context context) {
        this.a = context;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(12L, timeUnit);
        this.c = AbstractC0094Ax.c(c4005eq1, 20L, timeUnit, c4005eq1);
    }

    public static final String a(C5124j2 c5124j2) {
        if (!c5124j2.i()) {
            return null;
        }
        String strC = Jf3.c(c5124j2.h().getString("refresh", null));
        return strC == null ? Jf3.c(c5124j2.h().getString("access", null)) : strC;
    }

    public static final EnumC3086bP1 b(C5124j2 c5124j2, int i2, boolean z) {
        int iC = AbstractC0094Ax.C(Eh3.e(i2, z));
        if (iC == 0) {
            return EnumC3086bP1.R;
        }
        if (iC != 5) {
            if (iC == 2) {
                return EnumC3086bP1.T;
            }
            if (iC != 3) {
                return EnumC3086bP1.S;
            }
        }
        return EnumC3086bP1.Q;
    }

    public static final C5911ly1 c(C5124j2 c5124j2, String str, String str2, JSONObject jSONObject, String str3) {
        c5124j2.getClass();
        try {
            KT1 kt1 = new KT1();
            kt1.f(c5124j2.e() + str2);
            kt1.c.g("Authorization", "Bearer ".concat(str3));
            if (str.equals("POST")) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                String string = jSONObject.toString();
                C0432Ed1 c0432Ed1D = g;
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
            }
            GU1 gu1F = c5124j2.c.b(kt1.a()).f();
            try {
                Integer numValueOf = Integer.valueOf(gu1F.R);
                C6026mO1 c6026mO1 = gu1F.U;
                C5911ly1 c5911ly1 = new C5911ly1(numValueOf, c6026mO1 != null ? c6026mO1.y() : null);
                AbstractC8254uh3.a(gu1F, null);
                return c5911ly1;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static final void d(C5124j2 c5124j2, JSONObject jSONObject) {
        c5124j2.h().edit().putString("access", jSONObject.optString("access")).putString("refresh", jSONObject.optString("refresh", c5124j2.h().getString("refresh", ""))).putString("base_url", c5124j2.e()).apply();
    }

    public static NU1 f(int i2, boolean z) {
        return new NU1(new PN0(Eh3.e(i2, z)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final String e() {
        String str;
        String string = h().getString("base_url", null);
        if (string == null) {
            str = h;
        } else {
            str = AbstractC8011tn2.o(string) ^ true ? string : null;
            if (str == null) {
                str = h;
            }
        }
        return AbstractC5868ln2.v0(str, '/');
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, InterfaceC4174fU interfaceC4174fU) {
        T1 t1;
        if (interfaceC4174fU instanceof T1) {
            t1 = (T1) interfaceC4174fU;
            int i2 = t1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t1.T = i2 - Integer.MIN_VALUE;
            } else {
                t1 = new T1(this, interfaceC4174fU);
            }
        } else {
            t1 = new T1(this, interfaceC4174fU);
        }
        Object objH = t1.R;
        XU xu = XU.O;
        int i3 = t1.T;
        if (i3 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            U1 u1 = new U1(this, str, null);
            t1.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, u1, t1);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((OU1) objH).O;
    }

    public final SharedPreferences h() {
        return (SharedPreferences) this.b.getValue();
    }

    public final boolean i() {
        String string = h().getString("access", null);
        return (string == null || AbstractC8011tn2.o(string) || h().getLong("device_row_id", 0L) <= 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, InterfaceC4174fU interfaceC4174fU) {
        V1 v1;
        if (interfaceC4174fU instanceof V1) {
            v1 = (V1) interfaceC4174fU;
            int i2 = v1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                v1.T = i2 - Integer.MIN_VALUE;
            } else {
                v1 = new V1(this, interfaceC4174fU);
            }
        } else {
            v1 = new V1(this, interfaceC4174fU);
        }
        Object objH = v1.R;
        XU xu = XU.O;
        int i3 = v1.T;
        if (i3 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            W1 w1 = new W1(this, str, null);
            v1.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, w1, v1);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((OU1) objH).O;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        X1 x1;
        if (interfaceC4174fU instanceof X1) {
            x1 = (X1) interfaceC4174fU;
            int i2 = x1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x1.T = i2 - Integer.MIN_VALUE;
            } else {
                x1 = new X1(this, interfaceC4174fU);
            }
        } else {
            x1 = new X1(this, interfaceC4174fU);
        }
        Object objH = x1.R;
        XU xu = XU.O;
        int i3 = x1.T;
        if (i3 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            Y1 y1 = new Y1(this, str, str2, null);
            x1.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, y1, x1);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((OU1) objH).O;
    }

    public final C5911ly1 l(String str, String str2, String str3, JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object nu1;
        try {
            KT1 kt1 = new KT1();
            kt1.f(str3 + str);
            String string = jSONObject.toString();
            C0432Ed1 c0432Ed1D = g;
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
            if (str2 != null) {
                kt1.c.g("Authorization", "Bearer ".concat(str2));
            }
            GU1 gu1F = this.c.b(kt1.a()).f();
            int i2 = gu1F.R;
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (i2 / 100 != 2 || strY == null) {
                    jSONObject2 = null;
                } else {
                    try {
                        nu1 = new JSONObject(strY);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    jSONObject2 = (JSONObject) nu1;
                }
                C5911ly1 c5911ly1 = new C5911ly1(Integer.valueOf(i2), jSONObject2);
                AbstractC8254uh3.a(gu1F, null);
                return c5911ly1;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC8254uh3.a(gu1F, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
            return new C5911ly1(0, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        C3251c2 c3251c2;
        if (interfaceC4174fU instanceof C3251c2) {
            c3251c2 = (C3251c2) interfaceC4174fU;
            int i2 = c3251c2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3251c2.T = i2 - Integer.MIN_VALUE;
            } else {
                c3251c2 = new C3251c2(this, interfaceC4174fU);
            }
        } else {
            c3251c2 = new C3251c2(this, interfaceC4174fU);
        }
        Object objH = c3251c2.R;
        XU xu = XU.O;
        int i3 = c3251c2.T;
        if (i3 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C3519d2 c3519d2 = new C3519d2(this, null, str, str2, str3);
            c3251c2.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c3519d2, c3251c2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((OU1) objH).O;
    }

    public final String o() {
        String string = h().getString("refresh", null);
        if (string == null) {
            return null;
        }
        C5911ly1 c5911ly1L = l("/auth/refresh", null, e(), AbstractC0094Ax.p("refresh", string));
        int iIntValue = ((Number) c5911ly1L.O).intValue();
        JSONObject jSONObject = (JSONObject) c5911ly1L.P;
        if (iIntValue == 401) {
            this.d = true;
            h().edit().clear().apply();
            try {
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.e;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
            } catch (Throwable unused) {
            }
            return null;
        }
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("access", "");
        if (AbstractC8011tn2.o(strOptString)) {
            return null;
        }
        SharedPreferences.Editor editorEdit = h().edit();
        editorEdit.putString("access", strOptString);
        String strOptString2 = jSONObject.optString("refresh");
        String str = AbstractC8011tn2.o(strOptString2) ^ true ? strOptString2 : null;
        if (str != null) {
            editorEdit.putString("refresh", str);
        }
        editorEdit.apply();
        return strOptString;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        C3786e2 c3786e2;
        if (interfaceC4174fU instanceof C3786e2) {
            c3786e2 = (C3786e2) interfaceC4174fU;
            int i2 = c3786e2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3786e2.T = i2 - Integer.MIN_VALUE;
            } else {
                c3786e2 = new C3786e2(this, interfaceC4174fU);
            }
        } else {
            c3786e2 = new C3786e2(this, interfaceC4174fU);
        }
        Object objH = c3786e2.R;
        XU xu = XU.O;
        int i3 = c3786e2.T;
        if (i3 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C4054f2 c4054f2 = new C4054f2(this, null, str, str2, str3);
            c3786e2.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c4054f2, c3786e2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((OU1) objH).O;
    }

    public final String q() {
        String string = h().getString("access", null);
        if (string != null) {
            if (!(!AbstractC8011tn2.o(string))) {
                string = null;
            }
            if (string != null) {
                return NK.g(AbstractC8011tn2.r(AbstractC8011tn2.r(e(), "https://", "wss://", false), "http://", "ws://", false), "/relay/ws?token=", string);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        C4322g2 c4322g2;
        if (interfaceC4174fU instanceof C4322g2) {
            c4322g2 = (C4322g2) interfaceC4174fU;
            int i2 = c4322g2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4322g2.T = i2 - Integer.MIN_VALUE;
            } else {
                c4322g2 = new C4322g2(this, interfaceC4174fU);
            }
        } else {
            c4322g2 = new C4322g2(this, interfaceC4174fU);
        }
        Object objH = c4322g2.R;
        XU xu = XU.O;
        int i3 = c4322g2.T;
        if (i3 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C4590h2 c4590h2 = new C4590h2(this, null, str, str2, str3);
            c4322g2.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c4590h2, c4322g2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((OU1) objH).O;
    }
}
