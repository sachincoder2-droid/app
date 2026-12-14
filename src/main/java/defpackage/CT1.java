package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class CT1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ IT1 S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CT1(IT1 it1, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = it1;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CT1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new CT1(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        String strJ = AbstractC0094Ax.j("name", this.T);
        IT1 it1 = this.S;
        it1.getClass();
        if (strJ.length() == 0) {
            return AbstractC0094Ax.r("success", "message", "Kaunsi report delete karni hai?", false);
        }
        C9261yT1 c9261yT1 = it1.a;
        C9529zT1 c9529zT1B = c9261yT1.b(strJ);
        if (c9529zT1B == null) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' naam ka koi format nahi mila."), false);
        }
        boolean zA = c9261yT1.a(c9529zT1B.a);
        String str = c9529zT1B.b;
        return zA ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' format hata diya."), true) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' hata nahi payi."), false);
    }
}
