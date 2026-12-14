package defpackage;

/* JADX INFO: renamed from: Qa2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1668Qa2 {
    public final String a;
    public final String b;

    public C1668Qa2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1668Qa2)) {
            return false;
        }
        C1668Qa2 c1668Qa2 = (C1668Qa2) obj;
        return AbstractC2894ag3.b(this.a, c1668Qa2.a) && AbstractC2894ag3.b(this.b, c1668Qa2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Target(slug=");
        sb.append(this.a);
        sb.append(", path=");
        return NK.h(sb, this.b, ")");
    }
}
