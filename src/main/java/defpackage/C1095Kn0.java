package defpackage;

/* JADX INFO: renamed from: Kn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1095Kn0 {
    public final int a;
    public final C0679Gn0 b;
    public final String c;

    public C1095Kn0(int i, C0679Gn0 c0679Gn0, String str) {
        this.a = i;
        this.b = c0679Gn0;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1095Kn0)) {
            return false;
        }
        C1095Kn0 c1095Kn0 = (C1095Kn0) obj;
        return this.a == c1095Kn0.a && AbstractC2894ag3.b(this.b, c1095Kn0.b) && AbstractC2894ag3.b(this.c, c1095Kn0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Verdict(state=");
        int i = this.a;
        if (i == 1) {
            str = "OK";
        } else if (i == 2) {
            str = "TWINS";
        } else if (i != 3) {
            str = i != 4 ? "null" : "WEAK_PRINTS";
        } else {
            str = "UNDER_BAR";
        }
        sb.append(str);
        sb.append(", counts=");
        sb.append(this.b);
        sb.append(", tieWith=");
        return NK.h(sb, this.c, ")");
    }
}
