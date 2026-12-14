package defpackage;

/* JADX INFO: renamed from: Zd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2616Zd2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5286jd2 S;
    public InterfaceC9305yd2 T;
    public int U;
    public final /* synthetic */ C0853Ie2 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2616Zd2(InterfaceC4174fU interfaceC4174fU, C0853Ie2 c0853Ie2, String str, String str2) {
        super(2, interfaceC4174fU);
        this.V = c0853Ie2;
        this.W = str;
        this.X = str2;
    }

    public static final C7697sd2 x(C0853Ie2 c0853Ie2, String str, C5286jd2 c5286jd2, String str2, Boolean bool) {
        C7057qE0 c7057qE0 = C0853Ie2.I;
        c0853Ie2.P(bool, str, str2);
        C5286jd2 c5286jd2E = c0853Ie2.b.e(str);
        if (c5286jd2E != null) {
            c5286jd2 = c5286jd2E;
        }
        return new C7697sd2(c5286jd2, false);
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2616Zd2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2616Zd2(interfaceC4174fU, this.V, this.W, this.X);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00df  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x010e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0176 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        C5286jd2 c5286jd2;
        InterfaceC9305yd2 interfaceC9305yd2D;
        InterfaceC5614kr0 interfaceC5614kr0;
        String strN;
        InterfaceC9305yd2 c6358nd2;
        InterfaceC1846Rt0 interfaceC1846Rt0;
        XU xu = XU.O;
        int i = this.U;
        C9037xd2 c9037xd2 = C9037xd2.a;
        String str = this.X;
        String str2 = this.W;
        C0853Ie2 c0853Ie2 = this.V;
        if (i == 0) {
            Gg3.i(obj);
            C5286jd2 c5286jd2E = c0853Ie2.b.e(str2);
            if (c5286jd2E == null) {
                return C8769wd2.a;
            }
            if (str.length() == 0) {
                return c9037xd2;
            }
            if (c0853Ie2.F()) {
                this.S = c5286jd2E;
                this.U = 1;
                Object objM = c0853Ie2.M(c5286jd2E, this);
                if (objM == xu) {
                    return xu;
                }
                c5286jd2 = c5286jd2E;
                obj = objM;
            } else {
                c5286jd2 = c5286jd2E;
            }
            C7057qE0 c7057qE0 = C0853Ie2.I;
            if (c0853Ie2.w()) {
                C1526Or0 c1526Or0U = c0853Ie2.u();
                String str3 = c5286jd2.a;
                this.S = c5286jd2;
                this.U = 3;
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C0799Hr0(str3, str, c1526Or0U, null), this);
                if (obj == xu) {
                    return xu;
                }
                interfaceC1846Rt0 = (InterfaceC1846Rt0) obj;
                if (interfaceC1846Rt0 instanceof C1430Nt0) {
                    return x(c0853Ie2, str2, c5286jd2, ((C1430Nt0) interfaceC1846Rt0).b, Boolean.FALSE);
                }
                if (AbstractC2894ag3.b(interfaceC1846Rt0, C1742Qt0.a)) {
                    return c9037xd2;
                }
                if (interfaceC1846Rt0 instanceof C1119Kt0) {
                    return new C7162qd2(((C1119Kt0) interfaceC1846Rt0).a);
                }
                interfaceC9305yd2D = C0853Ie2.d(c0853Ie2, interfaceC1846Rt0);
            } else {
                interfaceC9305yd2D = C8233ud2.a;
            }
            c0853Ie2.getClass();
            strN = C0853Ie2.n(c5286jd2);
            if (strN != null) {
                return interfaceC9305yd2D;
            }
            return interfaceC9305yd2D;
        }
        if (i == 1) {
            c5286jd2 = this.S;
            Gg3.i(obj);
        } else {
            if (i == 2) {
                c5286jd2 = this.S;
                Gg3.i(obj);
                interfaceC5614kr0 = (InterfaceC5614kr0) obj;
                if (interfaceC5614kr0 instanceof C5079ir0) {
                    C5079ir0 c5079ir0 = (C5079ir0) interfaceC5614kr0;
                    return x(c0853Ie2, str2, c5286jd2, c5079ir0.a, Boolean.valueOf(c5079ir0.b));
                }
                if (AbstractC2894ag3.b(interfaceC5614kr0, C5346jr0.a)) {
                    return c9037xd2;
                }
                if (interfaceC5614kr0 instanceof C4812hr0) {
                    return new C7162qd2(((C4812hr0) interfaceC5614kr0).a);
                }
                AbstractC2894ag3.b(interfaceC5614kr0, C4544gr0.a);
                C7057qE0 c7057qE1 = C0853Ie2.I;
                if (c0853Ie2.w()) {
                    interfaceC9305yd2D = C8233ud2.a;
                } else {
                    C1526Or0 c1526Or0U2 = c0853Ie2.u();
                    String str4 = c5286jd2.a;
                    this.S = c5286jd2;
                    this.U = 3;
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C0799Hr0(str4, str, c1526Or0U2, null), this);
                    if (obj == xu) {
                        return xu;
                    }
                    interfaceC1846Rt0 = (InterfaceC1846Rt0) obj;
                    if (interfaceC1846Rt0 instanceof C1430Nt0) {
                        return x(c0853Ie2, str2, c5286jd2, ((C1430Nt0) interfaceC1846Rt0).b, Boolean.FALSE);
                    }
                    if (AbstractC2894ag3.b(interfaceC1846Rt0, C1742Qt0.a)) {
                        return c9037xd2;
                    }
                    if (interfaceC1846Rt0 instanceof C1119Kt0) {
                        return new C7162qd2(((C1119Kt0) interfaceC1846Rt0).a);
                    }
                    interfaceC9305yd2D = C0853Ie2.d(c0853Ie2, interfaceC1846Rt0);
                }
                c0853Ie2.getClass();
                strN = C0853Ie2.n(c5286jd2);
                if (strN != null) {
                    return interfaceC9305yd2D;
                }
                return interfaceC9305yd2D;
            }
            if (i == 3) {
                c5286jd2 = this.S;
                Gg3.i(obj);
                interfaceC1846Rt0 = (InterfaceC1846Rt0) obj;
                if (interfaceC1846Rt0 instanceof C1430Nt0) {
                    return x(c0853Ie2, str2, c5286jd2, ((C1430Nt0) interfaceC1846Rt0).b, Boolean.FALSE);
                }
                if (AbstractC2894ag3.b(interfaceC1846Rt0, C1742Qt0.a)) {
                    return c9037xd2;
                }
                if (interfaceC1846Rt0 instanceof C1119Kt0) {
                    return new C7162qd2(((C1119Kt0) interfaceC1846Rt0).a);
                }
                interfaceC9305yd2D = C0853Ie2.d(c0853Ie2, interfaceC1846Rt0);
                c0853Ie2.getClass();
                strN = C0853Ie2.n(c5286jd2);
                if (strN != null || c0853Ie2.t().e(false) != null) {
                    return interfaceC9305yd2D;
                }
                C0378Dq c0378DqT = c0853Ie2.t();
                C2141Up c2141Up = new C2141Up(str, false);
                this.S = c5286jd2;
                this.T = interfaceC9305yd2D;
                this.U = 4;
                Object objC = c0378DqT.c(strN, c2141Up, this);
                if (objC == xu) {
                    return xu;
                }
                c6358nd2 = interfaceC9305yd2D;
                obj = objC;
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6358nd2 = this.T;
                c5286jd2 = this.S;
                Gg3.i(obj);
            }
        }
        InterfaceC4539gq interfaceC4539gq = (InterfaceC4539gq) obj;
        if (interfaceC4539gq instanceof C4271fq) {
            C4271fq c4271fq = (C4271fq) interfaceC4539gq;
            return x(c0853Ie2, str2, c5286jd2, c4271fq.c, Boolean.valueOf(c4271fq.a.c));
        }
        if (interfaceC4539gq instanceof C4003eq) {
            C4003eq c4003eq = (C4003eq) interfaceC4539gq;
            int iOrdinal = c4003eq.a.ordinal();
            if (iOrdinal == 5) {
                return c9037xd2;
            }
            if (iOrdinal == 11 || iOrdinal == 8) {
                c6358nd2 = new C6358nd2(c4003eq.a);
            } else if (iOrdinal == 9) {
                return new C7162qd2(60);
            }
        }
        return c6358nd2;
        String str5 = (String) obj;
        if (str5 != null) {
            C9633zr0 c9633zr0 = c0853Ie2.c;
            this.S = c5286jd2;
            this.U = 2;
            c9633zr0.getClass();
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C8829wr0(c9633zr0, str5, str, null), this);
            if (obj == xu) {
                return xu;
            }
            interfaceC5614kr0 = (InterfaceC5614kr0) obj;
            if (interfaceC5614kr0 instanceof C5079ir0) {
                C5079ir0 c5079ir1 = (C5079ir0) interfaceC5614kr0;
                return x(c0853Ie2, str2, c5286jd2, c5079ir1.a, Boolean.valueOf(c5079ir1.b));
            }
            if (AbstractC2894ag3.b(interfaceC5614kr0, C5346jr0.a)) {
                return c9037xd2;
            }
            if (interfaceC5614kr0 instanceof C4812hr0) {
                return new C7162qd2(((C4812hr0) interfaceC5614kr0).a);
            }
            AbstractC2894ag3.b(interfaceC5614kr0, C4544gr0.a);
            C7057qE0 c7057qE2 = C0853Ie2.I;
            if (c0853Ie2.w()) {
                interfaceC9305yd2D = C8233ud2.a;
            } else {
                C1526Or0 c1526Or0U3 = c0853Ie2.u();
                String str6 = c5286jd2.a;
                this.S = c5286jd2;
                this.U = 3;
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C0799Hr0(str6, str, c1526Or0U3, null), this);
                if (obj == xu) {
                    return xu;
                }
                interfaceC1846Rt0 = (InterfaceC1846Rt0) obj;
                if (interfaceC1846Rt0 instanceof C1430Nt0) {
                    return x(c0853Ie2, str2, c5286jd2, ((C1430Nt0) interfaceC1846Rt0).b, Boolean.FALSE);
                }
                if (AbstractC2894ag3.b(interfaceC1846Rt0, C1742Qt0.a)) {
                    return c9037xd2;
                }
                if (interfaceC1846Rt0 instanceof C1119Kt0) {
                    return new C7162qd2(((C1119Kt0) interfaceC1846Rt0).a);
                }
                interfaceC9305yd2D = C0853Ie2.d(c0853Ie2, interfaceC1846Rt0);
            }
        } else {
            C7057qE0 c7057qE3 = C0853Ie2.I;
            if (c0853Ie2.w()) {
                interfaceC9305yd2D = C8233ud2.a;
            } else {
                C1526Or0 c1526Or0U4 = c0853Ie2.u();
                String str7 = c5286jd2.a;
                this.S = c5286jd2;
                this.U = 3;
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C0799Hr0(str7, str, c1526Or0U4, null), this);
                if (obj == xu) {
                    return xu;
                }
                interfaceC1846Rt0 = (InterfaceC1846Rt0) obj;
                if (interfaceC1846Rt0 instanceof C1430Nt0) {
                    return x(c0853Ie2, str2, c5286jd2, ((C1430Nt0) interfaceC1846Rt0).b, Boolean.FALSE);
                }
                if (AbstractC2894ag3.b(interfaceC1846Rt0, C1742Qt0.a)) {
                    return c9037xd2;
                }
                if (interfaceC1846Rt0 instanceof C1119Kt0) {
                    return new C7162qd2(((C1119Kt0) interfaceC1846Rt0).a);
                }
                interfaceC9305yd2D = C0853Ie2.d(c0853Ie2, interfaceC1846Rt0);
            }
        }
        c0853Ie2.getClass();
        strN = C0853Ie2.n(c5286jd2);
        if (strN != null) {
            return interfaceC9305yd2D;
        }
        return interfaceC9305yd2D;
    }
}
