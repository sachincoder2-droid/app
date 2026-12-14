package defpackage;

import java.util.List;

/* JADX INFO: renamed from: nM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6286nM1 {
    public final long a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public C6286nM1(long j, String str, String str2, List list, List list2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6286nM1)) {
            return false;
        }
        C6286nM1 c6286nM1 = (C6286nM1) obj;
        return this.a == c6286nM1.a && AbstractC2894ag3.b(this.b, c6286nM1.b) && AbstractC2894ag3.b(this.c, c6286nM1.c) && AbstractC2894ag3.b(this.d, c6286nM1.d) && AbstractC2894ag3.b(this.e, c6286nM1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.e(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Epoch(builtAt=");
        sb.append(this.a);
        sb.append(", cardHead=");
        sb.append(this.b);
        sb.append(", docsHead=");
        sb.append(this.c);
        sb.append(", docIds=");
        sb.append(this.d);
        sb.append(", baseIds=");
        return AbstractC3708dj.m(sb, this.e, ")");
    }
}
