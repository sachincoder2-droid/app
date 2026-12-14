package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: sE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7592sE0 implements InterfaceC0145Bj2, KM1, EN, FE2 {
    public static final boolean d(C0516Ey1 c0516Ey1) {
        C0516Ey1 c0516Ey2 = C6318nU1.e;
        return !AbstractC8011tn2.l(c0516Ey1.b(), ".class", true);
    }

    public static ArrayList e(JSONArray jSONArray) {
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        YB0 yb0D = zb0O.iterator();
        while (yb0D.Q) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(yb0D.a());
            Object c7409rZ1 = null;
            if (jSONObjectOptJSONObject != null) {
                long jOptLong = jSONObjectOptJSONObject.optLong("id");
                C7324rE0 c7324rE0 = EnumC7142qZ1.P;
                String strOptString = jSONObjectOptJSONObject.optString("kind");
                c7324rE0.getClass();
                for (Object obj : EnumC7142qZ1.T) {
                    if (AbstractC2894ag3.b(((EnumC7142qZ1) obj).O, strOptString)) {
                        c7409rZ1 = obj;
                        break;
                    }
                }
                EnumC7142qZ1 enumC7142qZ1 = (EnumC7142qZ1) c7409rZ1;
                if (enumC7142qZ1 == null) {
                    enumC7142qZ1 = EnumC7142qZ1.TASK;
                }
                c7409rZ1 = new C7409rZ1(jOptLong, enumC7142qZ1, jSONObjectOptJSONObject.optString("text"), jSONObjectOptJSONObject.optLong("dueAt"), jSONObjectOptJSONObject.optLong("repeatMinutes"), jSONObjectOptJSONObject.optLong("createdAt"), jSONObjectOptJSONObject.optLong("lastRunAt"), jSONObjectOptJSONObject.optInt("runs"), jSONObjectOptJSONObject.optString("lastOutcome"), jSONObjectOptJSONObject.optLong("owedAt"), jSONObjectOptJSONObject.optLong("startedAt"), jSONObjectOptJSONObject.optLong("deferredAt"), jSONObjectOptJSONObject.optBoolean("active", true), jSONObjectOptJSONObject.optBoolean("ownerProof", false), jSONObjectOptJSONObject.optBoolean("unlockConsent", false), jSONObjectOptJSONObject.optInt("windowFromMin", -1), jSONObjectOptJSONObject.optInt("windowToMin", -1));
            }
            if (c7409rZ1 != null) {
                arrayList.add(c7409rZ1);
            }
        }
        return arrayList;
    }

    public static JSONArray f(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C7409rZ1 c7409rZ1 = (C7409rZ1) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c7409rZ1.a);
            jSONObject.put("kind", c7409rZ1.b.O);
            jSONObject.put("text", c7409rZ1.c);
            jSONObject.put("dueAt", c7409rZ1.d);
            jSONObject.put("repeatMinutes", c7409rZ1.e);
            jSONObject.put("createdAt", c7409rZ1.f);
            jSONObject.put("lastRunAt", c7409rZ1.g);
            jSONObject.put("runs", c7409rZ1.h);
            jSONObject.put("lastOutcome", c7409rZ1.i);
            jSONObject.put("owedAt", c7409rZ1.j);
            jSONObject.put("startedAt", c7409rZ1.k);
            jSONObject.put("deferredAt", c7409rZ1.l);
            jSONObject.put("active", c7409rZ1.m);
            jSONObject.put("ownerProof", c7409rZ1.n);
            jSONObject.put("unlockConsent", c7409rZ1.o);
            jSONObject.put("windowFromMin", c7409rZ1.p);
            jSONObject.put("windowToMin", c7409rZ1.q);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    @Override // defpackage.InterfaceC0145Bj2
    public void a() {
    }

    @Override // defpackage.FE2
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.InterfaceC0145Bj2
    public void b() {
    }

    @Override // defpackage.InterfaceC0145Bj2
    public Object c(String str, InterfaceC4174fU interfaceC4174fU) {
        return new C0556Fi1("ultra: no notes, open register");
    }

    @Override // defpackage.InterfaceC0145Bj2
    public void close() {
    }

    public UN0 g(Context context) {
        UN0 un0 = UN0.f;
        if (un0 == null) {
            synchronized (this) {
                un0 = UN0.f;
                if (un0 == null) {
                    un0 = new UN0(context.getApplicationContext());
                    UN0.f = un0;
                }
            }
        }
        return un0;
    }

    @Override // defpackage.KM1
    public Object get() {
        return new KI2(1);
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        return new C5155j80(c8890x5.f(C5305jh1.class));
    }

    public C9354yo1 i(Context context) {
        C9354yo1 c9354yo1 = C9354yo1.m;
        if (c9354yo1 == null) {
            synchronized (this) {
                c9354yo1 = C9354yo1.m;
                if (c9354yo1 == null) {
                    c9354yo1 = new C9354yo1(context.getApplicationContext());
                    C9354yo1.m = c9354yo1;
                }
            }
        }
        return c9354yo1;
    }

    public HA1 j(Context context) {
        HA1 ha1 = HA1.j;
        if (ha1 == null) {
            synchronized (this) {
                ha1 = HA1.j;
                if (ha1 == null) {
                    ha1 = new HA1(context.getApplicationContext());
                    HA1.j = ha1;
                }
            }
        }
        return ha1;
    }

    public C5730lH1 k(Context context) {
        C5730lH1 c5730lH1 = C5730lH1.a0;
        if (c5730lH1 == null) {
            synchronized (this) {
                c5730lH1 = C5730lH1.a0;
                if (c5730lH1 == null) {
                    c5730lH1 = new C5730lH1(context.getApplicationContext());
                    C5730lH1.a0 = c5730lH1;
                }
            }
        }
        return c5730lH1;
    }

    public C7945tZ1 l(Context context) {
        C7945tZ1 c7945tZ1 = C7945tZ1.f;
        if (c7945tZ1 == null) {
            synchronized (this) {
                c7945tZ1 = C7945tZ1.f;
                if (c7945tZ1 == null) {
                    c7945tZ1 = new C7945tZ1(context.getApplicationContext());
                    C7945tZ1.f = c7945tZ1;
                }
            }
        }
        return c7945tZ1;
    }

    public C2528Yh2 m(Context context) {
        C2528Yh2 c2528Yh2 = C2528Yh2.c;
        if (c2528Yh2 == null) {
            synchronized (this) {
                c2528Yh2 = C2528Yh2.c;
                if (c2528Yh2 == null) {
                    c2528Yh2 = new C2528Yh2(context);
                    C2528Yh2.c = c2528Yh2;
                }
            }
        }
        return c2528Yh2;
    }

    public int n(Object obj) {
        return ((C2002Tg0) obj).c;
    }

    public boolean o(Object obj) {
        return ((C2002Tg0) obj).d;
    }
}
