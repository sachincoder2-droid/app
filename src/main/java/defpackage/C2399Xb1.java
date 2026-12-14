package defpackage;

/* JADX INFO: renamed from: Xb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2399Xb1 {
    public final int a;
    public final int b;

    public C2399Xb1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2399Xb1)) {
            return false;
        }
        C2399Xb1 c2399Xb1 = (C2399Xb1) obj;
        return this.a == c2399Xb1.a && this.b == c2399Xb1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Offer(months=");
        sb.append(this.a);
        sb.append(", price=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
