package defpackage;

/* JADX INFO: renamed from: lT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5777lT0 {
    public final int a;
    public final String b;
    public final boolean c;

    public C5777lT0(String str, int i, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5777lT0)) {
            return false;
        }
        C5777lT0 c5777lT0 = (C5777lT0) obj;
        return this.a == c5777lT0.a && AbstractC2894ag3.b(this.b, c5777lT0.b) && this.c == c5777lT0.c;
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
