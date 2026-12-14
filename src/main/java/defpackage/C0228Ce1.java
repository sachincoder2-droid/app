package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Ce1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0228Ce1 {
    public final long a;
    public final String b;
    public final int c;
    public final List d;
    public final boolean e;

    public C0228Ce1(long j, String str, int i, List list, boolean z) {
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = list;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0228Ce1)) {
            return false;
        }
        C0228Ce1 c0228Ce1 = (C0228Ce1) obj;
        return this.a == c0228Ce1.a && AbstractC2894ag3.b(this.b, c0228Ce1.b) && this.c == c0228Ce1.c && AbstractC2894ag3.b(this.d, c0228Ce1.d) && this.e == c0228Ce1.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC9355yo2.e(this.d, AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DocResult(docId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", pieces=");
        sb.append(this.c);
        sb.append(", fields=");
        sb.append(this.d);
        sb.append(", modelRan=");
        return PU1.e(sb, this.e, ")");
    }
}
