package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XI1 {
    public final String a;
    public final String b;

    public XI1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XI1)) {
            return false;
        }
        XI1 xi1 = (XI1) obj;
        return AbstractC2894ag3.b(this.a, xi1.a) && AbstractC2894ag3.b(this.b, xi1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerRef(id=");
        sb.append(this.a);
        sb.append(", name=");
        return NK.h(sb, this.b, ")");
    }
}
