package defpackage;

import java.io.File;

/* JADX INFO: renamed from: ov, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6701ov extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5766lQ1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C7504rv V;
    public final /* synthetic */ InterfaceC0139Bi0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6701ov(C7504rv c7504rv, C11 c11, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c7504rv;
        this.W = c11;
    }

    public static final EnumC2916al2 x(C5230jQ1 c5230jQ1, String str) {
        int i = c5230jQ1.O + 1;
        c5230jQ1.O = i;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("CALL " + str + " — passed over, still listening (n=" + i + ")");
        return c5230jQ1.O >= 8 ? EnumC2916al2.Q : EnumC2916al2.P;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6701ov) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6701ov c6701ov = new C6701ov(this.V, (C11) this.W, interfaceC4174fU);
        c6701ov.U = obj;
        return c6701ov;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00df  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x0108  */
    /* JADX WARN: Code duplicated, block: B:58:0x0124 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        WU wu2;
        C4522gl2 c4522gl2;
        C5230jQ1 c5230jQ1;
        C5766lQ1 c5766lQ1;
        Object objC;
        Throwable th;
        Object nu1;
        Throwable thA;
        AbstractC2644Zk2 abstractC2644Zk2;
        C6946pp0 c6946pp0;
        C6165mv c6165mv;
        C6946pp0 c6946pp1;
        C5897lv c5897lv;
        C6946pp0 c6946pp2;
        C5629kv c5629kv;
        String message;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        try {
            if (i != 0) {
                if (i == 1) {
                    wu = (WU) this.U;
                    Gg3.i(obj);
                } else if (i == 2) {
                    C5766lQ1 c5766lQ2 = this.S;
                    wu2 = (WU) this.U;
                    try {
                        Gg3.i(obj);
                        objC = obj;
                        c5766lQ1 = c5766lQ2;
                        nu1 = (AbstractC2644Zk2) objC;
                    } catch (Throwable th2) {
                        th = th2;
                        c5766lQ1 = c5766lQ2;
                        nu1 = new NU1(th);
                    }
                    thA = OU1.a(nu1);
                    if (thA != null) {
                        message = thA.getMessage();
                        if (message == null) {
                            message = "threw";
                        }
                        nu1 = new C2540Yk2(message);
                    }
                    abstractC2644Zk2 = (AbstractC2644Zk2) nu1;
                    if (!AbstractC8746wY2.j(wu2)) {
                        return ug2;
                    }
                    if (abstractC2644Zk2 instanceof C2540Yk2) {
                        File file = AbstractC3806e6.a;
                        AbstractC0094Ax.v("CALL ears unavailable (", ((C2540Yk2) abstractC2644Zk2).a, ") — platform recogniser");
                        c6946pp2 = AbstractC8996xU0.a;
                        c5629kv = new C5629kv(this.V, (C11) this.W, null);
                        this.U = null;
                        this.S = null;
                        this.T = 3;
                        if (AbstractC5030if3.h(c6946pp2, c5629kv, this) == xu) {
                            return xu;
                        }
                    } else if (abstractC2644Zk2 instanceof C2436Xk2) {
                        this.V.j = true;
                        AX ax = AbstractC5651l00.a;
                        c6946pp1 = AbstractC8996xU0.a;
                        c5897lv = new C5897lv(this.V, (C11) this.W, null);
                        this.U = null;
                        this.S = null;
                        this.T = 4;
                        if (AbstractC5030if3.h(c6946pp1, c5897lv, this) == xu) {
                            return xu;
                        }
                    } else if (abstractC2644Zk2 instanceof C2332Wk2) {
                        AX ax2 = AbstractC5651l00.a;
                        c6946pp0 = AbstractC8996xU0.a;
                        c6165mv = new C6165mv(this.V, (C11) this.W, c5766lQ1, null);
                        this.U = null;
                        this.S = null;
                        this.T = 5;
                        if (AbstractC5030if3.h(c6946pp0, c6165mv, this) == xu) {
                            return xu;
                        }
                    }
                } else {
                    if (i != 3 && i != 4 && i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return ug2;
            }
            Gg3.i(obj);
            wu = (WU) this.U;
            this.U = wu;
            this.T = 1;
            if (R03.b(250L, this) == xu) {
                return xu;
            }
            C6433nv c6433nv = new C6433nv(this.V, c5766lQ1, c5230jQ1, null);
            this.U = wu2;
            this.S = c5766lQ1;
            this.T = 2;
            objC = C4522gl2.c(c4522gl2, 28000L, c6433nv, this);
            if (objC == xu) {
                return xu;
            }
            nu1 = (AbstractC2644Zk2) objC;
        } catch (Throwable th3) {
            th = th3;
            nu1 = new NU1(th);
        }
        wu2 = wu;
        c4522gl2 = this.V.r;
        if (c4522gl2 == null) {
            c4522gl2 = new C4522gl2(this.V.a);
        }
        this.V.r = null;
        c5230jQ1 = new C5230jQ1();
        c5766lQ1 = new C5766lQ1();
        c5766lQ1.O = EnumC4827hv.Q;
        thA = OU1.a(nu1);
        if (thA != null) {
            message = thA.getMessage();
            if (message == null) {
                message = "threw";
            }
            nu1 = new C2540Yk2(message);
        }
        abstractC2644Zk2 = (AbstractC2644Zk2) nu1;
        if (!AbstractC8746wY2.j(wu2)) {
            return ug2;
        }
        if (abstractC2644Zk2 instanceof C2540Yk2) {
            File file2 = AbstractC3806e6.a;
            AbstractC0094Ax.v("CALL ears unavailable (", ((C2540Yk2) abstractC2644Zk2).a, ") — platform recogniser");
            c6946pp2 = AbstractC8996xU0.a;
            c5629kv = new C5629kv(this.V, (C11) this.W, null);
            this.U = null;
            this.S = null;
            this.T = 3;
            if (AbstractC5030if3.h(c6946pp2, c5629kv, this) == xu) {
                return xu;
            }
        } else if (abstractC2644Zk2 instanceof C2436Xk2) {
            this.V.j = true;
            AX ax3 = AbstractC5651l00.a;
            c6946pp1 = AbstractC8996xU0.a;
            c5897lv = new C5897lv(this.V, (C11) this.W, null);
            this.U = null;
            this.S = null;
            this.T = 4;
            if (AbstractC5030if3.h(c6946pp1, c5897lv, this) == xu) {
                return xu;
            }
        } else if (abstractC2644Zk2 instanceof C2332Wk2) {
            AX ax4 = AbstractC5651l00.a;
            c6946pp0 = AbstractC8996xU0.a;
            c6165mv = new C6165mv(this.V, (C11) this.W, c5766lQ1, null);
            this.U = null;
            this.S = null;
            this.T = 5;
            if (AbstractC5030if3.h(c6946pp0, c6165mv, this) == xu) {
                return xu;
            }
        }
        return ug2;
    }
}
