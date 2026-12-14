package defpackage;

/* JADX INFO: renamed from: lE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5717lE0 extends AbstractC8517vg3 {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;

    public C5717lE0(String str, String str2, String str3, Integer num, Integer num2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5717lE0)) {
            return false;
        }
        C5717lE0 c5717lE0 = (C5717lE0) obj;
        return AbstractC2894ag3.b(this.a, c5717lE0.a) && AbstractC2894ag3.b(this.b, c5717lE0.b) && AbstractC2894ag3.b(this.c, c5717lE0.c) && AbstractC2894ag3.b(this.d, c5717lE0.d) && AbstractC2894ag3.b(this.e, c5717lE0.e);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
        Integer num = this.d;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Err(code=" + this.a + ", msg=" + this.b + ", reason=" + this.c + ", waiting=" + this.d + ", online=" + this.e + ")";
    }
}
