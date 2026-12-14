package defpackage;

/* JADX INFO: renamed from: qV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7125qV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C8454vS2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7125qV0(C8454vS2 c8454vS2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8454vS2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7125qV0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7125qV0(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            FS2 fs2 = FS2.a;
            String str = this.T.b.b;
            this.S = 1;
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new BS2(str, null), this);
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
