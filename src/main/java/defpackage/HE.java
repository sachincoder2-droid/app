package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class HE {
    public final C9471zF a;
    public final PX1 b;
    public final List c;

    public HE(C9471zF c9471zF, PX1 px1, List list) {
        this.a = c9471zF;
        this.b = px1;
        this.c = list;
    }

    public static HE a(HE he, C9471zF c9471zF, PX1 px1, int i) {
        if ((i & 1) != 0) {
            c9471zF = he.a;
        }
        if ((i & 2) != 0) {
            px1 = he.b;
        }
        List list = he.c;
        he.getClass();
        return new HE(c9471zF, px1, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HE)) {
            return false;
        }
        HE he = (HE) obj;
        return AbstractC2894ag3.b(this.a, he.a) && AbstractC2894ag3.b(this.b, he.b) && AbstractC2894ag3.b(this.c, he.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        PX1 px1 = this.b;
        return this.c.hashCode() + ((iHashCode + (px1 == null ? 0 : px1.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChessData(profile=");
        sb.append(this.a);
        sb.append(", current=");
        sb.append(this.b);
        sb.append(", finished=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }

    public /* synthetic */ HE() {
        this(new C9471zF(), null, Q50.O);
    }
}
