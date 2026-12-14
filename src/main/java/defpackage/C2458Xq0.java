package defpackage;

/* JADX INFO: renamed from: Xq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2458Xq0 {
    public final int a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;

    public C2458Xq0(int i, int i2, String str, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2458Xq0)) {
            return false;
        }
        C2458Xq0 c2458Xq0 = (C2458Xq0) obj;
        return this.a == c2458Xq0.a && AbstractC2894ag3.b(this.b, c2458Xq0.b) && this.c == c2458Xq0.c && AbstractC2894ag3.b(this.d, c2458Xq0.d) && AbstractC2894ag3.b(this.e, c2458Xq0.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31), 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeChannel(ch=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", gpio=");
        sb.append(this.c);
        sb.append(", label=");
        sb.append(this.d);
        sb.append(", state=");
        return NK.h(sb, this.e, ")");
    }
}
