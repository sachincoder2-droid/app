package defpackage;

/* JADX INFO: renamed from: iI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4931iI0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC2232Vl2 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4931iI0(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4931iI0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4931iI0((InterfaceC6123mk1) this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        if (i == 0) {
            Gg3.i(obj);
            long jLongValue = ((Number) ((InterfaceC6123mk1) this.T).getValue()).longValue() - System.currentTimeMillis();
            if (jLongValue > 0) {
                interfaceC6123mk1.setValue(Boolean.TRUE);
                this.S = 1;
                if (R03.b(jLongValue, this) == xu) {
                    return xu;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
