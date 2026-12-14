package defpackage;

/* JADX INFO: renamed from: Nq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1420Nq2 {
    public final String a;
    public final String b;
    public final String c;
    public final double d;
    public final double e;
    public final boolean f;
    public final String g;

    public C1420Nq2(String str, String str2, String str3, double d, double d2, boolean z, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = d;
        this.e = d2;
        this.f = z;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1420Nq2)) {
            return false;
        }
        C1420Nq2 c1420Nq2 = (C1420Nq2) obj;
        return AbstractC2894ag3.b(this.a, c1420Nq2.a) && AbstractC2894ag3.b(this.b, c1420Nq2.b) && AbstractC2894ag3.b(this.c, c1420Nq2.c) && Double.compare(this.d, c1420Nq2.d) == 0 && Double.compare(this.e, c1420Nq2.e) == 0 && this.f == c1420Nq2.f && AbstractC2894ag3.b(this.g, c1420Nq2.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC7055qD2.i(AbstractC7055qD2.h(this.e, AbstractC7055qD2.h(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Push(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", category=");
        sb.append(this.c);
        sb.append(", createdAt=");
        sb.append(this.d);
        sb.append(", updatedAt=");
        sb.append(this.e);
        sb.append(", deleted=");
        sb.append(this.f);
        sb.append(", source=");
        return NK.h(sb, this.g, ")");
    }
}
