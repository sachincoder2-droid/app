package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: qD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7054qD1 {
    public final List a;
    public final List b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final List g;

    public C7054qD1(ArrayList arrayList, List list, int i, int i2, int i3, int i4, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7054qD1)) {
            return false;
        }
        C7054qD1 c7054qD1 = (C7054qD1) obj;
        return AbstractC2894ag3.b(this.a, c7054qD1.a) && AbstractC2894ag3.b(this.b, c7054qD1.b) && this.c == c7054qD1.c && this.d == c7054qD1.d && this.e == c7054qD1.e && this.f == c7054qD1.f && AbstractC2894ag3.b(this.g, c7054qD1.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(recipients=");
        sb.append(this.a);
        sb.append(", unlinked=");
        sb.append(this.b);
        sb.append(", unknown=");
        sb.append(this.c);
        sb.append(", unsure=");
        sb.append(this.d);
        sb.append(", nobody=");
        sb.append(this.e);
        sb.append(", photos=");
        sb.append(this.f);
        sb.append(", leftOut=");
        return AbstractC3708dj.m(sb, this.g, ")");
    }
}
