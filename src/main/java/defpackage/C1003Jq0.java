package defpackage;

/* JADX INFO: renamed from: Jq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1003Jq0 {
    public final String a;
    public final String b;
    public final boolean c;

    public C1003Jq0(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1003Jq0)) {
            return false;
        }
        C1003Jq0 c1003Jq0 = (C1003Jq0) obj;
        return AbstractC2894ag3.b(this.a, c1003Jq0.a) && AbstractC2894ag3.b(this.b, c1003Jq0.b) && this.c == c1003Jq0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileWrite(path=");
        sb.append(this.a);
        sb.append(", content=");
        sb.append(this.b);
        sb.append(", append=");
        return PU1.e(sb, this.c, ")");
    }
}
