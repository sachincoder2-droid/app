package defpackage;

/* JADX INFO: renamed from: aP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2819aP2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ S72 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2819aP2(S72 s72, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = s72;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
        this.Y = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2819aP2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2819aP2(this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = AbstractC7301r83.d(this.T.f, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C4205fb1 c4205fb1 = (C4205fb1) obj;
        this.U.setValue(c4205fb1.d);
        this.V.setValue(c4205fb1.e);
        this.W.setValue(c4205fb1.f);
        this.X.setValue(c4205fb1.g);
        this.Y.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
