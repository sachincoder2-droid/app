package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class W2 implements UU2 {
    public final UU2 a;
    public final UU2 b;

    public W2(C2279Vx1 c2279Vx1, UU2 uu2) {
        this.a = c2279Vx1;
        this.b = uu2;
    }

    @Override // defpackage.UU2
    public final int a(GY gy) {
        return this.b.a(gy) + this.a.a(gy);
    }

    @Override // defpackage.UU2
    public final int b(GY gy) {
        return this.b.b(gy) + this.a.b(gy);
    }

    @Override // defpackage.UU2
    public final int c(GY gy, EnumC8144uI0 enumC8144uI0) {
        return this.b.c(gy, enumC8144uI0) + this.a.c(gy, enumC8144uI0);
    }

    @Override // defpackage.UU2
    public final int d(GY gy, EnumC8144uI0 enumC8144uI0) {
        return this.b.d(gy, enumC8144uI0) + this.a.d(gy, enumC8144uI0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W2)) {
            return false;
        }
        W2 w2 = (W2) obj;
        return AbstractC2894ag3.b(w2.a, this.a) && AbstractC2894ag3.b(w2.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " + " + this.b + ')';
    }
}
