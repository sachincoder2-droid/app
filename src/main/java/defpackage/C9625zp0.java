package defpackage;

/* JADX INFO: renamed from: zp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9625zp0 {
    public final String a;
    public final long b;

    public C9625zp0(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9625zp0)) {
            return false;
        }
        C9625zp0 c9625zp0 = (C9625zp0) obj;
        return AbstractC2894ag3.b(this.a, c9625zp0.a) && this.b == c9625zp0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ticket(handle=");
        sb.append(this.a);
        sb.append(", epoch=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
