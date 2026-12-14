package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class W52 {
    public final String a;
    public final float b;

    public W52(String str, float f) {
        this.a = str;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W52)) {
            return false;
        }
        W52 w52 = (W52) obj;
        return AbstractC2894ag3.b(this.a, w52.a) && Float.compare(this.b, w52.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Hit(key=" + this.a + ", score=" + this.b + ")";
    }
}
