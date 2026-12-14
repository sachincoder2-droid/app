package defpackage;

/* JADX INFO: renamed from: qE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7058qE1 {
    public final String a;
    public final String b;
    public final long c;

    public C7058qE1(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7058qE1)) {
            return false;
        }
        C7058qE1 c7058qE1 = (C7058qE1) obj;
        return AbstractC2894ag3.b(this.a, c7058qE1.a) && AbstractC2894ag3.b(this.b, c7058qE1.b) && this.c == c7058qE1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlainFile(role=");
        sb.append(this.a);
        sb.append(", file=");
        sb.append(this.b);
        sb.append(", size=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
