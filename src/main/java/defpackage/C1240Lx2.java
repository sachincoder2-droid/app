package defpackage;

/* JADX INFO: renamed from: Lx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1240Lx2 extends AbstractC1344Mx2 {
    public final boolean b;
    public final String c;

    public C1240Lx2(boolean z, String str) {
        super("WRONG_BUILD");
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1240Lx2)) {
            return false;
        }
        C1240Lx2 c1240Lx2 = (C1240Lx2) obj;
        return this.b == c1240Lx2.b && AbstractC2894ag3.b(this.c, c1240Lx2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (Boolean.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "WrongBuild(playStore=" + this.b + ", version=" + this.c + ")";
    }
}
