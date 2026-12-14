package defpackage;

/* JADX INFO: renamed from: vH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8409vH1 extends AbstractC3944ec3 {
    public final String a;
    public final Integer b;
    public final Integer c;
    public final Integer d;

    public C8409vH1(String str, Integer num, Integer num2, Integer num3) {
        this.a = str;
        this.b = num;
        this.c = num2;
        this.d = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8409vH1)) {
            return false;
        }
        C8409vH1 c8409vH1 = (C8409vH1) obj;
        return AbstractC2894ag3.b(this.a, c8409vH1.a) && AbstractC2894ag3.b(this.b, c8409vH1.b) && AbstractC2894ag3.b(this.c, c8409vH1.c) && AbstractC2894ag3.b(this.d, c8409vH1.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.d;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "QueueStatus(game=" + this.a + ", waiting=" + this.b + ", online=" + this.c + ", size=" + this.d + ")";
    }
}
