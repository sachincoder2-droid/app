package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PY0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public I52 S;
    public int T;
    public final /* synthetic */ InterfaceC2232Vl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PY0(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((PY0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new PY0((InterfaceC6123mk1) this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        I52 i52;
        Object value;
        I52 i53;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            I52 i54 = (I52) this.U.getValue();
            if (i54 == null) {
                return ug2;
            }
            this.S = i54;
            this.T = 1;
            if (R03.b(5000L, this) == xu) {
                return xu;
            }
            i52 = i54;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i52 = this.S;
            Gg3.i(obj);
        }
        J52 j52 = J52.a;
        long j = i52.c;
        C2544Yl2 c2544Yl2 = J52.b;
        do {
            value = c2544Yl2.getValue();
            i53 = (I52) value;
            if (i53 != null && i53.c == j) {
                i53 = null;
            }
        } while (!c2544Yl2.h(value, i53));
        return ug2;
    }
}
