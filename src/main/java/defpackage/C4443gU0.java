package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: gU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4443gU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public int T;
    public final /* synthetic */ C4711hU0 U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4443gU0(C4711hU0 c4711hU0, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c4711hU0;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4443gU0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4443gU0(this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Map mapD;
        List listQ0;
        Object nu1;
        Object obj2;
        Object nu2;
        Object nu3;
        Object nu4;
        C5911ly1 c5911ly1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            AbstractC3806e6.c("MACRO tool-enter save_macro");
            C4711hU0 c4711hU0 = this.U;
            String strOptString = this.V.optString("param_example");
            List list = C4711hU0.c;
            c4711hU0.getClass();
            mapD = C4711hU0.d(strOptString);
            this.S = mapD;
            this.T = 1;
            if (R03.b(600L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map map = (Map) this.S;
            Gg3.i(obj);
            mapD = map;
        }
        MayaForegroundService mayaForegroundService = this.U.a.a;
        synchronized (mayaForegroundService.w1) {
            if (!mayaForegroundService.x1) {
                C7866tF2 c7866tF2 = mayaForegroundService.C1;
                if (c7866tF2 == null || System.currentTimeMillis() - ((Number) c7866tF2.Q).longValue() >= 120000) {
                    C3907eU0 c3907eU0 = mayaForegroundService.u1;
                    if (c3907eU0 == null) {
                        c3907eU0 = null;
                    }
                    C3105bU0 c3105bU0G = c3907eU0.g();
                    if (c3105bU0G == null || !(!c3105bU0G.d.isEmpty())) {
                        c3105bU0G = null;
                    }
                    if (c3105bU0G == null) {
                        MayaForegroundService.F2("stop with no active recording and no draft");
                        c5911ly1 = new C5911ly1(Boolean.FALSE, "Abhi koi training chal hi nahi rahi thi — kuch seekhna ho to pehle `record_macro` se training shuru karo, phir steps karke dikhane ke baad save karna.");
                    } else {
                        MayaForegroundService.F2("stop → rescued draft '" + c3105bU0G.a + "' (" + c3105bU0G.d.size() + " steps)");
                        mayaForegroundService.y1 = c3105bU0G.a;
                        mayaForegroundService.z1 = c3105bU0G.b;
                        List listJ = c3105bU0G.f;
                        if (!(!listJ.isEmpty())) {
                            listJ = AbstractC6820pM.j(c3105bU0G.c);
                        }
                        mayaForegroundService.A1 = listJ;
                        synchronized (mayaForegroundService.B1) {
                            mayaForegroundService.B1.clear();
                            mayaForegroundService.B1.addAll(c3105bU0G.d);
                        }
                        mayaForegroundService.x1 = true;
                    }
                } else {
                    MayaForegroundService.F2("duplicate stop ignored — '" + c7866tF2.O + "' already saved (" + c7866tF2.P + " steps)");
                    c5911ly1 = new C5911ly1(Boolean.TRUE, "Pehle hi save kar diya tha — '" + c7866tF2.O + "' ke " + c7866tF2.P + " steps saved hain. Dobara save karne ki zarurat nahi; user ko bas confirm kar do ki task seekh liya.");
                }
            }
            synchronized (mayaForegroundService.B1) {
                listQ0 = AbstractC6552oM.q0(mayaForegroundService.B1);
            }
            try {
                nu1 = MayaForegroundService.q(mayaForegroundService, listQ0);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Throwable thA = OU1.a(nu1);
            if (thA == null) {
                obj2 = nu1;
            } else {
                MayaForegroundService.F2("dedupe failed (" + thA.getClass().getName() + ": " + thA.getMessage() + ") — using raw " + listQ0.size() + " steps");
                obj2 = listQ0;
            }
            List list2 = (List) obj2;
            if (list2.isEmpty()) {
                MayaForegroundService.F2("stop with 0 steps — training kept open");
                c5911ly1 = new C5911ly1(Boolean.FALSE, "Abhi tak koi step record nahi hua, isliye training band nahi ki — pehle koi action karke dikhao (main use step bana lungi), phir save karna.");
            } else {
                try {
                    nu2 = MayaForegroundService.n(mayaForegroundService, list2, mayaForegroundService.A1, mapD);
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                Throwable thA2 = OU1.a(nu2);
                if (thA2 != null) {
                    MayaForegroundService.F2("slot substitution failed (" + thA2.getClass().getName() + ": " + thA2.getMessage() + ") — saving as-is");
                    nu2 = new C8872x11(list2, Q50.O, mayaForegroundService.A1);
                }
                C8872x11 c8872x11 = (C8872x11) nu2;
                List list3 = c8872x11.a;
                try {
                    C3907eU0 c3907eU1 = mayaForegroundService.u1;
                    if (c3907eU1 == null) {
                        c3907eU1 = null;
                    }
                    nu3 = c3907eU1.i(mayaForegroundService.y1, mayaForegroundService.z1, c8872x11.b, list3);
                } catch (Throwable th3) {
                    nu3 = new NU1(th3);
                }
                if (nu3 instanceof NU1) {
                    Throwable thA3 = OU1.a(nu3);
                    MayaForegroundService.F2("SAVE FAILED (" + (thA3 != null ? thA3.getClass().getName() : null) + ": " + (thA3 != null ? thA3.getMessage() : null) + ") — training still open");
                    c5911ly1 = new C5911ly1(Boolean.FALSE, "Save karte waqt ek dikkat aa gayi, isliye training band nahi ki — " + list3.size() + " step surakshit hain. Boss se bolo aur ek baar 'save karo' bolne pe main phir try karungi.");
                } else {
                    int i2 = 0;
                    mayaForegroundService.x1 = false;
                    mayaForegroundService.D1 = 0L;
                    mayaForegroundService.C1 = new C7866tF2(mayaForegroundService.y1, Integer.valueOf(list3.size()), Long.valueOf(System.currentTimeMillis()));
                    MayaForegroundService.F2("SAVED '" + mayaForegroundService.y1 + "' with " + list3.size() + " steps");
                    try {
                        C3907eU0 c3907eU2 = mayaForegroundService.u1;
                        if (c3907eU2 == null) {
                            c3907eU2 = null;
                        }
                        c3907eU2.c();
                    } catch (Throwable unused) {
                    }
                    try {
                        MayaForegroundService.q0(mayaForegroundService, mayaForegroundService.y1, list3.size());
                    } catch (Throwable unused2) {
                    }
                    try {
                        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list3, 10));
                        for (Object obj3 : list3) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                AbstractC6820pM.q();
                                throw null;
                            }
                            arrayList.add(i3 + ") " + MayaForegroundService.V1((C4175fU0) obj3));
                            i2 = i3;
                        }
                        nu4 = AbstractC6552oM.Q(arrayList, "; ", null, null, null, 62);
                    } catch (Throwable th4) {
                        nu4 = new NU1(th4);
                    }
                    Object obj4 = list3.size() + " steps";
                    if (nu4 instanceof NU1) {
                        nu4 = obj4;
                    }
                    String str = (String) nu4;
                    StringBuilder sb = new StringBuilder();
                    if (!c8872x11.b.isEmpty()) {
                        sb.append(" Isme har baar main ye poochhungi (fixed nahi rahega): " + AbstractC6552oM.Q(c8872x11.b, ", ", null, null, null, 62) + ".");
                    }
                    if (true ^ c8872x11.c.isEmpty()) {
                        sb.append(" (Dhyan do: " + AbstractC6552oM.Q(c8872x11.c, ", ", null, null, null, 62) + " ki value kisi step me nahi mili, wo fixed hi rahega — sahi value bata ke dobara sikha sakte ho.)");
                    }
                    if (c8872x11.b.isEmpty() && c8872x11.c.isEmpty()) {
                        sb.append(" Ye task har baar bilkul same chalega (koi badalne wali cheez nahi).");
                    }
                    String string = sb.toString();
                    c5911ly1 = new C5911ly1(Boolean.TRUE, "Seekh liya! 💪 '" + mayaForegroundService.y1 + "' ke " + list3.size() + " steps: " + str + "." + string + " Ye steps user ko ek chhoti line me suna do aur poochho sahi seekha na.");
                }
            }
        }
        return AbstractC0094Ax.r("success", "message", (String) c5911ly1.P, ((Boolean) c5911ly1.O).booleanValue());
    }
}
