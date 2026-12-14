package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GO0 {
    public final String a;
    public final Integer b;
    public final Long c;

    public GO0(String str, Integer num, Long l) {
        this.a = str;
        this.b = num;
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GO0)) {
            return false;
        }
        GO0 go0 = (GO0) obj;
        return AbstractC2894ag3.b(this.a, go0.a) && AbstractC2894ag3.b(this.b, go0.b) && AbstractC2894ag3.b(this.c, go0.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "End(token=" + this.a + ", rc=" + this.b + ", micros=" + this.c + ")";
    }
}
