package defpackage;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: xQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8981xQ1 {
    public static final C7057qE0 f = new C7057qE0(9);
    public static volatile C8981xQ1 g;
    public final Context a;
    public final S72 b;
    public final C2544Yl2 c;
    public final C2544Yl2 d;
    public final C4273fq1 e;

    public C8981xQ1(Context context) {
        this.a = context;
        this.b = S72.g.d(context);
        C2544Yl2 c2544Yl2A = U63.a(null);
        this.c = c2544Yl2A;
        this.d = c2544Yl2A;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(10L, timeUnit);
        this.e = AbstractC0094Ax.c(c4005eq1, 20L, timeUnit, c4005eq1);
    }

    public static final C8177uQ1 a(C8981xQ1 c8981xQ1, JSONObject jSONObject) {
        c8981xQ1.getClass();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("totals");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("referrals");
        C3348cO0 c3348cO0 = new C3348cO0();
        double d = 0.0d;
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            int i = 0;
            while (i < length) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    c3348cO0.add(new C7909tQ1(jSONObjectOptJSONObject2.optString("refereeEmail"), jSONObjectOptJSONObject2.optString("plan"), jSONObjectOptJSONObject2.optDouble("commissionAmount", d), jSONObjectOptJSONObject2.optString("status")));
                }
                i++;
                d = 0.0d;
            }
        }
        return new C8177uQ1(jSONObject.optBoolean("enabled", true), jSONObject.optInt("percent", 10), jSONObject.optInt("minPayout", 200), jSONObject.optString("code"), jSONObject.optString("link"), jSONObjectOptJSONObject.optInt("count", 0), jSONObjectOptJSONObject.optDouble("pending", 0.0d), jSONObjectOptJSONObject.optDouble("approved", 0.0d), jSONObjectOptJSONObject.optDouble("paid", 0.0d), AbstractC6820pM.c(c3348cO0));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(InterfaceC4174fU interfaceC4174fU) {
        C8445vQ1 c8445vQ1;
        C8981xQ1 c8981xQ1;
        C8981xQ1 c8981xQ2;
        C8177uQ1 c8177uQ1;
        if (interfaceC4174fU instanceof C8445vQ1) {
            c8445vQ1 = (C8445vQ1) interfaceC4174fU;
            int i = c8445vQ1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8445vQ1.U = i - Integer.MIN_VALUE;
            } else {
                c8445vQ1 = new C8445vQ1(this, interfaceC4174fU);
            }
        } else {
            c8445vQ1 = new C8445vQ1(this, interfaceC4174fU);
        }
        Object objJ = c8445vQ1.S;
        XU xu = XU.O;
        int i2 = c8445vQ1.U;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                c8981xQ1 = c8445vQ1.R;
                Gg3.i(objJ);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c8981xQ2 = c8445vQ1.R;
                Gg3.i(objJ);
            }
            c8177uQ1 = (C8177uQ1) objJ;
            if (c8177uQ1 != null) {
                C2544Yl2 c2544Yl2 = c8981xQ2.c;
                c2544Yl2.getClass();
                c2544Yl2.j(null, c8177uQ1);
            }
            return ug2;
        }
        Gg3.i(objJ);
        c8445vQ1.R = this;
        c8445vQ1.U = 1;
        objJ = this.b.j(c8445vQ1);
        if (objJ == xu) {
            return xu;
        }
        c8981xQ1 = this;
        String str = (String) objJ;
        if (str.length() == 0) {
            return ug2;
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C8713wQ1 c8713wQ1 = new C8713wQ1(c8981xQ1, str, null);
        c8445vQ1.R = c8981xQ1;
        c8445vQ1.U = 2;
        objJ = AbstractC5030if3.h(executorC8203uX, c8713wQ1, c8445vQ1);
        if (objJ == xu) {
            return xu;
        }
        c8981xQ2 = c8981xQ1;
        c8177uQ1 = (C8177uQ1) objJ;
        if (c8177uQ1 != null) {
            C2544Yl2 c2544Yl3 = c8981xQ2.c;
            c2544Yl3.getClass();
            c2544Yl3.j(null, c8177uQ1);
        }
        return ug2;
    }
}
