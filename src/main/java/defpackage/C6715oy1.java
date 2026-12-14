package defpackage;

/* JADX INFO: renamed from: oy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6715oy1 {
    public final InterfaceC6983py1 a;
    public final int b;
    public final int c;

    public C6715oy1(C1357Nb c1357Nb, int i, int i2) {
        this.a = c1357Nb;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6715oy1)) {
            return false;
        }
        C6715oy1 c6715oy1 = (C6715oy1) obj;
        return AbstractC2894ag3.b(this.a, c6715oy1.a) && this.b == c6715oy1.b && this.c == c6715oy1.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        return AbstractC3708dj.k(sb, this.c, ')');
    }
}
