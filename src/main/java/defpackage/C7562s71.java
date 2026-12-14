package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: s71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7562s71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7562s71(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7562s71) r((InterfaceC4174fU) obj2, (String) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7562s71 c7562s71 = new C7562s71(this.U, interfaceC4174fU);
        c7562s71.T = obj;
        return c7562s71;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str = (String) this.T;
            OS2 os2 = (OS2) this.U.r5.getValue();
            JSONObject jSONObjectP = AbstractC0094Ax.p("url", str);
            this.S = 1;
            obj = os2.b("read_url", jSONObjectP, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject.optBoolean("success")) {
            return jSONObject.optString("message");
        }
        return null;
    }
}
