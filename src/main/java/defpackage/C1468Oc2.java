package defpackage;

/* JADX INFO: renamed from: Oc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1468Oc2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1572Pc2 T;
    public final /* synthetic */ EnumC8802wk1 U;
    public final /* synthetic */ InterfaceC0555Fi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1468Oc2(C1572Pc2 c1572Pc2, P20 p20, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        EnumC8802wk1 enumC8802wk1 = EnumC8802wk1.P;
        this.T = c1572Pc2;
        this.U = enumC8802wk1;
        this.V = p20;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1468Oc2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1468Oc2(this.T, (P20) this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C1572Pc2 c1572Pc2 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            c1572Pc2.Y.setValue(Boolean.TRUE);
            this.S = 1;
            C0148Bk1 c0148Bk1 = c1572Pc2.d0;
            c0148Bk1.getClass();
            if (AbstractC8746wY2.h(new C0044Ak1(this.U, c0148Bk1, this.V, c1572Pc2.c0, null), this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        c1572Pc2.Y.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
