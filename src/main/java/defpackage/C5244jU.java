package defpackage;

import java.util.List;

/* JADX INFO: renamed from: jU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5244jU {
    public final long a;
    public final String b;
    public final List c;

    public C5244jU(long j, String str, List list) {
        this.a = j;
        this.b = str;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5244jU)) {
            return false;
        }
        C5244jU c5244jU = (C5244jU) obj;
        return this.a == c5244jU.a && AbstractC2894ag3.b(this.b, c5244jU.b) && AbstractC2894ag3.b(this.c, c5244jU.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Conversation(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", lines=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
