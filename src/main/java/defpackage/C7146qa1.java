package defpackage;

/* JADX INFO: renamed from: qa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7146qa1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3937eb1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7146qa1(C3937eb1 c3937eb1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3937eb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7146qa1) r((InterfaceC4174fU) obj2, (String) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7146qa1 c7146qa1 = new C7146qa1(this.U, interfaceC4174fU);
        c7146qa1.T = obj;
        return c7146qa1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str = (String) this.T;
            C2203Ve1 c2203Ve1E = C2203Ve1.o.e(this.U.a);
            this.S = 1;
            obj = c2203Ve1E.i(str, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ((C0332De1) obj).a;
    }
}
