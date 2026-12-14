package defpackage;

/* JADX INFO: renamed from: ig0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5032ig0 implements InterfaceC5835lg0 {
    public final C3426cg0 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public C5032ig0(C3426cg0 c3426cg0, int i, int i2, int i3, int i4, int i5) {
        this.a = c3426cg0;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5032ig0)) {
            return false;
        }
        C5032ig0 c5032ig0 = (C5032ig0) obj;
        return AbstractC2894ag3.b(this.a, c5032ig0.a) && this.b == c5032ig0.b && this.c == c5032ig0.c && this.d == c5032ig0.d && this.e == c5032ig0.e && this.f == c5032ig0.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Failed(req=");
        sb.append(this.a);
        sb.append(", reason=");
        switch (this.b) {
            case 1:
                str = "NO_PERMISSION";
                break;
            case 2:
                str = "NO_MODEL";
                break;
            case 3:
                str = "NO_FACES_SAVED";
                break;
            case 4:
                str = "LOW_BATTERY";
                break;
            case 5:
                str = "CANCELLED";
                break;
            case 6:
                str = "EMPTY_FOLDER";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", done=");
        sb.append(this.c);
        sb.append(", total=");
        sb.append(this.d);
        sb.append(", found=");
        sb.append(this.e);
        sb.append(", inAlbum=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }
}
