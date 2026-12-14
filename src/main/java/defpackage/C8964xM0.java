package defpackage;

/* JADX INFO: renamed from: xM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8964xM0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ WM0 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8964xM0(WM0 wm0, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = wm0;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8964xM0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8964xM0 c8964xM0 = new C8964xM0(this.U, this.V, interfaceC4174fU);
        c8964xM0.T = obj;
        return c8964xM0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WM0 wm0 = this.U;
                String str = this.V;
                wm0.v();
                C3302cC2 c3302cC2 = C3302cC2.a;
                if (!AbstractC2894ag3.b(str, C3302cC2.f)) {
                    this.S = 1;
                    if (WM0.c(wm0, this) == xu) {
                        return xu;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
