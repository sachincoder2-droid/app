package defpackage;

/* JADX INFO: renamed from: kH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5462kH1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5730lH1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5462kH1(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5462kH1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5462kH1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C7592sE0 c7592sE0 = C5730lH1.Y;
            C5730lH1 c5730lH1 = this.T;
            InterfaceC9308ye0 interfaceC9308ye0C = AbstractC7301r83.c(new C0636Gc1(c5730lH1.r().g, c5730lH1, 1));
            C8488vb c8488vb = new C8488vb(c5730lH1, 7);
            this.S = 1;
            if (interfaceC9308ye0C.b(c8488vb, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
