package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Vj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2221Vj {
    public final String a;
    public final long b;
    public final boolean c;
    public final List d;
    public final Map e;
    public final long f;

    public C2221Vj(String str, long j, boolean z, List list, Map map, long j2) {
        this.a = str;
        this.b = j;
        this.c = z;
        this.d = list;
        this.e = map;
        this.f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2221Vj)) {
            return false;
        }
        C2221Vj c2221Vj = (C2221Vj) obj;
        return AbstractC2894ag3.b(this.a, c2221Vj.a) && this.b == c2221Vj.b && this.c == c2221Vj.c && AbstractC2894ag3.b(this.d, c2221Vj.d) && AbstractC2894ag3.b(this.e, c2221Vj.e) && this.f == c2221Vj.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + ((this.e.hashCode() + AbstractC9355yo2.e(this.d, AbstractC7055qD2.i(PU1.b(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AutoPick(model=");
        sb.append(this.a);
        sb.append(", provedAt=");
        sb.append(this.b);
        sb.append(", vision=");
        sb.append(this.c);
        sb.append(", candidates=");
        sb.append(this.d);
        sb.append(", failed=");
        sb.append(this.e);
        sb.append(", checkedAt=");
        return AbstractC3708dj.i(this.f, ")", sb);
    }
}
