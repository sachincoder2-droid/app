package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TS0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((TS0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        TS0 ts0 = new TS0(2, interfaceC4174fU);
        ts0.T = obj;
        return ts0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        int i;
        Object nu1;
        boolean z;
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
            C8471vX c8471vX = US0.k;
            synchronized (c8471vX) {
                i = c8471vX.b;
            }
            if (i > 0) {
                if ((System.nanoTime() - US0.m) / ((long) 1000000) > 90000) {
                    c8471vX.b();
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
                    C8471vX c8471vX2 = US0.k;
                    synchronized (c8471vX2) {
                        z = c8471vX2.c;
                    }
                    if (jLongValue >= (z ? 1200L : 3500L)) {
                        C6045mT0 c6045mT0 = (C6045mT0) US0.g.getValue();
                        if (c6045mT0 != null) {
                            C5911ly1 c5911ly1D = c8471vX2.d(c6045mT0.h, c6045mT0.d(), true);
                            if (c5911ly1D != null) {
                                C9203yF c9203yF2 = C9203yF.a;
                                if (C9203yF.E((String) c5911ly1D.O)) {
                                    c8471vX2.e(((Number) c5911ly1D.P).intValue());
                                }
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
