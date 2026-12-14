package defpackage;

/* JADX INFO: renamed from: iu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5092iu2 extends Y73 {
    public final AbstractC0493Es2 a;
    public final String b;
    public final int c;

    public C5092iu2(AbstractC0493Es2 abstractC0493Es2, String str, int i) {
        this.a = abstractC0493Es2;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5092iu2)) {
            return false;
        }
        C5092iu2 c5092iu2 = (C5092iu2) obj;
        return AbstractC2894ag3.b(this.a, c5092iu2.a) && AbstractC2894ag3.b(this.b, c5092iu2.b) && this.c == c5092iu2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotReady(reason=");
        sb.append(this.a);
        sb.append(", offerId=");
        sb.append(this.b);
        sb.append(", fileCount=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
