package defpackage;

/* JADX INFO: renamed from: Sj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1912Sj2 {
    public final String a;
    public final String b;
    public final int c;

    public C1912Sj2(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1912Sj2)) {
            return false;
        }
        C1912Sj2 c1912Sj2 = (C1912Sj2) obj;
        return AbstractC2894ag3.b(this.a, c1912Sj2.a) && AbstractC2894ag3.b(this.b, c1912Sj2.b) && this.c == c1912Sj2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Person(name=");
        sb.append(this.a);
        sb.append(", role=");
        sb.append(this.b);
        sb.append(", trust=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
