package defpackage;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class YA0 {
    public static final YA0 e = new YA0(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public YA0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static YA0 a(YA0 ya0, YA0 ya1) {
        return b(Math.max(ya0.a, ya1.a), Math.max(ya0.b, ya1.b), Math.max(ya0.c, ya1.c), Math.max(ya0.d, ya1.d));
    }

    public static YA0 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new YA0(i, i2, i3, i4);
    }

    public static YA0 c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return XA0.a(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || YA0.class != obj.getClass()) {
            return false;
        }
        YA0 ya0 = (YA0) obj;
        return this.d == ya0.d && this.a == ya0.a && this.c == ya0.c && this.b == ya0.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return AbstractC3708dj.k(sb, this.d, '}');
    }
}
