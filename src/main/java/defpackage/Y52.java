package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Y52 {
    public final String a;
    public final float b;
    public final boolean c;

    public Y52(String str, float f, boolean z) {
        this.a = str;
        this.b = f;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y52)) {
            return false;
        }
        Y52 y52 = (Y52) obj;
        return AbstractC2894ag3.b(this.a, y52.a) && Float.compare(this.b, y52.b) == 0 && this.c == y52.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC1258Mc0.g(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Text(text=");
        sb.append(this.a);
        sb.append(", weight=");
        sb.append(this.b);
        sb.append(", joins=");
        return PU1.e(sb, this.c, ")");
    }
}
