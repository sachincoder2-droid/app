package defpackage;

/* JADX INFO: renamed from: vs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8566vs1 implements InterfaceC9102xs1 {
    public final int a;
    public final long b;
    public final String c;

    public C8566vs1(long j, int i, String str) {
        this.a = i;
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8566vs1)) {
            return false;
        }
        C8566vs1 c8566vs1 = (C8566vs1) obj;
        return this.a == c8566vs1.a && this.b == c8566vs1.b && AbstractC2894ag3.b(this.c, c8566vs1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + PU1.b(this.b, AbstractC0094Ax.C(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Broken(kind=");
        sb.append(AbstractC6079mb1.o(this.a));
        sb.append(", haveBytes=");
        sb.append(this.b);
        sb.append(", detail=");
        return NK.h(sb, this.c, ")");
    }
}
