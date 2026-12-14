package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OL {
    public final String a;
    public final int b;
    public final int c;

    public OL(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OL)) {
            return false;
        }
        OL ol = (OL) obj;
        return AbstractC2894ag3.b(this.a, ol.a) && this.b == ol.b && this.c == ol.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Read(path=");
        sb.append(this.a);
        sb.append(", from=");
        sb.append(this.b);
        sb.append(", to=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
