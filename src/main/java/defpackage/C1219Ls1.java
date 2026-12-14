package defpackage;

/* JADX INFO: renamed from: Ls1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1219Ls1 implements InterfaceC1635Ps1 {
    public final int a;
    public final String b;
    public final long c;

    public C1219Ls1(long j, int i, String str) {
        this.a = i;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1219Ls1)) {
            return false;
        }
        C1219Ls1 c1219Ls1 = (C1219Ls1) obj;
        return this.a == c1219Ls1.a && AbstractC2894ag3.b(this.b, c1219Ls1.b) && this.c == c1219Ls1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(AbstractC7055qD2.z(this.a));
        sb.append(", detail=");
        sb.append(this.b);
        sb.append(", haveBytes=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
