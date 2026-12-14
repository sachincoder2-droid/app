package defpackage;

import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class IP2 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public int S;
    public final /* synthetic */ UP2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IP2(UP2 up2, String str, String str2, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.T = up2;
        this.U = str;
        this.V = str2;
        this.W = z;
        this.X = z2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z = this.W;
        boolean z2 = this.X;
        return new IP2(this.T, this.U, this.V, z, z2, (InterfaceC4174fU) obj).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = UP2.d(this.T, this.U, this.V, this.W, this.X, this);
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
