package defpackage;

/* JADX INFO: renamed from: wH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8677wH1 extends AbstractC3944ec3 {
    public final String a;
    public final Integer b;

    public C8677wH1(String str, Integer num) {
        this.a = str;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8677wH1)) {
            return false;
        }
        C8677wH1 c8677wH1 = (C8677wH1) obj;
        return AbstractC2894ag3.b(this.a, c8677wH1.a) && AbstractC2894ag3.b(this.b, c8677wH1.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "QueueTimeout(game=" + this.a + ", size=" + this.b + ")";
    }
}
