package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class HF0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ S72 U;
    public final /* synthetic */ C7328rF0 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HF0(Context context, S72 s72, C7328rF0 c7328rF0, boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = s72;
        this.V = c7328rF0;
        this.W = z;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((HF0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new HF0(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str = (String) this.X.getValue();
            this.S = 1;
            obj = Dg3.l(this.T, this.U, this.V, str, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            this.Y.setValue(Boolean.valueOf(this.W));
            this.Z.setValue(Boolean.TRUE);
        }
        return UG2.a;
    }
}
