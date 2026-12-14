package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B52 {
    public static C8893x52 a(C8893x52 c8893x52) {
        FU0 fu0 = c8893x52.O;
        fu0.b();
        return fu0.W > 0 ? c8893x52 : C8893x52.P;
    }

    public static C3878eN b(InterfaceC0139Bi0... interfaceC0139Bi0Arr) {
        if (interfaceC0139Bi0Arr.length > 0) {
            return new C3878eN(interfaceC0139Bi0Arr, 0);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static int c(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static LinkedHashSet d(Set set, Object obj) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(PU0.f(set.size()));
        boolean z = false;
        for (Object obj2 : set) {
            boolean z2 = true;
            if (!z && AbstractC2894ag3.b(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set e(Set set, Iterable iterable) {
        Collection<?> collectionQ0 = iterable instanceof Collection ? (Collection) iterable : AbstractC6552oM.q0(iterable);
        if (collectionQ0.isEmpty()) {
            return AbstractC6552oM.t0(set);
        }
        if (!(collectionQ0 instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionQ0);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!collectionQ0.contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static List f(String str) {
        String strJ;
        Q50 q50 = Q50.O;
        if (str == null || (strJ = j(str)) == null) {
            return q50;
        }
        int iK = AbstractC5868ln2.K(strJ, '[', 0, false, 6);
        int iP = AbstractC5868ln2.P(strJ, ']', 0, 6);
        if (iK < 0 || iP <= iK) {
            return q50;
        }
        try {
            JSONArray jSONArray = new JSONArray(strJ.substring(iK, iP + 1));
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
            YB0 yb0D = zb0O.iterator();
            while (yb0D.Q) {
                arrayList.add(jSONArray.optString(yb0D.a()));
            }
            return arrayList;
        } catch (Exception unused) {
            return q50;
        }
    }

    public static LinkedHashSet g(Set set, Iterable iterable) {
        int size;
        Integer numValueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(PU0.f(size));
        linkedHashSet.addAll(set);
        AbstractC8159uM.u(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet h(Set set, Object obj) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(PU0.f(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    public static Set i(Object... objArr) {
        int length;
        int length2 = objArr.length;
        V50 v50 = V50.O;
        if (length2 <= 0 || (length = objArr.length) == 0) {
            return v50;
        }
        if (length == 1) {
            return Collections.singleton(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(PU0.f(objArr.length));
        AbstractC0450Ei.O(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static String j(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (AbstractC8011tn2.u(string, "```", false)) {
            string = AbstractC5868ln2.h0(string, '\n', string);
            if (AbstractC8011tn2.l(string, "```", false)) {
                string = string.substring(0, string.length() - 3);
            }
        }
        return AbstractC5868ln2.s0(string).toString();
    }
}
