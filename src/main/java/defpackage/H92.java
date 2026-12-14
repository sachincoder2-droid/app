package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class H92 {
    public final QW1 a;
    public final QW1 b;
    public final QW1 c;
    public final QW1 d;
    public final QW1 e;

    public H92(QW1 qw1, QW1 qw2, QW1 qw3, QW1 qw4, QW1 qw5) {
        this.a = qw1;
        this.b = qw2;
        this.c = qw3;
        this.d = qw4;
        this.e = qw5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H92)) {
            return false;
        }
        H92 h92 = (H92) obj;
        return AbstractC2894ag3.b(this.a, h92.a) && AbstractC2894ag3.b(this.b, h92.b) && AbstractC2894ag3.b(this.c, h92.c) && AbstractC2894ag3.b(this.d, h92.d) && AbstractC2894ag3.b(this.e, h92.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", extraLarge=" + this.e + ')';
    }
}
