package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import org.json.JSONObject;

/* JADX INFO: renamed from: t71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7830t71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7830t71(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7830t71) r((InterfaceC4174fU) obj2, (String) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7830t71 c7830t71 = new C7830t71(this.U, interfaceC4174fU);
        c7830t71.T = obj;
        return c7830t71;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str = (String) this.T;
            C5648kz2 c5648kz2 = (C5648kz2) this.U.s5.getValue();
            JSONObject jSONObjectPut = new JSONObject().put("command", str).put("timeout_sec", 120);
            this.S = 1;
            obj = c5648kz2.b("termux_run", jSONObjectPut, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        String strOptString = ((JSONObject) obj).optString("message");
        if (!AbstractC8011tn2.o(strOptString)) {
            return strOptString;
        }
        return null;
    }
}
