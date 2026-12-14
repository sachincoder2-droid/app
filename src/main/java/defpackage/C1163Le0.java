package defpackage;

/* JADX INFO: renamed from: Le0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1163Le0 implements InterfaceC9308ye0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC9308ye0 P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C1163Le0(InterfaceC1802Ri0 interfaceC1802Ri0, AbstractC2352Wp2 abstractC2352Wp2, int i) {
        this.O = i;
        this.P = interfaceC1802Ri0;
        this.Q = (InterfaceC0555Fi0) abstractC2352Wp2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // defpackage.InterfaceC9308ye0
    public final Object b(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C1059Ke0 c1059Ke0;
        Throwable th;
        C8205uX1 c8205uX1;
        C1163Le0 c1163Le0;
        InterfaceC9576ze0 interfaceC9576ze1;
        InterfaceC9308ye0 interfaceC9308ye0;
        C1370Ne0 c1370Ne0;
        C1578Pe0 c1578Pe0;
        switch (this.O) {
            case 0:
                if (interfaceC4174fU instanceof C1059Ke0) {
                    c1059Ke0 = (C1059Ke0) interfaceC4174fU;
                    int i = c1059Ke0.S;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c1059Ke0.S = i - Integer.MIN_VALUE;
                    } else {
                        c1059Ke0 = new C1059Ke0(this, interfaceC4174fU);
                    }
                } else {
                    c1059Ke0 = new C1059Ke0(this, interfaceC4174fU);
                }
                Object obj = c1059Ke0.R;
                XU xu = XU.O;
                int i2 = c1059Ke0.S;
                if (i2 == 0) {
                    Gg3.i(obj);
                    C8205uX1 c8205uX2 = new C8205uX1(interfaceC9576ze0, c1059Ke0.P);
                    try {
                        InterfaceC0555Fi0 interfaceC0555Fi0 = this.Q;
                        c1059Ke0.U = this;
                        c1059Ke0.V = interfaceC9576ze0;
                        c1059Ke0.W = c8205uX2;
                        c1059Ke0.S = 1;
                        if (interfaceC0555Fi0.j(c8205uX2, c1059Ke0) == xu) {
                            return xu;
                        }
                        c1163Le0 = this;
                        interfaceC9576ze1 = interfaceC9576ze0;
                        c8205uX1 = c8205uX2;
                        c8205uX1.w();
                        interfaceC9308ye0 = c1163Le0.P;
                        c1059Ke0.U = null;
                        c1059Ke0.V = null;
                        c1059Ke0.W = null;
                        c1059Ke0.S = 2;
                        if (interfaceC9308ye0.b(interfaceC9576ze1, c1059Ke0) == xu) {
                            return xu;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c8205uX1 = c8205uX2;
                        c8205uX1.w();
                        throw th;
                    }
                } else if (i2 == 1) {
                    c8205uX1 = c1059Ke0.W;
                    interfaceC9576ze1 = c1059Ke0.V;
                    c1163Le0 = c1059Ke0.U;
                    try {
                        Gg3.i(obj);
                        c8205uX1.w();
                        interfaceC9308ye0 = c1163Le0.P;
                        c1059Ke0.U = null;
                        c1059Ke0.V = null;
                        c1059Ke0.W = null;
                        c1059Ke0.S = 2;
                        if (interfaceC9308ye0.b(interfaceC9576ze1, c1059Ke0) == xu) {
                            return xu;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        c8205uX1.w();
                        throw th;
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            case 1:
                Object objB = this.P.b(new C8642w9(new C4696hQ1(), interfaceC9576ze0, this.Q, 3), interfaceC4174fU);
                return objB == XU.O ? objB : UG2.a;
            default:
                if (interfaceC4174fU instanceof C1370Ne0) {
                    c1370Ne0 = (C1370Ne0) interfaceC4174fU;
                    int i3 = c1370Ne0.S;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c1370Ne0.S = i3 - Integer.MIN_VALUE;
                    } else {
                        c1370Ne0 = new C1370Ne0(this, interfaceC4174fU);
                    }
                } else {
                    c1370Ne0 = new C1370Ne0(this, interfaceC4174fU);
                }
                Object obj2 = c1370Ne0.R;
                XU xu2 = XU.O;
                int i4 = c1370Ne0.S;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1578Pe0 = c1370Ne0.U;
                    try {
                        Gg3.i(obj2);
                    } catch (C6989q e) {
                        e = e;
                        if (e.O != c1578Pe0) {
                            throw e;
                        }
                    }
                    break;
                } else {
                    Gg3.i(obj2);
                    InterfaceC9308ye0 interfaceC9308ye1 = this.P;
                    C1578Pe0 c1578Pe1 = new C1578Pe0(0, this.Q, interfaceC9576ze0);
                    try {
                        c1370Ne0.U = c1578Pe1;
                        c1370Ne0.S = 1;
                        if (interfaceC9308ye1.b(c1578Pe1, c1370Ne0) == xu2) {
                            return xu2;
                        }
                    } catch (C6989q e2) {
                        e = e2;
                        c1578Pe0 = c1578Pe1;
                        if (e.O != c1578Pe0) {
                            throw e;
                        }
                    }
                }
                return UG2.a;
        }
    }

    public C1163Le0(C7931tW c7931tW, InterfaceC9308ye0 interfaceC9308ye0) {
        this.O = 0;
        this.Q = c7931tW;
        this.P = interfaceC9308ye0;
    }
}
