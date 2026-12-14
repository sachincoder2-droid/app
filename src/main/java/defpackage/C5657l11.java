package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: l11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5657l11 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ QR2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5657l11(QR2 qr2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = qr2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5657l11) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5657l11(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            JSONObject jSONObject = new JSONObject();
            this.S = 1;
            obj = this.T.b("get_weather", jSONObject, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject2.optBoolean("success")) {
            return jSONObject2.optString("message");
        }
        return null;
    }
}
