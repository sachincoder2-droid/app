package defpackage;

/* JADX INFO: renamed from: tf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7975tf2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7975tf2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7975tf2 c7975tf2 = new C7975tf2(2, interfaceC4174fU);
        c7975tf2.T = obj;
        return c7975tf2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        int i;
        Object nu1;
        C5911ly1 c5911ly1K;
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
            C5294jf0 c5294jf0 = C8511vf2.p;
            synchronized (c5294jf0) {
                i = c5294jf0.c;
            }
            if (i > 0) {
                if ((System.nanoTime() - C8511vf2.r) / ((long) 1000000) > 90000) {
                    c5294jf0.c();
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
                    C5294jf0 c5294jf1 = C8511vf2.p;
                    if (jLongValue >= (c5294jf1.h() ? 1200L : 3500L) && (c5911ly1K = c5294jf1.k()) != null) {
                        C9203yF c9203yF2 = C9203yF.a;
                        if (C9203yF.E((String) c5911ly1K.O)) {
                            c5294jf1.m(((Number) c5911ly1K.P).intValue());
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
