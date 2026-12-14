package defpackage;

/* JADX INFO: renamed from: Ql2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1712Ql2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC2336Wl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1712Ql2(C6676oo2 c6676oo2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c6676oo2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C1712Ql2) r((InterfaceC4174fU) obj2, (InterfaceC9576ze0) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C1712Ql2 c1712Ql2 = new C1712Ql2((C6676oo2) this.U, interfaceC4174fU);
        c1712Ql2.T = obj;
        return c1712Ql2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            int i2 = 10;
            C1578Pe0 c1578Pe0 = new C1578Pe0(i2, new C4696hQ1(), (InterfaceC9576ze0) this.T);
            this.S = 1;
            if (this.U.b(c1578Pe0, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }
}
