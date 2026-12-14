package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Zq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2666Zq0 {
    public final List a;

    public C2666Zq0(List list) {
        this.a = list;
    }

    public final long a() {
        Long l;
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            Long lValueOf = Long.valueOf(((C3206br0) it.next()).a);
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((C3206br0) it.next()).a);
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2666Zq0) && AbstractC2894ag3.b(this.a, ((C2666Zq0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Ok(steps="), this.a, ")");
    }
}
