package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YB extends AbstractC2764aC {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final C4513gj1 e;
    public final String f;
    public final C4102fC g;
    public final boolean h;

    public YB(String str, int i, String str2, String str3, C4513gj1 c4513gj1, String str4, C4102fC c4102fC, boolean z) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = c4513gj1;
        this.f = str4;
        this.g = c4102fC;
        this.h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YB)) {
            return false;
        }
        YB yb = (YB) obj;
        return AbstractC2894ag3.b(this.a, yb.a) && this.b == yb.b && AbstractC2894ag3.b(this.c, yb.c) && AbstractC2894ag3.b(this.d, yb.d) && AbstractC2894ag3.b(this.e, yb.e) && AbstractC2894ag3.b(this.f, yb.f) && AbstractC2894ag3.b(this.g, yb.g) && this.h == yb.h;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31);
        C4513gj1 c4513gj1 = this.e;
        return Boolean.hashCode(this.h) + ((this.g.hashCode() + AbstractC9355yo2.d((iD + (c4513gj1 == null ? 0 : c4513gj1.hashCode())) * 31, this.f, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(roomId=");
        sb.append(this.a);
        sb.append(", seq=");
        sb.append(this.b);
        sb.append(", moveJson=");
        sb.append(this.c);
        sb.append(", hash=");
        sb.append(this.d);
        sb.append(", end=");
        sb.append(this.e);
        sb.append(", turn=");
        sb.append(this.f);
        sb.append(", played=");
        sb.append(this.g);
        sb.append(", byMaya=");
        return PU1.e(sb, this.h, ")");
    }
}
