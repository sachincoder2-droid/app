package defpackage;

/* JADX INFO: renamed from: as1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2943as1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3211bs1 U;
    public final /* synthetic */ S60 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2943as1(C3211bs1 c3211bs1, S60 s60, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3211bs1;
        this.V = s60;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2943as1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2943as1 c2943as1 = new C2943as1(this.U, this.V, interfaceC4174fU);
        c2943as1.T = obj;
        return c2943as1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C3211bs1 c3211bs1 = this.U;
                S60 s60 = this.V;
                N60 n60 = c3211bs1.b;
                Object obj2 = new Object();
                C0880Il1 c0880Il1 = C0880Il1.i0;
                this.S = 1;
                obj = ((C7345rJ1) n60).j(s60, obj2, 10000L, 20000L, c0880Il1, this);
                if (obj == xu) {
                    return xu;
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
