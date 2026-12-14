package defpackage;

import java.util.List;

/* JADX INFO: renamed from: aj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2906aj0 {
    public final long a;
    public final String b;
    public final List c;

    public C2906aj0(long j, String str, List list) {
        this.a = j;
        this.b = str;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2906aj0)) {
            return false;
        }
        C2906aj0 c2906aj0 = (C2906aj0) obj;
        return this.a == c2906aj0.a && AbstractC2894ag3.b(this.b, c2906aj0.b) && AbstractC2894ag3.b(this.c, c2906aj0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoEntry(modified=");
        sb.append(this.a);
        sb.append(", sig=");
        sb.append(this.b);
        sb.append(", people=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
