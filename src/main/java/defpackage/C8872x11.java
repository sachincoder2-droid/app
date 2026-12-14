package defpackage;

import java.util.List;

/* JADX INFO: renamed from: x11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8872x11 {
    public final List a;
    public final List b;
    public final List c;

    public C8872x11(List list, List list2, List list3) {
        this.a = list;
        this.b = list2;
        this.c = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8872x11)) {
            return false;
        }
        C8872x11 c8872x11 = (C8872x11) obj;
        return AbstractC2894ag3.b(this.a, c8872x11.a) && AbstractC2894ag3.b(this.b, c8872x11.b) && AbstractC2894ag3.b(this.c, c8872x11.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotResult(steps=");
        sb.append(this.a);
        sb.append(", applied=");
        sb.append(this.b);
        sb.append(", unresolved=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
