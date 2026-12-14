package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Gl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0671Gl0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC0555Fi0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0671Gl0(InterfaceC0555Fi0 interfaceC0555Fi0, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC0555Fi0;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0671Gl0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0671Gl0(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                InterfaceC0555Fi0 interfaceC0555Fi0 = this.T;
                C0359Dl0 c0359Dl0 = new C0359Dl0(new C8537vl0(this.U), this.V);
                this.S = 1;
                obj = interfaceC0555Fi0.j(c0359Dl0, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return (JSONObject) obj;
        } catch (C0463El0 e) {
            JSONObject jSONObjectJ = AbstractC7896tN0.j("success", false);
            jSONObjectJ.put("message", e.O);
            return jSONObjectJ;
        } catch (JSONException unused) {
            return AbstractC0094Ax.r("success", "message", "GitHub ka jawab samajh nahi aaya — thodi der me phir try karti hoon.", false);
        }
    }
}
