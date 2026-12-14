package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DJ {
    public final String a;
    public final int b;
    public final int c;

    public DJ(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DJ)) {
            return false;
        }
        DJ dj = (DJ) obj;
        return AbstractC2894ag3.b(this.a, dj.a) && this.b == dj.b && this.c == dj.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Cleaned(text=");
        sb.append(this.a);
        sb.append(", blocks=");
        sb.append(this.b);
        sb.append(", strayLines=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
