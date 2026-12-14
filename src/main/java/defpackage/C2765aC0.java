package defpackage;

/* JADX INFO: renamed from: aC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2765aC0 {
    public static final C2765aC0 e = new C2765aC0(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C2765aC0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final long a() {
        int i = this.c;
        int i2 = this.a;
        return Kf3.a(((i - i2) / 2) + i2, (b() / 2) + this.b);
    }

    public final int b() {
        return this.d - this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2765aC0)) {
            return false;
        }
        C2765aC0 c2765aC0 = (C2765aC0) obj;
        return this.a == c2765aC0.a && this.b == c2765aC0.b && this.c == c2765aC0.c && this.d == c2765aC0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return AbstractC3708dj.k(sb, this.d, ')');
    }
}
