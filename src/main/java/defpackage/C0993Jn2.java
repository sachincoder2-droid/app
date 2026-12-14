package defpackage;

/* JADX INFO: renamed from: Jn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0993Jn2 {
    public final boolean a;
    public final String b;
    public final String c;

    public C0993Jn2(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0993Jn2)) {
            return false;
        }
        C0993Jn2 c0993Jn2 = (C0993Jn2) obj;
        return this.a == c0993Jn2.a && AbstractC2894ag3.b(this.b, c0993Jn2.b) && AbstractC2894ag3.b(this.c, c0993Jn2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TestResult(ok=");
        sb.append(this.a);
        sb.append(", model=");
        sb.append(this.b);
        sb.append(", detail=");
        return NK.h(sb, this.c, ")");
    }
}
