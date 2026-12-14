package defpackage;

/* JADX INFO: renamed from: ai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2900ai {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public C2900ai(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2900ai)) {
            return false;
        }
        C2900ai c2900ai = (C2900ai) obj;
        return AbstractC2894ag3.b(this.a, c2900ai.a) && AbstractC2894ag3.b(this.b, c2900ai.b) && AbstractC2894ag3.b(this.c, c2900ai.c) && this.d == c2900ai.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppNotification(appName=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", text=");
        sb.append(this.c);
        sb.append(", timestamp=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
