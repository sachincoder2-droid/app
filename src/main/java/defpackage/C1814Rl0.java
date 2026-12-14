package defpackage;

/* JADX INFO: renamed from: Rl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1814Rl0 extends Ra3 {
    public final String b;
    public final String c;
    public final C1087Kl0 d;

    public C1814Rl0(String str, String str2, C1087Kl0 c1087Kl0) {
        this.b = str;
        this.c = str2;
        this.d = c1087Kl0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1814Rl0)) {
            return false;
        }
        C1814Rl0 c1814Rl0 = (C1814Rl0) obj;
        return AbstractC2894ag3.b(this.b, c1814Rl0.b) && AbstractC2894ag3.b(this.c, c1814Rl0.c) && AbstractC2894ag3.b(this.d, c1814Rl0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(this.b.hashCode() * 31, this.c, 31);
    }

    public final String toString() {
        return "Behind(localSha=" + this.b + ", remoteSha=" + this.c + ", changes=" + this.d + ")";
    }
}
