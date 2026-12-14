package defpackage;

/* JADX INFO: renamed from: wK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8688wK0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C9224yK0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8688wK0(C9224yK0 c9224yK0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c9224yK0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8688wK0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8688wK0(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C9570zd c9570zd = this.T.w;
            Float f = new Float(0.0f);
            C0149Bk2 c0149Bk2F = Ea3.f(0.0f, 400.0f, new Float(0.5f), 1);
            this.S = 1;
            if (AbstractC3013b73.d(c9570zd, f, c0149Bk2F, true, null, this, 8) == xu) {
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
