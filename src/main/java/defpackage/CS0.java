package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CS0 extends ES0 {
    public final AbstractC8292ur a;
    public final int b;
    public final List c;

    public CS0(AbstractC8292ur abstractC8292ur, int i, List list) {
        this.a = abstractC8292ur;
        this.b = i;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CS0)) {
            return false;
        }
        CS0 cs0 = (CS0) obj;
        return AbstractC2894ag3.b(this.a, cs0.a) && this.b == cs0.b && AbstractC2894ag3.b(this.c, cs0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotUnderstood(outcome=");
        sb.append(this.a);
        sb.append(", roll=");
        sb.append(this.b);
        sb.append(", legal=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
