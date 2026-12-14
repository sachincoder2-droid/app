package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Rs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1841Rs implements InterfaceC6114mi1 {
    public final InterfaceC0035Ai0 O;
    public Throwable Q;
    public final Object P = new Object();
    public List R = new ArrayList();
    public List S = new ArrayList();
    public final C3173bj T = new C3173bj(0);

    public C1841Rs(C4956iO1 c4956iO1) {
        this.O = c4956iO1;
    }

    @Override // defpackage.PU
    public final Object C(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        return interfaceC0555Fi0.j(obj, this);
    }

    @Override // defpackage.PU
    public final PU H(PU pu) {
        return AbstractC1743Qt1.b(this, pu);
    }

    @Override // defpackage.PU
    public final NU N(OU ou) {
        return UN1.b(this, ou);
    }

    public final void a(long j) {
        Object nu1;
        synchronized (this.P) {
            try {
                List list = this.R;
                this.R = this.S;
                this.S = list;
                this.T.set(0);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    C1737Qs c1737Qs = (C1737Qs) list.get(i);
                    c1737Qs.getClass();
                    try {
                        nu1 = c1737Qs.a.k(Long.valueOf(j));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    c1737Qs.b.l(nu1);
                }
                list.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.PU
    public final PU f0(OU ou) {
        return UN1.c(this, ou);
    }

    @Override // defpackage.InterfaceC6114mi1
    public final Object k0(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(interfaceC4174fU));
        c2181Uz.w();
        C1737Qs c1737Qs = new C1737Qs(interfaceC0139Bi0, c2181Uz);
        synchronized (this.P) {
            Throwable th = this.Q;
            if (th != null) {
                c2181Uz.l(new NU1(th));
            } else {
                boolean zIsEmpty = this.R.isEmpty();
                boolean z = !zIsEmpty;
                this.R.add(c1737Qs);
                if (!z) {
                    this.T.set(1);
                }
                c2181Uz.y(new C1(19, this, c1737Qs));
                if (zIsEmpty && (interfaceC0035Ai0 = this.O) != null) {
                    try {
                        interfaceC0035Ai0.a();
                    } catch (Throwable th2) {
                        synchronized (this.P) {
                            try {
                                if (this.Q == null) {
                                    this.Q = th2;
                                    List list = this.R;
                                    int size = list.size();
                                    for (int i = 0; i < size; i++) {
                                        ((C1737Qs) list.get(i)).b.l(new NU1(th2));
                                    }
                                    this.R.clear();
                                    this.T.set(0);
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
            }
        }
        return c2181Uz.u();
    }
}
