package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class VK0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C2801aL0 T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VK0(String str, C2801aL0 c2801aL0, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c2801aL0;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((VK0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new VK0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ArrayList arrayList;
        Object next;
        Gg3.i(obj);
        String string = AbstractC5868ln2.s0(this.S).toString();
        C2801aL0 c2801aL0 = this.T;
        Object obj2 = c2801aL0.b;
        long j = this.U;
        synchronized (obj2) {
            c2801aL0.e();
            Iterable iterable = (Iterable) c2801aL0.e.getValue();
            arrayList = new ArrayList();
            for (Object obj3 : iterable) {
                if (((JK0) obj3).b == j) {
                    arrayList.add(obj3);
                }
            }
        }
        if (string.length() == 0 || arrayList.isEmpty()) {
            return Q50.O;
        }
        Long lK = AbstractC7743sn2.k(string);
        if (lK != null) {
            long jLongValue = lK.longValue();
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((JK0) next).a != jLongValue);
            JK0 jk0 = (JK0) next;
            if (jk0 != null) {
                return Collections.singletonList(jk0);
            }
        }
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = string.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        if (string2.length() >= 7) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj4 : arrayList) {
                String str = ((JK0) obj4).d;
                StringBuilder sb2 = new StringBuilder();
                int length2 = str.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    char cCharAt2 = str.charAt(i2);
                    if (Character.isDigit(cCharAt2)) {
                        sb2.append(cCharAt2);
                    }
                }
                if (AbstractC8011tn2.l(AbstractC5868ln2.q0(10, sb2.toString()), AbstractC5868ln2.q0(10, string2), false)) {
                    arrayList2.add(obj4);
                }
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : arrayList) {
            if (AbstractC8011tn2.n(((JK0) obj5).c, string)) {
                arrayList3.add(obj5);
            }
        }
        if (!arrayList3.isEmpty()) {
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj6 : arrayList) {
            JK0 jk1 = (JK0) obj6;
            if (AbstractC5868ln2.x(jk1.c, string, true) || AbstractC5868ln2.x(string, jk1.c, true)) {
                arrayList4.add(obj6);
            }
        }
        if (!arrayList4.isEmpty()) {
            return arrayList4;
        }
        List listJ = Z93.j(string, arrayList, 0.74f, C7872tH0.c0);
        if (listJ.isEmpty()) {
            return Q50.O;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj7 : listJ) {
            if (((Number) ((C5911ly1) listJ.get(0)).P).floatValue() - ((Number) ((C5911ly1) obj7).P).floatValue() < 0.05f) {
                arrayList5.add(obj7);
            }
        }
        ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(arrayList5, 10));
        Iterator it2 = arrayList5.iterator();
        while (it2.hasNext()) {
            arrayList6.add((JK0) ((C5911ly1) it2.next()).O);
        }
        return arrayList6;
    }
}
