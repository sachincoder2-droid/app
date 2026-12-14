package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WP2 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final String d;

    public WP2(long j, String str, boolean z, boolean z2) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WP2)) {
            return false;
        }
        WP2 wp2 = (WP2) obj;
        return this.a == wp2.a && this.b == wp2.b && this.c == wp2.c && AbstractC2894ag3.b(this.d, wp2.d);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Verdict(waitingMs=" + this.a + ", log=" + this.b + ", speak=" + this.c + ", heldFor=" + this.d + ")";
    }
}
