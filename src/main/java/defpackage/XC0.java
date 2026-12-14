package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class XC0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ InterfaceC0139Bi0 X;
    public final /* synthetic */ C6517oD0 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC2232Vl2 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XC0(Context context, boolean z, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, C6517oD0 c6517oD0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = z;
        this.W = z2;
        this.X = interfaceC0139Bi0;
        this.Y = c6517oD0;
        this.Z = interfaceC6123mk1;
        this.a0 = interfaceC6123mk2;
        this.b0 = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XC0) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        XC0 xc0 = new XC0(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, (InterfaceC6123mk1) this.b0, interfaceC4174fU);
        xc0.T = obj;
        return xc0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            WC0 wc0 = new WC0(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, (InterfaceC6123mk1) this.b0);
            this.S = 1;
            if (AbstractC4286ft2.d(c3738dq2, null, wc0, this, 7) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
