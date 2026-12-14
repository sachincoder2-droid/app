package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class I52 {
    public final String a;
    public final String b;
    public final long c;

    public I52(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I52)) {
            return false;
        }
        I52 i52 = (I52) obj;
        return AbstractC2894ag3.b(this.a, i52.a) && AbstractC2894ag3.b(this.b, i52.b) && this.c == i52.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(route=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", id=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
