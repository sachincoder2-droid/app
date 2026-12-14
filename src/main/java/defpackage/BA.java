package defpackage;

import android.util.ArrayMap;
import android.util.Range;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class BA {
    public final C6504oA a;

    public BA() {
        HashSet hashSet = new HashSet();
        C2911ak1 c2911ak1G = C2911ak1.g();
        Range range = C8540vm.e;
        ArrayList arrayList = new ArrayList();
        C6927pk1 c6927pk1A = C6927pk1.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        C7239qv1 c7239qv1E = C7239qv1.e(c2911ak1G);
        ArrayList arrayList3 = new ArrayList(arrayList);
        C2464Xr2 c2464Xr2 = C2464Xr2.b;
        ArrayMap arrayMap = new ArrayMap();
        Map map = c6927pk1A.a;
        for (String str : map.keySet()) {
            arrayMap.put(str, map.get(str));
        }
        this.a = new C6504oA(arrayList2, c7239qv1E, -1, range, arrayList3, false, new C2464Xr2(arrayMap), null);
    }
}
