package defpackage;

/* JADX INFO: renamed from: uB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8115uB extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C6879pa2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8115uB(C6879pa2 c6879pa2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c6879pa2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8115uB) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8115uB c8115uB = new C8115uB(this.U, interfaceC4174fU);
        c8115uB.T = obj;
        return c8115uB;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            HB hb = HB.a;
            C6879pa2 c6879pa2 = this.U;
            this.T = wu;
            this.S = 1;
            obj = hb.g(c6879pa2, false, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if (((C7579sB) obj).a == null) {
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
