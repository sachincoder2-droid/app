package defpackage;

/* JADX INFO: renamed from: Xw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2484Xw2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C8322uy1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2484Xw2(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1) {
        super(2, interfaceC4174fU);
        this.T = c8322uy1;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2484Xw2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2484Xw2(interfaceC4174fU, this.U, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        if (i == 0) {
            Gg3.i(obj);
            if (this.T.h() > 0) {
                interfaceC6123mk1.setValue(Boolean.TRUE);
                this.S = 1;
                if (R03.b(3000L, this) == xu) {
                    return xu;
                }
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        interfaceC6123mk1.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
