package defpackage;

/* JADX INFO: renamed from: zQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9518zQ2 {
    public final long a;
    public final String b;

    public C9518zQ2(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9518zQ2)) {
            return false;
        }
        C9518zQ2 c9518zQ2 = (C9518zQ2) obj;
        return this.a == c9518zQ2.a && AbstractC2894ag3.b(this.b, c9518zQ2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Item(at=");
        sb.append(this.a);
        sb.append(", text=");
        return NK.h(sb, this.b, ")");
    }
}
