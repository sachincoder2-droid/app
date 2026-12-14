package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class B extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public boolean S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C9493zK1 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ C1703Qj1 X;
    public final /* synthetic */ H Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C9493zK1 c9493zK1, long j, C1703Qj1 c1703Qj1, H h, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c9493zK1;
        this.W = j;
        this.X = c1703Qj1;
        this.Y = h;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((B) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        B b = new B(this.V, this.W, this.X, this.Y, interfaceC4174fU);
        b.U = obj;
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        SD0 sd0F;
        Object objC;
        boolean z;
        BK1 bk1;
        CK1 ck1;
        CK1 ck2;
        XU xu = XU.O;
        int i = this.T;
        H h = this.Y;
        C1703Qj1 c1703Qj1 = this.X;
        if (i != 0) {
            if (i == 1) {
                sd0F = (SD0) this.U;
                Gg3.i(obj);
                objC = obj;
            } else if (i == 2) {
                z = this.S;
                Gg3.i(obj);
                if (z) {
                    bk1 = new BK1(this.W);
                    ck1 = new CK1(bk1);
                    this.U = ck1;
                    this.T = 3;
                    if (c1703Qj1.a(bk1, this) == xu) {
                        return xu;
                    }
                    ck2 = ck1;
                    this.U = null;
                    this.T = 4;
                    if (c1703Qj1.a(ck2, this) == xu) {
                        return xu;
                    }
                }
            } else if (i == 3) {
                ck2 = (CK1) this.U;
                Gg3.i(obj);
                this.U = null;
                this.T = 4;
                if (c1703Qj1.a(ck2, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 4 && i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            h.n0 = null;
            return UG2.a;
        }
        Gg3.i(obj);
        sd0F = AbstractC5030if3.f((WU) this.U, null, 0, new A(this.Y, this.W, this.X, null), 3);
        this.U = sd0F;
        this.T = 1;
        objC = this.V.c(this);
        if (objC == xu) {
            return xu;
        }
        boolean zBooleanValue = ((Boolean) objC).booleanValue();
        if (sd0F.c()) {
            this.U = null;
            this.S = zBooleanValue;
            this.T = 2;
            if (AbstractC7981tg3.f(sd0F, this) == xu) {
                return xu;
            }
            z = zBooleanValue;
            if (z) {
                bk1 = new BK1(this.W);
                ck1 = new CK1(bk1);
                this.U = ck1;
                this.T = 3;
                if (c1703Qj1.a(bk1, this) == xu) {
                    return xu;
                }
                ck2 = ck1;
                this.U = null;
                this.T = 4;
                if (c1703Qj1.a(ck2, this) == xu) {
                    return xu;
                }
            }
        } else {
            BK1 bk2 = h.n0;
            if (bk2 != null) {
                InterfaceC5173jC0 ck3 = zBooleanValue ? new CK1(bk2) : new AK1(bk2);
                this.U = null;
                this.T = 5;
                if (c1703Qj1.a(ck3, this) == xu) {
                    return xu;
                }
            }
        }
        h.n0 = null;
        return UG2.a;
    }
}
