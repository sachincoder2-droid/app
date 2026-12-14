package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: rz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7520rz {
    public static final C7520rz b;
    public static final C7520rz c;
    public LinkedHashSet a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C4947iM0(0));
        C7520rz c7520rz = new C7520rz();
        c7520rz.a = linkedHashSet;
        b = c7520rz;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new C4947iM0(1));
        C7520rz c7520rz2 = new C7520rz();
        c7520rz2.a = linkedHashSet2;
        c = c7520rz2;
    }

    public final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (C4947iM0 c4947iM0 : this.a) {
            List<InterfaceC1449Ny> listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            c4947iM0.getClass();
            ArrayList arrayList3 = new ArrayList();
            for (InterfaceC1449Ny interfaceC1449Ny : listUnmodifiableList) {
                Re3.b("The camera info doesn't contain internal implementation.", interfaceC1449Ny instanceof InterfaceC1449Ny);
                if (interfaceC1449Ny.c() == c4947iM0.a) {
                    arrayList3.add(interfaceC1449Ny);
                }
            }
            arrayList2 = arrayList3;
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final LinkedHashSet b(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1657Py) it.next()).h());
        }
        ArrayList arrayListA = a(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            InterfaceC1657Py interfaceC1657Py = (InterfaceC1657Py) it2.next();
            if (arrayListA.contains(interfaceC1657Py.h())) {
                linkedHashSet2.add(interfaceC1657Py);
            }
        }
        return linkedHashSet2;
    }

    public final Integer c() {
        Integer num = null;
        for (C4947iM0 c4947iM0 : this.a) {
            if (c4947iM0 instanceof C4947iM0) {
                Integer numValueOf = Integer.valueOf(c4947iM0.a);
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }
}
