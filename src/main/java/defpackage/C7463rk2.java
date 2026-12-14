package defpackage;

/* JADX INFO: renamed from: rk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7463rk2 extends AbstractC7731sk2 {
    public final int a;
    public final String b;

    public C7463rk2(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7463rk2)) {
            return false;
        }
        C7463rk2 c7463rk2 = (C7463rk2) obj;
        return this.a == c7463rk2.a && AbstractC2894ag3.b(this.b, c7463rk2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Played(move=");
        sb.append(this.a);
        sb.append(", san=");
        return NK.h(sb, this.b, ")");
    }
}
