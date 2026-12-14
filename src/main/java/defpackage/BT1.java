package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class BT1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ IT1 S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BT1(IT1 it1, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = it1;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BT1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BT1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        IT1 it1 = this.S;
        it1.getClass();
        JSONObject jSONObject = this.T;
        String strJ = AbstractC0094Ax.j("name", jSONObject);
        String strJ2 = AbstractC0094Ax.j("target", jSONObject);
        String strJ3 = AbstractC0094Ax.j("format", jSONObject);
        if (strJ.length() == 0 || strJ2.length() == 0 || strJ3.length() == 0) {
            return AbstractC0094Ax.r("success", "message", "Report save karne ke liye name, target group aur format teeno chahiye.", false);
        }
        if (strJ3.length() > 1500) {
            return AbstractC0094Ax.r("success", "message", "Format bahut lamba hai (1500 character tak chalega).", false);
        }
        C9261yT1 c9261yT1 = it1.a;
        if (c9261yT1.h().size() >= 20 && c9261yT1.b(strJ) == null) {
            return AbstractC0094Ax.r("success", "message", "Report format ki limit (20) full hai — pehle koi delete karo.", false);
        }
        C9529zT1 c9529zT1G = c9261yT1.g(new C9529zT1(AbstractC7653sT1.f(strJ), strJ, strJ2, strJ3, jSONObject.optBoolean("is_group", true)));
        List listE = AbstractC7653sT1.e(c9529zT1G.e);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listE) {
            if (AbstractC7653sT1.a((String) obj2) == null) {
                arrayList.add(obj2);
            }
        }
        String strE = arrayList.isEmpty() ? "Isme koi {placeholder} nahi hai, to message har baar same jayega. Jo value roz badalti hai use {curly braces} me rakhwa lo." : AbstractC6079mb1.e("Har baar ye poochhungi: ", AbstractC6552oM.Q(arrayList, ", ", null, null, null, 62), ".");
        StringBuilder sb = new StringBuilder("Format yaad rakh liya ✅ '");
        sb.append(c9529zT1G.b);
        sb.append("' → ");
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(c9529zT1G.c, ". ", strE, sb), true);
    }
}
