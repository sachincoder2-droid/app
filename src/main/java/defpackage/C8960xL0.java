package defpackage;

/* JADX INFO: renamed from: xL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8960xL0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2801aL0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8960xL0(C2801aL0 c2801aL0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2801aL0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8960xL0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8960xL0(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            C2801aL0 c2801aL0 = this.T;
            c2801aL0.getClass();
            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new UK0(c2801aL0, null), this);
            if (objH != xu) {
                objH = ug2;
            }
            if (objH == xu) {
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
