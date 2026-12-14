package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TG2 implements UU2 {
    public final UU2 a;
    public final UU2 b;

    public TG2(UU2 uu2, UU2 uu3) {
        this.a = uu2;
        this.b = uu3;
    }

    @Override // defpackage.UU2
    public final int a(GY gy) {
        return Math.max(this.a.a(gy), this.b.a(gy));
    }

    @Override // defpackage.UU2
    public final int b(GY gy) {
        return Math.max(this.a.b(gy), this.b.b(gy));
    }

    @Override // defpackage.UU2
    public final int c(GY gy, EnumC8144uI0 enumC8144uI0) {
        return Math.max(this.a.c(gy, enumC8144uI0), this.b.c(gy, enumC8144uI0));
    }

    @Override // defpackage.UU2
    public final int d(GY gy, EnumC8144uI0 enumC8144uI0) {
        return Math.max(this.a.d(gy, enumC8144uI0), this.b.d(gy, enumC8144uI0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TG2)) {
            return false;
        }
        TG2 tg2 = (TG2) obj;
        return AbstractC2894ag3.b(tg2.a, this.a) && AbstractC2894ag3.b(tg2.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ')';
    }
}
