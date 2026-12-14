package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IX0 extends AbstractC1743Qt1 {
    public final String c;
    public final Integer d;

    public IX0(String str, Integer num) {
        this.c = str;
        this.d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IX0)) {
            return false;
        }
        IX0 ix0 = (IX0) obj;
        return AbstractC2894ag3.b(this.c, ix0.c) && AbstractC2894ag3.b(this.d, ix0.d);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        Integer num = this.d;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Timeout(game=" + this.c + ", size=" + this.d + ")";
    }
}
