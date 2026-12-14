package defpackage;

/* JADX INFO: renamed from: iG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4924iG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5730lH1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4924iG1(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4924iG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4924iG1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C2544Yl2 c2544Yl2 = this.T.b;
            C4656hG1 c4656hG1 = new C4656hG1(2, null);
            this.S = 1;
            obj = AbstractC7301r83.e(c2544Yl2, c4656hG1, this);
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
