package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class C9 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0763Hi0 U;
    public final /* synthetic */ C9274yW2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9(InterfaceC0763Hi0 interfaceC0763Hi0, C9274yW2 c9274yW2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0763Hi0;
        this.V = c9274yW2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9) r((InterfaceC4174fU) obj2, (C5911ly1) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9 c9 = new C9(this.U, this.V, interfaceC4174fU);
        c9.T = obj;
        return c9;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C5911ly1 c5911ly1 = (C5911ly1) this.T;
            IU0 iu0 = (IU0) c5911ly1.O;
            D9 d9 = (D9) this.V.n;
            this.S = 1;
            if (this.U.q(d9, iu0, c5911ly1.P, this) == xu) {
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
