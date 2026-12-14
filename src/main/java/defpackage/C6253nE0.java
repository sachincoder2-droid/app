package defpackage;

/* JADX INFO: renamed from: nE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6253nE0 extends AbstractC8517vg3 {
    public final Integer a;
    public final Integer b;

    public C6253nE0(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6253nE0)) {
            return false;
        }
        C6253nE0 c6253nE0 = (C6253nE0) obj;
        return AbstractC2894ag3.b(this.a, c6253nE0.a) && AbstractC2894ag3.b(this.b, c6253nE0.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Ok(waiting=" + this.a + ", online=" + this.b + ")";
    }
}
