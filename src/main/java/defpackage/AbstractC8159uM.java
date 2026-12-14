package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: renamed from: uM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8159uM extends AbstractC7891tM {
    public static void u(Iterable iterable, Collection collection) {
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static final boolean v(Iterable iterable, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) interfaceC0139Bi0.k(it.next())).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    public static final boolean w(List list, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z) {
        if (!(list instanceof RandomAccess)) {
            if (!(list instanceof TE0) || (list instanceof UE0)) {
                return v(list, interfaceC0139Bi0, z);
            }
            ZF2.o(list, "kotlin.collections.MutableIterable");
            throw null;
        }
        YB0 it = new ZB0(0, AbstractC6820pM.f(list), 1).iterator();
        int i = 0;
        while (it.Q) {
            int iA = it.a();
            Object obj = list.get(iA);
            if (((Boolean) interfaceC0139Bi0.k(obj)).booleanValue() != z) {
                if (i != iA) {
                    list.set(i, obj);
                }
                i++;
            }
        }
        if (i >= list.size()) {
            return false;
        }
        int iF = AbstractC6820pM.f(list);
        if (i <= iF) {
            while (true) {
                list.remove(iF);
                if (iF == i) {
                    break;
                }
                iF--;
            }
        }
        return true;
    }

    public static Object x(List list) {
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }
}
