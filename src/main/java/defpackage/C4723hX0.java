package defpackage;

/* JADX INFO: renamed from: hX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4723hX0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5991mF2 T;
    public final /* synthetic */ C4385gF2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4723hX0(C5991mF2 c5991mF2, C4385gF2 c4385gF2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5991mF2;
        this.U = c4385gF2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4723hX0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4723hX0(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            long j = this.U.a;
            this.S = 1;
            C5991mF2 c5991mF2 = this.T;
            c5991mF2.getClass();
            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C4921iF2(c5991mF2, j, null), this);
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
