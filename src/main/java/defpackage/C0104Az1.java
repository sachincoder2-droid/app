package defpackage;

/* JADX INFO: renamed from: Az1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0104Az1 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public C0104Az1(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0104Az1)) {
            return false;
        }
        C0104Az1 c0104Az1 = (C0104Az1) obj;
        return AbstractC2894ag3.b(this.a, c0104Az1.a) && AbstractC2894ag3.b(this.b, c0104Az1.b) && AbstractC2894ag3.b(this.c, c0104Az1.c) && this.d == c0104Az1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutSource(uri=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", mime=");
        sb.append(this.c);
        sb.append(", size=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
