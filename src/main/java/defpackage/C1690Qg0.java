package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Qg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1690Qg0 {
    public final ArrayList a;

    public C1690Qg0(C1586Pg0... c1586Pg0Arr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1586Pg0 c1586Pg0 : c1586Pg0Arr) {
            String strA = c1586Pg0.a();
            Object arrayList = linkedHashMap.get(strA);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strA, arrayList);
            }
            ((List) arrayList).add(c1586Pg0);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() != 1) {
                throw new IllegalArgumentException(AbstractC6079mb1.g(AbstractC2868ab2.b("'", str, "' must be unique. Actual [ ["), AbstractC6552oM.Q(list, null, null, null, null, 63), ']').toString());
            }
            AbstractC8159uM.u(list, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        this.a = arrayList3;
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            ((C1586Pg0) arrayList3.get(i)).getClass();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1690Qg0) && AbstractC2894ag3.b(this.a, ((C1690Qg0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
