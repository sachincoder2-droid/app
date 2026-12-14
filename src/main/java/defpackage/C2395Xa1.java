package defpackage;

/* JADX INFO: renamed from: Xa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2395Xa1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3937eb1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ String V;
    public final /* synthetic */ H7 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2395Xa1(C3937eb1 c3937eb1, boolean z, String str, H7 h7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3937eb1;
        this.U = z;
        this.V = str;
        this.W = h7;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2395Xa1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2395Xa1(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        UG2 ug2;
        String strJ;
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            z = this.T.v;
            ug2 = UG2.a;
            if (!z) {
                return ug2;
            }
            if (this.U) {
                strJ = AbstractC3708dj.j(this.V, " (yahin beech me ruk gayi)");
            } else {
                strJ = this.V;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!this.T.o.a || this.T.o.a(jCurrentTimeMillis)) {
                this.W.k("[PC wali Maya]: " + strJ);
                return ug2;
            }
            if (this.T.t0.incrementAndGet() == 40) {
                C3937eb1.H(this.T);
            }
            H7 h7 = this.W;
            if (!h7.t0 && !AbstractC8011tn2.o(strJ)) {
                h7.r.k("DUET line chars=" + strJ.length() + " by=peer via=line");
                H7.P0(h7, "[PC wali Maya]: ".concat(strJ), true, null, true, null, true, false, null, 212);
            }
            return ug2;
        }
        Gg3.i(obj);
        C2291Wa1 c2291Wa1 = new C2291Wa1(this.T, null);
        this.S = 1;
        if (AbstractC6885pb3.q(20000L, c2291Wa1, this) == xu) {
            return xu;
        }
        this.S = 2;
        if (R03.b(400L, this) == xu) {
            return xu;
        }
        z = this.T.v;
        ug2 = UG2.a;
        if (!z) {
            return ug2;
        }
        if (this.U) {
            strJ = AbstractC3708dj.j(this.V, " (yahin beech me ruk gayi)");
        } else {
            strJ = this.V;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (this.T.o.a) {
        }
        this.W.k("[PC wali Maya]: " + strJ);
        return ug2;
    }
}
