package defpackage;

/* JADX INFO: renamed from: pe1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6898pe1 {
    public final C3952ee1 a;
    public final double b;
    public final double c;

    public C6898pe1(C3952ee1 c3952ee1, double d, double d2) {
        this.a = c3952ee1;
        this.b = d;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6898pe1)) {
            return false;
        }
        C6898pe1 c6898pe1 = (C6898pe1) obj;
        return AbstractC2894ag3.b(this.a, c6898pe1.a) && Double.compare(this.b, c6898pe1.b) == 0 && Double.compare(this.c, c6898pe1.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + AbstractC7055qD2.h(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Hit(entry=" + this.a + ", overlap=" + this.b + ", score=" + this.c + ")";
    }
}
