package defpackage;

/* JADX INFO: renamed from: rc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7424rc2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5281jc2 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7424rc2(C5281jc2 c5281jc2, boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5281jc2;
        this.U = z;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = interfaceC6123mk4;
        this.Z = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7424rc2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7424rc2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C5281jc2 c5281jc2 = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            this.Y.setValue(c5281jc2.a());
            this.Z.setValue(Boolean.FALSE);
            return UG2.a;
        }
        Gg3.i(obj);
        this.S = 1;
        c5281jc2.getClass();
        obj = AbstractC5030if3.h(AbstractC5651l00.b, new C3943ec2(this.U, c5281jc2, null), this);
        if (obj == xu) {
            return xu;
        }
        XC xc = (XC) obj;
        this.V.setValue(xc.a);
        this.W.setValue(xc.c);
        this.X.setValue(Boolean.valueOf(xc.b == 4));
        this.S = 2;
        if (c5281jc2.m(this) == xu) {
            return xu;
        }
        this.Y.setValue(c5281jc2.a());
        this.Z.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
