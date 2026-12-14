package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EB extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((EB) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        EB eb = new EB(2, interfaceC4174fU);
        eb.T = obj;
        return eb;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        int i;
        Object nu1;
        boolean z;
        GC gcE;
        XU xu = XU.O;
        int i2 = this.S;
        if (i2 == 0) {
            Gg3.i(obj);
            wu = (WU) this.T;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wu = (WU) this.T;
            Gg3.i(obj);
        }
        do {
            HC hc = HB.l;
            synchronized (hc) {
                i = hc.c + (hc.g != null ? 1 : 0);
            }
            if (i > 0) {
                if ((System.nanoTime() - HB.n) / ((long) 1000000) > 90000) {
                    hc.c();
                } else {
                    try {
                        C9203yF c9203yF = C9203yF.a;
                        InterfaceC0035Ai0 interfaceC0035Ai0 = C9203yF.A;
                        nu1 = interfaceC0035Ai0 != null ? (Long) interfaceC0035Ai0.a() : null;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Long l = (Long) (nu1 instanceof NU1 ? null : nu1);
                    long jLongValue = l != null ? l.longValue() : 0L;
                    if (System.currentTimeMillis() >= HB.o) {
                        HC hc2 = HB.l;
                        synchronized (hc2) {
                            z = hc2.e;
                        }
                        if (jLongValue >= (z ? 1200L : 3500L) && (gcE = hc2.e()) != null) {
                            C9203yF c9203yF2 = C9203yF.a;
                            if (C9203yF.E(gcE.a)) {
                                hc2.f(gcE);
                            }
                        }
                    }
                    this.T = wu;
                    this.S = 1;
                }
            }
            return UG2.a;
        } while (R03.b(400L, this) != xu);
        return xu;
    }
}
