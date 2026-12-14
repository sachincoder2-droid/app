package defpackage;

/* JADX INFO: renamed from: pu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6968pu2 extends AbstractC8575vu2 {
    public final AbstractC0493Es2 a;
    public final int b;
    public final int c;
    public final String d;

    public C6968pu2(AbstractC0493Es2 abstractC0493Es2, int i, int i2, String str) {
        this.a = abstractC0493Es2;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6968pu2)) {
            return false;
        }
        C6968pu2 c6968pu2 = (C6968pu2) obj;
        return AbstractC2894ag3.b(this.a, c6968pu2.a) && this.b == c6968pu2.b && this.c == c6968pu2.c && AbstractC2894ag3.b(this.d, c6968pu2.d);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        return iQ + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(this.a);
        sb.append(", saved=");
        sb.append(this.b);
        sb.append(", fileCount=");
        sb.append(this.c);
        sb.append(", retryOfferId=");
        return NK.h(sb, this.d, ")");
    }

    public /* synthetic */ C6968pu2(AbstractC0493Es2 abstractC0493Es2, int i, int i2, int i3) {
        this(abstractC0493Es2, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (String) null);
    }
}
