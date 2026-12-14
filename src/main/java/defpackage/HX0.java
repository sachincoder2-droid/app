package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HX0 extends AbstractC1743Qt1 {
    public final String c;
    public final Integer d;
    public final Integer e;
    public final Integer f;

    public HX0(String str, Integer num, Integer num2, Integer num3) {
        this.c = str;
        this.d = num;
        this.e = num2;
        this.f = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HX0)) {
            return false;
        }
        HX0 hx0 = (HX0) obj;
        return AbstractC2894ag3.b(this.c, hx0.c) && AbstractC2894ag3.b(this.d, hx0.d) && AbstractC2894ag3.b(this.e, hx0.e) && AbstractC2894ag3.b(this.f, hx0.f);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        Integer num = this.d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "Status(game=" + this.c + ", waiting=" + this.d + ", online=" + this.e + ", size=" + this.f + ")";
    }
}
