package defpackage;

/* JADX INFO: renamed from: sN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7630sN2 {
    public final boolean a;
    public final String b;
    public final boolean c;

    public C7630sN2(String str, boolean z, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7630sN2)) {
            return false;
        }
        C7630sN2 c7630sN2 = (C7630sN2) obj;
        return this.a == c7630sN2.a && AbstractC2894ag3.b(this.b, c7630sN2.b) && this.c == c7630sN2.c;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Gate(allowed=");
        sb.append(this.a);
        sb.append(", refusal=");
        sb.append(this.b);
        sb.append(", lock=");
        return PU1.e(sb, this.c, ")");
    }
}
