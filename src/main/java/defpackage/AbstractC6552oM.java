package defpackage;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: oM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6552oM extends AbstractC8159uM {
    public static double A(List list) {
        Iterator it = list.iterator();
        double dDoubleValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dDoubleValue += ((Number) it.next()).doubleValue();
            i++;
            if (i < 0) {
                AbstractC6820pM.p();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dDoubleValue / ((double) i);
    }

    public static boolean B(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        return M(iterable, obj) >= 0;
    }

    public static List C(Iterable iterable) {
        return q0(s0(iterable));
    }

    public static List D(Iterable iterable, int i) {
        ArrayList arrayList;
        Object objR;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return q0(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i;
            if (size <= 0) {
                return Q50.O;
            }
            if (size == 1) {
                if (iterable instanceof List) {
                    objR = R((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection is empty.");
                    }
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = it.next();
                    }
                    objR = next;
                }
                return Collections.singletonList(objR);
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i < size2) {
                        arrayList.add(((List) iterable).get(i));
                        i++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i2 = 0;
        for (Object obj : iterable) {
            if (i2 >= i) {
                arrayList.add(obj);
            } else {
                i2++;
            }
        }
        return AbstractC6820pM.m(arrayList);
    }

    public static List E(List list) {
        int size = list.size() - 1;
        if (size < 0) {
            size = 0;
        }
        return l0(list, size);
    }

    public static final Object F(Iterable iterable, int i) {
        boolean z = iterable instanceof List;
        if (z) {
            return ((List) iterable).get(i);
        }
        C5268ja c5268ja = new C5268ja(i, 2);
        if (z) {
            List list = (List) iterable;
            if (i >= 0 && i <= AbstractC6820pM.f(list)) {
                return list.get(i);
            }
            c5268ja.k(Integer.valueOf(i));
            throw null;
        }
        if (i < 0) {
            c5268ja.k(Integer.valueOf(i));
            throw null;
        }
        int i2 = 0;
        for (Object obj : iterable) {
            int i3 = i2 + 1;
            if (i == i2) {
                return obj;
            }
            i2 = i3;
        }
        c5268ja.k(Integer.valueOf(i));
        throw null;
    }

    public static ArrayList G(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object H(Iterable iterable) {
        if (iterable instanceof List) {
            return I((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object I(List list) {
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object J(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object K(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object L(int i, List list) {
        if (i < 0 || i > AbstractC6820pM.f(list)) {
            return null;
        }
        return list.get(i);
    }

    public static int M(Iterable iterable, Object obj) {
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i = 0;
        for (Object obj2 : iterable) {
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            if (AbstractC2894ag3.b(obj, obj2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static Set N(Iterable iterable, Iterable iterable2) {
        Set setS0 = s0(iterable);
        setS0.retainAll(iterable2 instanceof Collection ? (Collection) iterable2 : q0(iterable2));
        return setS0;
    }

    public static final void O(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC0139Bi0 interfaceC0139Bi0) {
        sb.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            } else {
                AbstractC6136mn2.a(sb, obj, interfaceC0139Bi0);
            }
        }
        if (i >= 0 && i2 > i) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static /* synthetic */ void P(Iterable iterable, StringBuilder sb, String str, C1 c1, int i) {
        if ((i & 64) != 0) {
            c1 = null;
        }
        O(iterable, sb, str, "", "", -1, "...", c1);
    }

    public static String Q(Iterable iterable, CharSequence charSequence, String str, String str2, InterfaceC0139Bi0 interfaceC0139Bi0, int i) {
        if ((i & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence2 = charSequence;
        String str3 = (i & 2) != 0 ? "" : str;
        String str4 = (i & 4) != 0 ? "" : str2;
        if ((i & 32) != 0) {
            interfaceC0139Bi0 = null;
        }
        StringBuilder sb = new StringBuilder();
        O(iterable, sb, charSequence2, str3, str4, -1, "...", interfaceC0139Bi0);
        return sb.toString();
    }

    public static Object R(List list) {
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(AbstractC6820pM.f(list));
    }

    public static Object S(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable T(Iterable iterable) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Float U(Iterable iterable) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    public static double V(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    public static Comparable W(Iterable iterable) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Object X(Iterable iterable, Comparator comparator) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    public static Comparable Y(Iterable iterable) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Double Z(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    public static double a0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    public static List b0(Iterable iterable, Iterable iterable2) {
        Collection collectionQ0 = iterable2 instanceof Collection ? (Collection) iterable2 : q0(iterable2);
        if (collectionQ0.isEmpty()) {
            return q0(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!collectionQ0.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ArrayList c0(Iterable iterable, Collection collection) {
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            AbstractC8159uM.u(iterable, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList d0(Object obj, Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List e0(Iterable iterable) {
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return q0(iterable);
        }
        List listR0 = r0(iterable);
        Collections.reverse(listR0);
        return listR0;
    }

    public static Object f0(Iterable iterable) {
        if (iterable instanceof List) {
            return g0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static Object g0(List list) {
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static Object h0(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static Object i0(List list) {
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List j0(Iterable iterable) {
        if (!(iterable instanceof Collection)) {
            List listR0 = r0(iterable);
            if (((ArrayList) listR0).size() > 1) {
                Collections.sort(listR0);
            }
            return listR0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return q0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return Arrays.asList(array);
    }

    public static List k0(Iterable iterable, Comparator comparator) {
        if (!(iterable instanceof Collection)) {
            List listR0 = r0(iterable);
            AbstractC7891tM.t(listR0, comparator);
            return listR0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return q0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return Arrays.asList(array);
    }

    public static List l0(Iterable iterable, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return Q50.O;
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return q0(iterable);
            }
            if (i == 1) {
                return Collections.singletonList(H(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return AbstractC6820pM.m(arrayList);
    }

    public static List m0(int i, List list) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC1329Mu.g("Requested element count ", i, " is less than zero.").toString());
        }
        if (i == 0) {
            return Q50.O;
        }
        int size = list.size();
        if (i >= size) {
            return q0(list);
        }
        if (i == 1) {
            return Collections.singletonList(R(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static final void n0(Iterable iterable, AbstractCollection abstractCollection) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static HashSet o0(Iterable iterable) {
        HashSet hashSet = new HashSet(PU0.f(AbstractC7088qM.r(iterable, 12)));
        n0(iterable, hashSet);
        return hashSet;
    }

    public static int[] p0(List list) {
        int[] iArr = new int[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static List q0(Iterable iterable) {
        if (!(iterable instanceof Collection)) {
            return AbstractC6820pM.m(r0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return Q50.O;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return Collections.singletonList(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final List r0(Iterable iterable) {
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        n0(iterable, arrayList);
        return arrayList;
    }

    public static Set s0(Iterable iterable) {
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        n0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set t0(Iterable iterable) {
        boolean z = iterable instanceof Collection;
        V50 v50 = V50.O;
        if (!z) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            n0(iterable, linkedHashSet);
            int size = linkedHashSet.size();
            if (size != 0) {
                return size != 1 ? linkedHashSet : Collections.singleton(linkedHashSet.iterator().next());
            }
            return v50;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return v50;
        }
        if (size2 == 1) {
            return Collections.singleton(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(PU0.f(collection.size()));
        n0(iterable, linkedHashSet2);
        return linkedHashSet2;
    }

    public static final ArrayList u0(Iterable iterable, int i, int i2, boolean z) {
        RB0.b(i, i2);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            Iterator itC = !it.hasNext() ? P50.O : AbstractC2734a52.c(new C1780Rc2(i, i2, it, z, null));
            while (itC.hasNext()) {
                arrayList.add((List) itC.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i2) + (size % i2 == 0 ? 0 : 1));
        int i3 = 0;
        while (i3 >= 0 && i3 < size) {
            int i4 = size - i3;
            if (i <= i4) {
                i4 = i;
            }
            if (i4 < i && !z) {
                break;
            }
            ArrayList arrayList3 = new ArrayList(i4);
            for (int i5 = 0; i5 < i4; i5++) {
                arrayList3.add(list.get(i5 + i3));
            }
            arrayList2.add(arrayList3);
            i3 += i2;
        }
        return arrayList2;
    }

    public static C2494Xz0 v0(Iterable iterable) {
        return new C2494Xz0(new C8864x(iterable, 16), 0);
    }

    public static ArrayList w0(ArrayList arrayList, ArrayList arrayList2) {
        Iterator it = arrayList.iterator();
        Iterator it2 = arrayList2.iterator();
        ArrayList arrayList3 = new ArrayList(Math.min(AbstractC7088qM.r(arrayList, 10), AbstractC7088qM.r(arrayList2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList3.add(new C5911ly1(it.next(), it2.next()));
        }
        return arrayList3;
    }

    public static List x0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return Q50.O;
        }
        ArrayList arrayList2 = new ArrayList();
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            arrayList2.add(new C5911ly1(next, next2));
            next = next2;
        }
        return arrayList2;
    }

    public static final int y(int i, List list) {
        if (new ZB0(0, AbstractC6820pM.f(list), 1).e(i)) {
            return AbstractC6820pM.f(list) - i;
        }
        StringBuilder sbH = AbstractC6079mb1.h("Element index ", i, " must be in range [");
        sbH.append(new ZB0(0, AbstractC6820pM.f(list), 1));
        sbH.append("].");
        throw new IndexOutOfBoundsException(sbH.toString());
    }

    public static final int z(int i, List list) {
        if (new ZB0(0, list.size(), 1).e(i)) {
            return list.size() - i;
        }
        StringBuilder sbH = AbstractC6079mb1.h("Position index ", i, " must be in range [");
        sbH.append(new ZB0(0, list.size(), 1));
        sbH.append("].");
        throw new IndexOutOfBoundsException(sbH.toString());
    }
}
