package defpackage;

/* JADX INFO: renamed from: cc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3408cc2 {
    public final String a;
    public final String b;

    public C3408cc2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3408cc2)) {
            return false;
        }
        C3408cc2 c3408cc2 = (C3408cc2) obj;
        return AbstractC2894ag3.b(this.a, c3408cc2.a) && AbstractC2894ag3.b(this.b, c3408cc2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Offer(name=");
        sb.append(this.a);
        sb.append(", updated=");
        return NK.h(sb, this.b, ")");
    }
}
