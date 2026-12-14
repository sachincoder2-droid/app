package defpackage;

/* JADX INFO: renamed from: Zq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2665Zq {
    public final int a;
    public final int b;
    public final long c;

    public C2665Zq(long j, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2665Zq)) {
            return false;
        }
        C2665Zq c2665Zq = (C2665Zq) obj;
        return this.a == c2665Zq.a && this.b == c2665Zq.b && C8427vM.c(this.c, c2665Zq.c);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
        int i = C8427vM.i;
        return Long.hashCode(this.c) + iQ;
    }

    public final String toString() {
        return "BoardArrow(from=" + this.a + ", to=" + this.b + ", color=" + C8427vM.i(this.c) + ")";
    }
}
