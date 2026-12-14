package defpackage;

/* JADX INFO: renamed from: yG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9210yG2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ EnumC8942xG2 T;
    public final /* synthetic */ AbstractActivityC9503zN U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9210yG2(AbstractActivityC9503zN abstractActivityC9503zN, InterfaceC4174fU interfaceC4174fU, EnumC8942xG2 enumC8942xG2) {
        super(2, interfaceC4174fU);
        this.T = enumC8942xG2;
        this.U = abstractActivityC9503zN;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C9210yG2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9210yG2(this.U, interfaceC4174fU, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            throw new C6288nN();
        }
        Gg3.i(obj);
        C4696hQ1 c4696hQ1 = new C4696hQ1();
        C2544Yl2 c2544Yl2 = BG2.d;
        C8642w9 c8642w9 = new C8642w9(this.T, c4696hQ1, this.U, 5);
        this.S = 1;
        c2544Yl2.b(c8642w9, this);
        return xu;
    }
}
