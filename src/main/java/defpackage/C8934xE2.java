package defpackage;

/* JADX INFO: renamed from: xE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8934xE2 extends AbstractC9470zE2 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;

    public C8934xE2(String str, String str2, String str3, String str4, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8934xE2)) {
            return false;
        }
        C8934xE2 c8934xE2 = (C8934xE2) obj;
        return AbstractC2894ag3.b(this.a, c8934xE2.a) && AbstractC2894ag3.b(this.b, c8934xE2.b) && this.c == c8934xE2.c && AbstractC2894ag3.b(this.d, c8934xE2.d) && AbstractC2894ag3.b(this.e, c8934xE2.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d(PU1.b(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Uploaded(fileId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", sha256=");
        sb.append(this.d);
        sb.append(", mime=");
        return NK.h(sb, this.e, ")");
    }
}
