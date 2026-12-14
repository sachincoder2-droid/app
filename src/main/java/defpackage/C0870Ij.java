package defpackage;

/* JADX INFO: renamed from: Ij, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0870Ij {
    public final String a;
    public final int b;

    public C0870Ij(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0870Ij)) {
            return false;
        }
        C0870Ij c0870Ij = (C0870Ij) obj;
        return AbstractC2894ag3.b(this.a, c0870Ij.a) && this.b == c0870Ij.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Gated(text=");
        sb.append(this.a);
        sb.append(", dropped=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
