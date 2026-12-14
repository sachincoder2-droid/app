package defpackage;

/* JADX INFO: renamed from: gv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4562gv2 extends AbstractC6168mv2 {
    public final AbstractC0493Es2 a;
    public final int b;
    public final int c;

    public C4562gv2(AbstractC0493Es2 abstractC0493Es2, int i, int i2) {
        this.a = abstractC0493Es2;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4562gv2)) {
            return false;
        }
        C4562gv2 c4562gv2 = (C4562gv2) obj;
        return AbstractC2894ag3.b(this.a, c4562gv2.a) && this.b == c4562gv2.b && this.c == c4562gv2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(this.a);
        sb.append(", delivered=");
        sb.append(this.b);
        sb.append(", fileCount=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
