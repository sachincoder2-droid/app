package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class LJ2 {
    public final BL1 a;
    public final List b;
    public final List c;
    public final List d;
    public final C6286nM1 e;
    public final long f;

    public LJ2(BL1 bl1, List list, List list2, List list3, C6286nM1 c6286nM1, long j) {
        this.a = bl1;
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = c6286nM1;
        this.f = j;
    }

    public static LJ2 a(LJ2 lj2, BL1 bl1, ArrayList arrayList, ArrayList arrayList2, List list, C6286nM1 c6286nM1, int i) {
        if ((i & 1) != 0) {
            bl1 = lj2.a;
        }
        BL1 bl2 = bl1;
        List list2 = arrayList;
        if ((i & 2) != 0) {
            list2 = lj2.b;
        }
        List list3 = list2;
        List list4 = arrayList2;
        if ((i & 4) != 0) {
            list4 = lj2.c;
        }
        List list5 = list4;
        if ((i & 8) != 0) {
            list = lj2.d;
        }
        List list6 = list;
        if ((i & 16) != 0) {
            c6286nM1 = lj2.e;
        }
        return new LJ2(bl2, list3, list5, list6, c6286nM1, lj2.f);
    }

    public final boolean b() {
        return this.a.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty() && this.d.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LJ2)) {
            return false;
        }
        LJ2 lj2 = (LJ2) obj;
        return AbstractC2894ag3.b(this.a, lj2.a) && AbstractC2894ag3.b(this.b, lj2.b) && AbstractC2894ag3.b(this.c, lj2.c) && AbstractC2894ag3.b(this.d, lj2.d) && AbstractC2894ag3.b(this.e, lj2.e) && this.f == lj2.f;
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.d, AbstractC9355yo2.e(this.c, AbstractC9355yo2.e(this.b, this.a.a.hashCode() * 31, 31), 31), 31);
        C6286nM1 c6286nM1 = this.e;
        return Long.hashCode(this.f) + ((iE + (c6286nM1 == null ? 0 : c6286nM1.hashCode())) * 31);
    }

    public final String toString() {
        return "V3State(card=" + this.a + ", docs=" + this.b + ", chunks=" + this.c + ", episodes=" + this.d + ", epoch=" + this.e + ", reconciledAt=" + this.f + ")";
    }

    public /* synthetic */ LJ2() {
        BL1 bl1 = new BL1();
        Q50 q50 = Q50.O;
        this(bl1, q50, q50, q50, null, 0L);
    }
}
