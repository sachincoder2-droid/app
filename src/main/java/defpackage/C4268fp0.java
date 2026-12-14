package defpackage;

/* JADX INFO: renamed from: fp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4268fp0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2505Yc T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4268fp0(C2505Yc c2505Yc, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2505Yc;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4268fp0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4268fp0(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            Float f = new Float(1.0f);
            RF2 rf2H = Ea3.h(550, 0, AbstractC6207n40.d, 2);
            this.S = 1;
            if (C2505Yc.c(this.T, f, rf2H, null, this, 12) == xu) {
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
