package defpackage;

/* JADX INFO: renamed from: n90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6232n90 {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;

    public C6232n90(int i, String str, String str2, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6232n90)) {
            return false;
        }
        C6232n90 c6232n90 = (C6232n90) obj;
        return this.a == c6232n90.a && AbstractC2894ag3.b(this.b, c6232n90.b) && AbstractC2894ag3.b(this.c, c6232n90.c) && this.d == c6232n90.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Request(mode=");
        int i = this.a;
        if (i != 1) {
            str = i != 2 ? "null" : "TEST";
        } else {
            str = "ENROL";
        }
        sb.append(str);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", role=");
        sb.append(this.c);
        sb.append(", present=");
        return PU1.e(sb, this.d, ")");
    }
}
