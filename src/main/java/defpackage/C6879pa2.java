package defpackage;

/* JADX INFO: renamed from: pa2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6879pa2 {
    public final int a;
    public final int b;
    public final int c;

    public C6879pa2(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean a() {
        int i;
        int i2;
        int i3 = this.a;
        return i3 >= 0 && i3 < 1001 && (i = this.b) >= 0 && i < 36000 && (i2 = this.c) >= 0 && i2 < 1001;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6879pa2)) {
            return false;
        }
        C6879pa2 c6879pa2 = (C6879pa2) obj;
        return this.a == c6879pa2.a && this.b == c6879pa2.b && this.c == c6879pa2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shot(x=");
        sb.append(this.a);
        sb.append(", angle=");
        sb.append(this.b);
        sb.append(", power=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
