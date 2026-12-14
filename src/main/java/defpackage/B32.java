package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class B32 {
    public final String a;
    public final String b;
    public final long c;

    public B32(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B32)) {
            return false;
        }
        B32 b32 = (B32) obj;
        return AbstractC2894ag3.b(this.a, b32.a) && AbstractC2894ag3.b(this.b, b32.b) && this.c == b32.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(sendTo=");
        sb.append(this.a);
        sb.append(", caption=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
