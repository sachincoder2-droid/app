package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: pI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6806pI1 {
    public final Integer a;
    public final Integer b;
    public final Map c;
    public final Map d;

    public C6806pI1(Integer num, Integer num2, Map map, Map map2) {
        this.a = num;
        this.b = num2;
        this.c = map;
        this.d = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6806pI1)) {
            return false;
        }
        C6806pI1 c6806pI1 = (C6806pI1) obj;
        return AbstractC2894ag3.b(this.a, c6806pI1.a) && AbstractC2894ag3.b(this.b, c6806pI1.b) && AbstractC2894ag3.b(this.c, c6806pI1.c) && AbstractC2894ag3.b(this.d, c6806pI1.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "PlayStats(online=" + this.a + ", playing=" + this.b + ", queued=" + this.c + ", queued4=" + this.d + ")";
    }
}
