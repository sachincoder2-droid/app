package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LY1 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;
    public final String f;

    public LY1(int i, int i2, int i3, long j, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = j;
        this.f = str2;
    }

    public final int a() {
        return Math.max(this.b, this.c);
    }

    public final long b() {
        return ((long) this.b) * ((long) this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LY1)) {
            return false;
        }
        LY1 ly1 = (LY1) obj;
        return AbstractC2894ag3.b(this.a, ly1.a) && this.b == ly1.b && this.c == ly1.c && this.d == ly1.d && this.e == ly1.e && AbstractC2894ag3.b(this.f, ly1.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + PU1.b(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SceneVariant(key=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        sb.append(this.c);
        sb.append(", fps=");
        sb.append(this.d);
        sb.append(", bytes=");
        sb.append(this.e);
        sb.append(", sha256=");
        return NK.h(sb, this.f, ")");
    }
}
