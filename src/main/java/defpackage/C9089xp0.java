package defpackage;

/* JADX INFO: renamed from: xp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9089xp0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C7131qW2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9089xp0(C7131qW2 c7131qW2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c7131qW2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9089xp0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9089xp0(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C4682hN c4682hN = (C4682hN) this.T.Q;
            this.S = 1;
            obj = c4682hN.A(this);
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
