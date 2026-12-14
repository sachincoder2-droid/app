package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Db0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0319Db0 {
    public final long a;
    public final String b;
    public final List c;
    public final List d;
    public final boolean e;

    public C0319Db0(long j, String str, List list, List list2, boolean z) {
        this.a = j;
        this.b = str;
        this.c = list;
        this.d = list2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0319Db0)) {
            return false;
        }
        C0319Db0 c0319Db0 = (C0319Db0) obj;
        return this.a == c0319Db0.a && AbstractC2894ag3.b(this.b, c0319Db0.b) && AbstractC2894ag3.b(this.c, c0319Db0.c) && AbstractC2894ag3.b(this.d, c0319Db0.d) && this.e == c0319Db0.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC9355yo2.e(this.d, AbstractC9355yo2.e(this.c, AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sighting(at=");
        sb.append(this.a);
        sb.append(", lens=");
        sb.append(this.b);
        sb.append(", seen=");
        sb.append(this.c);
        sb.append(", stable=");
        sb.append(this.d);
        sb.append(", ready=");
        return PU1.e(sb, this.e, ")");
    }
}
