package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public int T;
    public /* synthetic */ boolean U;
    public final /* synthetic */ PW V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HW(PW pw, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = pw;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((HW) r((InterfaceC4174fU) obj2, bool)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        HW hw = new HW(this.V, this.W, interfaceC4174fU);
        hw.U = ((Boolean) obj).booleanValue();
        return hw;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        Object obj2;
        int iIntValue;
        int iHashCode;
        XU xu = XU.O;
        int i = this.T;
        PW pw = this.V;
        if (i != 0) {
            if (i == 1) {
                z = this.U;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.S;
                Gg3.i(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C4450gW(obj2, iHashCode, iIntValue);
        }
        Gg3.i(obj);
        z = this.U;
        this.U = z;
        this.T = 1;
        obj = pw.h(this);
        if (obj == xu) {
            return xu;
        }
        if (z) {
            C1252Ma2 c1252Ma2F = pw.f();
            this.S = obj;
            this.T = 2;
            Integer numA = c1252Ma2F.a();
            if (numA == xu) {
                return xu;
            }
            obj2 = obj;
            obj = numA;
            iIntValue = ((Number) obj).intValue();
        } else {
            obj2 = obj;
            iIntValue = this.W;
        }
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C4450gW(obj2, iHashCode, iIntValue);
    }
}
