package defpackage;

/* JADX INFO: renamed from: Jn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0992Jn1 {
    public final int a;
    public final String b;

    public C0992Jn1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0992Jn1)) {
            return false;
        }
        C0992Jn1 c0992Jn1 = (C0992Jn1) obj;
        return this.a == c0992Jn1.a && AbstractC2894ag3.b(this.b, c0992Jn1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Reading(verdict=");
        int i = this.a;
        if (i == 1) {
            str = "UNKNOWN";
        } else if (i != 2) {
            str = i != 3 ? "null" : "NOISE";
        } else {
            str = "SPEECH";
        }
        sb.append(str);
        sb.append(", reason=");
        return NK.h(sb, this.b, ")");
    }
}
