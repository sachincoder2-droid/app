package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DH1 extends AbstractC3944ec3 {
    public final String a;
    public final int b;
    public final String c;
    public final int d;

    public DH1(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DH1)) {
            return false;
        }
        DH1 dh1 = (DH1) obj;
        return AbstractC2894ag3.b(this.a, dh1.a) && this.b == dh1.b && AbstractC2894ag3.b(this.c, dh1.c) && this.d == dh1.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomRolled(room=");
        sb.append(this.a);
        sb.append(", seq=");
        sb.append(this.b);
        sb.append(", seat=");
        sb.append(this.c);
        sb.append(", value=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
