package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RM0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public WM0 S;
    public int T;
    public final /* synthetic */ WM0 U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RM0(WM0 wm0, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = wm0;
        this.V = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((RM0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new RM0(this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XM0 xm0;
        WM0 wm0;
        XU xu = XU.O;
        int i = this.T;
        try {
            if (i != 0) {
                if (i == 1) {
                    wm0 = this.S;
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                C2544Yl2 c2544Yl2 = this.U.j;
                Boolean bool = Boolean.FALSE;
                c2544Yl2.getClass();
                c2544Yl2.j(null, bool);
                this.U.d = System.currentTimeMillis();
                return UG2.a;
            }
            Gg3.i(obj);
            C2544Yl2 c2544Yl3 = this.U.f;
            int[] iArr = C4103fC0.a;
            if (C4103fC0.c) {
                xm0 = XM0.T;
            } else {
                xm0 = (XM0) this.U.f.getValue();
                boolean z = this.V;
                XM0 xm1 = XM0.O;
                if (z || xm0 == xm1) {
                    xm0 = xm1;
                }
            }
            c2544Yl3.getClass();
            c2544Yl3.j(null, xm0);
            C2544Yl2 c2544Yl4 = this.U.j;
            Boolean bool2 = Boolean.TRUE;
            c2544Yl4.getClass();
            c2544Yl4.j(null, bool2);
            wm0 = this.U;
            this.S = wm0;
            this.T = 1;
            obj = WM0.b(wm0, this);
            if (obj == xu) {
                return xu;
            }
            this.S = null;
            this.T = 2;
            if (WM0.a(wm0, (AbstractC2093Ud) obj, this) == xu) {
                return xu;
            }
            C2544Yl2 c2544Yl5 = this.U.j;
            Boolean bool3 = Boolean.FALSE;
            c2544Yl5.getClass();
            c2544Yl5.j(null, bool3);
            this.U.d = System.currentTimeMillis();
            return UG2.a;
        } catch (Throwable th) {
            C2544Yl2 c2544Yl6 = this.U.j;
            Boolean bool4 = Boolean.FALSE;
            c2544Yl6.getClass();
            c2544Yl6.j(null, bool4);
            throw th;
        }
    }
}
