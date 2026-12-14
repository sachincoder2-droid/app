package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: xT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8993xT1 {
    public static final C8993xT1 a = new C8993xT1();
    public static final LinkedHashMap b = new LinkedHashMap();

    public final synchronized void a(long j, String str, Map map) {
        LinkedHashMap linkedHashMap = b;
        AbstractC8159uM.v(linkedHashMap.entrySet(), new C1873Sa(16, j), true);
        linkedHashMap.remove(str);
        linkedHashMap.put(str, new C8725wT1(map, j));
        while (true) {
            LinkedHashMap linkedHashMap2 = b;
            if (linkedHashMap2.size() > 16) {
                linkedHashMap2.remove(AbstractC6552oM.H(linkedHashMap2.keySet()));
            }
        }
    }
}
