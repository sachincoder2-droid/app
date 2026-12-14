package defpackage;

/* JADX INFO: renamed from: al, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2913al {
    public final AbstractC4480gc3 a;
    public final EnumC2433Xk b;
    public final long c;

    public C2913al(AbstractC4480gc3 abstractC4480gc3, EnumC2433Xk enumC2433Xk, long j) {
        this.a = abstractC4480gc3;
        this.b = enumC2433Xk;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2913al)) {
            return false;
        }
        C2913al c2913al = (C2913al) obj;
        return AbstractC2894ag3.b(this.a, c2913al.a) && this.b == c2913al.b && this.c == c2913al.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        EnumC2433Xk enumC2433Xk = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (enumC2433Xk == null ? 0 : enumC2433Xk.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Written(settled=");
        sb.append(this.a);
        sb.append(", by=");
        sb.append(this.b);
        sb.append(", ms=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
