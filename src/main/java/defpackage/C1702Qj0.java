package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Qj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1702Qj0 {
    public final List a;
    public final List b;
    public final Map c;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1702Qj0() {
        Q50 q50 = Q50.O;
        this(q50, q50, R50.O);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1702Qj0)) {
            return false;
        }
        C1702Qj0 c1702Qj0 = (C1702Qj0) obj;
        return AbstractC2894ag3.b(this.a, c1702Qj0.a) && AbstractC2894ag3.b(this.b, c1702Qj0.b) && AbstractC2894ag3.b(this.c, c1702Qj0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Remote(chain=" + this.a + ", quick=" + this.b + ", retired=" + this.c + ")";
    }

    public C1702Qj0(List list, List list2, Map map) {
        this.a = list;
        this.b = list2;
        this.c = map;
    }
}
