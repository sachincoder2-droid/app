package defpackage;

/* JADX INFO: renamed from: xI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8949xI1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ NI1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8949xI1(NI1 ni1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ni1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8949xI1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8949xI1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C5730lH1 c5730lH1I = this.T.i();
            C8681wI1 c8681wI1 = new C8681wI1(2, null);
            this.S = 1;
            obj = AbstractC7301r83.e(c5730lH1I.i, c8681wI1, this);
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
