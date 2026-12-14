package defpackage;

/* JADX INFO: renamed from: vn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8544vn implements InterfaceC9080xn {
    public final int a;
    public final int b;
    public final String c;
    public final int d;

    public C8544vn(int i, int i2, int i3, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8544vn)) {
            return false;
        }
        C8544vn c8544vn = (C8544vn) obj;
        return this.a == c8544vn.a && this.b == c8544vn.b && AbstractC2894ag3.b(this.c, c8544vn.c) && this.d == c8544vn.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Downloading(done=");
        sb.append(this.a);
        sb.append(", total=");
        sb.append(this.b);
        sb.append(", clip=");
        sb.append(this.c);
        sb.append(", percent=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
