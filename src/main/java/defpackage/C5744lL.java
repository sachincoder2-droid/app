package defpackage;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: lL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5744lL extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ ML T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5744lL(ML ml, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ml;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5744lL) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5744lL(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ML ml = this.T;
            C4410gM c4410gM = ml.e;
            JSONObject jSONObject = this.U;
            C3064bK c3064bKE = c4410gM.e(ml.p(jSONObject, true));
            if (c3064bKE != null) {
                List listH = C4410gM.h(ml.e, c3064bKE.a);
                boolean zIsEmpty = listH.isEmpty();
                String str = c3064bKE.b;
                return zIsEmpty ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' abhi khaali hai."), true) : AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", str, "' ki files:\n", AbstractC6552oM.Q(listH, "\n", null, null, new C1(21, ml, c3064bKE), 30)), true);
            }
            String strP = ml.p(jSONObject, true);
            this.S = 1;
            obj = ml.n(strP, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
