package defpackage;

/* JADX INFO: renamed from: Km2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1093Km2 implements InterfaceC1300Mm2 {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;

    public C1093Km2(String str, String str2, boolean z, long j) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1093Km2)) {
            return false;
        }
        C1093Km2 c1093Km2 = (C1093Km2) obj;
        return AbstractC2894ag3.b(this.a, c1093Km2.a) && AbstractC2894ag3.b(this.b, c1093Km2.b) && this.c == c1093Km2.c && this.d == c1093Km2.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC7055qD2.i(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Signed(entitlement=");
        sb.append(this.a);
        sb.append(", tier=");
        sb.append(this.b);
        sb.append(", suspended=");
        sb.append(this.c);
        sb.append(", atMs=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
