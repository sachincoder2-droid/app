package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AS0 {
    public final AbstractC7188qi3 a;
    public final int b;
    public final List c;
    public final List d;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AS0(AbstractC7188qi3 abstractC7188qi3, int i, List list, int i2) {
        i = (i2 & 2) != 0 ? 0 : i;
        int i3 = i2 & 4;
        Q50 q50 = Q50.O;
        this(abstractC7188qi3, i, i3 != 0 ? q50 : list, q50);
    }

    public static AS0 a(AS0 as0, int i, List list, int i2) {
        AbstractC7188qi3 abstractC7188qi3 = as0.a;
        if ((i2 & 4) != 0) {
            list = as0.c;
        }
        List list2 = as0.d;
        as0.getClass();
        return new AS0(abstractC7188qi3, i, list, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AS0)) {
            return false;
        }
        AS0 as0 = (AS0) obj;
        return AbstractC2894ag3.b(this.a, as0.a) && this.b == as0.b && AbstractC2894ag3.b(this.c, as0.c) && AbstractC2894ag3.b(this.d, as0.d);
    }

    public final int hashCode() {
        AbstractC7188qi3 abstractC7188qi3 = this.a;
        return this.d.hashCode() + AbstractC9355yo2.e(this.c, AbstractC0707Gu0.q(this.b, (abstractC7188qi3 == null ? 0 : abstractC7188qi3.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Result(failure=" + this.a + ", roll=" + this.b + ", legal=" + this.c + ", played=" + this.d + ")";
    }

    public AS0(AbstractC7188qi3 abstractC7188qi3, int i, List list, List list2) {
        this.a = abstractC7188qi3;
        this.b = i;
        this.c = list;
        this.d = list2;
    }
}
