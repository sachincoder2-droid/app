package defpackage;

/* JADX INFO: renamed from: Qq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1731Qq1 implements InterfaceC2043Tq1 {
    public final int a;
    public final String b;

    public C1731Qq1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.InterfaceC2043Tq1
    public final C7095qN2 a() {
        return Y73.e(this);
    }

    @Override // defpackage.InterfaceC2043Tq1
    public final String b() {
        return Y73.c(this);
    }

    @Override // defpackage.InterfaceC2043Tq1
    public final String c() {
        return Y73.b(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1731Qq1)) {
            return false;
        }
        C1731Qq1 c1731Qq1 = (C1731Qq1) obj;
        return this.a == c1731Qq1.a && AbstractC2894ag3.b(this.b, c1731Qq1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotOnThisPhone(why=");
        sb.append(AbstractC6079mb1.n(this.a));
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
