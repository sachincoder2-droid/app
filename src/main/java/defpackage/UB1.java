package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class UB1 {
    public final EnumC4104fC1 a;
    public final String b;
    public final int c;
    public final List d;
    public final String e;

    public UB1(EnumC4104fC1 enumC4104fC1, String str, int i, List list, String str2) {
        this.a = enumC4104fC1;
        this.b = str;
        this.c = i;
        this.d = list;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UB1)) {
            return false;
        }
        UB1 ub1 = (UB1) obj;
        return this.a == ub1.a && AbstractC2894ag3.b(this.b, ub1.b) && this.c == ub1.c && AbstractC2894ag3.b(this.d, ub1.d) && AbstractC2894ag3.b(this.e, ub1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.e(this.d, AbstractC0707Gu0.j(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Persona(id=");
        sb.append(this.a);
        sb.append(", displayName=");
        sb.append(this.b);
        sb.append(", gender=");
        int i = this.c;
        if (i != 1) {
            str = i != 2 ? "null" : "MASCULINE";
        } else {
            str = "FEMININE";
        }
        sb.append(str);
        sb.append(", aliases=");
        sb.append(this.d);
        sb.append(", blurb=");
        return NK.h(sb, this.e, ")");
    }
}
