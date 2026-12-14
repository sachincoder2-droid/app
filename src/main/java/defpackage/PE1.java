package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PE1 {
    public final int a;
    public final String b;
    public final List c;
    public final NE1 d;
    public final String e;
    public final int f;

    public PE1(int i, String str, List list, NE1 ne1, String str2, int i2) {
        this.a = i;
        this.b = str;
        this.c = list;
        this.d = ne1;
        this.e = str2;
        this.f = i2;
    }

    public static PE1 a(PE1 pe1, int i, NE1 ne1, String str, int i2) {
        if ((i2 & 1) != 0) {
            i = pe1.a;
        }
        int i3 = i;
        String str2 = pe1.b;
        List list = pe1.c;
        if ((i2 & 8) != 0) {
            ne1 = pe1.d;
        }
        NE1 ne2 = ne1;
        if ((i2 & 16) != 0) {
            str = pe1.e;
        }
        int i4 = pe1.f;
        pe1.getClass();
        return new PE1(i3, str2, list, ne2, str, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PE1)) {
            return false;
        }
        PE1 pe1 = (PE1) obj;
        return this.a == pe1.a && AbstractC2894ag3.b(this.b, pe1.b) && AbstractC2894ag3.b(this.c, pe1.c) && this.d == pe1.d && AbstractC2894ag3.b(this.e, pe1.e) && this.f == pe1.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + AbstractC9355yo2.d((this.d.hashCode() + AbstractC9355yo2.e(this.c, AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31), 31)) * 31, this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlanStep(id=");
        sb.append(this.a);
        sb.append(", what=");
        sb.append(this.b);
        sb.append(", files=");
        sb.append(this.c);
        sb.append(", status=");
        sb.append(this.d);
        sb.append(", note=");
        sb.append(this.e);
        sb.append(", turns=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }

    public /* synthetic */ PE1(int i, String str, List list, int i2) {
        this(i, str, list, NE1.O, "", i2);
    }
}
