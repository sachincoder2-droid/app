package defpackage;

/* JADX INFO: renamed from: hg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4765hg0 implements InterfaceC5835lg0 {
    public final C3426cg0 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public C4765hg0(C3426cg0 c3426cg0, int i, int i2, int i3, boolean z) {
        this.a = c3426cg0;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4765hg0)) {
            return false;
        }
        C4765hg0 c4765hg0 = (C4765hg0) obj;
        return AbstractC2894ag3.b(this.a, c4765hg0.a) && this.b == c4765hg0.b && this.c == c4765hg0.c && this.d == c4765hg0.d && this.e == c4765hg0.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(req=");
        sb.append(this.a);
        sb.append(", scanned=");
        sb.append(this.b);
        sb.append(", found=");
        sb.append(this.c);
        sb.append(", inAlbum=");
        sb.append(this.d);
        sb.append(", copyFailed=");
        return PU1.e(sb, this.e, ")");
    }
}
