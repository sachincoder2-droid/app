package defpackage;

/* JADX INFO: renamed from: pt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6962pt0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public C7230qt0 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C7230qt0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6962pt0(C7230qt0 c7230qt0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c7230qt0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6962pt0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6962pt0 c6962pt0 = new C6962pt0(this.W, interfaceC4174fU);
        c6962pt0.V = obj;
        return c6962pt0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C7230qt0 c7230qt0;
        C0772Hk1 c0772Hk1;
        XU xu = XU.O;
        int i = this.U;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.V;
            C7230qt0 c7230qt1 = this.W;
            C0772Hk1 c0772Hk2 = c7230qt1.W;
            this.V = wu;
            this.S = c0772Hk2;
            this.T = c7230qt1;
            this.U = 1;
            if (c0772Hk2.d(this, null) == xu) {
                return xu;
            }
            c7230qt0 = c7230qt1;
            c0772Hk1 = c0772Hk2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7230qt0 = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            if (!c7230qt0.Z && c7230qt0.d().length() == 0) {
                try {
                    c7230qt0.P.a();
                } catch (Throwable unused) {
                }
            }
            return UG2.a;
        } finally {
            c0772Hk1.f(null);
        }
    }
}
