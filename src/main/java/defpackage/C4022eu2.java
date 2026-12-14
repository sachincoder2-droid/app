package defpackage;

/* JADX INFO: renamed from: eu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4022eu2 extends Y73 {
    public final int a;
    public final long b;
    public final String c;

    public C4022eu2(long j, int i, String str) {
        this.a = i;
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4022eu2)) {
            return false;
        }
        C4022eu2 c4022eu2 = (C4022eu2) obj;
        return this.a == c4022eu2.a && this.b == c4022eu2.b && AbstractC2894ag3.b(this.c, c4022eu2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + PU1.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AllSaved(count=");
        sb.append(this.a);
        sb.append(", bytes=");
        sb.append(this.b);
        sb.append(", folder=");
        return NK.h(sb, this.c, ")");
    }
}
