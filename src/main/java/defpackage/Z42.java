package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Z42 extends AbstractC2734a52 {
    public static X42 d(Iterator it) {
        return new C2828aS(new C0554Fi(it, 3));
    }

    public static int e(X42 x42) {
        Iterator it = x42.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                AbstractC6820pM.p();
                throw null;
            }
        }
        return i;
    }

    public static C9035xd0 f(X42 x42, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return new C9035xd0(x42, true, interfaceC0139Bi0);
    }

    public static Object g(X42 x42) {
        Iterator it = x42.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static X42 h(Object obj, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (obj == null) {
            return U50.a;
        }
        return new C1187Lk0(0, new C4956iO1(obj, 8), interfaceC0139Bi0);
    }

    public static String i(X42 x42, String str, InterfaceC0139Bi0 interfaceC0139Bi0, int i) {
        if ((i & 32) != 0) {
            interfaceC0139Bi0 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : x42) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            AbstractC6136mn2.a(sb, obj, interfaceC0139Bi0);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static Object j(X42 x42) {
        Iterator it = x42.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static C9035xd0 k(X42 x42, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return new C9035xd0(new HE2(x42, interfaceC0139Bi0), false, C5395k22.a0);
    }

    public static C5825le0 l(X42 x42, X42 x43) {
        return new C5825le0(new C0554Fi(new X42[]{x42, x43}, 0), C5395k22.Y, C5395k22.X);
    }

    public static X42 m(X42 x42, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return U50.a;
        }
        return x42 instanceof D30 ? ((D30) x42).a(i) : new C30(x42, i, 1);
    }

    public static List n(X42 x42) {
        Iterator it = x42.iterator();
        if (!it.hasNext()) {
            return Q50.O;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singletonList(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static List o(X42 x42) {
        ArrayList arrayList = new ArrayList();
        Iterator it = x42.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static Set p(X42 x42) {
        Iterator it = x42.iterator();
        if (!it.hasNext()) {
            return V50.O;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Collections.singleton(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }
}
