package defpackage;

/* JADX INFO: renamed from: fC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4102fC extends AbstractC4638hC {
    public final C8387vC a;
    public final C7414ra2 b;
    public final C8711wQ c;

    public C4102fC(C8387vC c8387vC, C7414ra2 c7414ra2, C8711wQ c8711wQ) {
        this.a = c8387vC;
        this.b = c7414ra2;
        this.c = c8711wQ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4102fC)) {
            return false;
        }
        C4102fC c4102fC = (C4102fC) obj;
        return AbstractC2894ag3.b(this.a, c4102fC.a) && AbstractC2894ag3.b(this.b, c4102fC.b) && AbstractC2894ag3.b(this.c, c4102fC.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Played(after=" + this.a + ", report=" + this.b + ", sim=" + this.c + ")";
    }
}
