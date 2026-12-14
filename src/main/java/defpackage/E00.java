package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class E00 {
    public final String a;
    public final boolean b;
    public final String c;
    public final long d;
    public final long e;

    public E00(String str, boolean z, String str2, long j, long j2) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E00)) {
            return false;
        }
        E00 e00 = (E00) obj;
        return AbstractC2894ag3.b(this.a, e00.a) && this.b == e00.b && AbstractC2894ag3.b(this.c, e00.c) && this.d == e00.d && this.e == e00.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + PU1.b(this.d, AbstractC9355yo2.d(AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b), this.c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Dm(peer=");
        sb.append(this.a);
        sb.append(", fromMe=");
        sb.append(this.b);
        sb.append(", text=");
        sb.append(this.c);
        sb.append(", ts=");
        sb.append(this.d);
        sb.append(", seq=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
