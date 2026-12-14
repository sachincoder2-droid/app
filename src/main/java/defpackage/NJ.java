package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class NJ {
    public final String a;
    public final int b;
    public final int c;
    public final List d;
    public final boolean e;

    public NJ(String str, int i, int i2, List list, boolean z) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = list;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NJ)) {
            return false;
        }
        NJ nj = (NJ) obj;
        return AbstractC2894ag3.b(this.a, nj.a) && this.b == nj.b && this.c == nj.c && AbstractC2894ag3.b(this.d, nj.d) && this.e == nj.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC9355yo2.e(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Map(path=");
        sb.append(this.a);
        sb.append(", lines=");
        sb.append(this.b);
        sb.append(", chars=");
        sb.append(this.c);
        sb.append(", anchors=");
        sb.append(this.d);
        sb.append(", thinned=");
        return PU1.e(sb, this.e, ")");
    }
}
