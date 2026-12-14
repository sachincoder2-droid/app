package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: renamed from: ik, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5050ik {
    public final LinkedHashMap a;

    public C5050ik(int i) {
        switch (i) {
            case 1:
                this.a = new LinkedHashMap(0, 0.75f, true);
                break;
            case 2:
                this.a = new LinkedHashMap();
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public static C4515gk f(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C4783hk) it.next()).b);
        }
        return new C4515gk(arrayList2, ((C4783hk) AbstractC6552oM.I(arrayList)).a, ((C4783hk) AbstractC6552oM.R(arrayList)).a);
    }

    public void a(AbstractC7979tg1... abstractC7979tg1Arr) {
        for (AbstractC7979tg1 abstractC7979tg1 : abstractC7979tg1Arr) {
            int i = abstractC7979tg1.a;
            LinkedHashMap linkedHashMap = this.a;
            Integer numValueOf = Integer.valueOf(i);
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            int i2 = abstractC7979tg1.b;
            if (treeMap2.containsKey(Integer.valueOf(i2))) {
                Objects.toString(treeMap2.get(Integer.valueOf(i2)));
                abstractC7979tg1.toString();
            }
            treeMap2.put(Integer.valueOf(i2), abstractC7979tg1);
        }
    }

    public C6482o52 b() {
        C6482o52 c6482o52 = new C6482o52();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.a.entrySet()) {
            OI2 oi2 = (OI2) entry.getValue();
            if (oi2.c) {
                c6482o52.a(oi2.a);
                arrayList.add((String) entry.getKey());
            }
        }
        arrayList.toString();
        return c6482o52;
    }

    public Collection c() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.a.entrySet()) {
            if (((OI2) entry.getValue()).c) {
                arrayList.add(((OI2) entry.getValue()).a);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public Collection d() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.a.entrySet()) {
            if (((OI2) entry.getValue()).c) {
                arrayList.add(((OI2) entry.getValue()).b);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public boolean e(String str) {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(str)) {
            return ((OI2) linkedHashMap.get(str)).c;
        }
        return false;
    }

    public void g(String str, C6750p52 c6750p52, QI2 qi2) {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(str)) {
            OI2 oi2 = new OI2(c6750p52, qi2);
            OI2 oi3 = (OI2) linkedHashMap.get(str);
            oi2.c = oi3.c;
            oi2.d = oi3.d;
            linkedHashMap.put(str, oi2);
        }
    }

    public C5050ik(String str) {
        this.a = new LinkedHashMap();
    }
}
