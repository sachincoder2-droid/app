package defpackage;

import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: gm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4524gm0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5594km0 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4524gm0(C5594km0 c5594km0, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5594km0;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4524gm0) r((InterfaceC4174fU) obj2, (C0359Dl0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4524gm0 c4524gm0 = new C4524gm0(this.T, this.U, interfaceC4174fU);
        c4524gm0.S = obj;
        return c4524gm0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        C0359Dl0 c0359Dl0 = (C0359Dl0) this.S;
        List list = C5594km0.e;
        C5594km0 c5594km0 = this.T;
        c5594km0.getClass();
        JSONObject jSONObject = this.U;
        String strG = C0359Dl0.g(c0359Dl0, jSONObject);
        JSONObject jSONObjectD = C0359Dl0.d(c0359Dl0, "/repos/" + strG, strG);
        String strOptString = jSONObject.optString("branch");
        if (AbstractC8011tn2.o(strOptString)) {
            strOptString = jSONObjectD.optString("default_branch");
        }
        if (AbstractC8011tn2.o(strOptString)) {
            strOptString = "main";
        }
        C0432Ed1 c0432Ed1 = C8537vl0.b;
        String strOptString2 = C0359Dl0.d(c0359Dl0, AbstractC1258Mc0.j("/repos/", strG, "/commits/", C0675Gm0.z(strOptString)), "branch ".concat(strOptString)).optString("sha");
        if (AbstractC8011tn2.o(strOptString2)) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString, "' branch ka commit nahi mila."), false);
        }
        int iOptInt = jSONObjectD.optInt("size");
        if (iOptInt > 61440) {
            return AbstractC0094Ax.r("success", "message", AbstractC0707Gu0.l(iOptInt / 1024, strG, " lagbhag ", " MB ka hai — phone pe clone karne ke liye bahut bada. File padhne ke liye github_read_file use karo."), false);
        }
        C3186bm0 c3186bm0F = c5594km0.f();
        Set set = C3186bm0.b;
        Ma3 ma3B = c3186bm0F.b(c0359Dl0.a, strG, strOptString, strOptString2, false);
        if (ma3B instanceof C1294Ml0) {
            JSONObject jSONObjectJ = AbstractC7896tN0.j("success", false);
            jSONObjectJ.put("message", ((C1294Ml0) ma3B).a);
            return jSONObjectJ;
        }
        if (!(ma3B instanceof C1398Nl0)) {
            if (!(ma3B instanceof C1191Ll0)) {
                throw new C6288nN();
            }
            String strP0 = AbstractC5868ln2.p0(7, strOptString2);
            C1191Ll0 c1191Ll0 = (C1191Ll0) ma3B;
            int i = c1191Ll0.c;
            String strG2 = i > 0 ? AbstractC1329Mu.g(", ", i, " badi/binary chhod di") : "";
            StringBuilder sbC = AbstractC2868ab2.c(strG, " (", strOptString, " @ ", strP0);
            sbC.append(") phone pe aa gaya — ");
            sbC.append(c1191Ll0.b);
            sbC.append(" files");
            sbC.append(strG2);
            sbC.append(".\nAb github_agent_edit se badlaav karwao, ya github_share_repo se poora folder share kar do.");
            return AbstractC0094Ax.r("success", "message", sbC.toString(), true);
        }
        C1087Kl0 c1087Kl0 = ((C1398Nl0) ma3B).a;
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strG + " pehle se phone pe hai aur usme " + c1087Kl0.a() + " local badlaav pade hain: " + AbstractC6552oM.Q(AbstractC6552oM.l0(AbstractC6552oM.c0(c1087Kl0.c, AbstractC6552oM.c0(c1087Kl0.b, c1087Kl0.a)), 8), ", ", null, null, null, 62) + ". Dobara download karne se wo mit jaate, isliye kiya nahi. Pehle github_push_changes se kaam bhej do, ya github_discard_clone se yahan ka kaam chhod do — phir clone karungi.", false);
        if (AbstractC8011tn2.o("blocked_by_policy")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "blocked_by_policy");
        return jSONObjectR;
    }
}
