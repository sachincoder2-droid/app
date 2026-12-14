package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: jw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5368jw2 implements InterfaceC3035bC2 {
    public static final C0432Ed1 d;
    public final Context a;
    public final C4273fq1 b;
    public final List c;

    static {
        Pattern pattern = C0432Ed1.d;
        d = AbstractC2983b13.b("application/json");
    }

    public C5368jw2(Context context) {
        this.a = context;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(15L, timeUnit);
        c4005eq1.e(30L, timeUnit);
        c4005eq1.f(60L, timeUnit);
        this.b = new C4273fq1(c4005eq1);
        this.c = AbstractC6820pM.i("telegram_send_message", "telegram_send_file");
    }

    public static boolean d(NY ny) {
        Object nu1;
        if (!ny.A()) {
            return false;
        }
        try {
            String str = (String) ny.Q;
            if (str == null) {
                str = "";
            }
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null) {
            return true;
        }
        return jSONObject.optBoolean("ok", true);
    }

    public static JSONObject e(NY ny, String str) throws JSONException {
        Object nu1;
        String str2;
        int iZ = ny.A() ? 6 : ny.z();
        Integer num = (Integer) ny.P;
        int iIntValue = num != null ? num.intValue() : 0;
        try {
            String str3 = (String) ny.Q;
            if (str3 == null) {
                str3 = "";
            }
            nu1 = new JSONObject(str3).optString("description");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str4 = (String) nu1;
        String strF = H53.f(3, iZ, null, iIntValue, str4 == null ? "" : str4, false, 36);
        if (!AbstractC8011tn2.o(str)) {
            strF = NK.g(str, " ", strF);
        }
        switch (AbstractC0094Ax.C(iZ)) {
            case 0:
                str2 = "unreachable";
                break;
            case 1:
            case 2:
                str2 = "unauthorized";
                break;
            case 3:
                str2 = "not_found";
                break;
            case 4:
                str2 = "rate_limited";
                break;
            case 5:
            case 7:
                str2 = "error";
                break;
            case 6:
                str2 = "server_down";
                break;
            default:
                throw new C6288nN();
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strF, false);
        if (!AbstractC8011tn2.o(str2)) {
            jSONObjectR.put("_reason", str2);
        }
        return jSONObjectR;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C4834hw2 c4834hw2;
        C5368jw2 c5368jw2;
        String str2;
        JSONObject jSONObject2;
        if (interfaceC4174fU instanceof C4834hw2) {
            c4834hw2 = (C4834hw2) interfaceC4174fU;
            int i = c4834hw2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4834hw2.W = i - Integer.MIN_VALUE;
            } else {
                c4834hw2 = new C4834hw2(this, interfaceC4174fU);
            }
        } else {
            c4834hw2 = new C4834hw2(this, interfaceC4174fU);
        }
        Object objA = c4834hw2.U;
        XU xu = XU.O;
        int i2 = c4834hw2.W;
        if (i2 != 0) {
            if (i2 == 1) {
                JSONObject jSONObject3 = c4834hw2.T;
                String str3 = c4834hw2.S;
                C5368jw2 c5368jw3 = c4834hw2.R;
                Gg3.i(objA);
                str2 = str3;
                jSONObject2 = jSONObject3;
                c5368jw2 = c5368jw3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
        }
        Gg3.i(objA);
        C8179uR c8179uRI = C8179uR.c.I(this.a);
        c4834hw2.R = this;
        c4834hw2.S = str;
        c4834hw2.T = jSONObject;
        c4834hw2.W = 1;
        objA = c8179uRI.a("telegram", c4834hw2);
        if (objA == xu) {
            return xu;
        }
        c5368jw2 = this;
        str2 = str;
        jSONObject2 = jSONObject;
        String str4 = (String) objA;
        if (str4 == null) {
            return AbstractC0094Ax.r("success", "message", "Telegram connect nahi hai. Settings → Connectors se bot token daal do.", false);
        }
        c5368jw2.getClass();
        String strF = C8179uR.c.I(c5368jw2.a).f("telegram", "chat_id");
        if (strF == null) {
            return AbstractC0094Ax.r("success", "message", "Bot ko pata nahi kis chat me bhejna hai. Telegram me apne bot ko koi bhi message bhejo, phir Settings → Connectors → Telegram me 'Detect chat' dabao.", false);
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C5100iw2 c5100iw2 = new C5100iw2(str2, c5368jw2, str4, strF, jSONObject2, null);
        c4834hw2.R = null;
        c4834hw2.S = null;
        c4834hw2.T = null;
        c4834hw2.W = 2;
        objA = AbstractC5030if3.h(executorC8203uX, c5100iw2, c4834hw2);
        return objA == xu ? xu : objA;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("telegram_send_message"), C7854tC2.a("telegram_send_file"));
    }
}
