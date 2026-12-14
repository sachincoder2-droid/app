package defpackage;

/* JADX INFO: renamed from: gs2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4550gs2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4550gs2(String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4550gs2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4550gs2 c4550gs2 = new C4550gs2(this.V, interfaceC4174fU);
        c4550gs2.U = obj;
        return c4550gs2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long jCurrentTimeMillis;
        WU wu;
        Object nu1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            WU wu2 = (WU) this.U;
            jCurrentTimeMillis = System.currentTimeMillis() + 180000;
            wu = wu2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.S;
            wu = (WU) this.U;
            Gg3.i(obj);
        }
        do {
            String str = this.V;
            try {
                InterfaceC0139Bi0 interfaceC0139Bi0 = AbstractC4818hs2.a;
                InterfaceC0139Bi0 interfaceC0139Bi1 = AbstractC4818hs2.a;
                nu1 = Boolean.valueOf(interfaceC0139Bi1 != null ? ((Boolean) interfaceC0139Bi1.k(str)).booleanValue() : false);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            boolean zBooleanValue = ((Boolean) nu1).booleanValue();
            UG2 ug2 = UG2.a;
            if (zBooleanValue) {
                AbstractC9172y73.d("event told=1");
                return ug2;
            }
            if (System.currentTimeMillis() >= jCurrentTimeMillis) {
                AbstractC9172y73.d("event told=0");
                return ug2;
            }
            this.U = wu;
            this.S = jCurrentTimeMillis;
            this.T = 1;
        } while (R03.b(1500L, this) != xu);
        return xu;
    }
}
