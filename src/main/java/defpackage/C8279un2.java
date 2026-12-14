package defpackage;

/* JADX INFO: renamed from: un2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8279un2 extends AbstractC3525d30 {
    public final float a;
    public final float b;
    public final int c;
    public final int d;
    public final C1565Pb e;

    public C8279un2(float f, float f2, int i, int i2, C1565Pb c1565Pb, int i3) {
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        c1565Pb = (i3 & 16) != 0 ? null : c1565Pb;
        this.a = f;
        this.b = f2;
        this.c = i;
        this.d = i2;
        this.e = c1565Pb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8279un2)) {
            return false;
        }
        C8279un2 c8279un2 = (C8279un2) obj;
        return this.a == c8279un2.a && this.b == c8279un2.b && AbstractC7291r63.a(this.c, c8279un2.c) && AbstractC7827t63.c(this.d, c8279un2.d) && AbstractC2894ag3.b(this.e, c8279un2.e);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
        C1565Pb c1565Pb = this.e;
        return iQ + (c1565Pb != null ? c1565Pb.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.a);
        sb.append(", miter=");
        sb.append(this.b);
        sb.append(", cap=");
        int i = this.c;
        String str2 = "Unknown";
        if (AbstractC7291r63.a(i, 0)) {
            str = "Butt";
        } else if (AbstractC7291r63.a(i, 1)) {
            str = "Round";
        } else {
            str = AbstractC7291r63.a(i, 2) ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i2 = this.d;
        if (AbstractC7827t63.c(i2, 0)) {
            str2 = "Miter";
        } else if (AbstractC7827t63.c(i2, 1)) {
            str2 = "Round";
        } else if (AbstractC7827t63.c(i2, 2)) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=");
        sb.append(this.e);
        sb.append(')');
        return sb.toString();
    }
}
