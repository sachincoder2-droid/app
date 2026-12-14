package defpackage;

/* JADX INFO: renamed from: pk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6926pk0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C7194qk0 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6926pk0(C7194qk0 c7194qk0, String str, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c7194qk0;
        this.V = str;
        this.W = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6926pk0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6926pk0 c6926pk0 = new C6926pk0(this.U, this.V, this.W, interfaceC4174fU);
        c6926pk0.T = obj;
        return c6926pk0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        Object nu1;
        C7194qk0 c7194qk0 = this.U;
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            return obj;
        }
        Gg3.i(obj);
        try {
            nu1 = S72.g.d(c7194qk0.a).f();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = "";
        }
        String str = (String) nu1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1799Rh1 c1799Rh1 = C1799Rh1.T;
        C3639dU c3639dU = c7194qk0.c;
        C6658ok0 c6658ok0 = new C6658ok0(c7194qk0, this.V, this.W, str, jCurrentTimeMillis, null, 0);
        C6658ok0 c6658ok1 = new C6658ok0(this.U, this.V, this.W, str, jCurrentTimeMillis, null, 1);
        this.S = 1;
        Object objN = c1799Rh1.n(c3639dU, 2000L, c6658ok0, c6658ok1, this);
        return objN == xu ? xu : objN;
    }
}
