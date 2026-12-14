package defpackage;

/* JADX INFO: renamed from: Yu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2579Yu1 {
    public final int a;
    public final int b;

    public C2579Yu1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2579Yu1)) {
            return false;
        }
        C2579Yu1 c2579Yu1 = (C2579Yu1) obj;
        return this.a == c2579Yu1.a && this.b == c2579Yu1.b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Choice(move=");
        sb.append(this.a);
        sb.append(", why=");
        int i = this.b;
        if (i == 1) {
            str = "ONLY_MOVE";
        } else if (i == 2) {
            str = "MATE_IN_ONE";
        } else if (i == 3) {
            str = "RANDOM";
        } else if (i != 4) {
            str = i != 5 ? "null" : "BEST";
        } else {
            str = "CHOSEN";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
