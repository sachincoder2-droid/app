package defpackage;

/* JADX INFO: renamed from: nl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6395nl1 {
    public final boolean a;
    public final String b;

    public C6395nl1(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6395nl1)) {
            return false;
        }
        C6395nl1 c6395nl1 = (C6395nl1) obj;
        return this.a == c6395nl1.a && AbstractC2894ag3.b(this.b, c6395nl1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(pass=");
        sb.append(this.a);
        sb.append(", why=");
        return NK.h(sb, this.b, ")");
    }
}
