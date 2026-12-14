package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XY1 {
    public final C7409rZ1 a;
    public final long b;
    public final Long c;

    public XY1(C7409rZ1 c7409rZ1, long j, Long l) {
        this.a = c7409rZ1;
        this.b = j;
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XY1)) {
            return false;
        }
        XY1 xy1 = (XY1) obj;
        return AbstractC2894ag3.b(this.a, xy1.a) && this.b == xy1.b && AbstractC2894ag3.b(this.c, xy1.c);
    }

    public final int hashCode() {
        int iB = PU1.b(this.b, this.a.hashCode() * 31, 31);
        Long l = this.c;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Fired(task=" + this.a + ", occurrence=" + this.b + ", armNextAt=" + this.c + ")";
    }
}
