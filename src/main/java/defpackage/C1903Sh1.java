package defpackage;

/* JADX INFO: renamed from: Sh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1903Sh1 {
    public final long a;
    public final boolean b;
    public final String c;
    public final boolean d;

    public C1903Sh1(long j, String str, boolean z, boolean z2) {
        this.a = j;
        this.b = z;
        this.c = str;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1903Sh1)) {
            return false;
        }
        C1903Sh1 c1903Sh1 = (C1903Sh1) obj;
        return this.a == c1903Sh1.a && this.b == c1903Sh1.b && AbstractC2894ag3.b(this.c, c1903Sh1.c) && this.d == c1903Sh1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.d(AbstractC7055qD2.i(Long.hashCode(this.a) * 31, 31, this.b), this.c, 31);
    }

    public final String toString() {
        return "Crash(atMs=" + this.a + ", inModels=" + this.b + ", thread=" + this.c + ", readable=" + this.d + ")";
    }
}
