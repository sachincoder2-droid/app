package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: renamed from: qv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C7239qv1 implements LQ {
    public static final C6876pa P;
    public static final C7239qv1 Q;
    public final TreeMap O;

    static {
        C6876pa c6876pa = new C6876pa(6);
        P = c6876pa;
        Q = new C7239qv1(new TreeMap(c6876pa));
    }

    public C7239qv1(TreeMap treeMap) {
        this.O = treeMap;
    }

    public static C7239qv1 e(LQ lq) {
        if (C7239qv1.class.equals(lq.getClass())) {
            return (C7239qv1) lq;
        }
        TreeMap treeMap = new TreeMap(P);
        for (C0358Dl c0358Dl : lq.f()) {
            Set<KQ> setJ = lq.j(c0358Dl);
            ArrayMap arrayMap = new ArrayMap();
            for (KQ kq : setJ) {
                arrayMap.put(kq, lq.k(c0358Dl, kq));
            }
            treeMap.put(c0358Dl, arrayMap);
        }
        return new C7239qv1(treeMap);
    }

    @Override // defpackage.LQ
    public final boolean a(C0358Dl c0358Dl) {
        return this.O.containsKey(c0358Dl);
    }

    @Override // defpackage.LQ
    public final KQ b(C0358Dl c0358Dl) {
        Map map = (Map) this.O.get(c0358Dl);
        if (map != null) {
            return (KQ) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + c0358Dl);
    }

    @Override // defpackage.LQ
    public final Object d(C0358Dl c0358Dl, Object obj) {
        try {
            return h(c0358Dl);
        } catch (IllegalArgumentException unused) {
            return obj;
        }
    }

    @Override // defpackage.LQ
    public final Set f() {
        return Collections.unmodifiableSet(this.O.keySet());
    }

    @Override // defpackage.LQ
    public final Object h(C0358Dl c0358Dl) {
        Map map = (Map) this.O.get(c0358Dl);
        if (map != null) {
            return map.get((KQ) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + c0358Dl);
    }

    @Override // defpackage.LQ
    public final Set j(C0358Dl c0358Dl) {
        Map map = (Map) this.O.get(c0358Dl);
        return map == null ? Collections.emptySet() : Collections.unmodifiableSet(map.keySet());
    }

    @Override // defpackage.LQ
    public final Object k(C0358Dl c0358Dl, KQ kq) {
        Map map = (Map) this.O.get(c0358Dl);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + c0358Dl);
        }
        if (map.containsKey(kq)) {
            return map.get(kq);
        }
        throw new IllegalArgumentException("Option does not exist: " + c0358Dl + " with priority=" + kq);
    }

    @Override // defpackage.LQ
    public final void l(C1445Nx c1445Nx) {
        for (Map.Entry entry : this.O.tailMap(new C0358Dl(null, "camera2.captureRequest.option.", Void.class)).entrySet()) {
            if (!((C0358Dl) entry.getKey()).a.startsWith("camera2.captureRequest.option.")) {
                return;
            }
            C0358Dl c0358Dl = (C0358Dl) entry.getKey();
            C2911ak1 c2911ak1 = ((C7575sA) c1445Nx.P).b;
            LQ lq = (LQ) c1445Nx.Q;
            c2911ak1.n(c0358Dl, lq.b(c0358Dl), lq.h(c0358Dl));
        }
    }
}
