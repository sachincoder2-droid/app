package defpackage;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: jm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5326jm0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5594km0 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5326jm0(C5594km0 c5594km0, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5594km0;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5326jm0) r((InterfaceC4174fU) obj2, (C0359Dl0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5326jm0 c5326jm0 = new C5326jm0(this.T, this.U, interfaceC4174fU);
        c5326jm0.S = obj;
        return c5326jm0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        String strG;
        Gg3.i(obj);
        C0359Dl0 c0359Dl0 = (C0359Dl0) this.S;
        List list = C5594km0.e;
        C5594km0 c5594km0 = this.T;
        c5594km0.getClass();
        String strG2 = C0359Dl0.g(c0359Dl0, this.U);
        C2646Zl0 c2646Zl0L = c5594km0.f().l(strG2);
        if (c2646Zl0L == null) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strG2.concat(" phone pe clone hi nahi hai - pehle github_clone_repo bolo."), false);
            if (AbstractC8011tn2.o("not_found")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "not_found");
            return jSONObjectR;
        }
        c5594km0.f().getClass();
        C8537vl0 c8537vl0 = c0359Dl0.a;
        String str = c2646Zl0L.b;
        Pa3 pa3J = C3186bm0.j(c8537vl0, strG2, str);
        if (!(pa3J instanceof C1502Ol0)) {
            if (pa3J.equals(C1710Ql0.a)) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' branch GitHub pe mili nahi — ya wo delete ho gayi, ya token ke paas is repo ka access nahi hai (GitHub dono ke liye 404 hi bhejta hai). Phone ki copy safe hai."), false);
                if (AbstractC8011tn2.o("not_found")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "not_found");
                return jSONObjectR2;
            }
            if (!(pa3J instanceof C1606Pl0)) {
                throw new C6288nN();
            }
            JSONObject jSONObjectJ = AbstractC7896tN0.j("success", false);
            jSONObjectJ.put("message", ((C1606Pl0) pa3J).a);
            if (!AbstractC8011tn2.o("unreachable")) {
                jSONObjectJ.put("_reason", "unreachable");
            }
            return jSONObjectJ;
        }
        C1502Ol0 c1502Ol0 = (C1502Ol0) pa3J;
        C1087Kl0 c1087Kl0A = c5594km0.f().a(strG2);
        if (c1087Kl0A.d) {
            strG = "Yahan local badlaav hain ya nahi, wo main check nahi kar paayi.";
        } else {
            strG = c1087Kl0A.b() ? "Yahan koi local badlaav nahi hai." : AbstractC1329Mu.g("Yahan ", c1087Kl0A.a(), " local badlaav pade hain.");
        }
        String str2 = c1502Ol0.a;
        String str3 = c2646Zl0L.c;
        if (AbstractC2894ag3.b(str2, str3)) {
            if (str2 == null) {
                str2 = "";
            }
            return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.k(strG2, " up to date hai (", AbstractC5868ln2.p0(7, str2), "). ", strG), true);
        }
        if (str3 == null) {
            str3 = "";
        }
        String strP0 = AbstractC5868ln2.p0(7, str3);
        if (str2 == null) {
            str2 = "";
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC2868ab2.c(strG2, " pe naya commit hai: yahan ", strP0, ", remote pe ", AbstractC5868ln2.p0(7, str2)), ". ", strG, " ", c1087Kl0A.b() ? "github_pull se le sakte ho." : "Pull se local kaam mit jayega - pehle push kar do."), true);
    }
}
