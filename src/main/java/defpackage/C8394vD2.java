package defpackage;

import java.util.List;

/* JADX INFO: renamed from: vD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8394vD2 {
    public final long a;
    public final List b;
    public final int c;

    public C8394vD2(int i, long j, List list) {
        this.a = j;
        this.b = list;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8394vD2)) {
            return false;
        }
        C8394vD2 c8394vD2 = (C8394vD2) obj;
        return this.a == c8394vD2.a && AbstractC2894ag3.b(this.b, c8394vD2.b) && this.c == c8394vD2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.e(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Touch(at=");
        sb.append(this.a);
        sb.append(", names=");
        sb.append(this.b);
        sb.append(", unknown=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
