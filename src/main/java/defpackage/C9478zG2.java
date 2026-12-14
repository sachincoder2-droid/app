package defpackage;

/* JADX INFO: renamed from: zG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9478zG2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ AbstractActivityC9503zN T;
    public final /* synthetic */ EnumC8942xG2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9478zG2(AbstractActivityC9503zN abstractActivityC9503zN, InterfaceC4174fU interfaceC4174fU, EnumC8942xG2 enumC8942xG2) {
        super(2, interfaceC4174fU);
        this.T = abstractActivityC9503zN;
        this.U = enumC8942xG2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9478zG2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9478zG2(this.T, interfaceC4174fU, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            EnumC3344cN0 enumC3344cN0 = EnumC3344cN0.R;
            EnumC8942xG2 enumC8942xG2 = this.U;
            AbstractActivityC9503zN abstractActivityC9503zN = this.T;
            C9210yG2 c9210yG2 = new C9210yG2(abstractActivityC9503zN, null, enumC8942xG2);
            this.S = 1;
            Object objD = AbstractC8785wg3.d(abstractActivityC9503zN.O, enumC3344cN0, c9210yG2, this);
            if (objD != xu) {
                objD = ug2;
            }
            if (objD == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
