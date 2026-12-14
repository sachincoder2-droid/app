package defpackage;

/* JADX INFO: renamed from: Xq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2459Xq1 implements InterfaceC2667Zq1 {
    public final String a;
    public final long b;

    public C2459Xq1(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2459Xq1)) {
            return false;
        }
        C2459Xq1 c2459Xq1 = (C2459Xq1) obj;
        return AbstractC2894ag3.b(this.a, c2459Xq1.a) && this.b == c2459Xq1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Not(why=");
        sb.append(this.a);
        sb.append(", blockMs=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
