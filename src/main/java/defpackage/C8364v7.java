package defpackage;

import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: v7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8364v7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public SD0 S;
    public G6 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ F6 W;
    public final /* synthetic */ H7 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8364v7(F6 f6, H7 h7, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = f6;
        this.X = h7;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8364v7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8364v7 c8364v7 = new C8364v7(this.W, this.X, interfaceC4174fU);
        c8364v7.V = obj;
        return c8364v7;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0245 A[Catch: all -> 0x0258, LOOP:0: B:100:0x023f->B:102:0x0245, LOOP_END, TryCatch #1 {all -> 0x0258, blocks: (B:99:0x0235, B:100:0x023f, B:102:0x0245, B:105:0x025a), top: B:116:0x0235 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0271 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x0235 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x015e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x00fb A[PHI: r3 r8
  0x00fb: PHI (r3v4 SD0) = (r3v3 SD0), (r3v5 SD0) binds: [B:14:0x007e, B:24:0x00f8] A[DONT_GENERATE, DONT_INLINE]
  0x00fb: PHI (r8v2 SD0) = (r8v1 SD0), (r8v3 SD0) binds: [B:14:0x007e, B:24:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x010f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0110  */
    /* JADX WARN: Code duplicated, block: B:33:0x0131  */
    /* JADX WARN: Code duplicated, block: B:36:0x0159  */
    /* JADX WARN: Code duplicated, block: B:40:0x0162 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #3 {, blocks: (B:38:0x015e, B:40:0x0162), top: B:120:0x015e }] */
    /* JADX WARN: Code duplicated, block: B:47:0x017c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0188 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0199  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a2 A[Catch: all -> 0x01aa, TRY_LEAVE, TryCatch #2 {, blocks: (B:57:0x019e, B:59:0x01a2), top: B:118:0x019e }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x01db  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:94:0x021a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0228  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        SD0 sd0F;
        SD0 sd0F2;
        G6 g6;
        Object objC;
        SD0 sd0;
        Object objA;
        SD0 sd1;
        EnumC4511gj enumC4511gj;
        C8627w6 c8627w6;
        C8627w6 c8627w7;
        Object obj2;
        E6 e6;
        Iterator it;
        F6 f6;
        H7 h7;
        EnumC4243fj enumC4243fj;
        String str;
        XU xu = XU.O;
        switch (this.U) {
            case 0:
                Gg3.i(obj);
                WU wu = (WU) this.V;
                sd0F = AbstractC5030if3.f(wu, null, 0, new C7292r7(this.W, this.X, null), 3);
                sd0F2 = AbstractC5030if3.f(wu, null, 0, new C7560s7(this.W, this.X, null), 3);
                g6 = this.W.h;
                if (g6 != null) {
                    H22 h22 = new H22(this.P);
                    C4682hN c4682hN = g6.d;
                    c4682hN.getClass();
                    C4379gE0 c4379gE0 = C4379gE0.W;
                    ZF2.d(3, c4379gE0);
                    C4647hE0 c4647hE0 = C4647hE0.W;
                    ZF2.d(3, c4647hE0);
                    h22.g(new F22(h22, c4682hN, c4379gE0, c4647hE0, null, new C7828t7(2, null), null), false);
                    C4915iE0 c4915iE0 = C4915iE0.W;
                    ZF2.d(3, c4915iE0);
                    h22.g(new F22(h22, sd0F2, c4915iE0, TP.o0, AbstractC7827t63.e, new C8096u7(1, 0, null), null), false);
                    this.V = sd0F;
                    this.S = sd0F2;
                    this.T = g6;
                    this.U = 1;
                    objC = H22.T.get(h22) instanceof F22 ? h22.c(this) : h22.d(this);
                    if (objC == xu) {
                        return xu;
                    }
                    if (((Boolean) objC).booleanValue() && this.W.i) {
                        sd0 = sd0F;
                    } else {
                        C4682hN c4682hN2 = g6.d;
                        this.V = sd0F;
                        this.S = sd0F2;
                        this.T = g6;
                        this.U = 2;
                        objA = c4682hN2.A(this);
                        if (objA == xu) {
                            return xu;
                        }
                        sd1 = sd0F;
                        enumC4511gj = (EnumC4511gj) objA;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        InterfaceC0139Bi0 interfaceC0139Bi0 = this.X.r;
                        String lowerCase = enumC4511gj.name().toLowerCase(Locale.ROOT);
                        long j = jCurrentTimeMillis - g6.a;
                        long j2 = g6.e > 0 ? jCurrentTimeMillis - g6.e : 0L;
                        StringBuilder sbM = AbstractC0094Ax.m("ATTEND voice who=", lowerCase, " wait_ms=", j);
                        sbM.append(" line_held_ms=");
                        sbM.append(j2);
                        sbM.append(" path=speculate");
                        interfaceC0139Bi0.k(sbM.toString());
                        Set set = AbstractC4779hj.a;
                        if (enumC4511gj == EnumC4511gj.Q) {
                            c8627w7 = this.W.d;
                            synchronized (c8627w7) {
                                if (c8627w7.b == null) {
                                    c8627w7.b = Boolean.FALSE;
                                    c8627w7.b();
                                }
                                break;
                            }
                            this.V = sd1;
                            obj2 = null;
                            this.S = null;
                            this.T = null;
                            this.U = 3;
                            if (AbstractC7981tg3.f(sd0F2, this) == xu) {
                                return xu;
                            }
                            this.V = obj2;
                            this.U = 4;
                            if (AbstractC7981tg3.f(sd1, this) == xu) {
                                return xu;
                            }
                            H7.H(this.X, this.W, "attendOverheard", "speculate");
                            return UG2.a;
                        }
                        c8627w6 = this.W.d;
                        synchronized (c8627w6) {
                            if (c8627w6.b == null) {
                                c8627w6.b = Boolean.TRUE;
                                c8627w6.b();
                            }
                            break;
                        }
                        sd0 = sd1;
                    }
                } else {
                    sd0 = sd0F;
                }
                this.V = sd0;
                this.S = null;
                this.T = null;
                this.U = 5;
                if (sd0F2.O(this) == xu) {
                    return xu;
                }
                if (this.W.i) {
                    this.W.d.a(true);
                    e6 = this.W.a;
                    synchronized (e6) {
                        try {
                            it = e6.a.b().iterator();
                            while (it.hasNext()) {
                                e6.b.add(new C6((String) it.next(), e6.e));
                            }
                            e6.c = true;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    e6.d.s(UG2.a);
                    this.V = null;
                    this.U = 7;
                    if (sd0.O(this) == xu) {
                        return xu;
                    }
                    return UG2.a;
                }
                this.V = null;
                this.U = 6;
                if (AbstractC7981tg3.f(sd0, this) == xu) {
                    return xu;
                }
                f6 = this.W;
                if (!f6.g) {
                    this.X.r.k("ATTEND silent by=llm on a line nobody spoke - nothing said, record kept");
                } else if (f6.n != null) {
                    h7 = this.X;
                    synchronized (h7.C) {
                        h7.P = true;
                    }
                    InterfaceC0139Bi0 interfaceC0139Bi1 = this.X.r;
                    enumC4243fj = this.W.n;
                    if (enumC4243fj != null) {
                        str = enumC4243fj.O;
                    } else {
                        str = null;
                    }
                    interfaceC0139Bi1.k(AbstractC0094Ax.i("ATTEND silent again after overrule why=", str, " chars=", this.W.q.length(), " - nothing said, line kept on the record"));
                } else {
                    H7.H(this.X, this.W, "attendAside", "llm");
                }
                return UG2.a;
            case 1:
                G6 g7 = this.T;
                sd0F2 = this.S;
                sd0F = (SD0) this.V;
                Gg3.i(obj);
                g6 = g7;
                objC = obj;
                if (((Boolean) objC).booleanValue()) {
                    break;
                }
                C4682hN c4682hN3 = g6.d;
                this.V = sd0F;
                this.S = sd0F2;
                this.T = g6;
                this.U = 2;
                objA = c4682hN3.A(this);
                if (objA == xu) {
                    return xu;
                }
                sd1 = sd0F;
                enumC4511gj = (EnumC4511gj) objA;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                InterfaceC0139Bi0 interfaceC0139Bi2 = this.X.r;
                String lowerCase2 = enumC4511gj.name().toLowerCase(Locale.ROOT);
                long j3 = jCurrentTimeMillis2 - g6.a;
                if (g6.e > 0) {
                }
                StringBuilder sbM2 = AbstractC0094Ax.m("ATTEND voice who=", lowerCase2, " wait_ms=", j3);
                sbM2.append(" line_held_ms=");
                sbM2.append(j2);
                sbM2.append(" path=speculate");
                interfaceC0139Bi2.k(sbM2.toString());
                Set set2 = AbstractC4779hj.a;
                if (enumC4511gj == EnumC4511gj.Q) {
                    c8627w7 = this.W.d;
                    synchronized (c8627w7) {
                        if (c8627w7.b == null) {
                            c8627w7.b = Boolean.FALSE;
                            c8627w7.b();
                            break;
                        }
                        this.V = sd1;
                        obj2 = null;
                        this.S = null;
                        this.T = null;
                        this.U = 3;
                        if (AbstractC7981tg3.f(sd0F2, this) == xu) {
                            return xu;
                        }
                        this.V = obj2;
                        this.U = 4;
                        if (AbstractC7981tg3.f(sd1, this) == xu) {
                            return xu;
                        }
                        H7.H(this.X, this.W, "attendOverheard", "speculate");
                        return UG2.a;
                    }
                }
                c8627w6 = this.W.d;
                synchronized (c8627w6) {
                    if (c8627w6.b == null) {
                        c8627w6.b = Boolean.TRUE;
                        c8627w6.b();
                        break;
                    }
                    sd0 = sd1;
                    this.V = sd0;
                    this.S = null;
                    this.T = null;
                    this.U = 5;
                    if (sd0F2.O(this) == xu) {
                        return xu;
                    }
                    if (this.W.i) {
                        this.W.d.a(true);
                        e6 = this.W.a;
                        synchronized (e6) {
                            it = e6.a.b().iterator();
                            while (it.hasNext()) {
                                e6.b.add(new C6((String) it.next(), e6.e));
                            }
                            e6.c = true;
                            e6.d.s(UG2.a);
                            this.V = null;
                            this.U = 7;
                            if (sd0.O(this) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        }
                    }
                    this.V = null;
                    this.U = 6;
                    if (AbstractC7981tg3.f(sd0, this) == xu) {
                        return xu;
                    }
                    f6 = this.W;
                    if (!f6.g) {
                        this.X.r.k("ATTEND silent by=llm on a line nobody spoke - nothing said, record kept");
                    } else if (f6.n != null) {
                        h7 = this.X;
                        synchronized (h7.C) {
                            h7.P = true;
                            InterfaceC0139Bi0 interfaceC0139Bi3 = this.X.r;
                            enumC4243fj = this.W.n;
                            if (enumC4243fj != null) {
                                str = enumC4243fj.O;
                            } else {
                                str = null;
                            }
                            interfaceC0139Bi3.k(AbstractC0094Ax.i("ATTEND silent again after overrule why=", str, " chars=", this.W.q.length(), " - nothing said, line kept on the record"));
                        }
                    } else {
                        H7.H(this.X, this.W, "attendAside", "llm");
                    }
                    return UG2.a;
                }
            case 2:
                G6 g8 = this.T;
                sd0F2 = this.S;
                sd1 = (SD0) this.V;
                Gg3.i(obj);
                g6 = g8;
                objA = obj;
                enumC4511gj = (EnumC4511gj) objA;
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                InterfaceC0139Bi0 interfaceC0139Bi4 = this.X.r;
                String lowerCase3 = enumC4511gj.name().toLowerCase(Locale.ROOT);
                long j4 = jCurrentTimeMillis3 - g6.a;
                if (g6.e > 0) {
                }
                StringBuilder sbM3 = AbstractC0094Ax.m("ATTEND voice who=", lowerCase3, " wait_ms=", j4);
                sbM3.append(" line_held_ms=");
                sbM3.append(j2);
                sbM3.append(" path=speculate");
                interfaceC0139Bi4.k(sbM3.toString());
                Set set3 = AbstractC4779hj.a;
                if (enumC4511gj == EnumC4511gj.Q) {
                    c8627w7 = this.W.d;
                    synchronized (c8627w7) {
                        if (c8627w7.b == null) {
                            c8627w7.b = Boolean.FALSE;
                            c8627w7.b();
                            break;
                        }
                        this.V = sd1;
                        obj2 = null;
                        this.S = null;
                        this.T = null;
                        this.U = 3;
                        if (AbstractC7981tg3.f(sd0F2, this) == xu) {
                            return xu;
                        }
                        this.V = obj2;
                        this.U = 4;
                        if (AbstractC7981tg3.f(sd1, this) == xu) {
                            return xu;
                        }
                        H7.H(this.X, this.W, "attendOverheard", "speculate");
                        return UG2.a;
                    }
                }
                c8627w6 = this.W.d;
                synchronized (c8627w6) {
                    if (c8627w6.b == null) {
                        c8627w6.b = Boolean.TRUE;
                        c8627w6.b();
                        break;
                    }
                    sd0 = sd1;
                    this.V = sd0;
                    this.S = null;
                    this.T = null;
                    this.U = 5;
                    if (sd0F2.O(this) == xu) {
                        return xu;
                    }
                    if (this.W.i) {
                        this.W.d.a(true);
                        e6 = this.W.a;
                        synchronized (e6) {
                            it = e6.a.b().iterator();
                            while (it.hasNext()) {
                                e6.b.add(new C6((String) it.next(), e6.e));
                            }
                            e6.c = true;
                            e6.d.s(UG2.a);
                            this.V = null;
                            this.U = 7;
                            if (sd0.O(this) == xu) {
                                return xu;
                            }
                            return UG2.a;
                        }
                    }
                    this.V = null;
                    this.U = 6;
                    if (AbstractC7981tg3.f(sd0, this) == xu) {
                        return xu;
                    }
                    f6 = this.W;
                    if (!f6.g) {
                        this.X.r.k("ATTEND silent by=llm on a line nobody spoke - nothing said, record kept");
                    } else if (f6.n != null) {
                        h7 = this.X;
                        synchronized (h7.C) {
                            h7.P = true;
                            InterfaceC0139Bi0 interfaceC0139Bi5 = this.X.r;
                            enumC4243fj = this.W.n;
                            if (enumC4243fj != null) {
                                str = enumC4243fj.O;
                            } else {
                                str = null;
                            }
                            interfaceC0139Bi5.k(AbstractC0094Ax.i("ATTEND silent again after overrule why=", str, " chars=", this.W.q.length(), " - nothing said, line kept on the record"));
                        }
                    } else {
                        H7.H(this.X, this.W, "attendAside", "llm");
                    }
                    return UG2.a;
                }
            case 3:
                SD0 sd2 = (SD0) this.V;
                Gg3.i(obj);
                sd1 = sd2;
                obj2 = null;
                this.V = obj2;
                this.U = 4;
                if (AbstractC7981tg3.f(sd1, this) == xu) {
                    return xu;
                }
                H7.H(this.X, this.W, "attendOverheard", "speculate");
                return UG2.a;
            case 4:
                Gg3.i(obj);
                H7.H(this.X, this.W, "attendOverheard", "speculate");
                return UG2.a;
            case 5:
                sd0 = (SD0) this.V;
                Gg3.i(obj);
                if (this.W.i) {
                    this.W.d.a(true);
                    e6 = this.W.a;
                    synchronized (e6) {
                        it = e6.a.b().iterator();
                        while (it.hasNext()) {
                            e6.b.add(new C6((String) it.next(), e6.e));
                        }
                        e6.c = true;
                        e6.d.s(UG2.a);
                        this.V = null;
                        this.U = 7;
                        if (sd0.O(this) == xu) {
                            return xu;
                        }
                        return UG2.a;
                    }
                }
                this.V = null;
                this.U = 6;
                if (AbstractC7981tg3.f(sd0, this) == xu) {
                    return xu;
                }
                f6 = this.W;
                if (!f6.g) {
                    this.X.r.k("ATTEND silent by=llm on a line nobody spoke - nothing said, record kept");
                } else if (f6.n != null) {
                    h7 = this.X;
                    synchronized (h7.C) {
                        h7.P = true;
                        InterfaceC0139Bi0 interfaceC0139Bi6 = this.X.r;
                        enumC4243fj = this.W.n;
                        if (enumC4243fj != null) {
                            str = enumC4243fj.O;
                        } else {
                            str = null;
                        }
                        interfaceC0139Bi6.k(AbstractC0094Ax.i("ATTEND silent again after overrule why=", str, " chars=", this.W.q.length(), " - nothing said, line kept on the record"));
                    }
                } else {
                    H7.H(this.X, this.W, "attendAside", "llm");
                }
                return UG2.a;
            case 6:
                Gg3.i(obj);
                f6 = this.W;
                if (!f6.g) {
                    this.X.r.k("ATTEND silent by=llm on a line nobody spoke - nothing said, record kept");
                } else if (f6.n != null) {
                    h7 = this.X;
                    synchronized (h7.C) {
                        h7.P = true;
                        InterfaceC0139Bi0 interfaceC0139Bi7 = this.X.r;
                        enumC4243fj = this.W.n;
                        if (enumC4243fj != null) {
                            str = enumC4243fj.O;
                        } else {
                            str = null;
                        }
                        interfaceC0139Bi7.k(AbstractC0094Ax.i("ATTEND silent again after overrule why=", str, " chars=", this.W.q.length(), " - nothing said, line kept on the record"));
                    }
                } else {
                    H7.H(this.X, this.W, "attendAside", "llm");
                }
                return UG2.a;
            case 7:
                Gg3.i(obj);
                return UG2.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
