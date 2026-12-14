package defpackage;

/* JADX INFO: renamed from: kg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5567kg0 implements InterfaceC5835lg0 {
    public final C3426cg0 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public C5567kg0(C3426cg0 c3426cg0, int i, int i2, int i3, int i4) {
        this.a = c3426cg0;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5567kg0)) {
            return false;
        }
        C5567kg0 c5567kg0 = (C5567kg0) obj;
        return AbstractC2894ag3.b(this.a, c5567kg0.a) && this.b == c5567kg0.b && this.c == c5567kg0.c && this.d == c5567kg0.d && this.e == c5567kg0.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Running(req=");
        sb.append(this.a);
        sb.append(", done=");
        sb.append(this.b);
        sb.append(", total=");
        sb.append(this.c);
        sb.append(", found=");
        sb.append(this.d);
        sb.append(", inAlbum=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
