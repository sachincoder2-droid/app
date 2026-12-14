package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CW extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C4450gW S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ PW V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CW(PW pw, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = pw;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((CW) r((InterfaceC4174fU) obj2, (InterfaceC9576ze0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        CW cw = new CW(this.V, interfaceC4174fU);
        cw.U = obj;
        return cw;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        InterfaceC9576ze0 interfaceC9576ze0;
        AbstractC2128Ul2 abstractC2128Ul2;
        C1163Le0 c1163Le0;
        AW aw;
        Object objB;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        PW pw = this.V;
        if (i != 0) {
            if (i == 1) {
                InterfaceC9576ze0 interfaceC9576ze1 = (InterfaceC9576ze0) this.U;
                Gg3.i(obj);
                interfaceC9576ze0 = interfaceC9576ze1;
            } else if (i == 2) {
                abstractC2128Ul2 = this.S;
                interfaceC9576ze0 = (InterfaceC9576ze0) this.U;
                Gg3.i(obj);
                c1163Le0 = new C1163Le0((C2544Yl2) pw.U.O, new C9539zW(2, null), 2);
                aw = new AW(abstractC2128Ul2, null);
                this.U = null;
                this.S = null;
                this.T = 3;
                if (!(interfaceC9576ze0 instanceof C8118uB2)) {
                    throw ((C8118uB2) interfaceC9576ze0).O;
                }
                objB = c1163Le0.b(new C8642w9(new C4696hQ1(), new C7287r6(interfaceC9576ze0, 3), aw, 3), this);
                if (objB != xu) {
                    objB = ug2;
                }
                if (objB != xu) {
                    objB = ug2;
                }
                if (objB != xu) {
                    objB = ug2;
                }
                if (objB == xu) {
                    return xu;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return ug2;
        }
        Gg3.i(obj);
        InterfaceC9576ze0 interfaceC9576ze2 = (InterfaceC9576ze0) this.U;
        this.U = interfaceC9576ze2;
        this.T = 1;
        Object objH = AbstractC5030if3.h(pw.Q.i(), new IW(pw, null), this);
        if (objH == xu) {
            return xu;
        }
        interfaceC9576ze0 = interfaceC9576ze2;
        obj = objH;
        abstractC2128Ul2 = (AbstractC2128Ul2) obj;
        if (abstractC2128Ul2 instanceof C4450gW) {
            Object obj2 = ((C4450gW) abstractC2128Ul2).b;
            this.U = interfaceC9576ze0;
            this.S = (C4450gW) abstractC2128Ul2;
            this.T = 2;
            if (interfaceC9576ze0.p(obj2, this) == xu) {
                return xu;
            }
        } else {
            if (abstractC2128Ul2 instanceof KG2) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542".toString());
            }
            if (abstractC2128Ul2 instanceof VN1) {
                throw ((VN1) abstractC2128Ul2).b;
            }
            if (abstractC2128Ul2 instanceof C9303yd0) {
                return ug2;
            }
        }
        c1163Le0 = new C1163Le0((C2544Yl2) pw.U.O, new C9539zW(2, null), 2);
        aw = new AW(abstractC2128Ul2, null);
        this.U = null;
        this.S = null;
        this.T = 3;
        if (!(interfaceC9576ze0 instanceof C8118uB2)) {
            throw ((C8118uB2) interfaceC9576ze0).O;
        }
        objB = c1163Le0.b(new C8642w9(new C4696hQ1(), new C7287r6(interfaceC9576ze0, 3), aw, 3), this);
        if (objB != xu) {
            objB = ug2;
        }
        if (objB != xu) {
            objB = ug2;
        }
        if (objB != xu) {
            objB = ug2;
        }
        if (objB == xu) {
            return xu;
        }
        return ug2;
    }
}
