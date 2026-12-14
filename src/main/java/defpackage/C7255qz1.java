package defpackage;

/* JADX INFO: renamed from: qz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7255qz1 extends AbstractC8058tz1 {
    public final String a;
    public final C9185yA1 b;

    public C7255qz1(String str, C9185yA1 c9185yA1) {
        this.a = str;
        this.b = c9185yA1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7255qz1)) {
            return false;
        }
        C7255qz1 c7255qz1 = (C7255qz1) obj;
        return AbstractC2894ag3.b(this.a, c7255qz1.a) && AbstractC2894ag3.b(this.b, c7255qz1.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        C9185yA1 c9185yA1 = this.b;
        return iHashCode + (c9185yA1 == null ? 0 : c9185yA1.hashCode());
    }

    public final String toString() {
        return "Running(text=" + this.a + ", job=" + this.b + ")";
    }
}
