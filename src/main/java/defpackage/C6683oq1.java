package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: oq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6683oq1 extends C4809hq1 {
    /* JADX WARN: Code duplicated, block: B:61:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(InterfaceC4174fU interfaceC4174fU, Object obj) throws Throwable {
        C6415nq1 c6415nq1;
        PE0 pe0;
        Throwable th;
        Throwable th2;
        C3082bO1 c3082bO1;
        PE0 pe1;
        if (interfaceC4174fU instanceof C6415nq1) {
            c6415nq1 = (C6415nq1) interfaceC4174fU;
            int i = c6415nq1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6415nq1.W = i - Integer.MIN_VALUE;
            } else {
                c6415nq1 = new C6415nq1(this, interfaceC4174fU);
            }
        } else {
            c6415nq1 = new C6415nq1(this, interfaceC4174fU);
        }
        Object obj2 = c6415nq1.U;
        XU xu = XU.O;
        int i2 = c6415nq1.W;
        UG2 ug2 = UG2.a;
        Throwable th3 = null;
        if (i2 == 0) {
            Gg3.i(obj2);
            if (!(!((AtomicBoolean) this.d.P).get())) {
                throw new IllegalStateException("This scope has already been closed.".toString());
            }
            PE0 pe0G = this.a.g(this.b);
            try {
                C3082bO1 c3082bO2 = new C3082bO1(PE0.c(pe0G));
                try {
                    H53 h53 = this.c;
                    c6415nq1.R = pe0G;
                    c6415nq1.S = pe0G;
                    c6415nq1.T = c3082bO2;
                    c6415nq1.W = 1;
                    h53.x(obj, c3082bO2);
                    if (ug2 == xu) {
                        return xu;
                    }
                    pe0 = pe0G;
                    pe1 = pe0;
                    c3082bO1 = c3082bO2;
                } catch (Throwable th4) {
                    pe0 = pe0G;
                    th2 = th4;
                    c3082bO1 = c3082bO2;
                    if (c3082bO1 != null) {
                        c3082bO1.close();
                    }
                    if (th3 == null) {
                        return ug2;
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                pe0 = pe0G;
                th = th5;
                if (pe0 != null) {
                    pe0.close();
                }
                th3 = th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3082bO1 = c6415nq1.T;
            pe1 = c6415nq1.S;
            pe0 = c6415nq1.R;
            try {
                Gg3.i(obj2);
            } catch (Throwable th6) {
                th2 = th6;
                if (c3082bO1 != null) {
                    try {
                        try {
                            c3082bO1.close();
                        } catch (Throwable th7) {
                            th = th7;
                            if (pe0 != null) {
                                try {
                                    pe0.close();
                                } catch (Throwable th8) {
                                    AbstractC4887i73.a(th, th8);
                                }
                            }
                            th3 = th;
                        }
                    } catch (Throwable th9) {
                        AbstractC4887i73.a(th2, th9);
                    }
                }
                if (th3 == null) {
                    return ug2;
                }
                throw th3;
            }
        }
        pe1.flush();
        if (c3082bO1 != null) {
            try {
                c3082bO1.close();
            } catch (Throwable th10) {
                th2 = th10;
            }
        }
        th2 = null;
        if (th2 != null) {
            throw th2;
        }
        if (pe0 != null) {
            try {
                pe0.close();
            } catch (Throwable th11) {
                th3 = th11;
            }
        }
        if (th3 == null) {
            return ug2;
        }
        throw th3;
    }
}
