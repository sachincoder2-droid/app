package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class TE extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((TE) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        TE te = new TE(2, interfaceC4174fU);
        te.T = obj;
        return te;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        int i;
        Object nu1;
        int i2;
        boolean z;
        int i3;
        C5911ly1 c5911ly1;
        int i4;
        XU xu = XU.O;
        int i5 = this.S;
        if (i5 == 0) {
            Gg3.i(obj);
            wu = (WU) this.T;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wu = (WU) this.T;
            Gg3.i(obj);
        }
        do {
            C6385nj c6385nj = C9203yF.C;
            synchronized (c6385nj) {
                i = c6385nj.P;
            }
            if (i > 0) {
                if ((System.nanoTime() - C9203yF.E) / ((long) 1000000) > 90000) {
                    c6385nj.b();
                } else {
                    try {
                        InterfaceC0035Ai0 interfaceC0035Ai0 = C9203yF.A;
                        nu1 = interfaceC0035Ai0 != null ? (Long) interfaceC0035Ai0.a() : null;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    Long l = (Long) nu1;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    C6385nj c6385nj2 = C9203yF.C;
                    synchronized (c6385nj2) {
                        OE oe = (OE) c6385nj2.R;
                        i2 = 0;
                        z = (oe != null ? oe.m : null) != null;
                    }
                    if (jLongValue >= (z ? 1200L : 3500L)) {
                        String strF = AbstractC5843lh3.f(((PE) C9203yF.d.getValue()).c);
                        synchronized (c6385nj2) {
                            OE oe2 = (OE) c6385nj2.R;
                            if (oe2 == null || (i3 = c6385nj2.P) == 0) {
                                c5911ly1 = null;
                            } else if (i3 == 1) {
                                c5911ly1 = new C5911ly1(AbstractC5843lh3.c(oe2), 1);
                            } else {
                                C8791wi<C5078ir> c8791wi = (C8791wi) c6385nj2.Q;
                                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(c8791wi, 10));
                                for (C5078ir c5078ir : c8791wi) {
                                    String str = c5078ir.a;
                                    if (str == null) {
                                        str = "-";
                                    }
                                    String str2 = c5078ir.b;
                                    if (str2 == null) {
                                        str2 = "-";
                                    }
                                    arrayList.add(new C5911ly1(str, str2));
                                }
                                c5911ly1 = new C5911ly1(AbstractC5843lh3.b(c6385nj2.P, arrayList, oe2, (LE) c6385nj2.S, strF), Integer.valueOf(c6385nj2.P));
                            }
                        }
                        if (c5911ly1 != null) {
                            C9203yF c9203yF = C9203yF.a;
                            if (C9203yF.E((String) c5911ly1.O)) {
                                C6385nj c6385nj3 = C9203yF.C;
                                int iIntValue = ((Number) c5911ly1.P).intValue();
                                synchronized (c6385nj3) {
                                    try {
                                        int i6 = c6385nj3.P - iIntValue;
                                        if (i6 >= 0) {
                                            i2 = i6;
                                        }
                                        c6385nj3.P = i2;
                                        while (true) {
                                            C8791wi c8791wi2 = (C8791wi) c6385nj3.Q;
                                            int i7 = c8791wi2.Q;
                                            i4 = c6385nj3.P;
                                            if (i7 <= i4) {
                                                break;
                                            }
                                            c8791wi2.o();
                                        }
                                        if (i4 == 0) {
                                            c6385nj3.R = null;
                                            c6385nj3.S = null;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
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
