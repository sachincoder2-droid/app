package defpackage;

/* JADX INFO: renamed from: c80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3282c80 implements UU2 {
    public final UU2 a;
    public final UU2 b;

    public C3282c80(UU2 uu2, UU2 uu3) {
        this.a = uu2;
        this.b = uu3;
    }

    @Override // defpackage.UU2
    public final int a(GY gy) {
        int iA = this.a.a(gy) - this.b.a(gy);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // defpackage.UU2
    public final int b(GY gy) {
        int iB = this.a.b(gy) - this.b.b(gy);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // defpackage.UU2
    public final int c(GY gy, EnumC8144uI0 enumC8144uI0) {
        int iC = this.a.c(gy, enumC8144uI0) - this.b.c(gy, enumC8144uI0);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // defpackage.UU2
    public final int d(GY gy, EnumC8144uI0 enumC8144uI0) {
        int iD = this.a.d(gy, enumC8144uI0) - this.b.d(gy, enumC8144uI0);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3282c80)) {
            return false;
        }
        C3282c80 c3282c80 = (C3282c80) obj;
        return AbstractC2894ag3.b(c3282c80.a, this.a) && AbstractC2894ag3.b(c3282c80.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + ')';
    }
}
