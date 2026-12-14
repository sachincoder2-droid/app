package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WI1 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public WI1(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WI1)) {
            return false;
        }
        WI1 wi1 = (WI1) obj;
        return AbstractC2894ag3.b(this.a, wi1.a) && AbstractC2894ag3.b(this.b, wi1.b) && AbstractC2894ag3.b(this.c, wi1.c) && this.d == wi1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayedSong(title=");
        sb.append(this.a);
        sb.append(", artist=");
        sb.append(this.b);
        sb.append(", source=");
        sb.append(this.c);
        sb.append(", playedAt=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
