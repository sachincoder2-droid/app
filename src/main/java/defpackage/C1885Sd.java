package defpackage;

/* JADX INFO: renamed from: Sd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1885Sd extends AbstractC2093Ud {
    public final int a;
    public final String b;

    public C1885Sd(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1885Sd)) {
            return false;
        }
        C1885Sd c1885Sd = (C1885Sd) obj;
        return this.a == c1885Sd.a && AbstractC2894ag3.b(this.b, c1885Sd.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unreachable(cause=");
        sb.append(AbstractC6494o8.u(this.a));
        sb.append(", kind=");
        return NK.h(sb, this.b, ")");
    }
}
