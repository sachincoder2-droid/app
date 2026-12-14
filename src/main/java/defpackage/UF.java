package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class UF extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((UF) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        UF uf = new UF(2, interfaceC4174fU);
        uf.T = obj;
        return uf;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        int i;
        Object nu1;
        boolean z;
        String strA;
        HW1 hw1;
        int i2;
        XU xu = XU.O;
        int i3 = this.S;
        if (i3 == 0) {
            Gg3.i(obj);
            wu = (WU) this.T;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wu = (WU) this.T;
            Gg3.i(obj);
        }
        do {
            IW1 iw1 = XF.n;
            synchronized (iw1) {
                i = iw1.c + (iw1.f != null ? 1 : 0);
            }
            if (i > 0) {
                if ((System.nanoTime() - XF.p) / ((long) 1000000) > 90000) {
                    iw1.b();
                } else {
                    try {
                        C9203yF c9203yF = C9203yF.a;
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
                    IW1 iw2 = XF.n;
                    synchronized (iw2) {
                        z = iw2.e;
                    }
                    if (jLongValue >= (z ? 1200L : 3500L)) {
                        C3315cG c3315cG = (C3315cG) XF.j.getValue();
                        int[] iArr = c3315cG != null ? c3315cG.g : null;
                        String strF = iArr != null ? AbstractC5843lh3.f(iArr) : "";
                        synchronized (iw2) {
                            int i4 = iw2.c;
                            if (i4 == 0) {
                                String str = iw2.f;
                                hw1 = str != null ? new HW1(str, 0, true) : null;
                            } else {
                                if (i4 == 1) {
                                    C5911ly1 c5911ly1 = (C5911ly1) iw2.b.last();
                                    strA = "[SYSTEM EVENT - dost ke saath chess] " + ((String) c5911ly1.O) + " chala: " + ((String) c5911ly1.P) + ". " + iw2.d + " Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Chaho to ek chhoti line bolo, apne andaaz me; Boss ne na poochha ho to chaal mat sujhao. Koi tool mat chalao. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.";
                                } else {
                                    C8791wi<C5911ly1> c8791wi = iw2.b;
                                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(c8791wi, 10));
                                    for (C5911ly1 c5911ly2 : c8791wi) {
                                        arrayList.add(((String) c5911ly2.O) + " chala: " + ((String) c5911ly2.P));
                                    }
                                    strA = AbstractC5040ih3.a(iw2.d, strF, arrayList);
                                }
                                hw1 = new HW1(strA, iw2.c, iw2.f != null && iw2.e);
                            }
                        }
                        if (hw1 != null) {
                            C9203yF c9203yF2 = C9203yF.a;
                            if (C9203yF.E(hw1.a)) {
                                IW1 iw3 = XF.n;
                                synchronized (iw3) {
                                    try {
                                        int i5 = iw3.c - hw1.b;
                                        if (i5 < 0) {
                                            i5 = 0;
                                        }
                                        iw3.c = i5;
                                        while (true) {
                                            C8791wi c8791wi2 = iw3.b;
                                            int i6 = c8791wi2.Q;
                                            i2 = iw3.c;
                                            if (i6 <= i2) {
                                                break;
                                            }
                                            c8791wi2.o();
                                        }
                                        if (hw1.c) {
                                            iw3.f = null;
                                        }
                                        if (i2 == 0 && iw3.f == null) {
                                            iw3.e = false;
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
