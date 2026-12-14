package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Ot, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1533Ot implements XP2 {
    public Object O = AbstractC2261Vt.p;
    public C2181Uz P;
    public final /* synthetic */ C2053Tt Q;

    public C1533Ot(C2053Tt c2053Tt) {
        this.Q = c2053Tt;
    }

    @Override // defpackage.XP2
    public final void a(B22 b22, int i) {
        C2181Uz c2181Uz = this.P;
        if (c2181Uz != null) {
            c2181Uz.a(b22, i);
        }
    }

    public final Object b(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        MD md;
        Boolean bool;
        MD md2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2053Tt.W;
        C2053Tt c2053Tt = this.Q;
        MD md3 = (MD) atomicReferenceFieldUpdater.get(c2053Tt);
        while (!c2053Tt.z()) {
            long andIncrement = C2053Tt.S.getAndIncrement(c2053Tt);
            long j = AbstractC2261Vt.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (md3.Q != j2) {
                MD mdM = c2053Tt.m(j2, md3);
                if (mdM == null) {
                    continue;
                } else {
                    md = mdM;
                }
            } else {
                md = md3;
            }
            Object objJ = c2053Tt.J(md, i, andIncrement, null);
            C2659Zo1 c2659Zo1 = AbstractC2261Vt.m;
            if (objJ == c2659Zo1) {
                throw new IllegalStateException("unreachable".toString());
            }
            C2659Zo1 c2659Zo2 = AbstractC2261Vt.o;
            if (objJ != c2659Zo2) {
                if (objJ != AbstractC2261Vt.n) {
                    md.a();
                    this.O = objJ;
                    return Boolean.TRUE;
                }
                C2053Tt c2053Tt2 = this.Q;
                C2181Uz c2181UzB = AbstractC3697dg3.b(AbstractC3162bg3.d(interfaceC4174fU));
                try {
                    this.P = c2181UzB;
                    B22 b22 = md;
                    Object objJ2 = c2053Tt2.J(md, i, andIncrement, this);
                    if (objJ2 != c2659Zo1) {
                        C7081qK0 c7081qK0 = null;
                        PU pu = c2181UzB.S;
                        InterfaceC0139Bi0 interfaceC0139Bi0 = c2053Tt2.P;
                        if (objJ2 == c2659Zo2) {
                            if (andIncrement < c2053Tt2.w()) {
                                b22.a();
                            }
                            MD md4 = (MD) C2053Tt.W.get(c2053Tt2);
                            while (true) {
                                if (c2053Tt2.z()) {
                                    C2181Uz c2181Uz = this.P;
                                    this.P = null;
                                    this.O = AbstractC2261Vt.l;
                                    Throwable thO = c2053Tt.o();
                                    if (thO != null) {
                                        c2181Uz.l(new NU1(thO));
                                        break;
                                    }
                                    c2181Uz.l(Boolean.FALSE);
                                    break;
                                }
                                long andIncrement2 = C2053Tt.S.getAndIncrement(c2053Tt2);
                                long j3 = AbstractC2261Vt.b;
                                long j4 = andIncrement2 / j3;
                                int i2 = (int) (andIncrement2 % j3);
                                if (md4.Q != j4) {
                                    MD mdM2 = c2053Tt2.m(j4, md4);
                                    if (mdM2 != null) {
                                        md2 = mdM2;
                                    }
                                } else {
                                    md2 = md4;
                                }
                                InterfaceC0139Bi0 interfaceC0139Bi1 = interfaceC0139Bi0;
                                Object objJ3 = c2053Tt2.J(md2, i2, andIncrement2, this);
                                if (objJ3 == AbstractC2261Vt.m) {
                                    a(md2, i2);
                                    break;
                                }
                                if (objJ3 == AbstractC2261Vt.o) {
                                    if (andIncrement2 < c2053Tt2.w()) {
                                        md2.a();
                                    }
                                    interfaceC0139Bi0 = interfaceC0139Bi1;
                                    md4 = md2;
                                } else {
                                    if (objJ3 == AbstractC2261Vt.n) {
                                        throw new IllegalStateException("unexpected".toString());
                                    }
                                    md2.a();
                                    this.O = objJ3;
                                    this.P = null;
                                    bool = Boolean.TRUE;
                                    if (interfaceC0139Bi1 != null) {
                                        c7081qK0 = new C7081qK0(interfaceC0139Bi1, objJ3, pu, 15);
                                    }
                                }
                            }
                        } else {
                            b22.a();
                            this.O = objJ2;
                            this.P = null;
                            bool = Boolean.TRUE;
                            if (interfaceC0139Bi0 != null) {
                                c7081qK0 = new C7081qK0(interfaceC0139Bi0, objJ2, pu, 15);
                            }
                        }
                        c2181UzB.v(bool, c7081qK0);
                        break;
                    }
                    a(b22, i);
                    return c2181UzB.u();
                } catch (Throwable th) {
                    c2181UzB.E();
                    throw th;
                }
            }
            if (andIncrement < c2053Tt.w()) {
                md.a();
            }
            md3 = md;
        }
        this.O = AbstractC2261Vt.l;
        Throwable thO2 = c2053Tt.o();
        if (thO2 == null) {
            return Boolean.FALSE;
        }
        int i3 = AbstractC0357Dk2.a;
        throw thO2;
    }

    public final Object c() throws Throwable {
        Object obj = this.O;
        C2659Zo1 c2659Zo1 = AbstractC2261Vt.p;
        if (obj == c2659Zo1) {
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        }
        this.O = c2659Zo1;
        if (obj != AbstractC2261Vt.l) {
            return obj;
        }
        Throwable thT = this.Q.t();
        int i = AbstractC0357Dk2.a;
        throw thT;
    }
}
