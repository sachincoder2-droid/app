package defpackage;

/* JADX INFO: renamed from: bG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3048bG {
    public final int a;
    public final String b;
    public final boolean c;

    public C3048bG(String str, int i, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3048bG)) {
            return false;
        }
        C3048bG c3048bG = (C3048bG) obj;
        return this.a == c3048bG.a && AbstractC2894ag3.b(this.b, c3048bG.b) && this.c == c3048bG.c;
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
        } else if (i == 3) {
            str = "DRAW";
        } else if (i != 4) {
            str = i != 5 ? "null" : "ENDED";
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
