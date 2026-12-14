package defpackage;

import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class WI extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ ZI T;
    public final /* synthetic */ C3064bK U;
    public final /* synthetic */ String V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WI(ZI zi, C3064bK c3064bK, String str, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = zi;
        this.U = c3064bK;
        this.V = str;
        this.W = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((WI) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WI(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = this.T.n(this.U, this.V, this.W, this);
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
