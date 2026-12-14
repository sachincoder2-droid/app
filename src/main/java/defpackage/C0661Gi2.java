package defpackage;

/* JADX INFO: renamed from: Gi2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0661Gi2 {
    public final String a;
    public final long b;
    public final boolean c;
    public final long d;

    public C0661Gi2(long j, long j2, String str, boolean z) {
        this.a = str;
        this.b = j;
        this.c = z;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0661Gi2)) {
            return false;
        }
        C0661Gi2 c0661Gi2 = (C0661Gi2) obj;
        return AbstractC2894ag3.b(this.a, c0661Gi2.a) && this.b == c0661Gi2.b && this.c == c0661Gi2.c && this.d == c0661Gi2.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC7055qD2.i(PU1.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Staged(heard=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", invited=");
        sb.append(this.c);
        sb.append(", turn=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
