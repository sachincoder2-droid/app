package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: Ga1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0628Ga1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3937eb1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ JSONObject V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0628Ga1(C3937eb1 c3937eb1, String str, JSONObject jSONObject, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3937eb1;
        this.U = str;
        this.V = jSONObject;
        this.W = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0628Ga1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0628Ga1(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C6783pC2 c6783pC2 = this.T.b;
            String str = this.W;
            boolean zB = AbstractC2894ag3.b(str, "run_tool");
            String str2 = this.U;
            boolean z = zB && !AbstractC2894ag3.b(str2, str);
            this.S = 1;
            obj = c6783pC2.e(str2, this.V, z, this);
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
