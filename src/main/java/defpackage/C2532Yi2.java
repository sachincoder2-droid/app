package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Yi2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2532Yi2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6887pc0 S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2532Yi2(C6887pc0 c6887pc0, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6887pc0;
        this.T = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2532Yi2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2532Yi2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        Gg3.i(obj);
        C6887pc0 c6887pc0 = this.S;
        List<C9465zD1> list = this.T;
        ArrayList<C5911ly1> arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        for (C9465zD1 c9465zD1 : list) {
            arrayList.add(new C5911ly1(c9465zD1.a, c9465zD1.b));
        }
        synchronized (c6887pc0.b) {
            try {
                List listC = c6887pc0.c();
                i = 0;
                for (C5911ly1 c5911ly1 : arrayList) {
                    String str = (String) c5911ly1.O;
                    String str2 = (String) c5911ly1.P;
                    String string = AbstractC5868ln2.s0(str).toString();
                    String string2 = AbstractC5868ln2.s0(str2).toString();
                    if (string.length() != 0 && string2.length() != 0) {
                        Iterator it = listC.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i2 = -1;
                                break;
                            }
                            C5013ic0 c5013ic0 = (C5013ic0) it.next();
                            if (AbstractC8011tn2.n(c5013ic0.b, string) || C6887pc0.e(c5013ic0.c, string2)) {
                                break;
                                break;
                            }
                            i2++;
                        }
                        C5013ic0 c5013ic1 = new C5013ic0(i2 >= 0 ? ((C5013ic0) listC.get(i2)).a : C6887pc0.d(listC, System.currentTimeMillis()), string, string2, AbstractC9316yf3.i(5, 1, 99), false, true, true, true);
                        if (i2 >= 0) {
                            listC.set(i2, c5013ic1);
                        } else {
                            listC.add(c5013ic1);
                            i++;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    c6887pc0.f(listC);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new Integer(i);
    }
}
