package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: fc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4211fc2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5281jc2 S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4211fc2(C5281jc2 c5281jc2, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5281jc2;
        this.T = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4211fc2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4211fc2(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object next;
        String strB;
        C3141bc2 c3141bc2;
        Gg3.i(obj);
        String str = AbstractC2873ac2.a;
        int i = 0;
        if (!(AbstractC2873ac2.a.length() > 0 && (AbstractC2873ac2.b.isEmpty() ^ true))) {
            return new Integer(0);
        }
        GD0 gd0 = C5281jc2.g;
        C5281jc2 c5281jc2 = this.S;
        c5281jc2.getClass();
        List listC = C5281jc2.c();
        ArrayList<YC> arrayList = new ArrayList();
        for (Object obj2 : listC) {
            if (((YC) obj2).e) {
                arrayList.add(obj2);
            }
        }
        List<YC> list = this.T;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
        for (YC yc : list) {
            arrayList2.add(new C3408cc2(yc.a, yc.d));
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (YC yc2 : arrayList) {
            arrayList3.add(new C3408cc2(yc2.a, yc2.d));
        }
        List<C2608Zb2> listA = c5281jc2.a();
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(listA, 10));
        for (C2608Zb2 c2608Zb2 : listA) {
            arrayList4.add(new C3141bc2(c2608Zb2.a, c2608Zb2.d, c2608Zb2.e));
        }
        ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList5.add(AbstractC5868ln2.s0(((C3408cc2) it.next()).a).toString().toLowerCase(Locale.ROOT));
        }
        Set setT0 = AbstractC6552oM.t0(arrayList5);
        int iF = PU0.f(AbstractC7088qM.r(arrayList4, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        for (Object obj3 : arrayList4) {
            linkedHashMap.put(AbstractC5868ln2.s0(((C3141bc2) obj3).a).toString().toLowerCase(Locale.ROOT), obj3);
        }
        HashSet hashSet = new HashSet();
        ArrayList<C3408cc2> arrayList6 = new ArrayList();
        for (Object obj4 : arrayList3) {
            C3408cc2 c3408cc2 = (C3408cc2) obj4;
            String lowerCase = AbstractC5868ln2.s0(c3408cc2.a).toString().toLowerCase(Locale.ROOT);
            if (lowerCase.length() != 0 && hashSet.add(lowerCase) && !setT0.contains(lowerCase) && (c3141bc2 = (C3141bc2) linkedHashMap.get(lowerCase)) != null && AbstractC2894ag3.b(c3141bc2.b, "store")) {
                String str2 = c3408cc2.b;
                if ((!AbstractC8011tn2.o(str2)) && !AbstractC2894ag3.b(c3141bc2.c, str2)) {
                    arrayList6.add(obj4);
                }
            }
        }
        for (C3408cc2 c3408cc3 : arrayList6) {
            Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!AbstractC8011tn2.n(((YC) next).a, c3408cc3.a));
            YC yc3 = (YC) next;
            if (yc3 != null && (strB = C5281jc2.b(yc3)) != null && c5281jc2.f(strB, "store", yc3.d) == null) {
                i++;
            }
        }
        return new Integer(i);
    }
}
