package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: renamed from: Se2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1892Se2 {
    public static final C1892Se2 c = new C1892Se2(PU0.g(new C5911ly1(1, 38), new C5911ly1(4, 14), new C5911ly1(9, 31), new C5911ly1(21, 42), new C5911ly1(28, 84), new C5911ly1(36, 44), new C5911ly1(51, 67), new C5911ly1(71, 91), new C5911ly1(80, 100)), PU0.g(new C5911ly1(16, 6), new C5911ly1(47, 26), new C5911ly1(49, 11), new C5911ly1(56, 53), new C5911ly1(62, 19), new C5911ly1(64, 60), new C5911ly1(87, 24), new C5911ly1(93, 73), new C5911ly1(95, 75), new C5911ly1(98, 78)));
    public final TreeMap a;
    public final TreeMap b;

    public C1892Se2(Map map, Map map2) {
        TreeMap treeMap = new TreeMap(map);
        this.a = treeMap;
        this.b = new TreeMap(map2);
        for (Map.Entry entry : treeMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            if (1 > iIntValue || iIntValue >= 100 || 2 > iIntValue2 || iIntValue2 >= 101 || iIntValue2 <= iIntValue) {
                throw new IllegalArgumentException(AbstractC1258Mc0.h(iIntValue, iIntValue2, "ladder ", "->").toString());
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int iIntValue3 = ((Number) entry2.getKey()).intValue();
            int iIntValue4 = ((Number) entry2.getValue()).intValue();
            if (2 > iIntValue3 || iIntValue3 >= 100 || 1 > iIntValue4 || iIntValue4 >= 99 || iIntValue4 >= iIntValue3) {
                throw new IllegalArgumentException(AbstractC1258Mc0.h(iIntValue3, iIntValue4, "snake ", "->").toString());
            }
        }
        Set setKeySet = this.a.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return;
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            if (this.b.keySet().contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                throw new IllegalArgumentException("a square is both a ladder foot and a snake head".toString());
            }
        }
    }
}
