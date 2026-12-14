package defpackage;

/* JADX INFO: renamed from: kq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5610kq0 {
    public final String a;
    public final String b;
    public final boolean c;

    public C5610kq0(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5610kq0)) {
            return false;
        }
        C5610kq0 c5610kq0 = (C5610kq0) obj;
        return AbstractC2894ag3.b(this.a, c5610kq0.a) && AbstractC2894ag3.b(this.b, c5610kq0.b) && this.c == c5610kq0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(language=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", mine=");
        return PU1.e(sb, this.c, ")");
    }
}
