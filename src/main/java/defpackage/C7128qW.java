package defpackage;

/* JADX INFO: renamed from: qW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7128qW {
    public final /* synthetic */ InterfaceC0460Ek1 a;
    public final /* synthetic */ C4696hQ1 b;
    public final /* synthetic */ C5766lQ1 c;
    public final /* synthetic */ PW d;

    public C7128qW(InterfaceC0460Ek1 interfaceC0460Ek1, C4696hQ1 c4696hQ1, C5766lQ1 c5766lQ1, PW pw) {
        this.a = interfaceC0460Ek1;
        this.b = c4696hQ1;
        this.c = c5766lQ1;
        this.d = pw;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b4 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:21:0x0050, B:35:0x00ac, B:37:0x00b4), top: B:53:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(C5788lW c5788lW, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C6860pW c6860pW;
        C4696hQ1 c4696hQ1;
        C5766lQ1 c5766lQ1;
        PW pw;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0555Fi0 interfaceC0555Fi0;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        PW pw2;
        Object obj;
        C5766lQ1 c5766lQ2;
        InterfaceC0460Ek1 interfaceC0460Ek4;
        if (interfaceC4174fU instanceof C6860pW) {
            c6860pW = (C6860pW) interfaceC4174fU;
            int i = c6860pW.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6860pW.Y = i - Integer.MIN_VALUE;
            } else {
                c6860pW = new C6860pW(this, interfaceC4174fU);
            }
        } else {
            c6860pW = new C6860pW(this, interfaceC4174fU);
        }
        Object obj2 = c6860pW.W;
        XU xu = XU.O;
        int i2 = c6860pW.Y;
        try {
            if (i2 == 0) {
                Gg3.i(obj2);
                c6860pW.R = c5788lW;
                InterfaceC0460Ek1 interfaceC0460Ek5 = this.a;
                c6860pW.S = interfaceC0460Ek5;
                c4696hQ1 = this.b;
                c6860pW.T = c4696hQ1;
                c5766lQ1 = this.c;
                c6860pW.U = c5766lQ1;
                pw = this.d;
                c6860pW.V = pw;
                c6860pW.Y = 1;
                C0772Hk1 c0772Hk1 = (C0772Hk1) interfaceC0460Ek5;
                Object objD = c0772Hk1.d(c6860pW, null);
                interfaceC0555Fi0 = c5788lW;
                interfaceC0460Ek1 = c0772Hk1;
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj = c6860pW.T;
                        c5766lQ2 = (C5766lQ1) c6860pW.S;
                        interfaceC0460Ek2 = (InterfaceC0460Ek1) c6860pW.R;
                        try {
                            Gg3.i(obj2);
                            interfaceC0460Ek4 = interfaceC0460Ek2;
                            c5766lQ2.O = obj;
                            c5766lQ1 = c5766lQ2;
                            interfaceC0460Ek2 = interfaceC0460Ek4;
                            Object obj3 = c5766lQ1.O;
                            ((C0772Hk1) interfaceC0460Ek2).f(null);
                            return obj3;
                        } catch (Throwable th) {
                            th = th;
                            ((C0772Hk1) interfaceC0460Ek2).f(null);
                            throw th;
                        }
                    }
                    pw2 = (PW) c6860pW.T;
                    c5766lQ1 = (C5766lQ1) c6860pW.S;
                    interfaceC0460Ek3 = (InterfaceC0460Ek1) c6860pW.R;
                    try {
                        Gg3.i(obj2);
                        interfaceC0460Ek3 = interfaceC0460Ek3;
                        if (AbstractC2894ag3.b(obj2, c5766lQ1.O)) {
                            interfaceC0460Ek2 = interfaceC0460Ek3;
                        } else {
                            c6860pW.R = interfaceC0460Ek3;
                            c6860pW.S = c5766lQ1;
                            c6860pW.T = obj2;
                            c6860pW.Y = 3;
                            if (pw2.i(obj2, false, c6860pW) == xu) {
                                return xu;
                            }
                            obj = obj2;
                            c5766lQ2 = c5766lQ1;
                            interfaceC0460Ek4 = interfaceC0460Ek3;
                            c5766lQ2.O = obj;
                            c5766lQ1 = c5766lQ2;
                            interfaceC0460Ek2 = interfaceC0460Ek4;
                        }
                        Object obj4 = c5766lQ1.O;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return obj4;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC0460Ek2 = interfaceC0460Ek3;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                PW pw3 = c6860pW.V;
                c5766lQ1 = c6860pW.U;
                c4696hQ1 = (C4696hQ1) c6860pW.T;
                InterfaceC0460Ek1 interfaceC0460Ek6 = (InterfaceC0460Ek1) c6860pW.S;
                InterfaceC0555Fi0 interfaceC0555Fi1 = (InterfaceC0555Fi0) c6860pW.R;
                Gg3.i(obj2);
                interfaceC0460Ek1 = interfaceC0460Ek6;
                pw = pw3;
                interfaceC0555Fi0 = interfaceC0555Fi1;
            }
            if (!(true ^ c4696hQ1.O)) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.".toString());
            }
            Object obj5 = c5766lQ1.O;
            c6860pW.R = interfaceC0460Ek1;
            c6860pW.S = c5766lQ1;
            c6860pW.T = pw;
            c6860pW.U = null;
            c6860pW.V = null;
            c6860pW.Y = 2;
            Object objJ = interfaceC0555Fi0.j(obj5, c6860pW);
            if (objJ == xu) {
                return xu;
            }
            interfaceC0460Ek3 = interfaceC0460Ek1;
            obj2 = objJ;
            pw2 = pw;
            if (AbstractC2894ag3.b(obj2, c5766lQ1.O)) {
                c6860pW.R = interfaceC0460Ek3;
                c6860pW.S = c5766lQ1;
                c6860pW.T = obj2;
                c6860pW.Y = 3;
                if (pw2.i(obj2, false, c6860pW) == xu) {
                    return xu;
                }
                obj = obj2;
                c5766lQ2 = c5766lQ1;
                interfaceC0460Ek4 = interfaceC0460Ek3;
                c5766lQ2.O = obj;
                c5766lQ1 = c5766lQ2;
                interfaceC0460Ek2 = interfaceC0460Ek4;
            } else {
                interfaceC0460Ek2 = interfaceC0460Ek3;
            }
            Object obj6 = c5766lQ1.O;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return obj6;
        } catch (Throwable th3) {
            th = th3;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }
}
