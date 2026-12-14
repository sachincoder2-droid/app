package defpackage;

/* JADX INFO: renamed from: kK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5472kK {
    public final boolean a;
    public final String b;
    public final int c;

    public C5472kK(String str, int i, boolean z) {
        this.a = z;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5472kK)) {
            return false;
        }
        C5472kK c5472kK = (C5472kK) obj;
        return this.a == c5472kK.a && AbstractC2894ag3.b(this.b, c5472kK.b) && this.c == c5472kK.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Export(ok=");
        sb.append(this.a);
        sb.append(", where=");
        sb.append(this.b);
        sb.append(", files=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
