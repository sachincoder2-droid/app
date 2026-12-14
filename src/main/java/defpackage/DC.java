package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DC extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ int U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ C8322uy1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ C8322uy1 Y;
    public final /* synthetic */ C8322uy1 Z;
    public final /* synthetic */ InterfaceC2232Vl2 a0;
    public final /* synthetic */ InterfaceC2232Vl2 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DC(int i, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy2, C8322uy1 c8322uy3, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = i;
        this.V = interfaceC6123mk1;
        this.W = c8322uy1;
        this.X = interfaceC6123mk2;
        this.Y = c8322uy2;
        this.Z = c8322uy3;
        this.a0 = interfaceC6123mk3;
        this.b0 = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DC) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        DC dc = new DC(this.U, (InterfaceC6123mk1) this.V, this.W, this.X, this.Y, this.Z, (InterfaceC6123mk1) this.a0, (InterfaceC6123mk1) this.b0, interfaceC4174fU);
        dc.T = obj;
        return dc;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            CC cc = new CC(this.U, (InterfaceC6123mk1) this.V, this.W, this.X, this.Y, this.Z, (InterfaceC6123mk1) this.a0, (InterfaceC6123mk1) this.b0, null);
            this.S = 1;
            if (B93.d(c3738dq2, cc, this) == xu) {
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
