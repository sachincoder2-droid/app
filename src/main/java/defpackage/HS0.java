package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HS0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HS0(int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((HS0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        HS0 hs0 = new HS0(this.U, interfaceC4174fU);
        hs0.T = obj;
        return hs0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            US0 us0 = US0.a;
            int i2 = this.U;
            this.T = wu;
            this.S = 1;
            obj = us0.g(i2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if (((AS0) obj).a == null) {
            try {
                C9203yF c9203yF = C9203yF.a;
                InterfaceC0035Ai0 interfaceC0035Ai0 = C9203yF.y;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
            } catch (Throwable unused) {
            }
        }
        return UG2.a;
    }
}
