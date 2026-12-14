package defpackage;

/* JADX INFO: renamed from: dD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3572dD0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ boolean[] U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ C7963td0 W;
    public final /* synthetic */ C6517oD0 X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3572dD0(InterfaceC6123mk1 interfaceC6123mk1, boolean[] zArr, boolean z, C7963td0 c7963td0, C6517oD0 c6517oD0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC6123mk1;
        this.U = zArr;
        this.V = z;
        this.W = c7963td0;
        this.X = c6517oD0;
        this.Y = interfaceC0035Ai0;
        this.Z = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3572dD0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3572dD0(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            if (AbstractC4911iD0.b(this.T)) {
                this.S = 1;
                if (R03.b(1600L, this) == xu) {
                    return xu;
                }
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        AbstractC4911iD0.e(this.U, this.V, this.W, this.X, this.Y, this.Z, "button");
        return UG2.a;
    }
}
