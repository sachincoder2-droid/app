package defpackage;

/* JADX INFO: renamed from: Vf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2206Vf0 {
    public final long a;
    public final String b;
    public final String c;
    public final int d;

    public C2206Vf0(int i, long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2206Vf0)) {
            return false;
        }
        C2206Vf0 c2206Vf0 = (C2206Vf0) obj;
        return this.a == c2206Vf0.a && AbstractC2894ag3.b(this.b, c2206Vf0.b) && AbstractC2894ag3.b(this.c, c2206Vf0.c) && this.d == c2206Vf0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Folder(bucketId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", relPath=");
        sb.append(this.c);
        sb.append(", count=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
