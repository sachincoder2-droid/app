package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: renamed from: ak1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2911ak1 extends C7239qv1 implements InterfaceC1080Kj1 {
    public static C2911ak1 g() {
        return new C2911ak1(new TreeMap(C7239qv1.P));
    }

    public static C2911ak1 i(LQ lq) {
        TreeMap treeMap = new TreeMap(C7239qv1.P);
        for (C0358Dl c0358Dl : lq.f()) {
            Set<KQ> setJ = lq.j(c0358Dl);
            ArrayMap arrayMap = new ArrayMap();
            for (KQ kq : setJ) {
                arrayMap.put(kq, lq.k(c0358Dl, kq));
            }
            treeMap.put(c0358Dl, arrayMap);
        }
        return new C2911ak1(treeMap);
    }

    public final void n(C0358Dl c0358Dl, KQ kq, Object obj) {
        KQ kq2;
        KQ kq3;
        TreeMap treeMap = this.O;
        Map map = (Map) treeMap.get(c0358Dl);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(c0358Dl, arrayMap);
            arrayMap.put(kq, obj);
            return;
        }
        KQ kq4 = (KQ) Collections.min(map.keySet());
        if (Objects.equals(map.get(kq4), obj) || !((kq4 == (kq2 = KQ.O) && kq == kq2) || (kq4 == (kq3 = KQ.P) && kq == kq3))) {
            map.put(kq, obj);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + c0358Dl.a + ", existing value (" + kq4 + ")=" + map.get(kq4) + ", conflicting (" + kq + ")=" + obj);
    }

    public final void p(C0358Dl c0358Dl, Object obj) {
        n(c0358Dl, KQ.Q, obj);
    }
}
