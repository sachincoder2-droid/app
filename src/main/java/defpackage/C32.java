package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class C32 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public C32(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C32)) {
            return false;
        }
        C32 c32 = (C32) obj;
        return AbstractC2894ag3.b(this.a, c32.a) && AbstractC2894ag3.b(this.b, c32.b) && AbstractC2894ag3.b(this.c, c32.c) && this.d == c32.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shot(path=");
        sb.append(this.a);
        sb.append(", sendTo=");
        sb.append(this.b);
        sb.append(", caption=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
