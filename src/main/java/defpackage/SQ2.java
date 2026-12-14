package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SQ2 {
    public final RQ2 a;
    public final RQ2 b;
    public final int c;
    public final Boolean d;

    public SQ2(RQ2 rq2, RQ2 rq3, int i, Boolean bool) {
        this.a = rq2;
        this.b = rq3;
        this.c = i;
        this.d = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SQ2)) {
            return false;
        }
        SQ2 sq2 = (SQ2) obj;
        return this.a == sq2.a && this.b == sq2.b && this.c == sq2.c && AbstractC2894ag3.b(this.d, sq2.d);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        Boolean bool = this.d;
        return iQ + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "Seen(home=" + this.a + ", lock=" + this.b + ", engines=" + this.c + ", lockHasOwn=" + this.d + ")";
    }
}
