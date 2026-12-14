package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PQ2 {
    public final String a;
    public final String b;

    public PQ2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PQ2)) {
            return false;
        }
        PQ2 pq2 = (PQ2) obj;
        return AbstractC2894ag3.b(this.a, pq2.a) && AbstractC2894ag3.b(this.b, pq2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Component(packageName=");
        sb.append(this.a);
        sb.append(", serviceName=");
        return NK.h(sb, this.b, ")");
    }
}
