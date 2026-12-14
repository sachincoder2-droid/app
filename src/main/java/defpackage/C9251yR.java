package defpackage;

/* JADX INFO: renamed from: yR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9251yR {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public C9251yR(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9251yR)) {
            return false;
        }
        C9251yR c9251yR = (C9251yR) obj;
        return AbstractC2894ag3.b(this.a, c9251yR.a) && AbstractC2894ag3.b(this.b, c9251yR.b) && AbstractC2894ag3.b(this.c, c9251yR.c) && this.d == c9251yR.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingAuth(id=");
        sb.append(this.a);
        sb.append(", verifier=");
        sb.append(this.b);
        sb.append(", state=");
        sb.append(this.c);
        sb.append(", startedAtMs=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
