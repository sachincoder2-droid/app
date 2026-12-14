package defpackage;

/* JADX INFO: renamed from: Js1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1012Js1 implements InterfaceC1635Ps1 {
    public final int a;
    public final long b;
    public final long c;
    public final String d;

    public C1012Js1(int i, long j, long j2, String str) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1012Js1)) {
            return false;
        }
        C1012Js1 c1012Js1 = (C1012Js1) obj;
        return this.a == c1012Js1.a && this.b == c1012Js1.b && this.c == c1012Js1.c && AbstractC2894ag3.b(this.d, c1012Js1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + PU1.b(this.c, PU1.b(this.b, AbstractC0094Ax.C(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Broken(kind=");
        sb.append(AbstractC6079mb1.o(this.a));
        sb.append(", haveBytes=");
        sb.append(this.b);
        sb.append(", totalBytes=");
        sb.append(this.c);
        sb.append(", detail=");
        return NK.h(sb, this.d, ")");
    }
}
