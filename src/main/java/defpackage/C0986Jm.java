package defpackage;

/* JADX INFO: renamed from: Jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0986Jm {
    public static final C0986Jm d = new C0986Jm(0, 0, 0);
    public static final C0986Jm e = new C0986Jm(1, 3, 2);
    public static final C0986Jm f = new C0986Jm(6, 7, 1);
    public static final C0986Jm g = new C0986Jm(6, 6, 1);
    public final int a;
    public final int b;
    public final int c;

    public C0986Jm(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0986Jm)) {
            return false;
        }
        C0986Jm c0986Jm = (C0986Jm) obj;
        return this.a == c0986Jm.a && this.b == c0986Jm.b && this.c == c0986Jm.c;
    }

    public final int hashCode() {
        return ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoEncoderDataSpace{standard=");
        sb.append(this.a);
        sb.append(", transfer=");
        sb.append(this.b);
        sb.append(", range=");
        return AbstractC3708dj.l(sb, this.c, "}");
    }
}
