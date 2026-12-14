package defpackage;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: im0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5059im0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5594km0 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5059im0(C5594km0 c5594km0, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5594km0;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5059im0) r((InterfaceC4174fU) obj2, (C0359Dl0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5059im0 c5059im0 = new C5059im0(this.T, this.U, interfaceC4174fU);
        c5059im0.S = obj;
        return c5059im0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object c1918Sl0;
        Object c1814Rl0;
        Gg3.i(obj);
        C0359Dl0 c0359Dl0 = (C0359Dl0) this.S;
        List list = C5594km0.e;
        C5594km0 c5594km0 = this.T;
        c5594km0.getClass();
        String strG = C0359Dl0.g(c0359Dl0, this.U);
        C3186bm0 c3186bm0F = c5594km0.f();
        C2646Zl0 c2646Zl0L = c3186bm0F.l(strG);
        C2022Tl0 c2022Tl0 = C2022Tl0.b;
        if (c2646Zl0L == null) {
            c1918Sl0 = c2022Tl0;
        } else {
            C8537vl0 c8537vl0 = c0359Dl0.a;
            String str = c2646Zl0L.b;
            Pa3 pa3J = C3186bm0.j(c8537vl0, strG, str);
            if (pa3J instanceof C1502Ol0) {
                String str2 = ((C1502Ol0) pa3J).a;
                String str3 = c2646Zl0L.c;
                if (AbstractC2894ag3.b(str2, str3)) {
                    c1918Sl0 = new C2126Ul0(str2);
                } else {
                    C1087Kl0 c1087Kl0A = c3186bm0F.a(strG);
                    if (c1087Kl0A.d) {
                        c1918Sl0 = new C1918Sl0(strG.concat(" me 4000 se zyada files hain — main pakka nahi kar sakti ki yahan koi local badlaav pada hai ya nahi, aur pull poora folder replace karta hai. Isliye ruk gayi. Chahiye to github_discard_clone karke dobara clone karo."));
                    } else if (c1087Kl0A.b()) {
                        Ma3 ma3B = c3186bm0F.b(c8537vl0, strG, c2646Zl0L.b, str2, true);
                        if (ma3B instanceof C1191Ll0) {
                            c1814Rl0 = new C2230Vl0(str3, ((C1191Ll0) ma3B).b, str2);
                        } else if (ma3B instanceof C1398Nl0) {
                            c1814Rl0 = new C1814Rl0(str3, str2, ((C1398Nl0) ma3B).a);
                        } else {
                            if (!(ma3B instanceof C1294Ml0)) {
                                throw new C6288nN();
                            }
                            c1918Sl0 = new C1918Sl0(((C1294Ml0) ma3B).a);
                        }
                        c1918Sl0 = c1814Rl0;
                    } else {
                        c1918Sl0 = new C1814Rl0(str3, str2, c1087Kl0A);
                    }
                }
            } else if (pa3J.equals(C1710Ql0.a)) {
                c1918Sl0 = new C1918Sl0(AbstractC6079mb1.e("'", str, "' branch GitHub pe mili nahi. Ya to repo/branch delete ho gayi, ya token ke paas is repo ka access nahi hai — GitHub dono ke liye 404 hi bhejta hai. Phone ki copy jaisi thi waisi hai."));
            } else {
                if (!(pa3J instanceof C1606Pl0)) {
                    throw new C6288nN();
                }
                c1918Sl0 = new C1918Sl0(NK.h(new StringBuilder(), ((C1606Pl0) pa3J).a, " Phone ki copy ko main chhui bhi nahi."));
            }
        }
        if (c1918Sl0 instanceof C2126Ul0) {
            String str4 = ((C2126Ul0) c1918Sl0).b;
            return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(strG, " pehle se up to date hai (", AbstractC5868ln2.p0(7, str4 != null ? str4 : ""), "). Kuch naya nahi aaya."), true);
        }
        if (c1918Sl0 instanceof C2230Vl0) {
            C2230Vl0 c2230Vl0 = (C2230Vl0) c1918Sl0;
            String str5 = c2230Vl0.b;
            if (str5 == null) {
                str5 = "";
            }
            String strP0 = AbstractC5868ln2.p0(7, str5);
            String str6 = c2230Vl0.c;
            StringBuilder sbC = AbstractC2868ab2.c(strG, " update ho gaya - ", strP0, " se ", AbstractC5868ln2.p0(7, str6 != null ? str6 : ""));
            sbC.append(" tak, ");
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(sbC, c2230Vl0.d, " files aayi hain."), true);
        }
        if (!(c1918Sl0 instanceof C1814Rl0)) {
            if (c1918Sl0.equals(c2022Tl0)) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strG.concat(" phone pe clone hi nahi hai - pehle github_clone_repo bolo."), false);
                if (AbstractC8011tn2.o("not_found")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "not_found");
                return jSONObjectR;
            }
            if (!(c1918Sl0 instanceof C1918Sl0)) {
                throw new C6288nN();
            }
            JSONObject jSONObjectJ = AbstractC7896tN0.j("success", false);
            jSONObjectJ.put("message", ((C1918Sl0) c1918Sl0).b);
            return jSONObjectJ;
        }
        C1814Rl0 c1814Rl1 = (C1814Rl0) c1918Sl0;
        String str7 = c1814Rl1.b;
        if (str7 == null) {
            str7 = "";
        }
        String strP1 = AbstractC5868ln2.p0(7, str7);
        String str8 = c1814Rl1.c;
        String strP2 = AbstractC5868ln2.p0(7, str8 != null ? str8 : "");
        C1087Kl0 c1087Kl0 = c1814Rl1.d;
        int iA = c1087Kl0.a();
        String strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(AbstractC6552oM.c0(c1087Kl0.c, AbstractC6552oM.c0(c1087Kl0.b, c1087Kl0.a)), 8), ", ", null, null, null, 62);
        StringBuilder sbC2 = AbstractC2868ab2.c(strG, " remote pe aage nikal gaya hai (", strP1, " -> ", strP2);
        sbC2.append("), par yahan ");
        sbC2.append(iA);
        sbC2.append(" local badlaav pade hain: ");
        sbC2.append(strQ);
        sbC2.append(". Pull karne se wo mit jaate, isliye kiya nahi. Pehle github_push_changes se apna kaam bhej do, ya github_discard_clone se yahan ka kaam chhod ke dobara clone karo.");
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", sbC2.toString(), false);
        if (AbstractC8011tn2.o("blocked_by_policy")) {
            return jSONObjectR2;
        }
        jSONObjectR2.put("_reason", "blocked_by_policy");
        return jSONObjectR2;
    }
}
