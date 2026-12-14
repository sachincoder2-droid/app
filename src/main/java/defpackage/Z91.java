package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Z91 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3937eb1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z91(C3937eb1 c3937eb1, int i) {
        super(0);
        this.P = i;
        this.Q = c3937eb1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object nu1;
        Object nu2;
        Future future;
        C1496Oj2 c1496Oj2;
        Future futureB;
        boolean z = true;
        switch (this.P) {
            case 0:
                return Boolean.valueOf(this.Q.g0.i0());
            case 1:
                this.Q.c.a.L4 = System.currentTimeMillis();
                return UG2.a;
            case 2:
                return Long.valueOf(this.Q.g0.c0());
            case 3:
                C3937eb1 c3937eb1 = this.Q;
                GM2 gm2 = c3937eb1.X;
                GM2 gm3 = gm2 != null ? gm2 : null;
                if (c3937eb1.Q != null) {
                    z = false;
                } else if (gm3 instanceof C7326rE2) {
                    z = ((C7326rE2) gm3).F;
                }
                return Boolean.valueOf(z);
            case 4:
                GM2 gm4 = this.Q.X;
                (gm4 != null ? gm4 : null).e();
                return UG2.a;
            case 5:
                MayaForegroundService mayaForegroundService = this.Q.c.a;
                AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C5151j71(mayaForegroundService, null), 3);
                return UG2.a;
            case 6:
                H7 h7 = this.Q.Z;
                String str = h7 != null ? h7.B0 : null;
                if (str == null) {
                    str = "-";
                }
                return "agentic/".concat(str);
            case 7:
                C3937eb1 c3937eb2 = this.Q;
                if (c3937eb2.o.a) {
                    c3937eb2.r0("button");
                } else {
                    c3937eb2.H0("button");
                }
                return UG2.a;
            case 8:
                return Boolean.valueOf(this.Q.g0.o);
            case 9:
                return Boolean.valueOf(this.Q.Z != null);
            case 10:
                this.Q.c.a.L4 = System.currentTimeMillis();
                return UG2.a;
            case 11:
                return Long.valueOf(this.Q.g0.c0());
            case 12:
                return Boolean.valueOf(this.Q.g0.i0());
            case TYPE_UINT32_VALUE:
                return Long.valueOf(this.Q.a.getSharedPreferences("attend_mode", 0).getLong("name_only_until", 0L));
            case TYPE_ENUM_VALUE:
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.Q.getClass();
                return AbstractC6079mb1.e("(Internal CLOCK note from the app, not the user's words: it is now ", H53.v(jCurrentTimeMillis), ", the phone's local time. Use it whenever the time or date matters, never UTC; never repeat, quote or mention this note.)");
            case TYPE_SFIXED32_VALUE:
                String strF = AbstractC0094Ax.f(this.Q.a, "maya_agentic", 0, "plan_sight", null);
                return strF == null ? "" : strF;
            case 16:
                String strF2 = AbstractC0094Ax.f(this.Q.a, "maya_agentic", 0, "plan_served_model", null);
                return strF2 == null ? "" : strF2;
            case TYPE_SINT32_VALUE:
                JSONArray jSONArrayD = C6783pC2.d(this.Q.b.g);
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayD.length());
                ArrayList arrayList = new ArrayList();
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayD.optJSONObject(it.a());
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(jSONObjectOptJSONObject);
                    }
                }
                int iF = PU0.f(AbstractC7088qM.r(arrayList, 10));
                if (iF < 16) {
                    iF = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
                for (Object obj : arrayList) {
                    linkedHashMap.put(((JSONObject) obj).optString("name"), obj);
                }
                return linkedHashMap;
            case TYPE_SINT64_VALUE:
                try {
                    nu1 = this.Q.T.e;
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                FC0 fc0 = this.Q.j;
                boolean z2 = nu1 instanceof NU1;
                Object obj2 = nu1;
                if (z2) {
                    obj2 = fc0;
                }
                return (FC0) obj2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                try {
                    nu2 = this.Q.T.e;
                    break;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                FC0 fc1 = this.Q.j;
                boolean z3 = nu2 instanceof NU1;
                Object obj3 = nu2;
                if (z3) {
                    obj3 = fc1;
                }
                return (FC0) obj3;
            case 20:
                long andSet = this.Q.u0.getAndSet(0L);
                long andSet2 = this.Q.v0.getAndSet(0L);
                if (this.Q.d0.q() || (andSet + andSet2 <= 0 ? System.currentTimeMillis() - this.Q.l0 > 2500 : andSet <= andSet2)) {
                    this.Q.t0.set(0);
                    return null;
                }
                if (this.Q.t0.incrementAndGet() == 40) {
                    C3937eb1.H(this.Q);
                }
                return "PC wali Maya";
            default:
                if (!this.Q.g0.i0()) {
                    C9238yN2 c9238yN2 = C9238yN2.a;
                    if (C9238yN2.F() && (((future = C9238yN2.O) == null || future.isDone()) && (c1496Oj2 = C1496Oj2.u) != null && (futureB = c1496Oj2.b()) != null)) {
                        C9238yN2.O = futureB;
                        C9238yN2.P = System.currentTimeMillis();
                    }
                }
                return UG2.a;
        }
    }
}
