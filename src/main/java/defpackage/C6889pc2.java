package defpackage;

/* JADX INFO: renamed from: pc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6889pc2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ C5281jc2 U;
    public final /* synthetic */ YC V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6889pc2(C5281jc2 c5281jc2, YC yc, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5281jc2;
        this.V = yc;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6889pc2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6889pc2(this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        C5281jc2 c5281jc2 = this.U;
        if (i == 0) {
            Gg3.i(obj);
            InterfaceC6123mk1 interfaceC6123mk2 = this.W;
            this.S = interfaceC6123mk2;
            this.T = 1;
            c5281jc2.getClass();
            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C3676dc2(c5281jc2, this.V, null), this);
            if (objH == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
            obj = objH;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue((String) obj);
        this.X.setValue(c5281jc2.a());
        this.Y.setValue(null);
        return UG2.a;
    }
}
