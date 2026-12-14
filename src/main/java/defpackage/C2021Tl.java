package defpackage;

/* JADX INFO: renamed from: Tl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2021Tl {
    public final String a;
    public final long b;
    public final long c;

    public C2021Tl(long j, long j2, String str) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2021Tl)) {
            return false;
        }
        C2021Tl c2021Tl = (C2021Tl) obj;
        return this.a.equals(c2021Tl.a) && this.b == c2021Tl.b && this.c == c2021Tl.c;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        long j2 = this.c;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationTokenResult{token=");
        sb.append(this.a);
        sb.append(", tokenExpirationTimestamp=");
        sb.append(this.b);
        sb.append(", tokenCreationTimestamp=");
        return AbstractC3708dj.i(this.c, "}", sb);
    }
}
