package defpackage;

/* JADX INFO: renamed from: aI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2789aI0 extends Lg3 {
    public final int b;
    public final String c;

    public C2789aI0(int i, String str) {
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2789aI0)) {
            return false;
        }
        C2789aI0 c2789aI0 = (C2789aI0) obj;
        return this.b == c2789aI0.b && AbstractC2894ag3.b(this.c, c2789aI0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (Integer.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Dropped(n=");
        sb.append(this.b);
        sb.append(", why=");
        return NK.h(sb, this.c, ")");
    }
}
