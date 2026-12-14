package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: Jf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0961Jf2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0961Jf2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0961Jf2 c0961Jf2 = new C0961Jf2(2, interfaceC4174fU);
        c0961Jf2.T = obj;
        return c0961Jf2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        int i;
        Object nu1;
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
            C5294jf0 c5294jf0 = C1169Lf2.j;
            synchronized (c5294jf0) {
                i = c5294jf0.c;
            }
            if (i > 0 || (!C1169Lf2.r.isEmpty())) {
                if ((System.nanoTime() - C1169Lf2.l) / ((long) 1000000) > 90000) {
                    c5294jf0.c();
                    C1169Lf2.r.clear();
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
                    C5294jf0 c5294jf1 = C1169Lf2.j;
                    if (jLongValue >= (c5294jf1.h() ? 1200L : 3500L)) {
                        C5911ly1 c5911ly1K = c5294jf1.k();
                        if (c5911ly1K != null) {
                            C9203yF c9203yF2 = C9203yF.a;
                            if (C9203yF.E((String) c5911ly1K.O)) {
                                c5294jf1.m(((Number) c5911ly1K.P).intValue());
                            }
                        } else {
                            ConcurrentLinkedQueue concurrentLinkedQueue = C1169Lf2.r;
                            String str = (String) concurrentLinkedQueue.peek();
                            if (str != null) {
                                C9203yF c9203yF3 = C9203yF.a;
                                if (C9203yF.E(str)) {
                                    concurrentLinkedQueue.poll();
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
