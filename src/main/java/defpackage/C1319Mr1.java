package defpackage;

/* JADX INFO: renamed from: Mr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1319Mr1 {
    public final int a;
    public final int b;
    public final int c;
    public final String d;

    public C1319Mr1(int i, int i2, int i3, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1319Mr1)) {
            return false;
        }
        C1319Mr1 c1319Mr1 = (C1319Mr1) obj;
        return this.a == c1319Mr1.a && this.b == c1319Mr1.b && this.c == c1319Mr1.c && AbstractC2894ag3.b(this.d, c1319Mr1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Premade(made=");
        sb.append(this.a);
        sb.append(", alreadyCached=");
        sb.append(this.b);
        sb.append(", left=");
        sb.append(this.c);
        sb.append(", why=");
        return NK.h(sb, this.d, ")");
    }
}
