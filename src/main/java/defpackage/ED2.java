package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ED2 {
    public final long a;
    public final EnumC8662wD2 b;
    public final int c;
    public final EnumC8126uD2 d;
    public final List e;
    public final String f;
    public final List g;
    public final int h;

    public ED2(long j, EnumC8662wD2 enumC8662wD2, int i, EnumC8126uD2 enumC8126uD2, List list, String str, List list2, int i2) {
        this.a = j;
        this.b = enumC8662wD2;
        this.c = i;
        this.d = enumC8126uD2;
        this.e = list;
        this.f = str;
        this.g = list2;
        this.h = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ED2)) {
            return false;
        }
        ED2 ed2 = (ED2) obj;
        return this.a == ed2.a && this.b == ed2.b && this.c == ed2.c && this.d == ed2.d && AbstractC2894ag3.b(this.e, ed2.e) && AbstractC2894ag3.b(this.f, ed2.f) && AbstractC2894ag3.b(this.g, ed2.g) && this.h == ed2.h;
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.e, (this.d.hashCode() + AbstractC0707Gu0.q(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31)) * 31, 31);
        String str = this.f;
        return Integer.hashCode(this.h) + AbstractC9355yo2.e(this.g, (iE + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Incident(at=");
        sb.append(this.a);
        sb.append(", trip=");
        sb.append(this.b);
        sb.append(", strike=");
        sb.append(this.c);
        sb.append(", stage=");
        sb.append(this.d);
        sb.append(", photos=");
        sb.append(this.e);
        sb.append(", place=");
        sb.append(this.f);
        sb.append(", faceNames=");
        sb.append(this.g);
        sb.append(", unknownFaces=");
        return AbstractC3708dj.l(sb, this.h, ")");
    }
}
