package defpackage;

/* JADX INFO: renamed from: Pe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1577Pe {
    public final C1058Ke a;
    public final long b;
    public final Long c;
    public final boolean d;

    public C1577Pe(C1058Ke c1058Ke, long j, Long l, boolean z) {
        this.a = c1058Ke;
        this.b = j;
        this.c = l;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1577Pe)) {
            return false;
        }
        C1577Pe c1577Pe = (C1577Pe) obj;
        return AbstractC2894ag3.b(this.a, c1577Pe.a) && this.b == c1577Pe.b && AbstractC2894ag3.b(this.c, c1577Pe.c) && this.d == c1577Pe.d;
    }

    public final int hashCode() {
        int iB = PU1.b(this.b, this.a.hashCode() * 31, 31);
        Long l = this.c;
        return Boolean.hashCode(this.d) + ((iB + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        return "Opened(archive=" + this.a + ", openedAtMs=" + this.b + ", backAtMs=" + this.c + ", notified=" + this.d + ")";
    }

    public /* synthetic */ C1577Pe(C1058Ke c1058Ke, long j, boolean z, int i) {
        this(c1058Ke, j, (Long) null, (i & 8) != 0 ? false : z);
    }
}
