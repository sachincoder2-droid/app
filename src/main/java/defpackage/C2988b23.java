package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: b23, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2988b23 extends AbstractC8874x13 {
    public final Object O;
    public int P;
    public final /* synthetic */ C4326g23 Q;

    public C2988b23(C4326g23 c4326g23, int i) {
        this.Q = c4326g23;
        Object obj = C4326g23.X;
        this.O = c4326g23.b()[i];
        this.P = i;
    }

    public final void a() {
        int i = this.P;
        Object obj = this.O;
        C4326g23 c4326g23 = this.Q;
        if (i != -1 && i < c4326g23.size()) {
            if (Yg3.d(obj, c4326g23.b()[this.P])) {
                return;
            }
        }
        Object obj2 = C4326g23.X;
        this.P = c4326g23.i(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.O;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C4326g23 c4326g23 = this.Q;
        Map mapD = c4326g23.d();
        if (mapD != null) {
            return mapD.get(this.O);
        }
        a();
        int i = this.P;
        if (i == -1) {
            return null;
        }
        return c4326g23.c()[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C4326g23 c4326g23 = this.Q;
        Map mapD = c4326g23.d();
        Object obj2 = this.O;
        if (mapD != null) {
            return mapD.put(obj2, obj);
        }
        a();
        int i = this.P;
        if (i == -1) {
            c4326g23.put(obj2, obj);
            return null;
        }
        Object obj3 = c4326g23.c()[i];
        c4326g23.c()[this.P] = obj;
        return obj3;
    }
}
