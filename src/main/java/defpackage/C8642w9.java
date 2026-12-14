package defpackage;

/* JADX INFO: renamed from: w9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8642w9 implements InterfaceC9576ze0 {
    public final /* synthetic */ int O;
    public final Object P;
    public final Object Q;
    public final Object R;

    public C8642w9(C9134y00 c9134y00, C5766lQ1 c5766lQ1, InterfaceC9576ze0 interfaceC9576ze0) {
        this.O = 2;
        this.Q = c9134y00;
        this.P = c5766lQ1;
        this.R = interfaceC9576ze0;
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x0176  */
    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        C8374v9 c8374v9;
        C8642w9 c8642w9;
        boolean zBooleanValue;
        C8866x00 c8866x00;
        C1266Me0 c1266Me0;
        C8642w9 c8642w10;
        XU xu = XU.O;
        Object obj2 = this.R;
        Object obj3 = this.Q;
        UG2 ug2 = UG2.a;
        Object obj4 = this.P;
        switch (this.O) {
            case 0:
                if (interfaceC4174fU instanceof C8374v9) {
                    c8374v9 = (C8374v9) interfaceC4174fU;
                    int i = c8374v9.V;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c8374v9.V = i - Integer.MIN_VALUE;
                    } else {
                        c8374v9 = new C8374v9(this, interfaceC4174fU);
                    }
                } else {
                    c8374v9 = new C8374v9(this, interfaceC4174fU);
                }
                Object obj5 = c8374v9.T;
                int i2 = c8374v9.V;
                if (i2 == 0) {
                    Gg3.i(obj5);
                    SD0 sd0 = (SD0) ((C5766lQ1) obj4).O;
                    if (sd0 != null) {
                        sd0.g(new C6499o9());
                        c8374v9.R = this;
                        c8374v9.S = obj;
                        c8374v9.getClass();
                        c8374v9.V = 1;
                        if (sd0.O(c8374v9) == xu) {
                            return xu;
                        }
                    }
                    c8642w9 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c8374v9.S;
                    c8642w9 = c8374v9.R;
                    Gg3.i(obj5);
                }
                C5766lQ1 c5766lQ1 = (C5766lQ1) c8642w9.P;
                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) c8642w9.R;
                WU wu = (WU) c8642w9.Q;
                c5766lQ1.O = AbstractC5030if3.f(wu, null, 4, new C8106u9(interfaceC0555Fi0, obj, wu, null), 1);
                return ug2;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    OE2 oe2 = (OE2) obj3;
                    zBooleanValue = ((Boolean) ((InterfaceC0555Fi0) ((InterfaceC2232Vl2) obj2).getValue()).j(oe2.c(), oe2.d.getValue())).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ((C9229yL1) obj4).setValue(Boolean.valueOf(zBooleanValue));
                return ug2;
            case 2:
                if (interfaceC4174fU instanceof C8866x00) {
                    c8866x00 = (C8866x00) interfaceC4174fU;
                    int i3 = c8866x00.T;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c8866x00.T = i3 - Integer.MIN_VALUE;
                    } else {
                        c8866x00 = new C8866x00(this, interfaceC4174fU);
                    }
                } else {
                    c8866x00 = new C8866x00(this, interfaceC4174fU);
                }
                Object obj6 = c8866x00.R;
                int i4 = c8866x00.T;
                if (i4 == 0) {
                    Gg3.i(obj6);
                    C9134y00 c9134y00 = (C9134y00) obj3;
                    Object objK = c9134y00.P.k(obj);
                    C5766lQ1 c5766lQ2 = (C5766lQ1) obj4;
                    Object obj7 = c5766lQ2.O;
                    if (obj7 == B53.a || !((Boolean) c9134y00.Q.j(obj7, objK)).booleanValue()) {
                        c5766lQ2.O = objK;
                        c8866x00.T = 1;
                        if (((InterfaceC9576ze0) obj2).p(obj, c8866x00) == xu) {
                            return xu;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj6);
                }
                return ug2;
            case 3:
                if (interfaceC4174fU instanceof C1266Me0) {
                    c1266Me0 = (C1266Me0) interfaceC4174fU;
                    int i5 = c1266Me0.V;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c1266Me0.V = i5 - Integer.MIN_VALUE;
                    } else {
                        c1266Me0 = new C1266Me0(this, interfaceC4174fU);
                    }
                } else {
                    c1266Me0 = new C1266Me0(this, interfaceC4174fU);
                }
                Object objJ = c1266Me0.T;
                int i6 = c1266Me0.V;
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            obj = c1266Me0.S;
                            c8642w10 = c1266Me0.R;
                            Gg3.i(objJ);
                            if (!((Boolean) objJ).booleanValue()) {
                                ((C4696hQ1) c8642w10.P).O = true;
                                c1266Me0.R = null;
                                c1266Me0.S = null;
                                c1266Me0.V = 3;
                                if (((InterfaceC9576ze0) c8642w10.Q).p(obj, c1266Me0) == xu) {
                                    return xu;
                                }
                            }
                        } else if (i6 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    Gg3.i(objJ);
                } else {
                    Gg3.i(objJ);
                    if (((C4696hQ1) obj4).O) {
                        c1266Me0.V = 1;
                        if (((InterfaceC9576ze0) obj3).p(obj, c1266Me0) == xu) {
                            return xu;
                        }
                    } else {
                        c1266Me0.R = this;
                        c1266Me0.S = obj;
                        c1266Me0.V = 2;
                        objJ = ((InterfaceC0555Fi0) obj2).j(obj, c1266Me0);
                        if (objJ == xu) {
                            return xu;
                        }
                        c8642w10 = this;
                        if (!((Boolean) objJ).booleanValue()) {
                            ((C4696hQ1) c8642w10.P).O = true;
                            c1266Me0.R = null;
                            c1266Me0.S = null;
                            c1266Me0.V = 3;
                            if (((InterfaceC9576ze0) c8642w10.Q).p(obj, c1266Me0) == xu) {
                                return xu;
                            }
                        }
                    }
                }
                return ug2;
            case 4:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                C4696hQ1 c4696hQ1 = (C4696hQ1) obj4;
                if (c4696hQ1.O && !zBooleanValue2) {
                    boolean z = !((C9224yK0) obj3).d();
                    C6172mw2 c6172mw2 = AbstractC8051tx2.a;
                    ((InterfaceC6123mk1) obj2).setValue(Boolean.valueOf(z));
                }
                c4696hQ1.O = zBooleanValue2;
                return ug2;
            case 5:
                if (((EnumC8942xG2) obj) != ((EnumC8942xG2) obj4)) {
                    C4696hQ1 c4696hQ2 = (C4696hQ1) obj3;
                    if (!c4696hQ2.O) {
                        AbstractActivityC9503zN abstractActivityC9503zN = (AbstractActivityC9503zN) obj2;
                        if (!abstractActivityC9503zN.isFinishing()) {
                            c4696hQ2.O = true;
                            abstractActivityC9503zN.recreate();
                        }
                    }
                }
                return ug2;
            default:
                Object objR = Ng3.r((PU) obj4, obj, obj3, (MG2) obj2, interfaceC4174fU);
                return objR == xu ? objR : ug2;
        }
    }

    public /* synthetic */ C8642w9(Object obj, Object obj2, Object obj3, int i) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }

    public C8642w9(InterfaceC9576ze0 interfaceC9576ze0, PU pu) {
        this.O = 6;
        this.P = pu;
        this.Q = pu.C(0, C3924eY1.r0);
        this.R = new MG2(interfaceC9576ze0, null);
    }
}
