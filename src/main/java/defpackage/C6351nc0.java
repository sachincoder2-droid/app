package defpackage;

/* JADX INFO: renamed from: nc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6351nc0 {
    public final String a;
    public final long b;

    public C6351nc0(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6351nc0)) {
            return false;
        }
        C6351nc0 c6351nc0 = (C6351nc0) obj;
        return AbstractC2894ag3.b(this.a, c6351nc0.a) && this.b == c6351nc0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Played(title=");
        sb.append(this.a);
        sb.append(", at=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
