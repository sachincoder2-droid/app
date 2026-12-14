package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MX1 implements LX1 {
    public final InterfaceC0139Bi0 a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;

    public MX1(Map map, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = interfaceC0139Bi0;
        this.b = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        this.c = new LinkedHashMap();
    }

    @Override // defpackage.LX1
    public final KX1 a(String str, InterfaceC0035Ai0 interfaceC0035Ai0) {
        int length = str.length();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = true;
                break;
            }
            if (!Qg3.j(str.charAt(i))) {
                break;
            }
            i++;
        }
        if (!(!z)) {
            throw new IllegalArgumentException("Registered key is empty or blank".toString());
        }
        LinkedHashMap linkedHashMap = this.c;
        Object arrayList = linkedHashMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(str, arrayList);
        }
        ((List) arrayList).add(interfaceC0035Ai0);
        return new C2231Vl1(this, str, interfaceC0035Ai0, 5);
    }

    @Override // defpackage.LX1
    public final boolean b(Object obj) {
        return ((Boolean) this.a.k(obj)).booleanValue();
    }

    @Override // defpackage.LX1
    public final Map c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.b);
        for (Map.Entry entry : this.c.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() == 1) {
                Object objA = ((InterfaceC0035Ai0) list.get(0)).a();
                if (objA == null) {
                    continue;
                } else {
                    if (!b(objA)) {
                        throw new IllegalStateException(AbstractC6374ng3.b(objA).toString());
                    }
                    linkedHashMap.put(str, AbstractC6820pM.a(objA));
                }
            } else {
                int size = list.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    Object objA2 = ((InterfaceC0035Ai0) list.get(i)).a();
                    if (objA2 != null && !b(objA2)) {
                        throw new IllegalStateException(AbstractC6374ng3.b(objA2).toString());
                    }
                    arrayList.add(objA2);
                }
                linkedHashMap.put(str, arrayList);
            }
        }
        return linkedHashMap;
    }

    @Override // defpackage.LX1
    public final Object d(String str) {
        LinkedHashMap linkedHashMap = this.b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || !(!list.isEmpty())) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }
}
