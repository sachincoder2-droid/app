package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DE extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ InterfaceC2232Vl2 W;
    public final /* synthetic */ C8322uy1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ C8322uy1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ C8322uy1 b0;
    public final /* synthetic */ InterfaceC2232Vl2 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DE(boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk3, C8322uy1 c8322uy2, InterfaceC6123mk1 interfaceC6123mk4, C8322uy1 c8322uy3, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = z;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = c8322uy1;
        this.Y = interfaceC6123mk3;
        this.Z = c8322uy2;
        this.a0 = interfaceC6123mk4;
        this.b0 = c8322uy3;
        this.c0 = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DE) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        DE de = new DE(this.U, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.W, this.X, this.Y, this.Z, this.a0, this.b0, (InterfaceC6123mk1) this.c0, interfaceC4174fU);
        de.T = obj;
        return de;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            CE ce = new CE(this.U, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.W, this.X, this.Y, this.Z, this.a0, this.b0, (InterfaceC6123mk1) this.c0, null);
            this.S = 1;
            if (B93.d(c3738dq2, ce, this) == xu) {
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
