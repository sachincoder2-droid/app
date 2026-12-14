package defpackage;

/* JADX INFO: renamed from: Oi2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1492Oi2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1908Si2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1492Oi2(C1908Si2 c1908Si2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1908Si2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1492Oi2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1492Oi2(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C1908Si2 c1908Si2 = this.T;
            c1908Si2.getClass();
            C3809e62 c3809e62 = S72.g;
            S72 s72D = c3809e62.d(c1908Si2.a);
            this.S = 1;
            obj = AbstractC7301r83.d(new C7555s6(((InterfaceC6324nW) C3809e62.a(c3809e62, s72D.a).P).d(), 15), this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
