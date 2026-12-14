package defpackage;

/* JADX INFO: renamed from: qK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7080qK extends AbstractC7615sK {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public C7080qK(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7080qK)) {
            return false;
        }
        C7080qK c7080qK = (C7080qK) obj;
        return AbstractC2894ag3.b(this.a, c7080qK.a) && this.b == c7080qK.b && this.c == c7080qK.c && AbstractC2894ag3.b(this.d, c7080qK.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(slug=");
        sb.append(this.a);
        sb.append(", files=");
        sb.append(this.b);
        sb.append(", skipped=");
        sb.append(this.c);
        sb.append(", name=");
        return NK.h(sb, this.d, ")");
    }
}
