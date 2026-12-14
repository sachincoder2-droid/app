package defpackage;

import java.util.List;

/* JADX INFO: renamed from: cb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3403cb2 {
    public final String a;
    public final long b;
    public final List c;

    public C3403cb2(long j, String str, List list) {
        this.a = str;
        this.b = j;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3403cb2)) {
            return false;
        }
        C3403cb2 c3403cb2 = (C3403cb2) obj;
        return AbstractC2894ag3.b(this.a, c3403cb2.a) && this.b == c3403cb2.b && AbstractC2894ag3.b(this.c, c3403cb2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + PU1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(id=");
        sb.append(this.a);
        sb.append(", createdMs=");
        sb.append(this.b);
        sb.append(", lines=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
