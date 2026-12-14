package defpackage;

/* JADX INFO: renamed from: Zp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2663Zp1 {
    public final boolean a;
    public final String b;
    public final long c;

    public C2663Zp1(long j, String str, boolean z) {
        this.a = z;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2663Zp1)) {
            return false;
        }
        C2663Zp1 c2663Zp1 = (C2663Zp1) obj;
        return this.a == c2663Zp1.a && AbstractC2894ag3.b(this.b, c2663Zp1.b) && this.c == c2663Zp1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Check(ok=");
        sb.append(this.a);
        sb.append(", why=");
        sb.append(this.b);
        sb.append(", durationMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }

    public /* synthetic */ C2663Zp1(String str) {
        this(0L, str, false);
    }
}
