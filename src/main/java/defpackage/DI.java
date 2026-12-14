package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DI {
    public final String a;
    public final String b;
    public final AbstractC9058xh3 c;

    public DI(String str, String str2, AbstractC9058xh3 abstractC9058xh3) {
        this.a = str;
        this.b = str2;
        this.c = abstractC9058xh3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DI)) {
            return false;
        }
        DI di = (DI) obj;
        return AbstractC2894ag3.b(this.a, di.a) && AbstractC2894ag3.b(this.b, di.b) && AbstractC2894ag3.b(this.c, di.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return "Step(id=" + this.a + ", fen=" + this.b + ", task=" + this.c + ")";
    }
}
