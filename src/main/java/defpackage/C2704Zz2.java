package defpackage;

/* JADX INFO: renamed from: Zz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2704Zz2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public int T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ C1703Qj1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2704Zz2(InterfaceC6123mk1 interfaceC6123mk1, long j, C1703Qj1 c1703Qj1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC6123mk1;
        this.V = j;
        this.W = c1703Qj1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2704Zz2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2704Zz2(this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        BK1 bk1;
        BK1 bk2;
        XU xu = XU.O;
        int i = this.T;
        C1703Qj1 c1703Qj1 = this.W;
        InterfaceC6123mk1 interfaceC6123mk2 = this.U;
        if (i != 0) {
            if (i == 1) {
                interfaceC6123mk1 = (InterfaceC6123mk1) this.S;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bk2 = (BK1) this.S;
                Gg3.i(obj);
            }
            bk1 = bk2;
            interfaceC6123mk2.setValue(bk1);
            return UG2.a;
        }
        Gg3.i(obj);
        BK1 bk3 = (BK1) interfaceC6123mk2.getValue();
        if (bk3 != null) {
            AK1 ak1 = new AK1(bk3);
            if (c1703Qj1 != null) {
                this.S = interfaceC6123mk2;
                this.T = 1;
                if (c1703Qj1.a(ak1, this) == xu) {
                    return xu;
                }
            }
            interfaceC6123mk1 = interfaceC6123mk2;
        } else {
            bk1 = new BK1(this.V);
            if (c1703Qj1 != null) {
                this.S = bk1;
                this.T = 2;
                if (c1703Qj1.a(bk1, this) == xu) {
                    return xu;
                }
                bk2 = bk1;
                bk1 = bk2;
            }
        }
        interfaceC6123mk2.setValue(bk1);
        return UG2.a;
        interfaceC6123mk1.setValue(null);
        bk1 = new BK1(this.V);
        if (c1703Qj1 != null) {
            this.S = bk1;
            this.T = 2;
            if (c1703Qj1.a(bk1, this) == xu) {
                return xu;
            }
            bk2 = bk1;
            bk1 = bk2;
        }
        interfaceC6123mk2.setValue(bk1);
        return UG2.a;
    }
}
