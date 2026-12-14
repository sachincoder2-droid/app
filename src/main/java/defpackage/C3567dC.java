package defpackage;

/* JADX INFO: renamed from: dC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3567dC {
    public final int a;
    public final String b;
    public final boolean c;

    public C3567dC(String str, int i, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3567dC)) {
            return false;
        }
        C3567dC c3567dC = (C3567dC) obj;
        return this.a == c3567dC.a && AbstractC2894ag3.b(this.b, c3567dC.b) && this.c == c3567dC.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Result(kind=");
        int i = this.a;
        if (i == 1) {
            str = "WON";
        } else if (i == 2) {
            str = "LOST";
        } else if (i != 3) {
            str = i != 4 ? "null" : "ENDED";
        } else {
            str = "ABORTED";
        }
        sb.append(str);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", fromRules=");
        return PU1.e(sb, this.c, ")");
    }
}
